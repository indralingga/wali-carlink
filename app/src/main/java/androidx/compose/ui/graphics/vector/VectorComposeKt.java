package androidx.compose.ui.graphics.vector;

/* JADX INFO: compiled from: VectorCompose.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000L\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0085\u0001\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00010\u0010¢\u0006\u0002\b\u0011¢\u0006\u0002\b\u0012H\u0007¢\u0006\u0002\u0010\u0013\u001a¦\u0001\u0010\u0014\u001a\u00020\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00052\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u00052\b\b\u0002\u0010\u001d\u001a\u00020\u00052\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020\u00052\b\b\u0002\u0010#\u001a\u00020\u00052\b\b\u0002\u0010$\u001a\u00020\u00052\b\b\u0002\u0010%\u001a\u00020\u0005H\u0007ø\u0001\u0000¢\u0006\u0004\b&\u0010'\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006("}, d2 = {"Group", "", androidx.autofill.HintConstants.AUTOFILL_HINT_NAME, "", androidx.constraintlayout.motion.widget.Key.ROTATION, "", "pivotX", "pivotY", "scaleX", "scaleY", "translationX", "translationY", "clipPathData", "", "Landroidx/compose/ui/graphics/vector/PathNode;", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/ui/graphics/vector/VectorComposable;", "(Ljava/lang/String;FFFFFFFLjava/util/List;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Path", "pathData", "pathFillType", "Landroidx/compose/ui/graphics/PathFillType;", "fill", "Landroidx/compose/ui/graphics/Brush;", "fillAlpha", "stroke", "strokeAlpha", "strokeLineWidth", "strokeLineCap", "Landroidx/compose/ui/graphics/StrokeCap;", "strokeLineJoin", "Landroidx/compose/ui/graphics/StrokeJoin;", "strokeLineMiter", "trimPathStart", "trimPathEnd", "trimPathOffset", "Path-9cdaXJ4", "(Ljava/util/List;ILjava/lang/String;Landroidx/compose/ui/graphics/Brush;FLandroidx/compose/ui/graphics/Brush;FFIIFFFFLandroidx/compose/runtime/Composer;III)V", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class VectorComposeKt {
    /* JADX WARN: Code duplicated, block: B:101:0x012a  */
    /* JADX WARN: Code duplicated, block: B:107:0x014f  */
    /* JADX WARN: Code duplicated, block: B:109:0x0159  */
    /* JADX WARN: Code duplicated, block: B:116:0x0172 A[PHI: r2 r4 r5 r6 r7 r9 r13 r14 r15
  0x0172: PHI (r2v6 java.lang.String) = (r2v3 java.lang.String), (r2v7 java.lang.String) binds: [B:141:0x01a1, B:115:0x0166] A[DONT_GENERATE, DONT_INLINE]
  0x0172: PHI (r4v26 int) = (r4v22 int), (r4v27 int) binds: [B:141:0x01a1, B:115:0x0166] A[DONT_GENERATE, DONT_INLINE]
  0x0172: PHI (r5v5 float) = (r5v2 float), (r5v6 float) binds: [B:141:0x01a1, B:115:0x0166] A[DONT_GENERATE, DONT_INLINE]
  0x0172: PHI (r6v15 float) = (r6v11 float), (r6v17 float) binds: [B:141:0x01a1, B:115:0x0166] A[DONT_GENERATE, DONT_INLINE]
  0x0172: PHI (r7v10 float) = (r7v6 float), (r7v11 float) binds: [B:141:0x01a1, B:115:0x0166] A[DONT_GENERATE, DONT_INLINE]
  0x0172: PHI (r9v7 float) = (r9v3 float), (r9v2 float) binds: [B:141:0x01a1, B:115:0x0166] A[DONT_GENERATE, DONT_INLINE]
  0x0172: PHI (r13v9 float) = (r13v6 float), (r13v10 float) binds: [B:141:0x01a1, B:115:0x0166] A[DONT_GENERATE, DONT_INLINE]
  0x0172: PHI (r14v6 float) = (r14v3 float), (r14v2 float) binds: [B:141:0x01a1, B:115:0x0166] A[DONT_GENERATE, DONT_INLINE]
  0x0172: PHI (r15v9 float) = (r15v6 float), (r15v10 float) binds: [B:141:0x01a1, B:115:0x0166] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:117:0x0175 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x0177  */
    /* JADX WARN: Code duplicated, block: B:119:0x017a  */
    /* JADX WARN: Code duplicated, block: B:122:0x017f  */
    /* JADX WARN: Code duplicated, block: B:123:0x0181  */
    /* JADX WARN: Code duplicated, block: B:125:0x0185  */
    /* JADX WARN: Code duplicated, block: B:127:0x0188  */
    /* JADX WARN: Code duplicated, block: B:130:0x018d  */
    /* JADX WARN: Code duplicated, block: B:131:0x018f  */
    /* JADX WARN: Code duplicated, block: B:134:0x0194  */
    /* JADX WARN: Code duplicated, block: B:136:0x0198  */
    /* JADX WARN: Code duplicated, block: B:137:0x019a  */
    /* JADX WARN: Code duplicated, block: B:140:0x019f  */
    /* JADX WARN: Code duplicated, block: B:142:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:145:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:148:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:151:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:152:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:155:0x0265  */
    /* JADX WARN: Code duplicated, block: B:159:0x0274  */
    /* JADX WARN: Code duplicated, block: B:161:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0052  */
    /* JADX WARN: Code duplicated, block: B:27:0x0055  */
    /* JADX WARN: Code duplicated, block: B:29:0x0059  */
    /* JADX WARN: Code duplicated, block: B:31:0x0061  */
    /* JADX WARN: Code duplicated, block: B:32:0x0064  */
    /* JADX WARN: Code duplicated, block: B:37:0x006e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0071  */
    /* JADX WARN: Code duplicated, block: B:40:0x0075  */
    /* JADX WARN: Code duplicated, block: B:42:0x007d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0080  */
    /* JADX WARN: Code duplicated, block: B:48:0x008a  */
    /* JADX WARN: Code duplicated, block: B:49:0x008f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0098  */
    /* JADX WARN: Code duplicated, block: B:53:0x009e  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00be  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:73:0x00de  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:83:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:84:0x0101  */
    /* JADX WARN: Code duplicated, block: B:88:0x0109  */
    /* JADX WARN: Code duplicated, block: B:91:0x0111  */
    /* JADX WARN: Code duplicated, block: B:93:0x0115  */
    /* JADX WARN: Code duplicated, block: B:95:0x011a  */
    /* JADX WARN: Code duplicated, block: B:97:0x0120  */
    /* JADX WARN: Code duplicated, block: B:98:0x0123  */
    public static final void Group(java.lang.String str, float f, float f2, float f3, float f4, float f5, float f6, float f7, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function2, androidx.compose.runtime.Composer composer, final int i, final int i2) {
        int i3;
        int i4;
        float f8;
        int i5;
        int i6;
        float f9;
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
        java.lang.String str2;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> emptyPath;
        androidx.compose.ui.graphics.vector.VectorComposeKt.AnonymousClass1 anonymousClass1;
        final float f15;
        final float f16;
        final float f17;
        final float f18;
        final float f19;
        final java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list2;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(-213417674);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(Group)P(2,5,3,4,6,7,8,9)58@2500L585:VectorCompose.kt#huu6hf");
        int i18 = i2 & 1;
        if (i18 != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i19 = i2 & 2;
        if (i19 == 0) {
            if ((i & 112) == 0) {
                i3 |= composerStartRestartGroup.changed(f) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 896) == 0) {
                    f8 = f2;
                    if (composerStartRestartGroup.changed(f8)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 8;
                if (i6 != 0) {
                    if ((i & 7168) == 0) {
                        f9 = f3;
                        if (composerStartRestartGroup.changed(f9)) {
                            i7 = 2048;
                        } else {
                            i7 = 1024;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 16;
                    if (i8 != 0) {
                        i3 |= 24576;
                    } else if ((i & 57344) == 0) {
                        if (composerStartRestartGroup.changed(f4)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    i10 = i2 & 32;
                    if (i10 != 0) {
                        i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    } else if ((i & 458752) == 0) {
                        if (composerStartRestartGroup.changed(f5)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i3 |= i11;
                    }
                    i12 = i2 & 64;
                    if (i12 != 0) {
                        i3 |= 1572864;
                    } else if ((i & 3670016) == 0) {
                        if (composerStartRestartGroup.changed(f6)) {
                            i13 = 1048576;
                        } else {
                            i13 = 524288;
                        }
                        i3 |= i13;
                    }
                    i14 = i2 & 128;
                    if (i14 != 0) {
                        i3 |= 12582912;
                    } else if ((i & 29360128) == 0) {
                        if (composerStartRestartGroup.changed(f7)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                        i3 |= i15;
                    }
                    i16 = i2 & 256;
                    if (i16 != 0) {
                        i3 |= 33554432;
                    }
                    if ((i2 & 512) != 0) {
                        if ((1879048192 & i) == 0) {
                            if (composerStartRestartGroup.changedInstance(function2)) {
                                i17 = 536870912;
                            } else {
                                i17 = 268435456;
                            }
                        }
                        if (i16 == 256 || (1533916891 & i3) != 306783378 || !composerStartRestartGroup.getSkipping()) {
                            composerStartRestartGroup.startDefaults();
                            if ((i & 1) == 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                                composerStartRestartGroup.skipToGroupEnd();
                                if (i16 != 0) {
                                    i3 &= -234881025;
                                }
                                str2 = str;
                                f10 = f;
                                f11 = f4;
                                f12 = f5;
                                f13 = f6;
                                f14 = f7;
                            } else {
                                if (i18 != 0) {
                                    str2 = "";
                                } else {
                                    str2 = str;
                                }
                                if (i19 != 0) {
                                    f10 = 0.0f;
                                } else {
                                    f10 = f;
                                }
                                if (i4 != 0) {
                                    f8 = 0.0f;
                                }
                                if (i6 != 0) {
                                    f9 = 0.0f;
                                }
                                if (i8 != 0) {
                                    f11 = 1.0f;
                                } else {
                                    f11 = f4;
                                }
                                f12 = i10 == 0 ? f5 : 1.0f;
                                if (i12 != 0) {
                                    f13 = 0.0f;
                                } else {
                                    f13 = f6;
                                }
                                f14 = i14 == 0 ? f7 : 0.0f;
                                if (i16 != 0) {
                                    emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                                    i3 &= -234881025;
                                }
                                composerStartRestartGroup.endDefaults();
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-213417674, i3, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                                }
                                anonymousClass1 = new kotlin.jvm.functions.Function0<androidx.compose.ui.graphics.vector.GroupComponent>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt.Group.1
                                    /* JADX WARN: Can't rename method to resolve collision */
                                    @Override // kotlin.jvm.functions.Function0
                                    public final androidx.compose.ui.graphics.vector.GroupComponent invoke() {
                                        return new androidx.compose.ui.graphics.vector.GroupComponent();
                                    }
                                };
                                composerStartRestartGroup.startReplaceableGroup(-548224868);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode)P(1,2)332@12475L9:Composables.kt#9igjgp");
                                if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.graphics.vector.VectorApplier)) {
                                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                                }
                                composerStartRestartGroup.startNode();
                                if (composerStartRestartGroup.getInserting()) {
                                    composerStartRestartGroup.createNode(anonymousClass1);
                                } else {
                                    composerStartRestartGroup.useNode();
                                }
                                androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, str2, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.String, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str3) {
                                        invoke2(groupComponent, str3);
                                        return kotlin.Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str3) {
                                        groupComponent.setName(str3);
                                    }
                                });
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, java.lang.Float.valueOf(f10), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$2
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f20) {
                                        invoke(groupComponent, f20.floatValue());
                                        return kotlin.Unit.INSTANCE;
                                    }

                                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f20) {
                                        groupComponent.setRotation(f20);
                                    }
                                });
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, java.lang.Float.valueOf(f8), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$3
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f20) {
                                        invoke(groupComponent, f20.floatValue());
                                        return kotlin.Unit.INSTANCE;
                                    }

                                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f20) {
                                        groupComponent.setPivotX(f20);
                                    }
                                });
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, java.lang.Float.valueOf(f9), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$4
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f20) {
                                        invoke(groupComponent, f20.floatValue());
                                        return kotlin.Unit.INSTANCE;
                                    }

                                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f20) {
                                        groupComponent.setPivotY(f20);
                                    }
                                });
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, java.lang.Float.valueOf(f11), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$5
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f20) {
                                        invoke(groupComponent, f20.floatValue());
                                        return kotlin.Unit.INSTANCE;
                                    }

                                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f20) {
                                        groupComponent.setScaleX(f20);
                                    }
                                });
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, java.lang.Float.valueOf(f12), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$6
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f20) {
                                        invoke(groupComponent, f20.floatValue());
                                        return kotlin.Unit.INSTANCE;
                                    }

                                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f20) {
                                        groupComponent.setScaleY(f20);
                                    }
                                });
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, java.lang.Float.valueOf(f13), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$7
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f20) {
                                        invoke(groupComponent, f20.floatValue());
                                        return kotlin.Unit.INSTANCE;
                                    }

                                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f20) {
                                        groupComponent.setTranslationX(f20);
                                    }
                                });
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, java.lang.Float.valueOf(f14), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$8
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f20) {
                                        invoke(groupComponent, f20.floatValue());
                                        return kotlin.Unit.INSTANCE;
                                    }

                                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f20) {
                                        groupComponent.setTranslationY(f20);
                                    }
                                });
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, emptyPath, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode>, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$9
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                                        invoke2(groupComponent, list3);
                                        return kotlin.Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                                        groupComponent.setClipPathData(list3);
                                    }
                                });
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1894406143, "C72@3070L9:VectorCompose.kt#huu6hf");
                                function2.invoke(composerStartRestartGroup, java.lang.Integer.valueOf((i3 >> 27) & 14));
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                composerStartRestartGroup.endNode();
                                composerStartRestartGroup.endReplaceableGroup();
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                }
                                f15 = f14;
                                f16 = f12;
                                f17 = f8;
                                f18 = f9;
                                f19 = f13;
                                list2 = emptyPath;
                            }
                            emptyPath = list;
                            composerStartRestartGroup.endDefaults();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-213417674, i3, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                            }
                            anonymousClass1 = new kotlin.jvm.functions.Function0<androidx.compose.ui.graphics.vector.GroupComponent>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt.Group.1
                                /* JADX WARN: Can't rename method to resolve collision */
                                @Override // kotlin.jvm.functions.Function0
                                public final androidx.compose.ui.graphics.vector.GroupComponent invoke() {
                                    return new androidx.compose.ui.graphics.vector.GroupComponent();
                                }
                            };
                            composerStartRestartGroup.startReplaceableGroup(-548224868);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode)P(1,2)332@12475L9:Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.graphics.vector.VectorApplier)) {
                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(anonymousClass1);
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            androidx.compose.runtime.Composer composerM3004constructorimpl2 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, str2, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.String, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str3) {
                                    invoke2(groupComponent, str3);
                                    return kotlin.Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str3) {
                                    groupComponent.setName(str3);
                                }
                            });
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, java.lang.Float.valueOf(f10), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f20) {
                                    invoke(groupComponent, f20.floatValue());
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f20) {
                                    groupComponent.setRotation(f20);
                                }
                            });
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, java.lang.Float.valueOf(f8), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$3
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f20) {
                                    invoke(groupComponent, f20.floatValue());
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f20) {
                                    groupComponent.setPivotX(f20);
                                }
                            });
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, java.lang.Float.valueOf(f9), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$4
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f20) {
                                    invoke(groupComponent, f20.floatValue());
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f20) {
                                    groupComponent.setPivotY(f20);
                                }
                            });
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, java.lang.Float.valueOf(f11), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$5
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f20) {
                                    invoke(groupComponent, f20.floatValue());
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f20) {
                                    groupComponent.setScaleX(f20);
                                }
                            });
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, java.lang.Float.valueOf(f12), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$6
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f20) {
                                    invoke(groupComponent, f20.floatValue());
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f20) {
                                    groupComponent.setScaleY(f20);
                                }
                            });
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, java.lang.Float.valueOf(f13), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$7
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f20) {
                                    invoke(groupComponent, f20.floatValue());
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f20) {
                                    groupComponent.setTranslationX(f20);
                                }
                            });
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, java.lang.Float.valueOf(f14), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$8
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f20) {
                                    invoke(groupComponent, f20.floatValue());
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f20) {
                                    groupComponent.setTranslationY(f20);
                                }
                            });
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, emptyPath, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode>, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$9
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                                    invoke2(groupComponent, list3);
                                    return kotlin.Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                                    groupComponent.setClipPathData(list3);
                                }
                            });
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1894406143, "C72@3070L9:VectorCompose.kt#huu6hf");
                            function2.invoke(composerStartRestartGroup, java.lang.Integer.valueOf((i3 >> 27) & 14));
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endNode();
                            composerStartRestartGroup.endReplaceableGroup();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                            f15 = f14;
                            f16 = f12;
                            f17 = f8;
                            f18 = f9;
                            f19 = f13;
                            list2 = emptyPath;
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            str2 = str;
                            f10 = f;
                            f11 = f4;
                            f16 = f5;
                            f19 = f6;
                            f15 = f7;
                            f17 = f8;
                            f18 = f9;
                            list2 = list;
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            final java.lang.String str3 = str2;
                            final float f20 = f10;
                            final float f21 = f11;
                            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt.Group.4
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

                                public final void invoke(androidx.compose.runtime.Composer composer2, int i20) {
                                    androidx.compose.ui.graphics.vector.VectorComposeKt.Group(str3, f20, f17, f18, f21, f16, f19, f15, list2, function2, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                                }
                            });
                        }
                    }
                    i17 = 805306368;
                    i3 |= i17;
                    if (i16 == 256) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) == 0) {
                            if (i18 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i19 != 0) {
                                f10 = 0.0f;
                            } else {
                                f10 = f;
                            }
                            if (i4 != 0) {
                                f8 = 0.0f;
                            }
                            if (i6 != 0) {
                                f9 = 0.0f;
                            }
                            if (i8 != 0) {
                                f11 = 1.0f;
                            } else {
                                f11 = f4;
                            }
                            if (i10 == 0) {
                            }
                            if (i12 != 0) {
                                f13 = 0.0f;
                            } else {
                                f13 = f6;
                            }
                            if (i14 == 0) {
                            }
                            if (i16 != 0) {
                                emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                                i3 &= -234881025;
                            } else {
                                emptyPath = list;
                            }
                        } else {
                            if (i18 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i19 != 0) {
                                f10 = 0.0f;
                            } else {
                                f10 = f;
                            }
                            if (i4 != 0) {
                                f8 = 0.0f;
                            }
                            if (i6 != 0) {
                                f9 = 0.0f;
                            }
                            if (i8 != 0) {
                                f11 = 1.0f;
                            } else {
                                f11 = f4;
                            }
                            if (i10 == 0) {
                            }
                            if (i12 != 0) {
                                f13 = 0.0f;
                            } else {
                                f13 = f6;
                            }
                            if (i14 == 0) {
                            }
                            if (i16 != 0) {
                                emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                                i3 &= -234881025;
                            } else {
                                emptyPath = list;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-213417674, i3, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                        }
                        anonymousClass1 = new kotlin.jvm.functions.Function0<androidx.compose.ui.graphics.vector.GroupComponent>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt.Group.1
                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final androidx.compose.ui.graphics.vector.GroupComponent invoke() {
                                return new androidx.compose.ui.graphics.vector.GroupComponent();
                            }
                        };
                        composerStartRestartGroup.startReplaceableGroup(-548224868);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode)P(1,2)332@12475L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.graphics.vector.VectorApplier)) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(anonymousClass1);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        androidx.compose.runtime.Composer composerM3004constructorimpl3 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl3, str2, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.String, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str4) {
                                invoke2(groupComponent, str4);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str4) {
                                groupComponent.setName(str4);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl3, java.lang.Float.valueOf(f10), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f22) {
                                invoke(groupComponent, f22.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f22) {
                                groupComponent.setRotation(f22);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl3, java.lang.Float.valueOf(f8), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$3
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f22) {
                                invoke(groupComponent, f22.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f22) {
                                groupComponent.setPivotX(f22);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl3, java.lang.Float.valueOf(f9), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$4
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f22) {
                                invoke(groupComponent, f22.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f22) {
                                groupComponent.setPivotY(f22);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl3, java.lang.Float.valueOf(f11), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$5
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f22) {
                                invoke(groupComponent, f22.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f22) {
                                groupComponent.setScaleX(f22);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl3, java.lang.Float.valueOf(f12), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$6
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f22) {
                                invoke(groupComponent, f22.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f22) {
                                groupComponent.setScaleY(f22);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl3, java.lang.Float.valueOf(f13), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$7
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f22) {
                                invoke(groupComponent, f22.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f22) {
                                groupComponent.setTranslationX(f22);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl3, java.lang.Float.valueOf(f14), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$8
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f22) {
                                invoke(groupComponent, f22.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f22) {
                                groupComponent.setTranslationY(f22);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl3, emptyPath, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode>, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$9
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                                invoke2(groupComponent, list3);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                                groupComponent.setClipPathData(list3);
                            }
                        });
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1894406143, "C72@3070L9:VectorCompose.kt#huu6hf");
                        function2.invoke(composerStartRestartGroup, java.lang.Integer.valueOf((i3 >> 27) & 14));
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        f15 = f14;
                        f16 = f12;
                        f17 = f8;
                        f18 = f9;
                        f19 = f13;
                        list2 = emptyPath;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) == 0) {
                            if (i18 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i19 != 0) {
                                f10 = 0.0f;
                            } else {
                                f10 = f;
                            }
                            if (i4 != 0) {
                                f8 = 0.0f;
                            }
                            if (i6 != 0) {
                                f9 = 0.0f;
                            }
                            if (i8 != 0) {
                                f11 = 1.0f;
                            } else {
                                f11 = f4;
                            }
                            if (i10 == 0) {
                            }
                            if (i12 != 0) {
                                f13 = 0.0f;
                            } else {
                                f13 = f6;
                            }
                            if (i14 == 0) {
                            }
                            if (i16 != 0) {
                                emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                                i3 &= -234881025;
                            } else {
                                emptyPath = list;
                            }
                        } else {
                            if (i18 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i19 != 0) {
                                f10 = 0.0f;
                            } else {
                                f10 = f;
                            }
                            if (i4 != 0) {
                                f8 = 0.0f;
                            }
                            if (i6 != 0) {
                                f9 = 0.0f;
                            }
                            if (i8 != 0) {
                                f11 = 1.0f;
                            } else {
                                f11 = f4;
                            }
                            if (i10 == 0) {
                            }
                            if (i12 != 0) {
                                f13 = 0.0f;
                            } else {
                                f13 = f6;
                            }
                            if (i14 == 0) {
                            }
                            if (i16 != 0) {
                                emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                                i3 &= -234881025;
                            } else {
                                emptyPath = list;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-213417674, i3, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                        }
                        anonymousClass1 = new kotlin.jvm.functions.Function0<androidx.compose.ui.graphics.vector.GroupComponent>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt.Group.1
                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final androidx.compose.ui.graphics.vector.GroupComponent invoke() {
                                return new androidx.compose.ui.graphics.vector.GroupComponent();
                            }
                        };
                        composerStartRestartGroup.startReplaceableGroup(-548224868);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode)P(1,2)332@12475L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.graphics.vector.VectorApplier)) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(anonymousClass1);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        androidx.compose.runtime.Composer composerM3004constructorimpl4 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl4, str2, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.String, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str4) {
                                invoke2(groupComponent, str4);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str4) {
                                groupComponent.setName(str4);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl4, java.lang.Float.valueOf(f10), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f22) {
                                invoke(groupComponent, f22.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f22) {
                                groupComponent.setRotation(f22);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl4, java.lang.Float.valueOf(f8), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$3
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f22) {
                                invoke(groupComponent, f22.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f22) {
                                groupComponent.setPivotX(f22);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl4, java.lang.Float.valueOf(f9), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$4
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f22) {
                                invoke(groupComponent, f22.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f22) {
                                groupComponent.setPivotY(f22);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl4, java.lang.Float.valueOf(f11), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$5
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f22) {
                                invoke(groupComponent, f22.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f22) {
                                groupComponent.setScaleX(f22);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl4, java.lang.Float.valueOf(f12), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$6
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f22) {
                                invoke(groupComponent, f22.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f22) {
                                groupComponent.setScaleY(f22);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl4, java.lang.Float.valueOf(f13), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$7
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f22) {
                                invoke(groupComponent, f22.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f22) {
                                groupComponent.setTranslationX(f22);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl4, java.lang.Float.valueOf(f14), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$8
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f22) {
                                invoke(groupComponent, f22.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f22) {
                                groupComponent.setTranslationY(f22);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl4, emptyPath, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode>, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$9
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                                invoke2(groupComponent, list3);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                                groupComponent.setClipPathData(list3);
                            }
                        });
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1894406143, "C72@3070L9:VectorCompose.kt#huu6hf");
                        function2.invoke(composerStartRestartGroup, java.lang.Integer.valueOf((i3 >> 27) & 14));
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        f15 = f14;
                        f16 = f12;
                        f17 = f8;
                        f18 = f9;
                        f19 = f13;
                        list2 = emptyPath;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final java.lang.String str4 = str2;
                        final float f22 = f10;
                        final float f23 = f11;
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt.Group.4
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

                            public final void invoke(androidx.compose.runtime.Composer composer2, int i20) {
                                androidx.compose.ui.graphics.vector.VectorComposeKt.Group(str4, f22, f17, f18, f23, f16, f19, f15, list2, function2, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i3 |= 3072;
                f9 = f3;
                i8 = i2 & 16;
                if (i8 != 0) {
                    i3 |= 24576;
                } else if ((i & 57344) == 0) {
                    if (composerStartRestartGroup.changed(f4)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                i10 = i2 & 32;
                if (i10 != 0) {
                    i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                } else if ((i & 458752) == 0) {
                    if (composerStartRestartGroup.changed(f5)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i3 |= i11;
                }
                i12 = i2 & 64;
                if (i12 != 0) {
                    i3 |= 1572864;
                } else if ((i & 3670016) == 0) {
                    if (composerStartRestartGroup.changed(f6)) {
                        i13 = 1048576;
                    } else {
                        i13 = 524288;
                    }
                    i3 |= i13;
                }
                i14 = i2 & 128;
                if (i14 != 0) {
                    i3 |= 12582912;
                } else if ((i & 29360128) == 0) {
                    if (composerStartRestartGroup.changed(f7)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i3 |= i15;
                }
                i16 = i2 & 256;
                if (i16 != 0) {
                    i3 |= 33554432;
                }
                if ((i2 & 512) != 0) {
                    if ((1879048192 & i) == 0) {
                        if (composerStartRestartGroup.changedInstance(function2)) {
                            i17 = 536870912;
                        } else {
                            i17 = 268435456;
                        }
                    }
                    if (i16 == 256) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) == 0) {
                            if (i18 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i19 != 0) {
                                f10 = 0.0f;
                            } else {
                                f10 = f;
                            }
                            if (i4 != 0) {
                                f8 = 0.0f;
                            }
                            if (i6 != 0) {
                                f9 = 0.0f;
                            }
                            if (i8 != 0) {
                                f11 = 1.0f;
                            } else {
                                f11 = f4;
                            }
                            if (i10 == 0) {
                            }
                            if (i12 != 0) {
                                f13 = 0.0f;
                            } else {
                                f13 = f6;
                            }
                            if (i14 == 0) {
                            }
                            if (i16 != 0) {
                                emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                                i3 &= -234881025;
                            } else {
                                emptyPath = list;
                            }
                        } else {
                            if (i18 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i19 != 0) {
                                f10 = 0.0f;
                            } else {
                                f10 = f;
                            }
                            if (i4 != 0) {
                                f8 = 0.0f;
                            }
                            if (i6 != 0) {
                                f9 = 0.0f;
                            }
                            if (i8 != 0) {
                                f11 = 1.0f;
                            } else {
                                f11 = f4;
                            }
                            if (i10 == 0) {
                            }
                            if (i12 != 0) {
                                f13 = 0.0f;
                            } else {
                                f13 = f6;
                            }
                            if (i14 == 0) {
                            }
                            if (i16 != 0) {
                                emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                                i3 &= -234881025;
                            } else {
                                emptyPath = list;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-213417674, i3, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                        }
                        anonymousClass1 = new kotlin.jvm.functions.Function0<androidx.compose.ui.graphics.vector.GroupComponent>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt.Group.1
                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final androidx.compose.ui.graphics.vector.GroupComponent invoke() {
                                return new androidx.compose.ui.graphics.vector.GroupComponent();
                            }
                        };
                        composerStartRestartGroup.startReplaceableGroup(-548224868);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode)P(1,2)332@12475L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.graphics.vector.VectorApplier)) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(anonymousClass1);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        androidx.compose.runtime.Composer composerM3004constructorimpl5 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl5, str2, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.String, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str5) {
                                invoke2(groupComponent, str5);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str5) {
                                groupComponent.setName(str5);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl5, java.lang.Float.valueOf(f10), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f24) {
                                invoke(groupComponent, f24.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f24) {
                                groupComponent.setRotation(f24);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl5, java.lang.Float.valueOf(f8), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$3
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f24) {
                                invoke(groupComponent, f24.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f24) {
                                groupComponent.setPivotX(f24);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl5, java.lang.Float.valueOf(f9), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$4
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f24) {
                                invoke(groupComponent, f24.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f24) {
                                groupComponent.setPivotY(f24);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl5, java.lang.Float.valueOf(f11), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$5
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f24) {
                                invoke(groupComponent, f24.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f24) {
                                groupComponent.setScaleX(f24);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl5, java.lang.Float.valueOf(f12), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$6
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f24) {
                                invoke(groupComponent, f24.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f24) {
                                groupComponent.setScaleY(f24);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl5, java.lang.Float.valueOf(f13), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$7
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f24) {
                                invoke(groupComponent, f24.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f24) {
                                groupComponent.setTranslationX(f24);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl5, java.lang.Float.valueOf(f14), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$8
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f24) {
                                invoke(groupComponent, f24.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f24) {
                                groupComponent.setTranslationY(f24);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl5, emptyPath, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode>, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$9
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                                invoke2(groupComponent, list3);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                                groupComponent.setClipPathData(list3);
                            }
                        });
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1894406143, "C72@3070L9:VectorCompose.kt#huu6hf");
                        function2.invoke(composerStartRestartGroup, java.lang.Integer.valueOf((i3 >> 27) & 14));
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        f15 = f14;
                        f16 = f12;
                        f17 = f8;
                        f18 = f9;
                        f19 = f13;
                        list2 = emptyPath;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) == 0) {
                            if (i18 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i19 != 0) {
                                f10 = 0.0f;
                            } else {
                                f10 = f;
                            }
                            if (i4 != 0) {
                                f8 = 0.0f;
                            }
                            if (i6 != 0) {
                                f9 = 0.0f;
                            }
                            if (i8 != 0) {
                                f11 = 1.0f;
                            } else {
                                f11 = f4;
                            }
                            if (i10 == 0) {
                            }
                            if (i12 != 0) {
                                f13 = 0.0f;
                            } else {
                                f13 = f6;
                            }
                            if (i14 == 0) {
                            }
                            if (i16 != 0) {
                                emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                                i3 &= -234881025;
                            } else {
                                emptyPath = list;
                            }
                        } else {
                            if (i18 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i19 != 0) {
                                f10 = 0.0f;
                            } else {
                                f10 = f;
                            }
                            if (i4 != 0) {
                                f8 = 0.0f;
                            }
                            if (i6 != 0) {
                                f9 = 0.0f;
                            }
                            if (i8 != 0) {
                                f11 = 1.0f;
                            } else {
                                f11 = f4;
                            }
                            if (i10 == 0) {
                            }
                            if (i12 != 0) {
                                f13 = 0.0f;
                            } else {
                                f13 = f6;
                            }
                            if (i14 == 0) {
                            }
                            if (i16 != 0) {
                                emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                                i3 &= -234881025;
                            } else {
                                emptyPath = list;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-213417674, i3, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                        }
                        anonymousClass1 = new kotlin.jvm.functions.Function0<androidx.compose.ui.graphics.vector.GroupComponent>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt.Group.1
                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final androidx.compose.ui.graphics.vector.GroupComponent invoke() {
                                return new androidx.compose.ui.graphics.vector.GroupComponent();
                            }
                        };
                        composerStartRestartGroup.startReplaceableGroup(-548224868);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode)P(1,2)332@12475L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.graphics.vector.VectorApplier)) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(anonymousClass1);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        androidx.compose.runtime.Composer composerM3004constructorimpl6 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl6, str2, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.String, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str5) {
                                invoke2(groupComponent, str5);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str5) {
                                groupComponent.setName(str5);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl6, java.lang.Float.valueOf(f10), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f24) {
                                invoke(groupComponent, f24.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f24) {
                                groupComponent.setRotation(f24);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl6, java.lang.Float.valueOf(f8), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$3
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f24) {
                                invoke(groupComponent, f24.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f24) {
                                groupComponent.setPivotX(f24);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl6, java.lang.Float.valueOf(f9), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$4
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f24) {
                                invoke(groupComponent, f24.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f24) {
                                groupComponent.setPivotY(f24);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl6, java.lang.Float.valueOf(f11), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$5
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f24) {
                                invoke(groupComponent, f24.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f24) {
                                groupComponent.setScaleX(f24);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl6, java.lang.Float.valueOf(f12), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$6
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f24) {
                                invoke(groupComponent, f24.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f24) {
                                groupComponent.setScaleY(f24);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl6, java.lang.Float.valueOf(f13), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$7
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f24) {
                                invoke(groupComponent, f24.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f24) {
                                groupComponent.setTranslationX(f24);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl6, java.lang.Float.valueOf(f14), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$8
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f24) {
                                invoke(groupComponent, f24.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f24) {
                                groupComponent.setTranslationY(f24);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl6, emptyPath, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode>, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$9
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                                invoke2(groupComponent, list3);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                                groupComponent.setClipPathData(list3);
                            }
                        });
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1894406143, "C72@3070L9:VectorCompose.kt#huu6hf");
                        function2.invoke(composerStartRestartGroup, java.lang.Integer.valueOf((i3 >> 27) & 14));
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        f15 = f14;
                        f16 = f12;
                        f17 = f8;
                        f18 = f9;
                        f19 = f13;
                        list2 = emptyPath;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final java.lang.String str5 = str2;
                        final float f24 = f10;
                        final float f25 = f11;
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt.Group.4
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

                            public final void invoke(androidx.compose.runtime.Composer composer2, int i20) {
                                androidx.compose.ui.graphics.vector.VectorComposeKt.Group(str5, f24, f17, f18, f25, f16, f19, f15, list2, function2, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i17 = 805306368;
                i3 |= i17;
                if (i16 == 256) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) == 0) {
                        if (i18 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i19 != 0) {
                            f10 = 0.0f;
                        } else {
                            f10 = f;
                        }
                        if (i4 != 0) {
                            f8 = 0.0f;
                        }
                        if (i6 != 0) {
                            f9 = 0.0f;
                        }
                        if (i8 != 0) {
                            f11 = 1.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i14 == 0) {
                        }
                        if (i16 != 0) {
                            emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                            i3 &= -234881025;
                        } else {
                            emptyPath = list;
                        }
                    } else {
                        if (i18 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i19 != 0) {
                            f10 = 0.0f;
                        } else {
                            f10 = f;
                        }
                        if (i4 != 0) {
                            f8 = 0.0f;
                        }
                        if (i6 != 0) {
                            f9 = 0.0f;
                        }
                        if (i8 != 0) {
                            f11 = 1.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i14 == 0) {
                        }
                        if (i16 != 0) {
                            emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                            i3 &= -234881025;
                        } else {
                            emptyPath = list;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-213417674, i3, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                    }
                    anonymousClass1 = new kotlin.jvm.functions.Function0<androidx.compose.ui.graphics.vector.GroupComponent>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt.Group.1
                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final androidx.compose.ui.graphics.vector.GroupComponent invoke() {
                            return new androidx.compose.ui.graphics.vector.GroupComponent();
                        }
                    };
                    composerStartRestartGroup.startReplaceableGroup(-548224868);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode)P(1,2)332@12475L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.graphics.vector.VectorApplier)) {
                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(anonymousClass1);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    androidx.compose.runtime.Composer composerM3004constructorimpl7 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl7, str2, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.String, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str6) {
                            invoke2(groupComponent, str6);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str6) {
                            groupComponent.setName(str6);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl7, java.lang.Float.valueOf(f10), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f26) {
                            invoke(groupComponent, f26.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f26) {
                            groupComponent.setRotation(f26);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl7, java.lang.Float.valueOf(f8), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$3
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f26) {
                            invoke(groupComponent, f26.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f26) {
                            groupComponent.setPivotX(f26);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl7, java.lang.Float.valueOf(f9), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$4
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f26) {
                            invoke(groupComponent, f26.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f26) {
                            groupComponent.setPivotY(f26);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl7, java.lang.Float.valueOf(f11), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$5
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f26) {
                            invoke(groupComponent, f26.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f26) {
                            groupComponent.setScaleX(f26);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl7, java.lang.Float.valueOf(f12), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$6
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f26) {
                            invoke(groupComponent, f26.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f26) {
                            groupComponent.setScaleY(f26);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl7, java.lang.Float.valueOf(f13), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$7
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f26) {
                            invoke(groupComponent, f26.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f26) {
                            groupComponent.setTranslationX(f26);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl7, java.lang.Float.valueOf(f14), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$8
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f26) {
                            invoke(groupComponent, f26.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f26) {
                            groupComponent.setTranslationY(f26);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl7, emptyPath, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode>, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$9
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                            invoke2(groupComponent, list3);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                            groupComponent.setClipPathData(list3);
                        }
                    });
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1894406143, "C72@3070L9:VectorCompose.kt#huu6hf");
                    function2.invoke(composerStartRestartGroup, java.lang.Integer.valueOf((i3 >> 27) & 14));
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    f15 = f14;
                    f16 = f12;
                    f17 = f8;
                    f18 = f9;
                    f19 = f13;
                    list2 = emptyPath;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) == 0) {
                        if (i18 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i19 != 0) {
                            f10 = 0.0f;
                        } else {
                            f10 = f;
                        }
                        if (i4 != 0) {
                            f8 = 0.0f;
                        }
                        if (i6 != 0) {
                            f9 = 0.0f;
                        }
                        if (i8 != 0) {
                            f11 = 1.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i14 == 0) {
                        }
                        if (i16 != 0) {
                            emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                            i3 &= -234881025;
                        } else {
                            emptyPath = list;
                        }
                    } else {
                        if (i18 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i19 != 0) {
                            f10 = 0.0f;
                        } else {
                            f10 = f;
                        }
                        if (i4 != 0) {
                            f8 = 0.0f;
                        }
                        if (i6 != 0) {
                            f9 = 0.0f;
                        }
                        if (i8 != 0) {
                            f11 = 1.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i14 == 0) {
                        }
                        if (i16 != 0) {
                            emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                            i3 &= -234881025;
                        } else {
                            emptyPath = list;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-213417674, i3, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                    }
                    anonymousClass1 = new kotlin.jvm.functions.Function0<androidx.compose.ui.graphics.vector.GroupComponent>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt.Group.1
                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final androidx.compose.ui.graphics.vector.GroupComponent invoke() {
                            return new androidx.compose.ui.graphics.vector.GroupComponent();
                        }
                    };
                    composerStartRestartGroup.startReplaceableGroup(-548224868);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode)P(1,2)332@12475L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.graphics.vector.VectorApplier)) {
                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(anonymousClass1);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    androidx.compose.runtime.Composer composerM3004constructorimpl8 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl8, str2, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.String, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str6) {
                            invoke2(groupComponent, str6);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str6) {
                            groupComponent.setName(str6);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl8, java.lang.Float.valueOf(f10), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f26) {
                            invoke(groupComponent, f26.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f26) {
                            groupComponent.setRotation(f26);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl8, java.lang.Float.valueOf(f8), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$3
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f26) {
                            invoke(groupComponent, f26.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f26) {
                            groupComponent.setPivotX(f26);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl8, java.lang.Float.valueOf(f9), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$4
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f26) {
                            invoke(groupComponent, f26.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f26) {
                            groupComponent.setPivotY(f26);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl8, java.lang.Float.valueOf(f11), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$5
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f26) {
                            invoke(groupComponent, f26.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f26) {
                            groupComponent.setScaleX(f26);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl8, java.lang.Float.valueOf(f12), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$6
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f26) {
                            invoke(groupComponent, f26.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f26) {
                            groupComponent.setScaleY(f26);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl8, java.lang.Float.valueOf(f13), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$7
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f26) {
                            invoke(groupComponent, f26.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f26) {
                            groupComponent.setTranslationX(f26);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl8, java.lang.Float.valueOf(f14), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$8
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f26) {
                            invoke(groupComponent, f26.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f26) {
                            groupComponent.setTranslationY(f26);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl8, emptyPath, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode>, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$9
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                            invoke2(groupComponent, list3);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                            groupComponent.setClipPathData(list3);
                        }
                    });
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1894406143, "C72@3070L9:VectorCompose.kt#huu6hf");
                    function2.invoke(composerStartRestartGroup, java.lang.Integer.valueOf((i3 >> 27) & 14));
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    f15 = f14;
                    f16 = f12;
                    f17 = f8;
                    f18 = f9;
                    f19 = f13;
                    list2 = emptyPath;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final java.lang.String str6 = str2;
                    final float f26 = f10;
                    final float f27 = f11;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt.Group.4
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i20) {
                            androidx.compose.ui.graphics.vector.VectorComposeKt.Group(str6, f26, f17, f18, f27, f16, f19, f15, list2, function2, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 384;
            f8 = f2;
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 7168) == 0) {
                    f9 = f3;
                    if (composerStartRestartGroup.changed(f9)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 16;
                if (i8 != 0) {
                    i3 |= 24576;
                } else if ((i & 57344) == 0) {
                    if (composerStartRestartGroup.changed(f4)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                i10 = i2 & 32;
                if (i10 != 0) {
                    i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                } else if ((i & 458752) == 0) {
                    if (composerStartRestartGroup.changed(f5)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i3 |= i11;
                }
                i12 = i2 & 64;
                if (i12 != 0) {
                    i3 |= 1572864;
                } else if ((i & 3670016) == 0) {
                    if (composerStartRestartGroup.changed(f6)) {
                        i13 = 1048576;
                    } else {
                        i13 = 524288;
                    }
                    i3 |= i13;
                }
                i14 = i2 & 128;
                if (i14 != 0) {
                    i3 |= 12582912;
                } else if ((i & 29360128) == 0) {
                    if (composerStartRestartGroup.changed(f7)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i3 |= i15;
                }
                i16 = i2 & 256;
                if (i16 != 0) {
                    i3 |= 33554432;
                }
                if ((i2 & 512) != 0) {
                    if ((1879048192 & i) == 0) {
                        if (composerStartRestartGroup.changedInstance(function2)) {
                            i17 = 536870912;
                        } else {
                            i17 = 268435456;
                        }
                    }
                    if (i16 == 256) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) == 0) {
                            if (i18 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i19 != 0) {
                                f10 = 0.0f;
                            } else {
                                f10 = f;
                            }
                            if (i4 != 0) {
                                f8 = 0.0f;
                            }
                            if (i6 != 0) {
                                f9 = 0.0f;
                            }
                            if (i8 != 0) {
                                f11 = 1.0f;
                            } else {
                                f11 = f4;
                            }
                            if (i10 == 0) {
                            }
                            if (i12 != 0) {
                                f13 = 0.0f;
                            } else {
                                f13 = f6;
                            }
                            if (i14 == 0) {
                            }
                            if (i16 != 0) {
                                emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                                i3 &= -234881025;
                            } else {
                                emptyPath = list;
                            }
                        } else {
                            if (i18 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i19 != 0) {
                                f10 = 0.0f;
                            } else {
                                f10 = f;
                            }
                            if (i4 != 0) {
                                f8 = 0.0f;
                            }
                            if (i6 != 0) {
                                f9 = 0.0f;
                            }
                            if (i8 != 0) {
                                f11 = 1.0f;
                            } else {
                                f11 = f4;
                            }
                            if (i10 == 0) {
                            }
                            if (i12 != 0) {
                                f13 = 0.0f;
                            } else {
                                f13 = f6;
                            }
                            if (i14 == 0) {
                            }
                            if (i16 != 0) {
                                emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                                i3 &= -234881025;
                            } else {
                                emptyPath = list;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-213417674, i3, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                        }
                        anonymousClass1 = new kotlin.jvm.functions.Function0<androidx.compose.ui.graphics.vector.GroupComponent>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt.Group.1
                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final androidx.compose.ui.graphics.vector.GroupComponent invoke() {
                                return new androidx.compose.ui.graphics.vector.GroupComponent();
                            }
                        };
                        composerStartRestartGroup.startReplaceableGroup(-548224868);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode)P(1,2)332@12475L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.graphics.vector.VectorApplier)) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(anonymousClass1);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        androidx.compose.runtime.Composer composerM3004constructorimpl9 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl9, str2, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.String, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str7) {
                                invoke2(groupComponent, str7);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str7) {
                                groupComponent.setName(str7);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl9, java.lang.Float.valueOf(f10), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f28) {
                                invoke(groupComponent, f28.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f28) {
                                groupComponent.setRotation(f28);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl9, java.lang.Float.valueOf(f8), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$3
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f28) {
                                invoke(groupComponent, f28.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f28) {
                                groupComponent.setPivotX(f28);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl9, java.lang.Float.valueOf(f9), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$4
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f28) {
                                invoke(groupComponent, f28.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f28) {
                                groupComponent.setPivotY(f28);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl9, java.lang.Float.valueOf(f11), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$5
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f28) {
                                invoke(groupComponent, f28.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f28) {
                                groupComponent.setScaleX(f28);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl9, java.lang.Float.valueOf(f12), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$6
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f28) {
                                invoke(groupComponent, f28.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f28) {
                                groupComponent.setScaleY(f28);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl9, java.lang.Float.valueOf(f13), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$7
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f28) {
                                invoke(groupComponent, f28.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f28) {
                                groupComponent.setTranslationX(f28);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl9, java.lang.Float.valueOf(f14), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$8
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f28) {
                                invoke(groupComponent, f28.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f28) {
                                groupComponent.setTranslationY(f28);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl9, emptyPath, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode>, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$9
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                                invoke2(groupComponent, list3);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                                groupComponent.setClipPathData(list3);
                            }
                        });
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1894406143, "C72@3070L9:VectorCompose.kt#huu6hf");
                        function2.invoke(composerStartRestartGroup, java.lang.Integer.valueOf((i3 >> 27) & 14));
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        f15 = f14;
                        f16 = f12;
                        f17 = f8;
                        f18 = f9;
                        f19 = f13;
                        list2 = emptyPath;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) == 0) {
                            if (i18 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i19 != 0) {
                                f10 = 0.0f;
                            } else {
                                f10 = f;
                            }
                            if (i4 != 0) {
                                f8 = 0.0f;
                            }
                            if (i6 != 0) {
                                f9 = 0.0f;
                            }
                            if (i8 != 0) {
                                f11 = 1.0f;
                            } else {
                                f11 = f4;
                            }
                            if (i10 == 0) {
                            }
                            if (i12 != 0) {
                                f13 = 0.0f;
                            } else {
                                f13 = f6;
                            }
                            if (i14 == 0) {
                            }
                            if (i16 != 0) {
                                emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                                i3 &= -234881025;
                            } else {
                                emptyPath = list;
                            }
                        } else {
                            if (i18 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i19 != 0) {
                                f10 = 0.0f;
                            } else {
                                f10 = f;
                            }
                            if (i4 != 0) {
                                f8 = 0.0f;
                            }
                            if (i6 != 0) {
                                f9 = 0.0f;
                            }
                            if (i8 != 0) {
                                f11 = 1.0f;
                            } else {
                                f11 = f4;
                            }
                            if (i10 == 0) {
                            }
                            if (i12 != 0) {
                                f13 = 0.0f;
                            } else {
                                f13 = f6;
                            }
                            if (i14 == 0) {
                            }
                            if (i16 != 0) {
                                emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                                i3 &= -234881025;
                            } else {
                                emptyPath = list;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-213417674, i3, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                        }
                        anonymousClass1 = new kotlin.jvm.functions.Function0<androidx.compose.ui.graphics.vector.GroupComponent>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt.Group.1
                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final androidx.compose.ui.graphics.vector.GroupComponent invoke() {
                                return new androidx.compose.ui.graphics.vector.GroupComponent();
                            }
                        };
                        composerStartRestartGroup.startReplaceableGroup(-548224868);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode)P(1,2)332@12475L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.graphics.vector.VectorApplier)) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(anonymousClass1);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        androidx.compose.runtime.Composer composerM3004constructorimpl10 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl10, str2, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.String, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str7) {
                                invoke2(groupComponent, str7);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str7) {
                                groupComponent.setName(str7);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl10, java.lang.Float.valueOf(f10), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f28) {
                                invoke(groupComponent, f28.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f28) {
                                groupComponent.setRotation(f28);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl10, java.lang.Float.valueOf(f8), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$3
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f28) {
                                invoke(groupComponent, f28.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f28) {
                                groupComponent.setPivotX(f28);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl10, java.lang.Float.valueOf(f9), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$4
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f28) {
                                invoke(groupComponent, f28.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f28) {
                                groupComponent.setPivotY(f28);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl10, java.lang.Float.valueOf(f11), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$5
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f28) {
                                invoke(groupComponent, f28.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f28) {
                                groupComponent.setScaleX(f28);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl10, java.lang.Float.valueOf(f12), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$6
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f28) {
                                invoke(groupComponent, f28.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f28) {
                                groupComponent.setScaleY(f28);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl10, java.lang.Float.valueOf(f13), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$7
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f28) {
                                invoke(groupComponent, f28.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f28) {
                                groupComponent.setTranslationX(f28);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl10, java.lang.Float.valueOf(f14), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$8
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f28) {
                                invoke(groupComponent, f28.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f28) {
                                groupComponent.setTranslationY(f28);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl10, emptyPath, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode>, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$9
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                                invoke2(groupComponent, list3);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                                groupComponent.setClipPathData(list3);
                            }
                        });
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1894406143, "C72@3070L9:VectorCompose.kt#huu6hf");
                        function2.invoke(composerStartRestartGroup, java.lang.Integer.valueOf((i3 >> 27) & 14));
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        f15 = f14;
                        f16 = f12;
                        f17 = f8;
                        f18 = f9;
                        f19 = f13;
                        list2 = emptyPath;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final java.lang.String str7 = str2;
                        final float f28 = f10;
                        final float f29 = f11;
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt.Group.4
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

                            public final void invoke(androidx.compose.runtime.Composer composer2, int i20) {
                                androidx.compose.ui.graphics.vector.VectorComposeKt.Group(str7, f28, f17, f18, f29, f16, f19, f15, list2, function2, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i17 = 805306368;
                i3 |= i17;
                if (i16 == 256) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) == 0) {
                        if (i18 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i19 != 0) {
                            f10 = 0.0f;
                        } else {
                            f10 = f;
                        }
                        if (i4 != 0) {
                            f8 = 0.0f;
                        }
                        if (i6 != 0) {
                            f9 = 0.0f;
                        }
                        if (i8 != 0) {
                            f11 = 1.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i14 == 0) {
                        }
                        if (i16 != 0) {
                            emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                            i3 &= -234881025;
                        } else {
                            emptyPath = list;
                        }
                    } else {
                        if (i18 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i19 != 0) {
                            f10 = 0.0f;
                        } else {
                            f10 = f;
                        }
                        if (i4 != 0) {
                            f8 = 0.0f;
                        }
                        if (i6 != 0) {
                            f9 = 0.0f;
                        }
                        if (i8 != 0) {
                            f11 = 1.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i14 == 0) {
                        }
                        if (i16 != 0) {
                            emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                            i3 &= -234881025;
                        } else {
                            emptyPath = list;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-213417674, i3, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                    }
                    anonymousClass1 = new kotlin.jvm.functions.Function0<androidx.compose.ui.graphics.vector.GroupComponent>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt.Group.1
                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final androidx.compose.ui.graphics.vector.GroupComponent invoke() {
                            return new androidx.compose.ui.graphics.vector.GroupComponent();
                        }
                    };
                    composerStartRestartGroup.startReplaceableGroup(-548224868);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode)P(1,2)332@12475L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.graphics.vector.VectorApplier)) {
                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(anonymousClass1);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    androidx.compose.runtime.Composer composerM3004constructorimpl11 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl11, str2, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.String, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str8) {
                            invoke2(groupComponent, str8);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str8) {
                            groupComponent.setName(str8);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl11, java.lang.Float.valueOf(f10), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f210) {
                            invoke(groupComponent, f210.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f210) {
                            groupComponent.setRotation(f210);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl11, java.lang.Float.valueOf(f8), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$3
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f210) {
                            invoke(groupComponent, f210.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f210) {
                            groupComponent.setPivotX(f210);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl11, java.lang.Float.valueOf(f9), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$4
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f210) {
                            invoke(groupComponent, f210.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f210) {
                            groupComponent.setPivotY(f210);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl11, java.lang.Float.valueOf(f11), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$5
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f210) {
                            invoke(groupComponent, f210.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f210) {
                            groupComponent.setScaleX(f210);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl11, java.lang.Float.valueOf(f12), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$6
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f210) {
                            invoke(groupComponent, f210.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f210) {
                            groupComponent.setScaleY(f210);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl11, java.lang.Float.valueOf(f13), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$7
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f210) {
                            invoke(groupComponent, f210.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f210) {
                            groupComponent.setTranslationX(f210);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl11, java.lang.Float.valueOf(f14), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$8
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f210) {
                            invoke(groupComponent, f210.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f210) {
                            groupComponent.setTranslationY(f210);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl11, emptyPath, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode>, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$9
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                            invoke2(groupComponent, list3);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                            groupComponent.setClipPathData(list3);
                        }
                    });
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1894406143, "C72@3070L9:VectorCompose.kt#huu6hf");
                    function2.invoke(composerStartRestartGroup, java.lang.Integer.valueOf((i3 >> 27) & 14));
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    f15 = f14;
                    f16 = f12;
                    f17 = f8;
                    f18 = f9;
                    f19 = f13;
                    list2 = emptyPath;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) == 0) {
                        if (i18 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i19 != 0) {
                            f10 = 0.0f;
                        } else {
                            f10 = f;
                        }
                        if (i4 != 0) {
                            f8 = 0.0f;
                        }
                        if (i6 != 0) {
                            f9 = 0.0f;
                        }
                        if (i8 != 0) {
                            f11 = 1.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i14 == 0) {
                        }
                        if (i16 != 0) {
                            emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                            i3 &= -234881025;
                        } else {
                            emptyPath = list;
                        }
                    } else {
                        if (i18 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i19 != 0) {
                            f10 = 0.0f;
                        } else {
                            f10 = f;
                        }
                        if (i4 != 0) {
                            f8 = 0.0f;
                        }
                        if (i6 != 0) {
                            f9 = 0.0f;
                        }
                        if (i8 != 0) {
                            f11 = 1.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i14 == 0) {
                        }
                        if (i16 != 0) {
                            emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                            i3 &= -234881025;
                        } else {
                            emptyPath = list;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-213417674, i3, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                    }
                    anonymousClass1 = new kotlin.jvm.functions.Function0<androidx.compose.ui.graphics.vector.GroupComponent>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt.Group.1
                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final androidx.compose.ui.graphics.vector.GroupComponent invoke() {
                            return new androidx.compose.ui.graphics.vector.GroupComponent();
                        }
                    };
                    composerStartRestartGroup.startReplaceableGroup(-548224868);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode)P(1,2)332@12475L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.graphics.vector.VectorApplier)) {
                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(anonymousClass1);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    androidx.compose.runtime.Composer composerM3004constructorimpl12 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl12, str2, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.String, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str8) {
                            invoke2(groupComponent, str8);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str8) {
                            groupComponent.setName(str8);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl12, java.lang.Float.valueOf(f10), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f210) {
                            invoke(groupComponent, f210.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f210) {
                            groupComponent.setRotation(f210);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl12, java.lang.Float.valueOf(f8), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$3
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f210) {
                            invoke(groupComponent, f210.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f210) {
                            groupComponent.setPivotX(f210);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl12, java.lang.Float.valueOf(f9), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$4
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f210) {
                            invoke(groupComponent, f210.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f210) {
                            groupComponent.setPivotY(f210);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl12, java.lang.Float.valueOf(f11), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$5
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f210) {
                            invoke(groupComponent, f210.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f210) {
                            groupComponent.setScaleX(f210);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl12, java.lang.Float.valueOf(f12), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$6
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f210) {
                            invoke(groupComponent, f210.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f210) {
                            groupComponent.setScaleY(f210);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl12, java.lang.Float.valueOf(f13), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$7
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f210) {
                            invoke(groupComponent, f210.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f210) {
                            groupComponent.setTranslationX(f210);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl12, java.lang.Float.valueOf(f14), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$8
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f210) {
                            invoke(groupComponent, f210.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f210) {
                            groupComponent.setTranslationY(f210);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl12, emptyPath, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode>, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$9
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                            invoke2(groupComponent, list3);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                            groupComponent.setClipPathData(list3);
                        }
                    });
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1894406143, "C72@3070L9:VectorCompose.kt#huu6hf");
                    function2.invoke(composerStartRestartGroup, java.lang.Integer.valueOf((i3 >> 27) & 14));
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    f15 = f14;
                    f16 = f12;
                    f17 = f8;
                    f18 = f9;
                    f19 = f13;
                    list2 = emptyPath;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final java.lang.String str8 = str2;
                    final float f210 = f10;
                    final float f211 = f11;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt.Group.4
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i20) {
                            androidx.compose.ui.graphics.vector.VectorComposeKt.Group(str8, f210, f17, f18, f211, f16, f19, f15, list2, function2, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 3072;
            f9 = f3;
            i8 = i2 & 16;
            if (i8 != 0) {
                i3 |= 24576;
            } else if ((i & 57344) == 0) {
                if (composerStartRestartGroup.changed(f4)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i3 |= i9;
            }
            i10 = i2 & 32;
            if (i10 != 0) {
                i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((i & 458752) == 0) {
                if (composerStartRestartGroup.changed(f5)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i3 |= i11;
            }
            i12 = i2 & 64;
            if (i12 != 0) {
                i3 |= 1572864;
            } else if ((i & 3670016) == 0) {
                if (composerStartRestartGroup.changed(f6)) {
                    i13 = 1048576;
                } else {
                    i13 = 524288;
                }
                i3 |= i13;
            }
            i14 = i2 & 128;
            if (i14 != 0) {
                i3 |= 12582912;
            } else if ((i & 29360128) == 0) {
                if (composerStartRestartGroup.changed(f7)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i3 |= i15;
            }
            i16 = i2 & 256;
            if (i16 != 0) {
                i3 |= 33554432;
            }
            if ((i2 & 512) != 0) {
                if ((1879048192 & i) == 0) {
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i17 = 536870912;
                    } else {
                        i17 = 268435456;
                    }
                }
                if (i16 == 256) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) == 0) {
                        if (i18 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i19 != 0) {
                            f10 = 0.0f;
                        } else {
                            f10 = f;
                        }
                        if (i4 != 0) {
                            f8 = 0.0f;
                        }
                        if (i6 != 0) {
                            f9 = 0.0f;
                        }
                        if (i8 != 0) {
                            f11 = 1.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i14 == 0) {
                        }
                        if (i16 != 0) {
                            emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                            i3 &= -234881025;
                        } else {
                            emptyPath = list;
                        }
                    } else {
                        if (i18 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i19 != 0) {
                            f10 = 0.0f;
                        } else {
                            f10 = f;
                        }
                        if (i4 != 0) {
                            f8 = 0.0f;
                        }
                        if (i6 != 0) {
                            f9 = 0.0f;
                        }
                        if (i8 != 0) {
                            f11 = 1.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i14 == 0) {
                        }
                        if (i16 != 0) {
                            emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                            i3 &= -234881025;
                        } else {
                            emptyPath = list;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-213417674, i3, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                    }
                    anonymousClass1 = new kotlin.jvm.functions.Function0<androidx.compose.ui.graphics.vector.GroupComponent>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt.Group.1
                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final androidx.compose.ui.graphics.vector.GroupComponent invoke() {
                            return new androidx.compose.ui.graphics.vector.GroupComponent();
                        }
                    };
                    composerStartRestartGroup.startReplaceableGroup(-548224868);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode)P(1,2)332@12475L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.graphics.vector.VectorApplier)) {
                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(anonymousClass1);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    androidx.compose.runtime.Composer composerM3004constructorimpl13 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl13, str2, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.String, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str9) {
                            invoke2(groupComponent, str9);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str9) {
                            groupComponent.setName(str9);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl13, java.lang.Float.valueOf(f10), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f212) {
                            invoke(groupComponent, f212.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f212) {
                            groupComponent.setRotation(f212);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl13, java.lang.Float.valueOf(f8), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$3
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f212) {
                            invoke(groupComponent, f212.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f212) {
                            groupComponent.setPivotX(f212);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl13, java.lang.Float.valueOf(f9), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$4
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f212) {
                            invoke(groupComponent, f212.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f212) {
                            groupComponent.setPivotY(f212);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl13, java.lang.Float.valueOf(f11), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$5
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f212) {
                            invoke(groupComponent, f212.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f212) {
                            groupComponent.setScaleX(f212);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl13, java.lang.Float.valueOf(f12), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$6
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f212) {
                            invoke(groupComponent, f212.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f212) {
                            groupComponent.setScaleY(f212);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl13, java.lang.Float.valueOf(f13), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$7
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f212) {
                            invoke(groupComponent, f212.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f212) {
                            groupComponent.setTranslationX(f212);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl13, java.lang.Float.valueOf(f14), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$8
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f212) {
                            invoke(groupComponent, f212.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f212) {
                            groupComponent.setTranslationY(f212);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl13, emptyPath, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode>, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$9
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                            invoke2(groupComponent, list3);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                            groupComponent.setClipPathData(list3);
                        }
                    });
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1894406143, "C72@3070L9:VectorCompose.kt#huu6hf");
                    function2.invoke(composerStartRestartGroup, java.lang.Integer.valueOf((i3 >> 27) & 14));
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    f15 = f14;
                    f16 = f12;
                    f17 = f8;
                    f18 = f9;
                    f19 = f13;
                    list2 = emptyPath;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) == 0) {
                        if (i18 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i19 != 0) {
                            f10 = 0.0f;
                        } else {
                            f10 = f;
                        }
                        if (i4 != 0) {
                            f8 = 0.0f;
                        }
                        if (i6 != 0) {
                            f9 = 0.0f;
                        }
                        if (i8 != 0) {
                            f11 = 1.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i14 == 0) {
                        }
                        if (i16 != 0) {
                            emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                            i3 &= -234881025;
                        } else {
                            emptyPath = list;
                        }
                    } else {
                        if (i18 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i19 != 0) {
                            f10 = 0.0f;
                        } else {
                            f10 = f;
                        }
                        if (i4 != 0) {
                            f8 = 0.0f;
                        }
                        if (i6 != 0) {
                            f9 = 0.0f;
                        }
                        if (i8 != 0) {
                            f11 = 1.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i14 == 0) {
                        }
                        if (i16 != 0) {
                            emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                            i3 &= -234881025;
                        } else {
                            emptyPath = list;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-213417674, i3, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                    }
                    anonymousClass1 = new kotlin.jvm.functions.Function0<androidx.compose.ui.graphics.vector.GroupComponent>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt.Group.1
                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final androidx.compose.ui.graphics.vector.GroupComponent invoke() {
                            return new androidx.compose.ui.graphics.vector.GroupComponent();
                        }
                    };
                    composerStartRestartGroup.startReplaceableGroup(-548224868);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode)P(1,2)332@12475L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.graphics.vector.VectorApplier)) {
                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(anonymousClass1);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    androidx.compose.runtime.Composer composerM3004constructorimpl14 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl14, str2, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.String, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str9) {
                            invoke2(groupComponent, str9);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str9) {
                            groupComponent.setName(str9);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl14, java.lang.Float.valueOf(f10), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f212) {
                            invoke(groupComponent, f212.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f212) {
                            groupComponent.setRotation(f212);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl14, java.lang.Float.valueOf(f8), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$3
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f212) {
                            invoke(groupComponent, f212.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f212) {
                            groupComponent.setPivotX(f212);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl14, java.lang.Float.valueOf(f9), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$4
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f212) {
                            invoke(groupComponent, f212.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f212) {
                            groupComponent.setPivotY(f212);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl14, java.lang.Float.valueOf(f11), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$5
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f212) {
                            invoke(groupComponent, f212.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f212) {
                            groupComponent.setScaleX(f212);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl14, java.lang.Float.valueOf(f12), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$6
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f212) {
                            invoke(groupComponent, f212.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f212) {
                            groupComponent.setScaleY(f212);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl14, java.lang.Float.valueOf(f13), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$7
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f212) {
                            invoke(groupComponent, f212.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f212) {
                            groupComponent.setTranslationX(f212);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl14, java.lang.Float.valueOf(f14), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$8
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f212) {
                            invoke(groupComponent, f212.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f212) {
                            groupComponent.setTranslationY(f212);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl14, emptyPath, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode>, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$9
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                            invoke2(groupComponent, list3);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                            groupComponent.setClipPathData(list3);
                        }
                    });
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1894406143, "C72@3070L9:VectorCompose.kt#huu6hf");
                    function2.invoke(composerStartRestartGroup, java.lang.Integer.valueOf((i3 >> 27) & 14));
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    f15 = f14;
                    f16 = f12;
                    f17 = f8;
                    f18 = f9;
                    f19 = f13;
                    list2 = emptyPath;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final java.lang.String str9 = str2;
                    final float f212 = f10;
                    final float f213 = f11;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt.Group.4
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i20) {
                            androidx.compose.ui.graphics.vector.VectorComposeKt.Group(str9, f212, f17, f18, f213, f16, f19, f15, list2, function2, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i17 = 805306368;
            i3 |= i17;
            if (i16 == 256) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) == 0) {
                    if (i18 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i19 != 0) {
                        f10 = 0.0f;
                    } else {
                        f10 = f;
                    }
                    if (i4 != 0) {
                        f8 = 0.0f;
                    }
                    if (i6 != 0) {
                        f9 = 0.0f;
                    }
                    if (i8 != 0) {
                        f11 = 1.0f;
                    } else {
                        f11 = f4;
                    }
                    if (i10 == 0) {
                    }
                    if (i12 != 0) {
                        f13 = 0.0f;
                    } else {
                        f13 = f6;
                    }
                    if (i14 == 0) {
                    }
                    if (i16 != 0) {
                        emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                        i3 &= -234881025;
                    } else {
                        emptyPath = list;
                    }
                } else {
                    if (i18 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i19 != 0) {
                        f10 = 0.0f;
                    } else {
                        f10 = f;
                    }
                    if (i4 != 0) {
                        f8 = 0.0f;
                    }
                    if (i6 != 0) {
                        f9 = 0.0f;
                    }
                    if (i8 != 0) {
                        f11 = 1.0f;
                    } else {
                        f11 = f4;
                    }
                    if (i10 == 0) {
                    }
                    if (i12 != 0) {
                        f13 = 0.0f;
                    } else {
                        f13 = f6;
                    }
                    if (i14 == 0) {
                    }
                    if (i16 != 0) {
                        emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                        i3 &= -234881025;
                    } else {
                        emptyPath = list;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-213417674, i3, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                }
                anonymousClass1 = new kotlin.jvm.functions.Function0<androidx.compose.ui.graphics.vector.GroupComponent>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt.Group.1
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final androidx.compose.ui.graphics.vector.GroupComponent invoke() {
                        return new androidx.compose.ui.graphics.vector.GroupComponent();
                    }
                };
                composerStartRestartGroup.startReplaceableGroup(-548224868);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode)P(1,2)332@12475L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.graphics.vector.VectorApplier)) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(anonymousClass1);
                } else {
                    composerStartRestartGroup.useNode();
                }
                androidx.compose.runtime.Composer composerM3004constructorimpl15 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl15, str2, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.String, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str10) {
                        invoke2(groupComponent, str10);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str10) {
                        groupComponent.setName(str10);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl15, java.lang.Float.valueOf(f10), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f214) {
                        invoke(groupComponent, f214.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f214) {
                        groupComponent.setRotation(f214);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl15, java.lang.Float.valueOf(f8), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$3
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f214) {
                        invoke(groupComponent, f214.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f214) {
                        groupComponent.setPivotX(f214);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl15, java.lang.Float.valueOf(f9), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$4
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f214) {
                        invoke(groupComponent, f214.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f214) {
                        groupComponent.setPivotY(f214);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl15, java.lang.Float.valueOf(f11), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$5
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f214) {
                        invoke(groupComponent, f214.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f214) {
                        groupComponent.setScaleX(f214);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl15, java.lang.Float.valueOf(f12), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$6
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f214) {
                        invoke(groupComponent, f214.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f214) {
                        groupComponent.setScaleY(f214);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl15, java.lang.Float.valueOf(f13), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$7
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f214) {
                        invoke(groupComponent, f214.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f214) {
                        groupComponent.setTranslationX(f214);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl15, java.lang.Float.valueOf(f14), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$8
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f214) {
                        invoke(groupComponent, f214.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f214) {
                        groupComponent.setTranslationY(f214);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl15, emptyPath, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode>, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$9
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                        invoke2(groupComponent, list3);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                        groupComponent.setClipPathData(list3);
                    }
                });
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1894406143, "C72@3070L9:VectorCompose.kt#huu6hf");
                function2.invoke(composerStartRestartGroup, java.lang.Integer.valueOf((i3 >> 27) & 14));
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                f15 = f14;
                f16 = f12;
                f17 = f8;
                f18 = f9;
                f19 = f13;
                list2 = emptyPath;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) == 0) {
                    if (i18 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i19 != 0) {
                        f10 = 0.0f;
                    } else {
                        f10 = f;
                    }
                    if (i4 != 0) {
                        f8 = 0.0f;
                    }
                    if (i6 != 0) {
                        f9 = 0.0f;
                    }
                    if (i8 != 0) {
                        f11 = 1.0f;
                    } else {
                        f11 = f4;
                    }
                    if (i10 == 0) {
                    }
                    if (i12 != 0) {
                        f13 = 0.0f;
                    } else {
                        f13 = f6;
                    }
                    if (i14 == 0) {
                    }
                    if (i16 != 0) {
                        emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                        i3 &= -234881025;
                    } else {
                        emptyPath = list;
                    }
                } else {
                    if (i18 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i19 != 0) {
                        f10 = 0.0f;
                    } else {
                        f10 = f;
                    }
                    if (i4 != 0) {
                        f8 = 0.0f;
                    }
                    if (i6 != 0) {
                        f9 = 0.0f;
                    }
                    if (i8 != 0) {
                        f11 = 1.0f;
                    } else {
                        f11 = f4;
                    }
                    if (i10 == 0) {
                    }
                    if (i12 != 0) {
                        f13 = 0.0f;
                    } else {
                        f13 = f6;
                    }
                    if (i14 == 0) {
                    }
                    if (i16 != 0) {
                        emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                        i3 &= -234881025;
                    } else {
                        emptyPath = list;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-213417674, i3, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                }
                anonymousClass1 = new kotlin.jvm.functions.Function0<androidx.compose.ui.graphics.vector.GroupComponent>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt.Group.1
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final androidx.compose.ui.graphics.vector.GroupComponent invoke() {
                        return new androidx.compose.ui.graphics.vector.GroupComponent();
                    }
                };
                composerStartRestartGroup.startReplaceableGroup(-548224868);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode)P(1,2)332@12475L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.graphics.vector.VectorApplier)) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(anonymousClass1);
                } else {
                    composerStartRestartGroup.useNode();
                }
                androidx.compose.runtime.Composer composerM3004constructorimpl16 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl16, str2, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.String, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str10) {
                        invoke2(groupComponent, str10);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str10) {
                        groupComponent.setName(str10);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl16, java.lang.Float.valueOf(f10), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f214) {
                        invoke(groupComponent, f214.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f214) {
                        groupComponent.setRotation(f214);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl16, java.lang.Float.valueOf(f8), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$3
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f214) {
                        invoke(groupComponent, f214.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f214) {
                        groupComponent.setPivotX(f214);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl16, java.lang.Float.valueOf(f9), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$4
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f214) {
                        invoke(groupComponent, f214.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f214) {
                        groupComponent.setPivotY(f214);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl16, java.lang.Float.valueOf(f11), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$5
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f214) {
                        invoke(groupComponent, f214.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f214) {
                        groupComponent.setScaleX(f214);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl16, java.lang.Float.valueOf(f12), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$6
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f214) {
                        invoke(groupComponent, f214.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f214) {
                        groupComponent.setScaleY(f214);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl16, java.lang.Float.valueOf(f13), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$7
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f214) {
                        invoke(groupComponent, f214.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f214) {
                        groupComponent.setTranslationX(f214);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl16, java.lang.Float.valueOf(f14), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$8
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f214) {
                        invoke(groupComponent, f214.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f214) {
                        groupComponent.setTranslationY(f214);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl16, emptyPath, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode>, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$9
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                        invoke2(groupComponent, list3);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                        groupComponent.setClipPathData(list3);
                    }
                });
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1894406143, "C72@3070L9:VectorCompose.kt#huu6hf");
                function2.invoke(composerStartRestartGroup, java.lang.Integer.valueOf((i3 >> 27) & 14));
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                f15 = f14;
                f16 = f12;
                f17 = f8;
                f18 = f9;
                f19 = f13;
                list2 = emptyPath;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final java.lang.String str10 = str2;
                final float f214 = f10;
                final float f215 = f11;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt.Group.4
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i20) {
                        androidx.compose.ui.graphics.vector.VectorComposeKt.Group(str10, f214, f17, f18, f215, f16, f19, f15, list2, function2, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 48;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 896) == 0) {
                f8 = f2;
                if (composerStartRestartGroup.changed(f8)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 7168) == 0) {
                    f9 = f3;
                    if (composerStartRestartGroup.changed(f9)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 16;
                if (i8 != 0) {
                    i3 |= 24576;
                } else if ((i & 57344) == 0) {
                    if (composerStartRestartGroup.changed(f4)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                i10 = i2 & 32;
                if (i10 != 0) {
                    i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                } else if ((i & 458752) == 0) {
                    if (composerStartRestartGroup.changed(f5)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i3 |= i11;
                }
                i12 = i2 & 64;
                if (i12 != 0) {
                    i3 |= 1572864;
                } else if ((i & 3670016) == 0) {
                    if (composerStartRestartGroup.changed(f6)) {
                        i13 = 1048576;
                    } else {
                        i13 = 524288;
                    }
                    i3 |= i13;
                }
                i14 = i2 & 128;
                if (i14 != 0) {
                    i3 |= 12582912;
                } else if ((i & 29360128) == 0) {
                    if (composerStartRestartGroup.changed(f7)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i3 |= i15;
                }
                i16 = i2 & 256;
                if (i16 != 0) {
                    i3 |= 33554432;
                }
                if ((i2 & 512) != 0) {
                    if ((1879048192 & i) == 0) {
                        if (composerStartRestartGroup.changedInstance(function2)) {
                            i17 = 536870912;
                        } else {
                            i17 = 268435456;
                        }
                    }
                    if (i16 == 256) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) == 0) {
                            if (i18 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i19 != 0) {
                                f10 = 0.0f;
                            } else {
                                f10 = f;
                            }
                            if (i4 != 0) {
                                f8 = 0.0f;
                            }
                            if (i6 != 0) {
                                f9 = 0.0f;
                            }
                            if (i8 != 0) {
                                f11 = 1.0f;
                            } else {
                                f11 = f4;
                            }
                            if (i10 == 0) {
                            }
                            if (i12 != 0) {
                                f13 = 0.0f;
                            } else {
                                f13 = f6;
                            }
                            if (i14 == 0) {
                            }
                            if (i16 != 0) {
                                emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                                i3 &= -234881025;
                            } else {
                                emptyPath = list;
                            }
                        } else {
                            if (i18 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i19 != 0) {
                                f10 = 0.0f;
                            } else {
                                f10 = f;
                            }
                            if (i4 != 0) {
                                f8 = 0.0f;
                            }
                            if (i6 != 0) {
                                f9 = 0.0f;
                            }
                            if (i8 != 0) {
                                f11 = 1.0f;
                            } else {
                                f11 = f4;
                            }
                            if (i10 == 0) {
                            }
                            if (i12 != 0) {
                                f13 = 0.0f;
                            } else {
                                f13 = f6;
                            }
                            if (i14 == 0) {
                            }
                            if (i16 != 0) {
                                emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                                i3 &= -234881025;
                            } else {
                                emptyPath = list;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-213417674, i3, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                        }
                        anonymousClass1 = new kotlin.jvm.functions.Function0<androidx.compose.ui.graphics.vector.GroupComponent>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt.Group.1
                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final androidx.compose.ui.graphics.vector.GroupComponent invoke() {
                                return new androidx.compose.ui.graphics.vector.GroupComponent();
                            }
                        };
                        composerStartRestartGroup.startReplaceableGroup(-548224868);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode)P(1,2)332@12475L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.graphics.vector.VectorApplier)) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(anonymousClass1);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        androidx.compose.runtime.Composer composerM3004constructorimpl17 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl17, str2, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.String, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str11) {
                                invoke2(groupComponent, str11);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str11) {
                                groupComponent.setName(str11);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl17, java.lang.Float.valueOf(f10), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f216) {
                                invoke(groupComponent, f216.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f216) {
                                groupComponent.setRotation(f216);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl17, java.lang.Float.valueOf(f8), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$3
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f216) {
                                invoke(groupComponent, f216.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f216) {
                                groupComponent.setPivotX(f216);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl17, java.lang.Float.valueOf(f9), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$4
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f216) {
                                invoke(groupComponent, f216.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f216) {
                                groupComponent.setPivotY(f216);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl17, java.lang.Float.valueOf(f11), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$5
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f216) {
                                invoke(groupComponent, f216.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f216) {
                                groupComponent.setScaleX(f216);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl17, java.lang.Float.valueOf(f12), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$6
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f216) {
                                invoke(groupComponent, f216.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f216) {
                                groupComponent.setScaleY(f216);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl17, java.lang.Float.valueOf(f13), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$7
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f216) {
                                invoke(groupComponent, f216.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f216) {
                                groupComponent.setTranslationX(f216);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl17, java.lang.Float.valueOf(f14), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$8
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f216) {
                                invoke(groupComponent, f216.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f216) {
                                groupComponent.setTranslationY(f216);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl17, emptyPath, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode>, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$9
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                                invoke2(groupComponent, list3);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                                groupComponent.setClipPathData(list3);
                            }
                        });
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1894406143, "C72@3070L9:VectorCompose.kt#huu6hf");
                        function2.invoke(composerStartRestartGroup, java.lang.Integer.valueOf((i3 >> 27) & 14));
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        f15 = f14;
                        f16 = f12;
                        f17 = f8;
                        f18 = f9;
                        f19 = f13;
                        list2 = emptyPath;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) == 0) {
                            if (i18 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i19 != 0) {
                                f10 = 0.0f;
                            } else {
                                f10 = f;
                            }
                            if (i4 != 0) {
                                f8 = 0.0f;
                            }
                            if (i6 != 0) {
                                f9 = 0.0f;
                            }
                            if (i8 != 0) {
                                f11 = 1.0f;
                            } else {
                                f11 = f4;
                            }
                            if (i10 == 0) {
                            }
                            if (i12 != 0) {
                                f13 = 0.0f;
                            } else {
                                f13 = f6;
                            }
                            if (i14 == 0) {
                            }
                            if (i16 != 0) {
                                emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                                i3 &= -234881025;
                            } else {
                                emptyPath = list;
                            }
                        } else {
                            if (i18 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i19 != 0) {
                                f10 = 0.0f;
                            } else {
                                f10 = f;
                            }
                            if (i4 != 0) {
                                f8 = 0.0f;
                            }
                            if (i6 != 0) {
                                f9 = 0.0f;
                            }
                            if (i8 != 0) {
                                f11 = 1.0f;
                            } else {
                                f11 = f4;
                            }
                            if (i10 == 0) {
                            }
                            if (i12 != 0) {
                                f13 = 0.0f;
                            } else {
                                f13 = f6;
                            }
                            if (i14 == 0) {
                            }
                            if (i16 != 0) {
                                emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                                i3 &= -234881025;
                            } else {
                                emptyPath = list;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-213417674, i3, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                        }
                        anonymousClass1 = new kotlin.jvm.functions.Function0<androidx.compose.ui.graphics.vector.GroupComponent>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt.Group.1
                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final androidx.compose.ui.graphics.vector.GroupComponent invoke() {
                                return new androidx.compose.ui.graphics.vector.GroupComponent();
                            }
                        };
                        composerStartRestartGroup.startReplaceableGroup(-548224868);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode)P(1,2)332@12475L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.graphics.vector.VectorApplier)) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(anonymousClass1);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        androidx.compose.runtime.Composer composerM3004constructorimpl18 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl18, str2, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.String, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str11) {
                                invoke2(groupComponent, str11);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str11) {
                                groupComponent.setName(str11);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl18, java.lang.Float.valueOf(f10), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f216) {
                                invoke(groupComponent, f216.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f216) {
                                groupComponent.setRotation(f216);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl18, java.lang.Float.valueOf(f8), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$3
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f216) {
                                invoke(groupComponent, f216.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f216) {
                                groupComponent.setPivotX(f216);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl18, java.lang.Float.valueOf(f9), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$4
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f216) {
                                invoke(groupComponent, f216.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f216) {
                                groupComponent.setPivotY(f216);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl18, java.lang.Float.valueOf(f11), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$5
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f216) {
                                invoke(groupComponent, f216.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f216) {
                                groupComponent.setScaleX(f216);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl18, java.lang.Float.valueOf(f12), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$6
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f216) {
                                invoke(groupComponent, f216.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f216) {
                                groupComponent.setScaleY(f216);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl18, java.lang.Float.valueOf(f13), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$7
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f216) {
                                invoke(groupComponent, f216.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f216) {
                                groupComponent.setTranslationX(f216);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl18, java.lang.Float.valueOf(f14), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$8
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f216) {
                                invoke(groupComponent, f216.floatValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f216) {
                                groupComponent.setTranslationY(f216);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl18, emptyPath, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode>, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$9
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                                invoke2(groupComponent, list3);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                                groupComponent.setClipPathData(list3);
                            }
                        });
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1894406143, "C72@3070L9:VectorCompose.kt#huu6hf");
                        function2.invoke(composerStartRestartGroup, java.lang.Integer.valueOf((i3 >> 27) & 14));
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        f15 = f14;
                        f16 = f12;
                        f17 = f8;
                        f18 = f9;
                        f19 = f13;
                        list2 = emptyPath;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final java.lang.String str11 = str2;
                        final float f216 = f10;
                        final float f217 = f11;
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt.Group.4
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

                            public final void invoke(androidx.compose.runtime.Composer composer2, int i20) {
                                androidx.compose.ui.graphics.vector.VectorComposeKt.Group(str11, f216, f17, f18, f217, f16, f19, f15, list2, function2, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i17 = 805306368;
                i3 |= i17;
                if (i16 == 256) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) == 0) {
                        if (i18 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i19 != 0) {
                            f10 = 0.0f;
                        } else {
                            f10 = f;
                        }
                        if (i4 != 0) {
                            f8 = 0.0f;
                        }
                        if (i6 != 0) {
                            f9 = 0.0f;
                        }
                        if (i8 != 0) {
                            f11 = 1.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i14 == 0) {
                        }
                        if (i16 != 0) {
                            emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                            i3 &= -234881025;
                        } else {
                            emptyPath = list;
                        }
                    } else {
                        if (i18 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i19 != 0) {
                            f10 = 0.0f;
                        } else {
                            f10 = f;
                        }
                        if (i4 != 0) {
                            f8 = 0.0f;
                        }
                        if (i6 != 0) {
                            f9 = 0.0f;
                        }
                        if (i8 != 0) {
                            f11 = 1.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i14 == 0) {
                        }
                        if (i16 != 0) {
                            emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                            i3 &= -234881025;
                        } else {
                            emptyPath = list;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-213417674, i3, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                    }
                    anonymousClass1 = new kotlin.jvm.functions.Function0<androidx.compose.ui.graphics.vector.GroupComponent>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt.Group.1
                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final androidx.compose.ui.graphics.vector.GroupComponent invoke() {
                            return new androidx.compose.ui.graphics.vector.GroupComponent();
                        }
                    };
                    composerStartRestartGroup.startReplaceableGroup(-548224868);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode)P(1,2)332@12475L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.graphics.vector.VectorApplier)) {
                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(anonymousClass1);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    androidx.compose.runtime.Composer composerM3004constructorimpl19 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl19, str2, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.String, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str12) {
                            invoke2(groupComponent, str12);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str12) {
                            groupComponent.setName(str12);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl19, java.lang.Float.valueOf(f10), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f218) {
                            invoke(groupComponent, f218.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f218) {
                            groupComponent.setRotation(f218);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl19, java.lang.Float.valueOf(f8), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$3
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f218) {
                            invoke(groupComponent, f218.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f218) {
                            groupComponent.setPivotX(f218);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl19, java.lang.Float.valueOf(f9), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$4
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f218) {
                            invoke(groupComponent, f218.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f218) {
                            groupComponent.setPivotY(f218);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl19, java.lang.Float.valueOf(f11), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$5
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f218) {
                            invoke(groupComponent, f218.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f218) {
                            groupComponent.setScaleX(f218);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl19, java.lang.Float.valueOf(f12), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$6
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f218) {
                            invoke(groupComponent, f218.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f218) {
                            groupComponent.setScaleY(f218);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl19, java.lang.Float.valueOf(f13), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$7
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f218) {
                            invoke(groupComponent, f218.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f218) {
                            groupComponent.setTranslationX(f218);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl19, java.lang.Float.valueOf(f14), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$8
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f218) {
                            invoke(groupComponent, f218.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f218) {
                            groupComponent.setTranslationY(f218);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl19, emptyPath, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode>, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$9
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                            invoke2(groupComponent, list3);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                            groupComponent.setClipPathData(list3);
                        }
                    });
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1894406143, "C72@3070L9:VectorCompose.kt#huu6hf");
                    function2.invoke(composerStartRestartGroup, java.lang.Integer.valueOf((i3 >> 27) & 14));
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    f15 = f14;
                    f16 = f12;
                    f17 = f8;
                    f18 = f9;
                    f19 = f13;
                    list2 = emptyPath;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) == 0) {
                        if (i18 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i19 != 0) {
                            f10 = 0.0f;
                        } else {
                            f10 = f;
                        }
                        if (i4 != 0) {
                            f8 = 0.0f;
                        }
                        if (i6 != 0) {
                            f9 = 0.0f;
                        }
                        if (i8 != 0) {
                            f11 = 1.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i14 == 0) {
                        }
                        if (i16 != 0) {
                            emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                            i3 &= -234881025;
                        } else {
                            emptyPath = list;
                        }
                    } else {
                        if (i18 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i19 != 0) {
                            f10 = 0.0f;
                        } else {
                            f10 = f;
                        }
                        if (i4 != 0) {
                            f8 = 0.0f;
                        }
                        if (i6 != 0) {
                            f9 = 0.0f;
                        }
                        if (i8 != 0) {
                            f11 = 1.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i14 == 0) {
                        }
                        if (i16 != 0) {
                            emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                            i3 &= -234881025;
                        } else {
                            emptyPath = list;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-213417674, i3, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                    }
                    anonymousClass1 = new kotlin.jvm.functions.Function0<androidx.compose.ui.graphics.vector.GroupComponent>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt.Group.1
                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final androidx.compose.ui.graphics.vector.GroupComponent invoke() {
                            return new androidx.compose.ui.graphics.vector.GroupComponent();
                        }
                    };
                    composerStartRestartGroup.startReplaceableGroup(-548224868);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode)P(1,2)332@12475L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.graphics.vector.VectorApplier)) {
                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(anonymousClass1);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    androidx.compose.runtime.Composer composerM3004constructorimpl110 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl110, str2, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.String, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str12) {
                            invoke2(groupComponent, str12);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str12) {
                            groupComponent.setName(str12);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl110, java.lang.Float.valueOf(f10), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f218) {
                            invoke(groupComponent, f218.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f218) {
                            groupComponent.setRotation(f218);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl110, java.lang.Float.valueOf(f8), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$3
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f218) {
                            invoke(groupComponent, f218.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f218) {
                            groupComponent.setPivotX(f218);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl110, java.lang.Float.valueOf(f9), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$4
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f218) {
                            invoke(groupComponent, f218.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f218) {
                            groupComponent.setPivotY(f218);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl110, java.lang.Float.valueOf(f11), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$5
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f218) {
                            invoke(groupComponent, f218.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f218) {
                            groupComponent.setScaleX(f218);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl110, java.lang.Float.valueOf(f12), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$6
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f218) {
                            invoke(groupComponent, f218.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f218) {
                            groupComponent.setScaleY(f218);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl110, java.lang.Float.valueOf(f13), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$7
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f218) {
                            invoke(groupComponent, f218.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f218) {
                            groupComponent.setTranslationX(f218);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl110, java.lang.Float.valueOf(f14), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$8
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f218) {
                            invoke(groupComponent, f218.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f218) {
                            groupComponent.setTranslationY(f218);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl110, emptyPath, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode>, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$9
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                            invoke2(groupComponent, list3);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                            groupComponent.setClipPathData(list3);
                        }
                    });
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1894406143, "C72@3070L9:VectorCompose.kt#huu6hf");
                    function2.invoke(composerStartRestartGroup, java.lang.Integer.valueOf((i3 >> 27) & 14));
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    f15 = f14;
                    f16 = f12;
                    f17 = f8;
                    f18 = f9;
                    f19 = f13;
                    list2 = emptyPath;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final java.lang.String str12 = str2;
                    final float f218 = f10;
                    final float f219 = f11;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt.Group.4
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i20) {
                            androidx.compose.ui.graphics.vector.VectorComposeKt.Group(str12, f218, f17, f18, f219, f16, f19, f15, list2, function2, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 3072;
            f9 = f3;
            i8 = i2 & 16;
            if (i8 != 0) {
                i3 |= 24576;
            } else if ((i & 57344) == 0) {
                if (composerStartRestartGroup.changed(f4)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i3 |= i9;
            }
            i10 = i2 & 32;
            if (i10 != 0) {
                i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((i & 458752) == 0) {
                if (composerStartRestartGroup.changed(f5)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i3 |= i11;
            }
            i12 = i2 & 64;
            if (i12 != 0) {
                i3 |= 1572864;
            } else if ((i & 3670016) == 0) {
                if (composerStartRestartGroup.changed(f6)) {
                    i13 = 1048576;
                } else {
                    i13 = 524288;
                }
                i3 |= i13;
            }
            i14 = i2 & 128;
            if (i14 != 0) {
                i3 |= 12582912;
            } else if ((i & 29360128) == 0) {
                if (composerStartRestartGroup.changed(f7)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i3 |= i15;
            }
            i16 = i2 & 256;
            if (i16 != 0) {
                i3 |= 33554432;
            }
            if ((i2 & 512) != 0) {
                if ((1879048192 & i) == 0) {
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i17 = 536870912;
                    } else {
                        i17 = 268435456;
                    }
                }
                if (i16 == 256) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) == 0) {
                        if (i18 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i19 != 0) {
                            f10 = 0.0f;
                        } else {
                            f10 = f;
                        }
                        if (i4 != 0) {
                            f8 = 0.0f;
                        }
                        if (i6 != 0) {
                            f9 = 0.0f;
                        }
                        if (i8 != 0) {
                            f11 = 1.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i14 == 0) {
                        }
                        if (i16 != 0) {
                            emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                            i3 &= -234881025;
                        } else {
                            emptyPath = list;
                        }
                    } else {
                        if (i18 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i19 != 0) {
                            f10 = 0.0f;
                        } else {
                            f10 = f;
                        }
                        if (i4 != 0) {
                            f8 = 0.0f;
                        }
                        if (i6 != 0) {
                            f9 = 0.0f;
                        }
                        if (i8 != 0) {
                            f11 = 1.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i14 == 0) {
                        }
                        if (i16 != 0) {
                            emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                            i3 &= -234881025;
                        } else {
                            emptyPath = list;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-213417674, i3, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                    }
                    anonymousClass1 = new kotlin.jvm.functions.Function0<androidx.compose.ui.graphics.vector.GroupComponent>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt.Group.1
                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final androidx.compose.ui.graphics.vector.GroupComponent invoke() {
                            return new androidx.compose.ui.graphics.vector.GroupComponent();
                        }
                    };
                    composerStartRestartGroup.startReplaceableGroup(-548224868);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode)P(1,2)332@12475L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.graphics.vector.VectorApplier)) {
                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(anonymousClass1);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    androidx.compose.runtime.Composer composerM3004constructorimpl111 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl111, str2, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.String, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str13) {
                            invoke2(groupComponent, str13);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str13) {
                            groupComponent.setName(str13);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl111, java.lang.Float.valueOf(f10), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2110) {
                            invoke(groupComponent, f2110.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2110) {
                            groupComponent.setRotation(f2110);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl111, java.lang.Float.valueOf(f8), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$3
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2110) {
                            invoke(groupComponent, f2110.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2110) {
                            groupComponent.setPivotX(f2110);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl111, java.lang.Float.valueOf(f9), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$4
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2110) {
                            invoke(groupComponent, f2110.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2110) {
                            groupComponent.setPivotY(f2110);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl111, java.lang.Float.valueOf(f11), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$5
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2110) {
                            invoke(groupComponent, f2110.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2110) {
                            groupComponent.setScaleX(f2110);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl111, java.lang.Float.valueOf(f12), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$6
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2110) {
                            invoke(groupComponent, f2110.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2110) {
                            groupComponent.setScaleY(f2110);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl111, java.lang.Float.valueOf(f13), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$7
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2110) {
                            invoke(groupComponent, f2110.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2110) {
                            groupComponent.setTranslationX(f2110);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl111, java.lang.Float.valueOf(f14), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$8
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2110) {
                            invoke(groupComponent, f2110.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2110) {
                            groupComponent.setTranslationY(f2110);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl111, emptyPath, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode>, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$9
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                            invoke2(groupComponent, list3);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                            groupComponent.setClipPathData(list3);
                        }
                    });
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1894406143, "C72@3070L9:VectorCompose.kt#huu6hf");
                    function2.invoke(composerStartRestartGroup, java.lang.Integer.valueOf((i3 >> 27) & 14));
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    f15 = f14;
                    f16 = f12;
                    f17 = f8;
                    f18 = f9;
                    f19 = f13;
                    list2 = emptyPath;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) == 0) {
                        if (i18 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i19 != 0) {
                            f10 = 0.0f;
                        } else {
                            f10 = f;
                        }
                        if (i4 != 0) {
                            f8 = 0.0f;
                        }
                        if (i6 != 0) {
                            f9 = 0.0f;
                        }
                        if (i8 != 0) {
                            f11 = 1.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i14 == 0) {
                        }
                        if (i16 != 0) {
                            emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                            i3 &= -234881025;
                        } else {
                            emptyPath = list;
                        }
                    } else {
                        if (i18 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i19 != 0) {
                            f10 = 0.0f;
                        } else {
                            f10 = f;
                        }
                        if (i4 != 0) {
                            f8 = 0.0f;
                        }
                        if (i6 != 0) {
                            f9 = 0.0f;
                        }
                        if (i8 != 0) {
                            f11 = 1.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i14 == 0) {
                        }
                        if (i16 != 0) {
                            emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                            i3 &= -234881025;
                        } else {
                            emptyPath = list;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-213417674, i3, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                    }
                    anonymousClass1 = new kotlin.jvm.functions.Function0<androidx.compose.ui.graphics.vector.GroupComponent>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt.Group.1
                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final androidx.compose.ui.graphics.vector.GroupComponent invoke() {
                            return new androidx.compose.ui.graphics.vector.GroupComponent();
                        }
                    };
                    composerStartRestartGroup.startReplaceableGroup(-548224868);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode)P(1,2)332@12475L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.graphics.vector.VectorApplier)) {
                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(anonymousClass1);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    androidx.compose.runtime.Composer composerM3004constructorimpl112 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl112, str2, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.String, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str13) {
                            invoke2(groupComponent, str13);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str13) {
                            groupComponent.setName(str13);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl112, java.lang.Float.valueOf(f10), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2110) {
                            invoke(groupComponent, f2110.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2110) {
                            groupComponent.setRotation(f2110);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl112, java.lang.Float.valueOf(f8), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$3
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2110) {
                            invoke(groupComponent, f2110.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2110) {
                            groupComponent.setPivotX(f2110);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl112, java.lang.Float.valueOf(f9), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$4
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2110) {
                            invoke(groupComponent, f2110.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2110) {
                            groupComponent.setPivotY(f2110);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl112, java.lang.Float.valueOf(f11), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$5
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2110) {
                            invoke(groupComponent, f2110.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2110) {
                            groupComponent.setScaleX(f2110);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl112, java.lang.Float.valueOf(f12), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$6
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2110) {
                            invoke(groupComponent, f2110.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2110) {
                            groupComponent.setScaleY(f2110);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl112, java.lang.Float.valueOf(f13), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$7
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2110) {
                            invoke(groupComponent, f2110.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2110) {
                            groupComponent.setTranslationX(f2110);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl112, java.lang.Float.valueOf(f14), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$8
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2110) {
                            invoke(groupComponent, f2110.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2110) {
                            groupComponent.setTranslationY(f2110);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl112, emptyPath, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode>, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$9
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                            invoke2(groupComponent, list3);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                            groupComponent.setClipPathData(list3);
                        }
                    });
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1894406143, "C72@3070L9:VectorCompose.kt#huu6hf");
                    function2.invoke(composerStartRestartGroup, java.lang.Integer.valueOf((i3 >> 27) & 14));
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    f15 = f14;
                    f16 = f12;
                    f17 = f8;
                    f18 = f9;
                    f19 = f13;
                    list2 = emptyPath;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final java.lang.String str13 = str2;
                    final float f2110 = f10;
                    final float f2111 = f11;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt.Group.4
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i20) {
                            androidx.compose.ui.graphics.vector.VectorComposeKt.Group(str13, f2110, f17, f18, f2111, f16, f19, f15, list2, function2, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i17 = 805306368;
            i3 |= i17;
            if (i16 == 256) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) == 0) {
                    if (i18 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i19 != 0) {
                        f10 = 0.0f;
                    } else {
                        f10 = f;
                    }
                    if (i4 != 0) {
                        f8 = 0.0f;
                    }
                    if (i6 != 0) {
                        f9 = 0.0f;
                    }
                    if (i8 != 0) {
                        f11 = 1.0f;
                    } else {
                        f11 = f4;
                    }
                    if (i10 == 0) {
                    }
                    if (i12 != 0) {
                        f13 = 0.0f;
                    } else {
                        f13 = f6;
                    }
                    if (i14 == 0) {
                    }
                    if (i16 != 0) {
                        emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                        i3 &= -234881025;
                    } else {
                        emptyPath = list;
                    }
                } else {
                    if (i18 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i19 != 0) {
                        f10 = 0.0f;
                    } else {
                        f10 = f;
                    }
                    if (i4 != 0) {
                        f8 = 0.0f;
                    }
                    if (i6 != 0) {
                        f9 = 0.0f;
                    }
                    if (i8 != 0) {
                        f11 = 1.0f;
                    } else {
                        f11 = f4;
                    }
                    if (i10 == 0) {
                    }
                    if (i12 != 0) {
                        f13 = 0.0f;
                    } else {
                        f13 = f6;
                    }
                    if (i14 == 0) {
                    }
                    if (i16 != 0) {
                        emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                        i3 &= -234881025;
                    } else {
                        emptyPath = list;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-213417674, i3, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                }
                anonymousClass1 = new kotlin.jvm.functions.Function0<androidx.compose.ui.graphics.vector.GroupComponent>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt.Group.1
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final androidx.compose.ui.graphics.vector.GroupComponent invoke() {
                        return new androidx.compose.ui.graphics.vector.GroupComponent();
                    }
                };
                composerStartRestartGroup.startReplaceableGroup(-548224868);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode)P(1,2)332@12475L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.graphics.vector.VectorApplier)) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(anonymousClass1);
                } else {
                    composerStartRestartGroup.useNode();
                }
                androidx.compose.runtime.Composer composerM3004constructorimpl113 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl113, str2, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.String, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str14) {
                        invoke2(groupComponent, str14);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str14) {
                        groupComponent.setName(str14);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl113, java.lang.Float.valueOf(f10), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2112) {
                        invoke(groupComponent, f2112.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2112) {
                        groupComponent.setRotation(f2112);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl113, java.lang.Float.valueOf(f8), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$3
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2112) {
                        invoke(groupComponent, f2112.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2112) {
                        groupComponent.setPivotX(f2112);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl113, java.lang.Float.valueOf(f9), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$4
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2112) {
                        invoke(groupComponent, f2112.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2112) {
                        groupComponent.setPivotY(f2112);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl113, java.lang.Float.valueOf(f11), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$5
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2112) {
                        invoke(groupComponent, f2112.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2112) {
                        groupComponent.setScaleX(f2112);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl113, java.lang.Float.valueOf(f12), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$6
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2112) {
                        invoke(groupComponent, f2112.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2112) {
                        groupComponent.setScaleY(f2112);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl113, java.lang.Float.valueOf(f13), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$7
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2112) {
                        invoke(groupComponent, f2112.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2112) {
                        groupComponent.setTranslationX(f2112);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl113, java.lang.Float.valueOf(f14), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$8
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2112) {
                        invoke(groupComponent, f2112.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2112) {
                        groupComponent.setTranslationY(f2112);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl113, emptyPath, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode>, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$9
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                        invoke2(groupComponent, list3);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                        groupComponent.setClipPathData(list3);
                    }
                });
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1894406143, "C72@3070L9:VectorCompose.kt#huu6hf");
                function2.invoke(composerStartRestartGroup, java.lang.Integer.valueOf((i3 >> 27) & 14));
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                f15 = f14;
                f16 = f12;
                f17 = f8;
                f18 = f9;
                f19 = f13;
                list2 = emptyPath;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) == 0) {
                    if (i18 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i19 != 0) {
                        f10 = 0.0f;
                    } else {
                        f10 = f;
                    }
                    if (i4 != 0) {
                        f8 = 0.0f;
                    }
                    if (i6 != 0) {
                        f9 = 0.0f;
                    }
                    if (i8 != 0) {
                        f11 = 1.0f;
                    } else {
                        f11 = f4;
                    }
                    if (i10 == 0) {
                    }
                    if (i12 != 0) {
                        f13 = 0.0f;
                    } else {
                        f13 = f6;
                    }
                    if (i14 == 0) {
                    }
                    if (i16 != 0) {
                        emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                        i3 &= -234881025;
                    } else {
                        emptyPath = list;
                    }
                } else {
                    if (i18 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i19 != 0) {
                        f10 = 0.0f;
                    } else {
                        f10 = f;
                    }
                    if (i4 != 0) {
                        f8 = 0.0f;
                    }
                    if (i6 != 0) {
                        f9 = 0.0f;
                    }
                    if (i8 != 0) {
                        f11 = 1.0f;
                    } else {
                        f11 = f4;
                    }
                    if (i10 == 0) {
                    }
                    if (i12 != 0) {
                        f13 = 0.0f;
                    } else {
                        f13 = f6;
                    }
                    if (i14 == 0) {
                    }
                    if (i16 != 0) {
                        emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                        i3 &= -234881025;
                    } else {
                        emptyPath = list;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-213417674, i3, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                }
                anonymousClass1 = new kotlin.jvm.functions.Function0<androidx.compose.ui.graphics.vector.GroupComponent>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt.Group.1
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final androidx.compose.ui.graphics.vector.GroupComponent invoke() {
                        return new androidx.compose.ui.graphics.vector.GroupComponent();
                    }
                };
                composerStartRestartGroup.startReplaceableGroup(-548224868);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode)P(1,2)332@12475L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.graphics.vector.VectorApplier)) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(anonymousClass1);
                } else {
                    composerStartRestartGroup.useNode();
                }
                androidx.compose.runtime.Composer composerM3004constructorimpl114 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl114, str2, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.String, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str14) {
                        invoke2(groupComponent, str14);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str14) {
                        groupComponent.setName(str14);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl114, java.lang.Float.valueOf(f10), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2112) {
                        invoke(groupComponent, f2112.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2112) {
                        groupComponent.setRotation(f2112);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl114, java.lang.Float.valueOf(f8), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$3
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2112) {
                        invoke(groupComponent, f2112.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2112) {
                        groupComponent.setPivotX(f2112);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl114, java.lang.Float.valueOf(f9), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$4
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2112) {
                        invoke(groupComponent, f2112.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2112) {
                        groupComponent.setPivotY(f2112);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl114, java.lang.Float.valueOf(f11), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$5
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2112) {
                        invoke(groupComponent, f2112.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2112) {
                        groupComponent.setScaleX(f2112);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl114, java.lang.Float.valueOf(f12), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$6
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2112) {
                        invoke(groupComponent, f2112.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2112) {
                        groupComponent.setScaleY(f2112);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl114, java.lang.Float.valueOf(f13), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$7
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2112) {
                        invoke(groupComponent, f2112.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2112) {
                        groupComponent.setTranslationX(f2112);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl114, java.lang.Float.valueOf(f14), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$8
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2112) {
                        invoke(groupComponent, f2112.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2112) {
                        groupComponent.setTranslationY(f2112);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl114, emptyPath, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode>, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$9
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                        invoke2(groupComponent, list3);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                        groupComponent.setClipPathData(list3);
                    }
                });
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1894406143, "C72@3070L9:VectorCompose.kt#huu6hf");
                function2.invoke(composerStartRestartGroup, java.lang.Integer.valueOf((i3 >> 27) & 14));
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                f15 = f14;
                f16 = f12;
                f17 = f8;
                f18 = f9;
                f19 = f13;
                list2 = emptyPath;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final java.lang.String str14 = str2;
                final float f2112 = f10;
                final float f2113 = f11;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt.Group.4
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i20) {
                        androidx.compose.ui.graphics.vector.VectorComposeKt.Group(str14, f2112, f17, f18, f2113, f16, f19, f15, list2, function2, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 384;
        f8 = f2;
        i6 = i2 & 8;
        if (i6 != 0) {
            if ((i & 7168) == 0) {
                f9 = f3;
                if (composerStartRestartGroup.changed(f9)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i3 |= i7;
            }
            i8 = i2 & 16;
            if (i8 != 0) {
                i3 |= 24576;
            } else if ((i & 57344) == 0) {
                if (composerStartRestartGroup.changed(f4)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i3 |= i9;
            }
            i10 = i2 & 32;
            if (i10 != 0) {
                i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((i & 458752) == 0) {
                if (composerStartRestartGroup.changed(f5)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i3 |= i11;
            }
            i12 = i2 & 64;
            if (i12 != 0) {
                i3 |= 1572864;
            } else if ((i & 3670016) == 0) {
                if (composerStartRestartGroup.changed(f6)) {
                    i13 = 1048576;
                } else {
                    i13 = 524288;
                }
                i3 |= i13;
            }
            i14 = i2 & 128;
            if (i14 != 0) {
                i3 |= 12582912;
            } else if ((i & 29360128) == 0) {
                if (composerStartRestartGroup.changed(f7)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i3 |= i15;
            }
            i16 = i2 & 256;
            if (i16 != 0) {
                i3 |= 33554432;
            }
            if ((i2 & 512) != 0) {
                if ((1879048192 & i) == 0) {
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i17 = 536870912;
                    } else {
                        i17 = 268435456;
                    }
                }
                if (i16 == 256) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) == 0) {
                        if (i18 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i19 != 0) {
                            f10 = 0.0f;
                        } else {
                            f10 = f;
                        }
                        if (i4 != 0) {
                            f8 = 0.0f;
                        }
                        if (i6 != 0) {
                            f9 = 0.0f;
                        }
                        if (i8 != 0) {
                            f11 = 1.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i14 == 0) {
                        }
                        if (i16 != 0) {
                            emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                            i3 &= -234881025;
                        } else {
                            emptyPath = list;
                        }
                    } else {
                        if (i18 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i19 != 0) {
                            f10 = 0.0f;
                        } else {
                            f10 = f;
                        }
                        if (i4 != 0) {
                            f8 = 0.0f;
                        }
                        if (i6 != 0) {
                            f9 = 0.0f;
                        }
                        if (i8 != 0) {
                            f11 = 1.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i14 == 0) {
                        }
                        if (i16 != 0) {
                            emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                            i3 &= -234881025;
                        } else {
                            emptyPath = list;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-213417674, i3, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                    }
                    anonymousClass1 = new kotlin.jvm.functions.Function0<androidx.compose.ui.graphics.vector.GroupComponent>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt.Group.1
                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final androidx.compose.ui.graphics.vector.GroupComponent invoke() {
                            return new androidx.compose.ui.graphics.vector.GroupComponent();
                        }
                    };
                    composerStartRestartGroup.startReplaceableGroup(-548224868);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode)P(1,2)332@12475L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.graphics.vector.VectorApplier)) {
                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(anonymousClass1);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    androidx.compose.runtime.Composer composerM3004constructorimpl115 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl115, str2, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.String, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str15) {
                            invoke2(groupComponent, str15);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str15) {
                            groupComponent.setName(str15);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl115, java.lang.Float.valueOf(f10), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2114) {
                            invoke(groupComponent, f2114.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2114) {
                            groupComponent.setRotation(f2114);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl115, java.lang.Float.valueOf(f8), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$3
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2114) {
                            invoke(groupComponent, f2114.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2114) {
                            groupComponent.setPivotX(f2114);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl115, java.lang.Float.valueOf(f9), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$4
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2114) {
                            invoke(groupComponent, f2114.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2114) {
                            groupComponent.setPivotY(f2114);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl115, java.lang.Float.valueOf(f11), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$5
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2114) {
                            invoke(groupComponent, f2114.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2114) {
                            groupComponent.setScaleX(f2114);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl115, java.lang.Float.valueOf(f12), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$6
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2114) {
                            invoke(groupComponent, f2114.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2114) {
                            groupComponent.setScaleY(f2114);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl115, java.lang.Float.valueOf(f13), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$7
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2114) {
                            invoke(groupComponent, f2114.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2114) {
                            groupComponent.setTranslationX(f2114);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl115, java.lang.Float.valueOf(f14), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$8
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2114) {
                            invoke(groupComponent, f2114.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2114) {
                            groupComponent.setTranslationY(f2114);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl115, emptyPath, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode>, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$9
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                            invoke2(groupComponent, list3);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                            groupComponent.setClipPathData(list3);
                        }
                    });
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1894406143, "C72@3070L9:VectorCompose.kt#huu6hf");
                    function2.invoke(composerStartRestartGroup, java.lang.Integer.valueOf((i3 >> 27) & 14));
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    f15 = f14;
                    f16 = f12;
                    f17 = f8;
                    f18 = f9;
                    f19 = f13;
                    list2 = emptyPath;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) == 0) {
                        if (i18 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i19 != 0) {
                            f10 = 0.0f;
                        } else {
                            f10 = f;
                        }
                        if (i4 != 0) {
                            f8 = 0.0f;
                        }
                        if (i6 != 0) {
                            f9 = 0.0f;
                        }
                        if (i8 != 0) {
                            f11 = 1.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i14 == 0) {
                        }
                        if (i16 != 0) {
                            emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                            i3 &= -234881025;
                        } else {
                            emptyPath = list;
                        }
                    } else {
                        if (i18 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i19 != 0) {
                            f10 = 0.0f;
                        } else {
                            f10 = f;
                        }
                        if (i4 != 0) {
                            f8 = 0.0f;
                        }
                        if (i6 != 0) {
                            f9 = 0.0f;
                        }
                        if (i8 != 0) {
                            f11 = 1.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i10 == 0) {
                        }
                        if (i12 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i14 == 0) {
                        }
                        if (i16 != 0) {
                            emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                            i3 &= -234881025;
                        } else {
                            emptyPath = list;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-213417674, i3, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                    }
                    anonymousClass1 = new kotlin.jvm.functions.Function0<androidx.compose.ui.graphics.vector.GroupComponent>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt.Group.1
                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final androidx.compose.ui.graphics.vector.GroupComponent invoke() {
                            return new androidx.compose.ui.graphics.vector.GroupComponent();
                        }
                    };
                    composerStartRestartGroup.startReplaceableGroup(-548224868);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode)P(1,2)332@12475L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.graphics.vector.VectorApplier)) {
                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(anonymousClass1);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    androidx.compose.runtime.Composer composerM3004constructorimpl116 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl116, str2, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.String, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str15) {
                            invoke2(groupComponent, str15);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str15) {
                            groupComponent.setName(str15);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl116, java.lang.Float.valueOf(f10), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2114) {
                            invoke(groupComponent, f2114.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2114) {
                            groupComponent.setRotation(f2114);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl116, java.lang.Float.valueOf(f8), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$3
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2114) {
                            invoke(groupComponent, f2114.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2114) {
                            groupComponent.setPivotX(f2114);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl116, java.lang.Float.valueOf(f9), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$4
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2114) {
                            invoke(groupComponent, f2114.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2114) {
                            groupComponent.setPivotY(f2114);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl116, java.lang.Float.valueOf(f11), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$5
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2114) {
                            invoke(groupComponent, f2114.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2114) {
                            groupComponent.setScaleX(f2114);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl116, java.lang.Float.valueOf(f12), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$6
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2114) {
                            invoke(groupComponent, f2114.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2114) {
                            groupComponent.setScaleY(f2114);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl116, java.lang.Float.valueOf(f13), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$7
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2114) {
                            invoke(groupComponent, f2114.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2114) {
                            groupComponent.setTranslationX(f2114);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl116, java.lang.Float.valueOf(f14), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$8
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2114) {
                            invoke(groupComponent, f2114.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2114) {
                            groupComponent.setTranslationY(f2114);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl116, emptyPath, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode>, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$9
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                            invoke2(groupComponent, list3);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                            groupComponent.setClipPathData(list3);
                        }
                    });
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1894406143, "C72@3070L9:VectorCompose.kt#huu6hf");
                    function2.invoke(composerStartRestartGroup, java.lang.Integer.valueOf((i3 >> 27) & 14));
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    f15 = f14;
                    f16 = f12;
                    f17 = f8;
                    f18 = f9;
                    f19 = f13;
                    list2 = emptyPath;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final java.lang.String str15 = str2;
                    final float f2114 = f10;
                    final float f2115 = f11;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt.Group.4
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i20) {
                            androidx.compose.ui.graphics.vector.VectorComposeKt.Group(str15, f2114, f17, f18, f2115, f16, f19, f15, list2, function2, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i17 = 805306368;
            i3 |= i17;
            if (i16 == 256) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) == 0) {
                    if (i18 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i19 != 0) {
                        f10 = 0.0f;
                    } else {
                        f10 = f;
                    }
                    if (i4 != 0) {
                        f8 = 0.0f;
                    }
                    if (i6 != 0) {
                        f9 = 0.0f;
                    }
                    if (i8 != 0) {
                        f11 = 1.0f;
                    } else {
                        f11 = f4;
                    }
                    if (i10 == 0) {
                    }
                    if (i12 != 0) {
                        f13 = 0.0f;
                    } else {
                        f13 = f6;
                    }
                    if (i14 == 0) {
                    }
                    if (i16 != 0) {
                        emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                        i3 &= -234881025;
                    } else {
                        emptyPath = list;
                    }
                } else {
                    if (i18 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i19 != 0) {
                        f10 = 0.0f;
                    } else {
                        f10 = f;
                    }
                    if (i4 != 0) {
                        f8 = 0.0f;
                    }
                    if (i6 != 0) {
                        f9 = 0.0f;
                    }
                    if (i8 != 0) {
                        f11 = 1.0f;
                    } else {
                        f11 = f4;
                    }
                    if (i10 == 0) {
                    }
                    if (i12 != 0) {
                        f13 = 0.0f;
                    } else {
                        f13 = f6;
                    }
                    if (i14 == 0) {
                    }
                    if (i16 != 0) {
                        emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                        i3 &= -234881025;
                    } else {
                        emptyPath = list;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-213417674, i3, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                }
                anonymousClass1 = new kotlin.jvm.functions.Function0<androidx.compose.ui.graphics.vector.GroupComponent>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt.Group.1
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final androidx.compose.ui.graphics.vector.GroupComponent invoke() {
                        return new androidx.compose.ui.graphics.vector.GroupComponent();
                    }
                };
                composerStartRestartGroup.startReplaceableGroup(-548224868);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode)P(1,2)332@12475L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.graphics.vector.VectorApplier)) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(anonymousClass1);
                } else {
                    composerStartRestartGroup.useNode();
                }
                androidx.compose.runtime.Composer composerM3004constructorimpl117 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl117, str2, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.String, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str16) {
                        invoke2(groupComponent, str16);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str16) {
                        groupComponent.setName(str16);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl117, java.lang.Float.valueOf(f10), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2116) {
                        invoke(groupComponent, f2116.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2116) {
                        groupComponent.setRotation(f2116);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl117, java.lang.Float.valueOf(f8), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$3
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2116) {
                        invoke(groupComponent, f2116.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2116) {
                        groupComponent.setPivotX(f2116);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl117, java.lang.Float.valueOf(f9), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$4
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2116) {
                        invoke(groupComponent, f2116.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2116) {
                        groupComponent.setPivotY(f2116);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl117, java.lang.Float.valueOf(f11), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$5
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2116) {
                        invoke(groupComponent, f2116.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2116) {
                        groupComponent.setScaleX(f2116);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl117, java.lang.Float.valueOf(f12), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$6
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2116) {
                        invoke(groupComponent, f2116.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2116) {
                        groupComponent.setScaleY(f2116);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl117, java.lang.Float.valueOf(f13), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$7
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2116) {
                        invoke(groupComponent, f2116.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2116) {
                        groupComponent.setTranslationX(f2116);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl117, java.lang.Float.valueOf(f14), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$8
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2116) {
                        invoke(groupComponent, f2116.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2116) {
                        groupComponent.setTranslationY(f2116);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl117, emptyPath, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode>, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$9
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                        invoke2(groupComponent, list3);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                        groupComponent.setClipPathData(list3);
                    }
                });
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1894406143, "C72@3070L9:VectorCompose.kt#huu6hf");
                function2.invoke(composerStartRestartGroup, java.lang.Integer.valueOf((i3 >> 27) & 14));
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                f15 = f14;
                f16 = f12;
                f17 = f8;
                f18 = f9;
                f19 = f13;
                list2 = emptyPath;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) == 0) {
                    if (i18 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i19 != 0) {
                        f10 = 0.0f;
                    } else {
                        f10 = f;
                    }
                    if (i4 != 0) {
                        f8 = 0.0f;
                    }
                    if (i6 != 0) {
                        f9 = 0.0f;
                    }
                    if (i8 != 0) {
                        f11 = 1.0f;
                    } else {
                        f11 = f4;
                    }
                    if (i10 == 0) {
                    }
                    if (i12 != 0) {
                        f13 = 0.0f;
                    } else {
                        f13 = f6;
                    }
                    if (i14 == 0) {
                    }
                    if (i16 != 0) {
                        emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                        i3 &= -234881025;
                    } else {
                        emptyPath = list;
                    }
                } else {
                    if (i18 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i19 != 0) {
                        f10 = 0.0f;
                    } else {
                        f10 = f;
                    }
                    if (i4 != 0) {
                        f8 = 0.0f;
                    }
                    if (i6 != 0) {
                        f9 = 0.0f;
                    }
                    if (i8 != 0) {
                        f11 = 1.0f;
                    } else {
                        f11 = f4;
                    }
                    if (i10 == 0) {
                    }
                    if (i12 != 0) {
                        f13 = 0.0f;
                    } else {
                        f13 = f6;
                    }
                    if (i14 == 0) {
                    }
                    if (i16 != 0) {
                        emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                        i3 &= -234881025;
                    } else {
                        emptyPath = list;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-213417674, i3, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                }
                anonymousClass1 = new kotlin.jvm.functions.Function0<androidx.compose.ui.graphics.vector.GroupComponent>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt.Group.1
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final androidx.compose.ui.graphics.vector.GroupComponent invoke() {
                        return new androidx.compose.ui.graphics.vector.GroupComponent();
                    }
                };
                composerStartRestartGroup.startReplaceableGroup(-548224868);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode)P(1,2)332@12475L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.graphics.vector.VectorApplier)) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(anonymousClass1);
                } else {
                    composerStartRestartGroup.useNode();
                }
                androidx.compose.runtime.Composer composerM3004constructorimpl118 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl118, str2, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.String, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str16) {
                        invoke2(groupComponent, str16);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str16) {
                        groupComponent.setName(str16);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl118, java.lang.Float.valueOf(f10), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2116) {
                        invoke(groupComponent, f2116.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2116) {
                        groupComponent.setRotation(f2116);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl118, java.lang.Float.valueOf(f8), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$3
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2116) {
                        invoke(groupComponent, f2116.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2116) {
                        groupComponent.setPivotX(f2116);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl118, java.lang.Float.valueOf(f9), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$4
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2116) {
                        invoke(groupComponent, f2116.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2116) {
                        groupComponent.setPivotY(f2116);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl118, java.lang.Float.valueOf(f11), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$5
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2116) {
                        invoke(groupComponent, f2116.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2116) {
                        groupComponent.setScaleX(f2116);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl118, java.lang.Float.valueOf(f12), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$6
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2116) {
                        invoke(groupComponent, f2116.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2116) {
                        groupComponent.setScaleY(f2116);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl118, java.lang.Float.valueOf(f13), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$7
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2116) {
                        invoke(groupComponent, f2116.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2116) {
                        groupComponent.setTranslationX(f2116);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl118, java.lang.Float.valueOf(f14), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$8
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2116) {
                        invoke(groupComponent, f2116.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2116) {
                        groupComponent.setTranslationY(f2116);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl118, emptyPath, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode>, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$9
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                        invoke2(groupComponent, list3);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                        groupComponent.setClipPathData(list3);
                    }
                });
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1894406143, "C72@3070L9:VectorCompose.kt#huu6hf");
                function2.invoke(composerStartRestartGroup, java.lang.Integer.valueOf((i3 >> 27) & 14));
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                f15 = f14;
                f16 = f12;
                f17 = f8;
                f18 = f9;
                f19 = f13;
                list2 = emptyPath;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final java.lang.String str16 = str2;
                final float f2116 = f10;
                final float f2117 = f11;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt.Group.4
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i20) {
                        androidx.compose.ui.graphics.vector.VectorComposeKt.Group(str16, f2116, f17, f18, f2117, f16, f19, f15, list2, function2, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 3072;
        f9 = f3;
        i8 = i2 & 16;
        if (i8 != 0) {
            i3 |= 24576;
        } else if ((i & 57344) == 0) {
            if (composerStartRestartGroup.changed(f4)) {
                i9 = 16384;
            } else {
                i9 = 8192;
            }
            i3 |= i9;
        }
        i10 = i2 & 32;
        if (i10 != 0) {
            i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if ((i & 458752) == 0) {
            if (composerStartRestartGroup.changed(f5)) {
                i11 = 131072;
            } else {
                i11 = 65536;
            }
            i3 |= i11;
        }
        i12 = i2 & 64;
        if (i12 != 0) {
            i3 |= 1572864;
        } else if ((i & 3670016) == 0) {
            if (composerStartRestartGroup.changed(f6)) {
                i13 = 1048576;
            } else {
                i13 = 524288;
            }
            i3 |= i13;
        }
        i14 = i2 & 128;
        if (i14 != 0) {
            i3 |= 12582912;
        } else if ((i & 29360128) == 0) {
            if (composerStartRestartGroup.changed(f7)) {
                i15 = 8388608;
            } else {
                i15 = 4194304;
            }
            i3 |= i15;
        }
        i16 = i2 & 256;
        if (i16 != 0) {
            i3 |= 33554432;
        }
        if ((i2 & 512) != 0) {
            if ((1879048192 & i) == 0) {
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i17 = 536870912;
                } else {
                    i17 = 268435456;
                }
            }
            if (i16 == 256) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) == 0) {
                    if (i18 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i19 != 0) {
                        f10 = 0.0f;
                    } else {
                        f10 = f;
                    }
                    if (i4 != 0) {
                        f8 = 0.0f;
                    }
                    if (i6 != 0) {
                        f9 = 0.0f;
                    }
                    if (i8 != 0) {
                        f11 = 1.0f;
                    } else {
                        f11 = f4;
                    }
                    if (i10 == 0) {
                    }
                    if (i12 != 0) {
                        f13 = 0.0f;
                    } else {
                        f13 = f6;
                    }
                    if (i14 == 0) {
                    }
                    if (i16 != 0) {
                        emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                        i3 &= -234881025;
                    } else {
                        emptyPath = list;
                    }
                } else {
                    if (i18 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i19 != 0) {
                        f10 = 0.0f;
                    } else {
                        f10 = f;
                    }
                    if (i4 != 0) {
                        f8 = 0.0f;
                    }
                    if (i6 != 0) {
                        f9 = 0.0f;
                    }
                    if (i8 != 0) {
                        f11 = 1.0f;
                    } else {
                        f11 = f4;
                    }
                    if (i10 == 0) {
                    }
                    if (i12 != 0) {
                        f13 = 0.0f;
                    } else {
                        f13 = f6;
                    }
                    if (i14 == 0) {
                    }
                    if (i16 != 0) {
                        emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                        i3 &= -234881025;
                    } else {
                        emptyPath = list;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-213417674, i3, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                }
                anonymousClass1 = new kotlin.jvm.functions.Function0<androidx.compose.ui.graphics.vector.GroupComponent>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt.Group.1
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final androidx.compose.ui.graphics.vector.GroupComponent invoke() {
                        return new androidx.compose.ui.graphics.vector.GroupComponent();
                    }
                };
                composerStartRestartGroup.startReplaceableGroup(-548224868);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode)P(1,2)332@12475L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.graphics.vector.VectorApplier)) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(anonymousClass1);
                } else {
                    composerStartRestartGroup.useNode();
                }
                androidx.compose.runtime.Composer composerM3004constructorimpl119 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl119, str2, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.String, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str17) {
                        invoke2(groupComponent, str17);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str17) {
                        groupComponent.setName(str17);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl119, java.lang.Float.valueOf(f10), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2118) {
                        invoke(groupComponent, f2118.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2118) {
                        groupComponent.setRotation(f2118);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl119, java.lang.Float.valueOf(f8), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$3
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2118) {
                        invoke(groupComponent, f2118.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2118) {
                        groupComponent.setPivotX(f2118);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl119, java.lang.Float.valueOf(f9), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$4
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2118) {
                        invoke(groupComponent, f2118.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2118) {
                        groupComponent.setPivotY(f2118);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl119, java.lang.Float.valueOf(f11), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$5
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2118) {
                        invoke(groupComponent, f2118.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2118) {
                        groupComponent.setScaleX(f2118);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl119, java.lang.Float.valueOf(f12), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$6
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2118) {
                        invoke(groupComponent, f2118.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2118) {
                        groupComponent.setScaleY(f2118);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl119, java.lang.Float.valueOf(f13), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$7
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2118) {
                        invoke(groupComponent, f2118.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2118) {
                        groupComponent.setTranslationX(f2118);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl119, java.lang.Float.valueOf(f14), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$8
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2118) {
                        invoke(groupComponent, f2118.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2118) {
                        groupComponent.setTranslationY(f2118);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl119, emptyPath, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode>, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$9
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                        invoke2(groupComponent, list3);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                        groupComponent.setClipPathData(list3);
                    }
                });
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1894406143, "C72@3070L9:VectorCompose.kt#huu6hf");
                function2.invoke(composerStartRestartGroup, java.lang.Integer.valueOf((i3 >> 27) & 14));
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                f15 = f14;
                f16 = f12;
                f17 = f8;
                f18 = f9;
                f19 = f13;
                list2 = emptyPath;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) == 0) {
                    if (i18 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i19 != 0) {
                        f10 = 0.0f;
                    } else {
                        f10 = f;
                    }
                    if (i4 != 0) {
                        f8 = 0.0f;
                    }
                    if (i6 != 0) {
                        f9 = 0.0f;
                    }
                    if (i8 != 0) {
                        f11 = 1.0f;
                    } else {
                        f11 = f4;
                    }
                    if (i10 == 0) {
                    }
                    if (i12 != 0) {
                        f13 = 0.0f;
                    } else {
                        f13 = f6;
                    }
                    if (i14 == 0) {
                    }
                    if (i16 != 0) {
                        emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                        i3 &= -234881025;
                    } else {
                        emptyPath = list;
                    }
                } else {
                    if (i18 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i19 != 0) {
                        f10 = 0.0f;
                    } else {
                        f10 = f;
                    }
                    if (i4 != 0) {
                        f8 = 0.0f;
                    }
                    if (i6 != 0) {
                        f9 = 0.0f;
                    }
                    if (i8 != 0) {
                        f11 = 1.0f;
                    } else {
                        f11 = f4;
                    }
                    if (i10 == 0) {
                    }
                    if (i12 != 0) {
                        f13 = 0.0f;
                    } else {
                        f13 = f6;
                    }
                    if (i14 == 0) {
                    }
                    if (i16 != 0) {
                        emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                        i3 &= -234881025;
                    } else {
                        emptyPath = list;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-213417674, i3, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                }
                anonymousClass1 = new kotlin.jvm.functions.Function0<androidx.compose.ui.graphics.vector.GroupComponent>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt.Group.1
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final androidx.compose.ui.graphics.vector.GroupComponent invoke() {
                        return new androidx.compose.ui.graphics.vector.GroupComponent();
                    }
                };
                composerStartRestartGroup.startReplaceableGroup(-548224868);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode)P(1,2)332@12475L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.graphics.vector.VectorApplier)) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(anonymousClass1);
                } else {
                    composerStartRestartGroup.useNode();
                }
                androidx.compose.runtime.Composer composerM3004constructorimpl1110 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1110, str2, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.String, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str17) {
                        invoke2(groupComponent, str17);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str17) {
                        groupComponent.setName(str17);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1110, java.lang.Float.valueOf(f10), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2118) {
                        invoke(groupComponent, f2118.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2118) {
                        groupComponent.setRotation(f2118);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1110, java.lang.Float.valueOf(f8), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$3
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2118) {
                        invoke(groupComponent, f2118.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2118) {
                        groupComponent.setPivotX(f2118);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1110, java.lang.Float.valueOf(f9), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$4
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2118) {
                        invoke(groupComponent, f2118.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2118) {
                        groupComponent.setPivotY(f2118);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1110, java.lang.Float.valueOf(f11), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$5
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2118) {
                        invoke(groupComponent, f2118.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2118) {
                        groupComponent.setScaleX(f2118);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1110, java.lang.Float.valueOf(f12), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$6
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2118) {
                        invoke(groupComponent, f2118.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2118) {
                        groupComponent.setScaleY(f2118);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1110, java.lang.Float.valueOf(f13), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$7
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2118) {
                        invoke(groupComponent, f2118.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2118) {
                        groupComponent.setTranslationX(f2118);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1110, java.lang.Float.valueOf(f14), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$8
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f2118) {
                        invoke(groupComponent, f2118.floatValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f2118) {
                        groupComponent.setTranslationY(f2118);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1110, emptyPath, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode>, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$9
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                        invoke2(groupComponent, list3);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                        groupComponent.setClipPathData(list3);
                    }
                });
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1894406143, "C72@3070L9:VectorCompose.kt#huu6hf");
                function2.invoke(composerStartRestartGroup, java.lang.Integer.valueOf((i3 >> 27) & 14));
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                f15 = f14;
                f16 = f12;
                f17 = f8;
                f18 = f9;
                f19 = f13;
                list2 = emptyPath;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final java.lang.String str17 = str2;
                final float f2118 = f10;
                final float f2119 = f11;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt.Group.4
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i20) {
                        androidx.compose.ui.graphics.vector.VectorComposeKt.Group(str17, f2118, f17, f18, f2119, f16, f19, f15, list2, function2, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i17 = 805306368;
        i3 |= i17;
        if (i16 == 256) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0) {
                if (i18 != 0) {
                    str2 = "";
                } else {
                    str2 = str;
                }
                if (i19 != 0) {
                    f10 = 0.0f;
                } else {
                    f10 = f;
                }
                if (i4 != 0) {
                    f8 = 0.0f;
                }
                if (i6 != 0) {
                    f9 = 0.0f;
                }
                if (i8 != 0) {
                    f11 = 1.0f;
                } else {
                    f11 = f4;
                }
                if (i10 == 0) {
                }
                if (i12 != 0) {
                    f13 = 0.0f;
                } else {
                    f13 = f6;
                }
                if (i14 == 0) {
                }
                if (i16 != 0) {
                    emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                    i3 &= -234881025;
                } else {
                    emptyPath = list;
                }
            } else {
                if (i18 != 0) {
                    str2 = "";
                } else {
                    str2 = str;
                }
                if (i19 != 0) {
                    f10 = 0.0f;
                } else {
                    f10 = f;
                }
                if (i4 != 0) {
                    f8 = 0.0f;
                }
                if (i6 != 0) {
                    f9 = 0.0f;
                }
                if (i8 != 0) {
                    f11 = 1.0f;
                } else {
                    f11 = f4;
                }
                if (i10 == 0) {
                }
                if (i12 != 0) {
                    f13 = 0.0f;
                } else {
                    f13 = f6;
                }
                if (i14 == 0) {
                }
                if (i16 != 0) {
                    emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                    i3 &= -234881025;
                } else {
                    emptyPath = list;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-213417674, i3, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
            }
            anonymousClass1 = new kotlin.jvm.functions.Function0<androidx.compose.ui.graphics.vector.GroupComponent>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt.Group.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final androidx.compose.ui.graphics.vector.GroupComponent invoke() {
                    return new androidx.compose.ui.graphics.vector.GroupComponent();
                }
            };
            composerStartRestartGroup.startReplaceableGroup(-548224868);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode)P(1,2)332@12475L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.graphics.vector.VectorApplier)) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(anonymousClass1);
            } else {
                composerStartRestartGroup.useNode();
            }
            androidx.compose.runtime.Composer composerM3004constructorimpl1111 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1111, str2, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.String, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str18) {
                    invoke2(groupComponent, str18);
                    return kotlin.Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str18) {
                    groupComponent.setName(str18);
                }
            });
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1111, java.lang.Float.valueOf(f10), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f21110) {
                    invoke(groupComponent, f21110.floatValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f21110) {
                    groupComponent.setRotation(f21110);
                }
            });
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1111, java.lang.Float.valueOf(f8), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f21110) {
                    invoke(groupComponent, f21110.floatValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f21110) {
                    groupComponent.setPivotX(f21110);
                }
            });
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1111, java.lang.Float.valueOf(f9), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$4
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f21110) {
                    invoke(groupComponent, f21110.floatValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f21110) {
                    groupComponent.setPivotY(f21110);
                }
            });
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1111, java.lang.Float.valueOf(f11), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$5
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f21110) {
                    invoke(groupComponent, f21110.floatValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f21110) {
                    groupComponent.setScaleX(f21110);
                }
            });
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1111, java.lang.Float.valueOf(f12), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$6
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f21110) {
                    invoke(groupComponent, f21110.floatValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f21110) {
                    groupComponent.setScaleY(f21110);
                }
            });
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1111, java.lang.Float.valueOf(f13), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$7
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f21110) {
                    invoke(groupComponent, f21110.floatValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f21110) {
                    groupComponent.setTranslationX(f21110);
                }
            });
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1111, java.lang.Float.valueOf(f14), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$8
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f21110) {
                    invoke(groupComponent, f21110.floatValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f21110) {
                    groupComponent.setTranslationY(f21110);
                }
            });
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1111, emptyPath, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode>, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$9
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                    invoke2(groupComponent, list3);
                    return kotlin.Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                    groupComponent.setClipPathData(list3);
                }
            });
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1894406143, "C72@3070L9:VectorCompose.kt#huu6hf");
            function2.invoke(composerStartRestartGroup, java.lang.Integer.valueOf((i3 >> 27) & 14));
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            f15 = f14;
            f16 = f12;
            f17 = f8;
            f18 = f9;
            f19 = f13;
            list2 = emptyPath;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0) {
                if (i18 != 0) {
                    str2 = "";
                } else {
                    str2 = str;
                }
                if (i19 != 0) {
                    f10 = 0.0f;
                } else {
                    f10 = f;
                }
                if (i4 != 0) {
                    f8 = 0.0f;
                }
                if (i6 != 0) {
                    f9 = 0.0f;
                }
                if (i8 != 0) {
                    f11 = 1.0f;
                } else {
                    f11 = f4;
                }
                if (i10 == 0) {
                }
                if (i12 != 0) {
                    f13 = 0.0f;
                } else {
                    f13 = f6;
                }
                if (i14 == 0) {
                }
                if (i16 != 0) {
                    emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                    i3 &= -234881025;
                } else {
                    emptyPath = list;
                }
            } else {
                if (i18 != 0) {
                    str2 = "";
                } else {
                    str2 = str;
                }
                if (i19 != 0) {
                    f10 = 0.0f;
                } else {
                    f10 = f;
                }
                if (i4 != 0) {
                    f8 = 0.0f;
                }
                if (i6 != 0) {
                    f9 = 0.0f;
                }
                if (i8 != 0) {
                    f11 = 1.0f;
                } else {
                    f11 = f4;
                }
                if (i10 == 0) {
                }
                if (i12 != 0) {
                    f13 = 0.0f;
                } else {
                    f13 = f6;
                }
                if (i14 == 0) {
                }
                if (i16 != 0) {
                    emptyPath = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath();
                    i3 &= -234881025;
                } else {
                    emptyPath = list;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-213417674, i3, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
            }
            anonymousClass1 = new kotlin.jvm.functions.Function0<androidx.compose.ui.graphics.vector.GroupComponent>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt.Group.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final androidx.compose.ui.graphics.vector.GroupComponent invoke() {
                    return new androidx.compose.ui.graphics.vector.GroupComponent();
                }
            };
            composerStartRestartGroup.startReplaceableGroup(-548224868);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode)P(1,2)332@12475L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.graphics.vector.VectorApplier)) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(anonymousClass1);
            } else {
                composerStartRestartGroup.useNode();
            }
            androidx.compose.runtime.Composer composerM3004constructorimpl1112 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1112, str2, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.String, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str18) {
                    invoke2(groupComponent, str18);
                    return kotlin.Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.String str18) {
                    groupComponent.setName(str18);
                }
            });
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1112, java.lang.Float.valueOf(f10), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f21110) {
                    invoke(groupComponent, f21110.floatValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f21110) {
                    groupComponent.setRotation(f21110);
                }
            });
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1112, java.lang.Float.valueOf(f8), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f21110) {
                    invoke(groupComponent, f21110.floatValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f21110) {
                    groupComponent.setPivotX(f21110);
                }
            });
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1112, java.lang.Float.valueOf(f9), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$4
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f21110) {
                    invoke(groupComponent, f21110.floatValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f21110) {
                    groupComponent.setPivotY(f21110);
                }
            });
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1112, java.lang.Float.valueOf(f11), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$5
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f21110) {
                    invoke(groupComponent, f21110.floatValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f21110) {
                    groupComponent.setScaleX(f21110);
                }
            });
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1112, java.lang.Float.valueOf(f12), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$6
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f21110) {
                    invoke(groupComponent, f21110.floatValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f21110) {
                    groupComponent.setScaleY(f21110);
                }
            });
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1112, java.lang.Float.valueOf(f13), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$7
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f21110) {
                    invoke(groupComponent, f21110.floatValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f21110) {
                    groupComponent.setTranslationX(f21110);
                }
            });
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1112, java.lang.Float.valueOf(f14), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$8
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.lang.Float f21110) {
                    invoke(groupComponent, f21110.floatValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, float f21110) {
                    groupComponent.setTranslationY(f21110);
                }
            });
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1112, emptyPath, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.GroupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode>, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$9
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                    invoke2(groupComponent, list3);
                    return kotlin.Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(androidx.compose.ui.graphics.vector.GroupComponent groupComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list3) {
                    groupComponent.setClipPathData(list3);
                }
            });
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1894406143, "C72@3070L9:VectorCompose.kt#huu6hf");
            function2.invoke(composerStartRestartGroup, java.lang.Integer.valueOf((i3 >> 27) & 14));
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            f15 = f14;
            f16 = f12;
            f17 = f8;
            f18 = f9;
            f19 = f13;
            list2 = emptyPath;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final java.lang.String str18 = str2;
            final float f21110 = f10;
            final float f21111 = f11;
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt.Group.4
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

                public final void invoke(androidx.compose.runtime.Composer composer2, int i20) {
                    androidx.compose.ui.graphics.vector.VectorComposeKt.Group(str18, f21110, f17, f18, f21111, f16, f19, f15, list2, function2, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: Path-9cdaXJ4, reason: not valid java name */
    public static final void m4120Path9cdaXJ4(final java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list, int i, java.lang.String str, androidx.compose.ui.graphics.Brush brush, float f, androidx.compose.ui.graphics.Brush brush2, float f2, float f3, int i2, int i3, float f4, float f5, float f6, float f7, androidx.compose.runtime.Composer composer, final int i4, final int i5, final int i6) {
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(-1478270750);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(Path)P(3,4:c#ui.graphics.PathFillType,2!4,10,7:c#ui.graphics.StrokeCap,8:c#ui.graphics.StrokeJoin!1,13)115@5068L876:VectorCompose.kt#huu6hf");
        final int defaultFillType = (i6 & 2) != 0 ? androidx.compose.ui.graphics.vector.VectorKt.getDefaultFillType() : i;
        final java.lang.String str2 = (i6 & 4) != 0 ? "" : str;
        final androidx.compose.ui.graphics.Brush brush3 = (i6 & 8) != 0 ? null : brush;
        float f8 = (i6 & 16) != 0 ? 1.0f : f;
        androidx.compose.ui.graphics.Brush brush4 = (i6 & 32) != 0 ? null : brush2;
        float f9 = (i6 & 64) != 0 ? 1.0f : f2;
        float f10 = (i6 & 128) != 0 ? 0.0f : f3;
        int defaultStrokeLineCap = (i6 & 256) != 0 ? androidx.compose.ui.graphics.vector.VectorKt.getDefaultStrokeLineCap() : i2;
        int defaultStrokeLineJoin = (i6 & 512) != 0 ? androidx.compose.ui.graphics.vector.VectorKt.getDefaultStrokeLineJoin() : i3;
        float f11 = (i6 & 1024) != 0 ? 4.0f : f4;
        float f12 = (i6 & 2048) != 0 ? 0.0f : f5;
        float f13 = (i6 & 4096) != 0 ? 1.0f : f6;
        float f14 = (i6 & 8192) != 0 ? 0.0f : f7;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1478270750, i4, i5, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
        }
        final androidx.compose.ui.graphics.vector.VectorComposeKt$Path$1 vectorComposeKt$Path$1 = new kotlin.jvm.functions.Function0<androidx.compose.ui.graphics.vector.PathComponent>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final androidx.compose.ui.graphics.vector.PathComponent invoke() {
                return new androidx.compose.ui.graphics.vector.PathComponent();
            }
        };
        composerStartRestartGroup.startReplaceableGroup(1886828752);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode):Composables.kt#9igjgp");
        if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.graphics.vector.VectorApplier)) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        composerStartRestartGroup.startNode();
        if (composerStartRestartGroup.getInserting()) {
            composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.graphics.vector.PathComponent>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path-9cdaXJ4$$inlined$ComposeNode$1
                {
                    super(0);
                }

                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.graphics.vector.PathComponent, java.lang.Object] */
                @Override // kotlin.jvm.functions.Function0
                public final androidx.compose.ui.graphics.vector.PathComponent invoke() {
                    return vectorComposeKt$Path$1.invoke();
                }
            });
        } else {
            composerStartRestartGroup.useNode();
        }
        androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, str2, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.PathComponent, java.lang.String, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.PathComponent pathComponent, java.lang.String str3) {
                invoke2(pathComponent, str3);
                return kotlin.Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(androidx.compose.ui.graphics.vector.PathComponent pathComponent, java.lang.String str3) {
                pathComponent.setName(str3);
            }
        });
        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, list, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.PathComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode>, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$2
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.PathComponent pathComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list2) {
                invoke2(pathComponent, list2);
                return kotlin.Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(androidx.compose.ui.graphics.vector.PathComponent pathComponent, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> list2) {
                pathComponent.setPathData(list2);
            }
        });
        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, androidx.compose.ui.graphics.PathFillType.m3749boximpl(defaultFillType), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.PathComponent, androidx.compose.ui.graphics.PathFillType, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$3
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.PathComponent pathComponent, androidx.compose.ui.graphics.PathFillType pathFillType) {
                m4122invokepweu1eQ(pathComponent, pathFillType.getValue());
                return kotlin.Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke-pweu1eQ, reason: not valid java name */
            public final void m4122invokepweu1eQ(androidx.compose.ui.graphics.vector.PathComponent pathComponent, int i7) {
                pathComponent.m4114setPathFillTypeoQ8Xj4U(i7);
            }
        });
        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, brush3, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.PathComponent, androidx.compose.ui.graphics.Brush, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$4
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.PathComponent pathComponent, androidx.compose.ui.graphics.Brush brush5) {
                invoke2(pathComponent, brush5);
                return kotlin.Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(androidx.compose.ui.graphics.vector.PathComponent pathComponent, androidx.compose.ui.graphics.Brush brush5) {
                pathComponent.setFill(brush5);
            }
        });
        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, java.lang.Float.valueOf(f8), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.PathComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$5
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.PathComponent pathComponent, java.lang.Float f15) {
                invoke(pathComponent, f15.floatValue());
                return kotlin.Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.graphics.vector.PathComponent pathComponent, float f15) {
                pathComponent.setFillAlpha(f15);
            }
        });
        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, brush4, new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.PathComponent, androidx.compose.ui.graphics.Brush, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$6
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.PathComponent pathComponent, androidx.compose.ui.graphics.Brush brush5) {
                invoke2(pathComponent, brush5);
                return kotlin.Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(androidx.compose.ui.graphics.vector.PathComponent pathComponent, androidx.compose.ui.graphics.Brush brush5) {
                pathComponent.setStroke(brush5);
            }
        });
        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, java.lang.Float.valueOf(f9), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.PathComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$7
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.PathComponent pathComponent, java.lang.Float f15) {
                invoke(pathComponent, f15.floatValue());
                return kotlin.Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.graphics.vector.PathComponent pathComponent, float f15) {
                pathComponent.setStrokeAlpha(f15);
            }
        });
        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, java.lang.Float.valueOf(f10), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.PathComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$8
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.PathComponent pathComponent, java.lang.Float f15) {
                invoke(pathComponent, f15.floatValue());
                return kotlin.Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.graphics.vector.PathComponent pathComponent, float f15) {
                pathComponent.setStrokeLineWidth(f15);
            }
        });
        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, androidx.compose.ui.graphics.StrokeJoin.m3829boximpl(defaultStrokeLineJoin), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.PathComponent, androidx.compose.ui.graphics.StrokeJoin, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$9
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.PathComponent pathComponent, androidx.compose.ui.graphics.StrokeJoin strokeJoin) {
                m4123invokekLtJ_vA(pathComponent, strokeJoin.getValue());
                return kotlin.Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke-kLtJ_vA, reason: not valid java name */
            public final void m4123invokekLtJ_vA(androidx.compose.ui.graphics.vector.PathComponent pathComponent, int i7) {
                pathComponent.m4116setStrokeLineJoinWw9F2mQ(i7);
            }
        });
        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, androidx.compose.ui.graphics.StrokeCap.m3819boximpl(defaultStrokeLineCap), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.PathComponent, androidx.compose.ui.graphics.StrokeCap, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$10
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.PathComponent pathComponent, androidx.compose.ui.graphics.StrokeCap strokeCap) {
                m4121invokeCSYIeUk(pathComponent, strokeCap.getValue());
                return kotlin.Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke-CSYIeUk, reason: not valid java name */
            public final void m4121invokeCSYIeUk(androidx.compose.ui.graphics.vector.PathComponent pathComponent, int i7) {
                pathComponent.m4115setStrokeLineCapBeK7IIE(i7);
            }
        });
        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, java.lang.Float.valueOf(f11), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.PathComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$11
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.PathComponent pathComponent, java.lang.Float f15) {
                invoke(pathComponent, f15.floatValue());
                return kotlin.Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.graphics.vector.PathComponent pathComponent, float f15) {
                pathComponent.setStrokeLineMiter(f15);
            }
        });
        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, java.lang.Float.valueOf(f12), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.PathComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$12
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.PathComponent pathComponent, java.lang.Float f15) {
                invoke(pathComponent, f15.floatValue());
                return kotlin.Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.graphics.vector.PathComponent pathComponent, float f15) {
                pathComponent.setTrimPathStart(f15);
            }
        });
        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, java.lang.Float.valueOf(f13), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.PathComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$13
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.PathComponent pathComponent, java.lang.Float f15) {
                invoke(pathComponent, f15.floatValue());
                return kotlin.Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.graphics.vector.PathComponent pathComponent, float f15) {
                pathComponent.setTrimPathEnd(f15);
            }
        });
        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, java.lang.Float.valueOf(f14), new kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.vector.PathComponent, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$14
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.vector.PathComponent pathComponent, java.lang.Float f15) {
                invoke(pathComponent, f15.floatValue());
                return kotlin.Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.graphics.vector.PathComponent pathComponent, float f15) {
                pathComponent.setTrimPathOffset(f15);
            }
        });
        composerStartRestartGroup.endNode();
        composerStartRestartGroup.endReplaceableGroup();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final float f15 = f8;
            final androidx.compose.ui.graphics.Brush brush5 = brush4;
            final float f16 = f9;
            final float f17 = f10;
            final int i7 = defaultStrokeLineCap;
            final int i8 = defaultStrokeLineJoin;
            final float f18 = f11;
            final float f19 = f12;
            final float f20 = f13;
            final float f21 = f14;
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$3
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

                public final void invoke(androidx.compose.runtime.Composer composer2, int i9) {
                    androidx.compose.ui.graphics.vector.VectorComposeKt.m4120Path9cdaXJ4(list, defaultFillType, str2, brush3, f15, brush5, f16, f17, i7, i8, f18, f19, f20, f21, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i4 | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i5), i6);
                }
            });
        }
    }
}
