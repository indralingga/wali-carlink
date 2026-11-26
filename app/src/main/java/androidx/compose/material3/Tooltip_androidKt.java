package androidx.compose.material3;

/* JADX INFO: compiled from: Tooltip.android.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000X\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aq\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\u00010\u0010¢\u0006\u0002\b\u0011H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a@\u0010\u0014\u001a\u00020\u0015*\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0003ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001f"}, d2 = {"PlainTooltip", "", "Landroidx/compose/material3/CaretScope;", "modifier", "Landroidx/compose/ui/Modifier;", "caretProperties", "Landroidx/compose/material3/CaretProperties;", "shape", "Landroidx/compose/ui/graphics/Shape;", "contentColor", "Landroidx/compose/ui/graphics/Color;", "containerColor", "tonalElevation", "Landroidx/compose/ui/unit/Dp;", "shadowElevation", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "PlainTooltip-Fg7CxbU", "(Landroidx/compose/material3/CaretScope;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/CaretProperties;Landroidx/compose/ui/graphics/Shape;JJFFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "drawCaretWithPath", "Landroidx/compose/ui/draw/DrawResult;", "Landroidx/compose/ui/draw/CacheDrawScope;", "density", "Landroidx/compose/ui/unit/Density;", "configuration", "Landroid/content/res/Configuration;", "anchorLayoutCoordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "drawCaretWithPath-Bx497Mc", "(Landroidx/compose/ui/draw/CacheDrawScope;Landroidx/compose/ui/unit/Density;Landroid/content/res/Configuration;JLandroidx/compose/material3/CaretProperties;Landroidx/compose/ui/layout/LayoutCoordinates;)Landroidx/compose/ui/draw/DrawResult;", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class Tooltip_androidKt {
    /* JADX WARN: Code duplicated, block: B:101:0x011d  */
    /* JADX WARN: Code duplicated, block: B:105:0x0130  */
    /* JADX WARN: Code duplicated, block: B:107:0x013a  */
    /* JADX WARN: Code duplicated, block: B:121:0x0168 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:122:0x016a  */
    /* JADX WARN: Code duplicated, block: B:123:0x016f  */
    /* JADX WARN: Code duplicated, block: B:125:0x0173  */
    /* JADX WARN: Code duplicated, block: B:126:0x0175  */
    /* JADX WARN: Code duplicated, block: B:129:0x017c  */
    /* JADX WARN: Code duplicated, block: B:130:0x0185  */
    /* JADX WARN: Code duplicated, block: B:133:0x018a  */
    /* JADX WARN: Code duplicated, block: B:136:0x0196  */
    /* JADX WARN: Code duplicated, block: B:139:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:140:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:142:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:143:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:147:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:150:0x01da  */
    /* JADX WARN: Code duplicated, block: B:152:0x022e  */
    /* JADX WARN: Code duplicated, block: B:154:0x0234  */
    /* JADX WARN: Code duplicated, block: B:160:0x0242  */
    /* JADX WARN: Code duplicated, block: B:161:0x0245  */
    /* JADX WARN: Code duplicated, block: B:164:0x024f  */
    /* JADX WARN: Code duplicated, block: B:166:0x0257  */
    /* JADX WARN: Code duplicated, block: B:168:0x027a  */
    /* JADX WARN: Code duplicated, block: B:171:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:175:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:177:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0057  */
    /* JADX WARN: Code duplicated, block: B:30:0x005a  */
    /* JADX WARN: Code duplicated, block: B:32:0x005e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0066  */
    /* JADX WARN: Code duplicated, block: B:35:0x0069  */
    /* JADX WARN: Code duplicated, block: B:40:0x0073  */
    /* JADX WARN: Code duplicated, block: B:42:0x0077  */
    /* JADX WARN: Code duplicated, block: B:44:0x007f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0082  */
    /* JADX WARN: Code duplicated, block: B:48:0x0088  */
    /* JADX WARN: Code duplicated, block: B:51:0x008e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0094  */
    /* JADX WARN: Code duplicated, block: B:56:0x009d  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00af  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:91:0x0101  */
    /* JADX WARN: Code duplicated, block: B:92:0x0104  */
    /* JADX WARN: Code duplicated, block: B:94:0x0108  */
    /* JADX WARN: Code duplicated, block: B:96:0x010e  */
    /* JADX WARN: Code duplicated, block: B:97:0x0111  */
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
    /* JADX INFO: renamed from: PlainTooltip-Fg7CxbU, reason: not valid java name */
    public static final void m2334PlainTooltipFg7CxbU(final androidx.compose.material3.CaretScope caretScope, androidx.compose.ui.Modifier modifier, androidx.compose.material3.CaretProperties caretProperties, androidx.compose.ui.graphics.Shape shape, long j, long j2, float f, float f2, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function2, androidx.compose.runtime.Composer composer, final int i, final int i2) {
        int i3;
        int i4;
        int i5;
        androidx.compose.ui.graphics.Shape shape2;
        long plainTooltipContentColor;
        final long plainTooltipContainerColor;
        int i6;
        float f3;
        int i7;
        int i8;
        int i9;
        int i10;
        androidx.compose.ui.Modifier.Companion companion;
        androidx.compose.material3.CaretProperties caretProperties2;
        androidx.compose.ui.graphics.Shape plainTooltipContainerShape;
        float fM5795constructorimpl;
        float fM5795constructorimpl2;
        long j3;
        int i11;
        float f4;
        final long j4;
        androidx.compose.ui.Modifier modifierThen;
        androidx.compose.ui.Modifier modifier2;
        final long j5;
        final androidx.compose.ui.unit.Density density;
        final android.content.res.Configuration configuration;
        boolean z;
        boolean z2;
        java.lang.Object objRememberedValue;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        int i12;
        int i13;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(419109811);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(PlainTooltip)P(4!1,6,3:c#ui.graphics.Color,1:c#ui.graphics.Color,7:c#ui.unit.Dp,5:c#ui.unit.Dp)184@7877L26,184@7947L24,184@8017L26,83@3344L784:Tooltip.android.kt#uh7d8r");
        if ((Integer.MIN_VALUE & i2) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? composerStartRestartGroup.changed(caretScope) : composerStartRestartGroup.changedInstance(caretScope) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i14 = i2 & 1;
        if (i14 == 0) {
            if ((i & 48) == 0) {
                i3 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
            }
            i4 = i2 & 2;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    if (composerStartRestartGroup.changed(caretProperties)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                if ((i & 3072) == 0) {
                    if ((i2 & 4) == 0) {
                        shape2 = shape;
                        int i15 = composerStartRestartGroup.changed(shape2) ? 2048 : 1024;
                        i3 |= i15;
                    } else {
                        shape2 = shape;
                    }
                    i3 |= i15;
                } else {
                    shape2 = shape;
                }
                if ((i & 24576) == 0) {
                    plainTooltipContentColor = j;
                    if ((i2 & 8) == 0 || !composerStartRestartGroup.changed(plainTooltipContentColor)) {
                        i13 = 8192;
                    } else {
                        i13 = 16384;
                    }
                    i3 |= i13;
                } else {
                    plainTooltipContentColor = j;
                }
                if ((i & androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    plainTooltipContainerColor = j2;
                    if ((i2 & 16) == 0 || !composerStartRestartGroup.changed(plainTooltipContainerColor)) {
                        i12 = 65536;
                    } else {
                        i12 = 131072;
                    }
                    i3 |= i12;
                } else {
                    plainTooltipContainerColor = j2;
                }
                i6 = i2 & 32;
                if (i6 != 0) {
                    i3 |= 1572864;
                    f3 = f;
                } else {
                    f3 = f;
                    if ((i & 1572864) == 0) {
                        if (composerStartRestartGroup.changed(f3)) {
                            i7 = 1048576;
                        } else {
                            i7 = 524288;
                        }
                        i3 |= i7;
                    }
                }
                i8 = i2 & 64;
                if (i8 != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(f2)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                    i3 |= i9;
                }
                if ((i2 & 128) != 0) {
                    i3 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i10 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                    } else {
                        i10 = 33554432;
                    }
                    i3 |= i10;
                }
                if ((38347923 & i3) == 38347922 || !composerStartRestartGroup.getSkipping()) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                        if (i14 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i4 != 0) {
                            caretProperties2 = null;
                        } else {
                            caretProperties2 = caretProperties;
                        }
                        if ((i2 & 4) != 0) {
                            plainTooltipContainerShape = androidx.compose.material3.TooltipDefaults.INSTANCE.getPlainTooltipContainerShape(composerStartRestartGroup, 6);
                            i3 &= -7169;
                        } else {
                            plainTooltipContainerShape = shape2;
                        }
                        if ((i2 & 8) != 0) {
                            plainTooltipContentColor = androidx.compose.material3.TooltipDefaults.INSTANCE.getPlainTooltipContentColor(composerStartRestartGroup, 6);
                            i3 &= -57345;
                        }
                        if ((i2 & 16) != 0) {
                            plainTooltipContainerColor = androidx.compose.material3.TooltipDefaults.INSTANCE.getPlainTooltipContainerColor(composerStartRestartGroup, 6);
                            i3 &= -458753;
                        }
                        if (i6 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f3;
                        }
                        if (i8 != 0) {
                            fM5795constructorimpl2 = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl2 = f2;
                        }
                        j3 = plainTooltipContentColor;
                        i11 = i3;
                        f4 = fM5795constructorimpl;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        if ((i2 & 4) != 0) {
                            i3 &= -7169;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -57345;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -458753;
                        }
                        companion = modifier;
                        caretProperties2 = caretProperties;
                        fM5795constructorimpl2 = f2;
                        plainTooltipContainerShape = shape2;
                        j3 = plainTooltipContentColor;
                        i11 = i3;
                        f4 = f3;
                    }
                    j4 = plainTooltipContainerColor;
                    final long j6 = j3;
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(419109811, i11, -1, "androidx.compose.material3.PlainTooltip (Tooltip.android.kt:67)");
                    }
                    composerStartRestartGroup.startReplaceableGroup(2067440203);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "70@2893L7,71@2952L7,72@2991L308");
                    if (caretProperties2 != null) {
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume = composerStartRestartGroup.consume(localDensity);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        density = (androidx.compose.ui.unit.Density) objConsume;
                        androidx.compose.runtime.ProvidableCompositionLocal<android.content.res.Configuration> localConfiguration = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalConfiguration();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume2 = composerStartRestartGroup.consume(localConfiguration);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        configuration = (android.content.res.Configuration) objConsume2;
                        androidx.compose.ui.Modifier.Companion companion2 = androidx.compose.ui.Modifier.INSTANCE;
                        composerStartRestartGroup.startReplaceableGroup(2067440371);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Tooltip.android.kt#9igjgp");
                        boolean zChanged = ((((i11 & 458752) ^ androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) <= 131072 && composerStartRestartGroup.changed(j4)) || (i11 & androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 131072) | composerStartRestartGroup.changed(density) | composerStartRestartGroup.changedInstance(configuration);
                        if ((i11 & 896) == 256) {
                            z = true;
                        } else {
                            z = false;
                        }
                        z2 = zChanged | z;
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z2 || objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            final androidx.compose.material3.CaretProperties caretProperties3 = caretProperties2;
                            objRememberedValue = (kotlin.jvm.functions.Function2) new kotlin.jvm.functions.Function2<androidx.compose.ui.draw.CacheDrawScope, androidx.compose.ui.layout.LayoutCoordinates, androidx.compose.ui.draw.DrawResult>() { // from class: androidx.compose.material3.Tooltip_androidKt$PlainTooltip$customModifier$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final androidx.compose.ui.draw.DrawResult invoke(androidx.compose.ui.draw.CacheDrawScope cacheDrawScope, androidx.compose.ui.layout.LayoutCoordinates layoutCoordinates) {
                                    return androidx.compose.material3.Tooltip_androidKt.m2336drawCaretWithPathBx497Mc(cacheDrawScope, density, configuration, j4, caretProperties3, layoutCoordinates);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        modifierThen = caretScope.drawCaret(companion2, (kotlin.jvm.functions.Function2) objRememberedValue).then(companion);
                    } else {
                        modifierThen = companion;
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    int i16 = i11 >> 6;
                    androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(modifierThen, plainTooltipContainerShape, j4, 0L, f4, fM5795constructorimpl2, null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -705895688, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.Tooltip_androidKt$PlainTooltip$1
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
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C90@3542L580:Tooltip.android.kt#uh7d8r");
                            if ((i17 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-705895688, i17, -1, "androidx.compose.material3.PlainTooltip.<anonymous> (Tooltip.android.kt:90)");
                            }
                            androidx.compose.ui.Modifier modifierPadding = androidx.compose.foundation.layout.PaddingKt.padding(androidx.compose.foundation.layout.SizeKt.m679sizeInqDBjuR0$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.getTooltipMinWidth(), androidx.compose.material3.TooltipKt.getTooltipMinHeight(), androidx.compose.material3.TooltipKt.getPlainTooltipMaxWidth(), 0.0f, 8, null), androidx.compose.material3.TooltipKt.getPlainTooltipContentPadding());
                            long j7 = j6;
                            kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3 = function2;
                            composer2.startReplaceableGroup(733328855);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                            composer2.startReplaceableGroup(-1323940314);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierPadding);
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
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 64550122, "C99@3858L10,101@3931L181:Tooltip.android.kt#uh7d8r");
                            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(j7)), androidx.compose.material3.TextKt.getLocalTextStyle().provides(androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.PlainTooltipTokens.INSTANCE.getSupportingTextFont()))}, function3, composer2, 0);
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
                    }), composerStartRestartGroup, (i16 & 112) | 12582912 | ((i11 >> 9) & 896) | (57344 & i16) | (i16 & 458752), 72);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier2 = companion;
                    j5 = j6;
                    plainTooltipContainerColor = j4;
                    f3 = f4;
                    shape2 = plainTooltipContainerShape;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    modifier2 = modifier;
                    caretProperties2 = caretProperties;
                    fM5795constructorimpl2 = f2;
                    j5 = plainTooltipContentColor;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final androidx.compose.ui.Modifier modifier3 = modifier2;
                    final androidx.compose.material3.CaretProperties caretProperties4 = caretProperties2;
                    final androidx.compose.ui.graphics.Shape shape3 = shape2;
                    final float f5 = f3;
                    final float f6 = fM5795constructorimpl2;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.Tooltip_androidKt$PlainTooltip$2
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
                            androidx.compose.material3.Tooltip_androidKt.m2334PlainTooltipFg7CxbU(caretScope, modifier3, caretProperties4, shape3, j5, plainTooltipContainerColor, f5, f6, function2, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 384;
            if ((i & 3072) == 0) {
                if ((i2 & 4) == 0) {
                    shape2 = shape;
                    if (composerStartRestartGroup.changed(shape2)) {
                    }
                    i3 |= i15;
                } else {
                    shape2 = shape;
                }
                i3 |= i15;
            } else {
                shape2 = shape;
            }
            if ((i & 24576) == 0) {
                plainTooltipContentColor = j;
                if ((i2 & 8) == 0) {
                    i13 = 8192;
                } else {
                    i13 = 8192;
                }
                i3 |= i13;
            } else {
                plainTooltipContentColor = j;
            }
            if ((i & androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                plainTooltipContainerColor = j2;
                if ((i2 & 16) == 0) {
                    i12 = 65536;
                } else {
                    i12 = 65536;
                }
                i3 |= i12;
            } else {
                plainTooltipContainerColor = j2;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                i3 |= 1572864;
                f3 = f;
            } else {
                f3 = f;
                if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(f3)) {
                        i7 = 1048576;
                    } else {
                        i7 = 524288;
                    }
                    i3 |= i7;
                }
            }
            i8 = i2 & 64;
            if (i8 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changed(f2)) {
                    i9 = 8388608;
                } else {
                    i9 = 4194304;
                }
                i3 |= i9;
            }
            if ((i2 & 128) != 0) {
                i3 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i10 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                } else {
                    i10 = 33554432;
                }
                i3 |= i10;
            }
            if ((38347923 & i3) == 38347922) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i14 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i4 != 0) {
                        caretProperties2 = null;
                    } else {
                        caretProperties2 = caretProperties;
                    }
                    if ((i2 & 4) != 0) {
                        plainTooltipContainerShape = androidx.compose.material3.TooltipDefaults.INSTANCE.getPlainTooltipContainerShape(composerStartRestartGroup, 6);
                        i3 &= -7169;
                    } else {
                        plainTooltipContainerShape = shape2;
                    }
                    if ((i2 & 8) != 0) {
                        plainTooltipContentColor = androidx.compose.material3.TooltipDefaults.INSTANCE.getPlainTooltipContentColor(composerStartRestartGroup, 6);
                        i3 &= -57345;
                    }
                    if ((i2 & 16) != 0) {
                        plainTooltipContainerColor = androidx.compose.material3.TooltipDefaults.INSTANCE.getPlainTooltipContainerColor(composerStartRestartGroup, 6);
                        i3 &= -458753;
                    }
                    if (i6 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f3;
                    }
                    if (i8 != 0) {
                        fM5795constructorimpl2 = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl2 = f2;
                    }
                    j3 = plainTooltipContentColor;
                    i11 = i3;
                    f4 = fM5795constructorimpl;
                } else {
                    if (i14 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i4 != 0) {
                        caretProperties2 = null;
                    } else {
                        caretProperties2 = caretProperties;
                    }
                    if ((i2 & 4) != 0) {
                        plainTooltipContainerShape = androidx.compose.material3.TooltipDefaults.INSTANCE.getPlainTooltipContainerShape(composerStartRestartGroup, 6);
                        i3 &= -7169;
                    } else {
                        plainTooltipContainerShape = shape2;
                    }
                    if ((i2 & 8) != 0) {
                        plainTooltipContentColor = androidx.compose.material3.TooltipDefaults.INSTANCE.getPlainTooltipContentColor(composerStartRestartGroup, 6);
                        i3 &= -57345;
                    }
                    if ((i2 & 16) != 0) {
                        plainTooltipContainerColor = androidx.compose.material3.TooltipDefaults.INSTANCE.getPlainTooltipContainerColor(composerStartRestartGroup, 6);
                        i3 &= -458753;
                    }
                    if (i6 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f3;
                    }
                    if (i8 != 0) {
                        fM5795constructorimpl2 = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl2 = f2;
                    }
                    j3 = plainTooltipContentColor;
                    i11 = i3;
                    f4 = fM5795constructorimpl;
                }
                j4 = plainTooltipContainerColor;
                final long j7 = j3;
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(419109811, i11, -1, "androidx.compose.material3.PlainTooltip (Tooltip.android.kt:67)");
                }
                composerStartRestartGroup.startReplaceableGroup(2067440203);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "70@2893L7,71@2952L7,72@2991L308");
                if (caretProperties2 != null) {
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity2 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume3 = composerStartRestartGroup.consume(localDensity2);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    density = (androidx.compose.ui.unit.Density) objConsume3;
                    androidx.compose.runtime.ProvidableCompositionLocal<android.content.res.Configuration> localConfiguration2 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalConfiguration();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume4 = composerStartRestartGroup.consume(localConfiguration2);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    configuration = (android.content.res.Configuration) objConsume4;
                    androidx.compose.ui.Modifier.Companion companion3 = androidx.compose.ui.Modifier.INSTANCE;
                    composerStartRestartGroup.startReplaceableGroup(2067440371);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Tooltip.android.kt#9igjgp");
                    boolean zChanged2 = ((((i11 & 458752) ^ androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) <= 131072 && composerStartRestartGroup.changed(j4)) || (i11 & androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 131072) | composerStartRestartGroup.changed(density) | composerStartRestartGroup.changedInstance(configuration);
                    if ((i11 & 896) == 256) {
                        z = true;
                    } else {
                        z = false;
                    }
                    z2 = zChanged2 | z;
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z2) {
                        final androidx.compose.material3.CaretProperties caretProperties5 = caretProperties2;
                        objRememberedValue = (kotlin.jvm.functions.Function2) new kotlin.jvm.functions.Function2<androidx.compose.ui.draw.CacheDrawScope, androidx.compose.ui.layout.LayoutCoordinates, androidx.compose.ui.draw.DrawResult>() { // from class: androidx.compose.material3.Tooltip_androidKt$PlainTooltip$customModifier$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final androidx.compose.ui.draw.DrawResult invoke(androidx.compose.ui.draw.CacheDrawScope cacheDrawScope, androidx.compose.ui.layout.LayoutCoordinates layoutCoordinates) {
                                return androidx.compose.material3.Tooltip_androidKt.m2336drawCaretWithPathBx497Mc(cacheDrawScope, density, configuration, j4, caretProperties5, layoutCoordinates);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        final androidx.compose.material3.CaretProperties caretProperties6 = caretProperties2;
                        objRememberedValue = (kotlin.jvm.functions.Function2) new kotlin.jvm.functions.Function2<androidx.compose.ui.draw.CacheDrawScope, androidx.compose.ui.layout.LayoutCoordinates, androidx.compose.ui.draw.DrawResult>() { // from class: androidx.compose.material3.Tooltip_androidKt$PlainTooltip$customModifier$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final androidx.compose.ui.draw.DrawResult invoke(androidx.compose.ui.draw.CacheDrawScope cacheDrawScope, androidx.compose.ui.layout.LayoutCoordinates layoutCoordinates) {
                                return androidx.compose.material3.Tooltip_androidKt.m2336drawCaretWithPathBx497Mc(cacheDrawScope, density, configuration, j4, caretProperties6, layoutCoordinates);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    modifierThen = caretScope.drawCaret(companion3, (kotlin.jvm.functions.Function2) objRememberedValue).then(companion);
                } else {
                    modifierThen = companion;
                }
                composerStartRestartGroup.endReplaceableGroup();
                int i17 = i11 >> 6;
                androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(modifierThen, plainTooltipContainerShape, j4, 0L, f4, fM5795constructorimpl2, null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -705895688, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.Tooltip_androidKt$PlainTooltip$1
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
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C90@3542L580:Tooltip.android.kt#uh7d8r");
                        if ((i18 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-705895688, i18, -1, "androidx.compose.material3.PlainTooltip.<anonymous> (Tooltip.android.kt:90)");
                        }
                        androidx.compose.ui.Modifier modifierPadding = androidx.compose.foundation.layout.PaddingKt.padding(androidx.compose.foundation.layout.SizeKt.m679sizeInqDBjuR0$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.getTooltipMinWidth(), androidx.compose.material3.TooltipKt.getTooltipMinHeight(), androidx.compose.material3.TooltipKt.getPlainTooltipMaxWidth(), 0.0f, 8, null), androidx.compose.material3.TooltipKt.getPlainTooltipContentPadding());
                        long j8 = j7;
                        kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3 = function2;
                        composer2.startReplaceableGroup(733328855);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                        androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                        composer2.startReplaceableGroup(-1323940314);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                        kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                        kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierPadding);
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
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 64550122, "C99@3858L10,101@3931L181:Tooltip.android.kt#uh7d8r");
                        androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(j8)), androidx.compose.material3.TextKt.getLocalTextStyle().provides(androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.PlainTooltipTokens.INSTANCE.getSupportingTextFont()))}, function3, composer2, 0);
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
                }), composerStartRestartGroup, (i17 & 112) | 12582912 | ((i11 >> 9) & 896) | (57344 & i17) | (i17 & 458752), 72);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier2 = companion;
                j5 = j7;
                plainTooltipContainerColor = j4;
                f3 = f4;
                shape2 = plainTooltipContainerShape;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i14 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i4 != 0) {
                        caretProperties2 = null;
                    } else {
                        caretProperties2 = caretProperties;
                    }
                    if ((i2 & 4) != 0) {
                        plainTooltipContainerShape = androidx.compose.material3.TooltipDefaults.INSTANCE.getPlainTooltipContainerShape(composerStartRestartGroup, 6);
                        i3 &= -7169;
                    } else {
                        plainTooltipContainerShape = shape2;
                    }
                    if ((i2 & 8) != 0) {
                        plainTooltipContentColor = androidx.compose.material3.TooltipDefaults.INSTANCE.getPlainTooltipContentColor(composerStartRestartGroup, 6);
                        i3 &= -57345;
                    }
                    if ((i2 & 16) != 0) {
                        plainTooltipContainerColor = androidx.compose.material3.TooltipDefaults.INSTANCE.getPlainTooltipContainerColor(composerStartRestartGroup, 6);
                        i3 &= -458753;
                    }
                    if (i6 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f3;
                    }
                    if (i8 != 0) {
                        fM5795constructorimpl2 = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl2 = f2;
                    }
                    j3 = plainTooltipContentColor;
                    i11 = i3;
                    f4 = fM5795constructorimpl;
                } else {
                    if (i14 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i4 != 0) {
                        caretProperties2 = null;
                    } else {
                        caretProperties2 = caretProperties;
                    }
                    if ((i2 & 4) != 0) {
                        plainTooltipContainerShape = androidx.compose.material3.TooltipDefaults.INSTANCE.getPlainTooltipContainerShape(composerStartRestartGroup, 6);
                        i3 &= -7169;
                    } else {
                        plainTooltipContainerShape = shape2;
                    }
                    if ((i2 & 8) != 0) {
                        plainTooltipContentColor = androidx.compose.material3.TooltipDefaults.INSTANCE.getPlainTooltipContentColor(composerStartRestartGroup, 6);
                        i3 &= -57345;
                    }
                    if ((i2 & 16) != 0) {
                        plainTooltipContainerColor = androidx.compose.material3.TooltipDefaults.INSTANCE.getPlainTooltipContainerColor(composerStartRestartGroup, 6);
                        i3 &= -458753;
                    }
                    if (i6 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f3;
                    }
                    if (i8 != 0) {
                        fM5795constructorimpl2 = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl2 = f2;
                    }
                    j3 = plainTooltipContentColor;
                    i11 = i3;
                    f4 = fM5795constructorimpl;
                }
                j4 = plainTooltipContainerColor;
                final long j8 = j3;
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(419109811, i11, -1, "androidx.compose.material3.PlainTooltip (Tooltip.android.kt:67)");
                }
                composerStartRestartGroup.startReplaceableGroup(2067440203);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "70@2893L7,71@2952L7,72@2991L308");
                if (caretProperties2 != null) {
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity3 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume5 = composerStartRestartGroup.consume(localDensity3);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    density = (androidx.compose.ui.unit.Density) objConsume5;
                    androidx.compose.runtime.ProvidableCompositionLocal<android.content.res.Configuration> localConfiguration3 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalConfiguration();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume6 = composerStartRestartGroup.consume(localConfiguration3);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    configuration = (android.content.res.Configuration) objConsume6;
                    androidx.compose.ui.Modifier.Companion companion4 = androidx.compose.ui.Modifier.INSTANCE;
                    composerStartRestartGroup.startReplaceableGroup(2067440371);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Tooltip.android.kt#9igjgp");
                    boolean zChanged3 = ((((i11 & 458752) ^ androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) <= 131072 && composerStartRestartGroup.changed(j4)) || (i11 & androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 131072) | composerStartRestartGroup.changed(density) | composerStartRestartGroup.changedInstance(configuration);
                    if ((i11 & 896) == 256) {
                        z = true;
                    } else {
                        z = false;
                    }
                    z2 = zChanged3 | z;
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z2) {
                        final androidx.compose.material3.CaretProperties caretProperties7 = caretProperties2;
                        objRememberedValue = (kotlin.jvm.functions.Function2) new kotlin.jvm.functions.Function2<androidx.compose.ui.draw.CacheDrawScope, androidx.compose.ui.layout.LayoutCoordinates, androidx.compose.ui.draw.DrawResult>() { // from class: androidx.compose.material3.Tooltip_androidKt$PlainTooltip$customModifier$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final androidx.compose.ui.draw.DrawResult invoke(androidx.compose.ui.draw.CacheDrawScope cacheDrawScope, androidx.compose.ui.layout.LayoutCoordinates layoutCoordinates) {
                                return androidx.compose.material3.Tooltip_androidKt.m2336drawCaretWithPathBx497Mc(cacheDrawScope, density, configuration, j4, caretProperties7, layoutCoordinates);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        final androidx.compose.material3.CaretProperties caretProperties8 = caretProperties2;
                        objRememberedValue = (kotlin.jvm.functions.Function2) new kotlin.jvm.functions.Function2<androidx.compose.ui.draw.CacheDrawScope, androidx.compose.ui.layout.LayoutCoordinates, androidx.compose.ui.draw.DrawResult>() { // from class: androidx.compose.material3.Tooltip_androidKt$PlainTooltip$customModifier$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final androidx.compose.ui.draw.DrawResult invoke(androidx.compose.ui.draw.CacheDrawScope cacheDrawScope, androidx.compose.ui.layout.LayoutCoordinates layoutCoordinates) {
                                return androidx.compose.material3.Tooltip_androidKt.m2336drawCaretWithPathBx497Mc(cacheDrawScope, density, configuration, j4, caretProperties8, layoutCoordinates);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    modifierThen = caretScope.drawCaret(companion4, (kotlin.jvm.functions.Function2) objRememberedValue).then(companion);
                } else {
                    modifierThen = companion;
                }
                composerStartRestartGroup.endReplaceableGroup();
                int i18 = i11 >> 6;
                androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(modifierThen, plainTooltipContainerShape, j4, 0L, f4, fM5795constructorimpl2, null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -705895688, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.Tooltip_androidKt$PlainTooltip$1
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
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C90@3542L580:Tooltip.android.kt#uh7d8r");
                        if ((i19 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-705895688, i19, -1, "androidx.compose.material3.PlainTooltip.<anonymous> (Tooltip.android.kt:90)");
                        }
                        androidx.compose.ui.Modifier modifierPadding = androidx.compose.foundation.layout.PaddingKt.padding(androidx.compose.foundation.layout.SizeKt.m679sizeInqDBjuR0$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.getTooltipMinWidth(), androidx.compose.material3.TooltipKt.getTooltipMinHeight(), androidx.compose.material3.TooltipKt.getPlainTooltipMaxWidth(), 0.0f, 8, null), androidx.compose.material3.TooltipKt.getPlainTooltipContentPadding());
                        long j9 = j8;
                        kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3 = function2;
                        composer2.startReplaceableGroup(733328855);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                        androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                        composer2.startReplaceableGroup(-1323940314);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                        kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                        kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierPadding);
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
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 64550122, "C99@3858L10,101@3931L181:Tooltip.android.kt#uh7d8r");
                        androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(j9)), androidx.compose.material3.TextKt.getLocalTextStyle().provides(androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.PlainTooltipTokens.INSTANCE.getSupportingTextFont()))}, function3, composer2, 0);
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
                }), composerStartRestartGroup, (i18 & 112) | 12582912 | ((i11 >> 9) & 896) | (57344 & i18) | (i18 & 458752), 72);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier2 = companion;
                j5 = j8;
                plainTooltipContainerColor = j4;
                f3 = f4;
                shape2 = plainTooltipContainerShape;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier4 = modifier2;
                final androidx.compose.material3.CaretProperties caretProperties9 = caretProperties2;
                final androidx.compose.ui.graphics.Shape shape4 = shape2;
                final float f7 = f3;
                final float f8 = fM5795constructorimpl2;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.Tooltip_androidKt$PlainTooltip$2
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
                        androidx.compose.material3.Tooltip_androidKt.m2334PlainTooltipFg7CxbU(caretScope, modifier4, caretProperties9, shape4, j5, plainTooltipContainerColor, f7, f8, function2, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 48;
        i4 = i2 & 2;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                if (composerStartRestartGroup.changed(caretProperties)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            if ((i & 3072) == 0) {
                if ((i2 & 4) == 0) {
                    shape2 = shape;
                    if (composerStartRestartGroup.changed(shape2)) {
                    }
                    i3 |= i15;
                } else {
                    shape2 = shape;
                }
                i3 |= i15;
            } else {
                shape2 = shape;
            }
            if ((i & 24576) == 0) {
                plainTooltipContentColor = j;
                if ((i2 & 8) == 0) {
                    i13 = 8192;
                } else {
                    i13 = 8192;
                }
                i3 |= i13;
            } else {
                plainTooltipContentColor = j;
            }
            if ((i & androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                plainTooltipContainerColor = j2;
                if ((i2 & 16) == 0) {
                    i12 = 65536;
                } else {
                    i12 = 65536;
                }
                i3 |= i12;
            } else {
                plainTooltipContainerColor = j2;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                i3 |= 1572864;
                f3 = f;
            } else {
                f3 = f;
                if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(f3)) {
                        i7 = 1048576;
                    } else {
                        i7 = 524288;
                    }
                    i3 |= i7;
                }
            }
            i8 = i2 & 64;
            if (i8 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changed(f2)) {
                    i9 = 8388608;
                } else {
                    i9 = 4194304;
                }
                i3 |= i9;
            }
            if ((i2 & 128) != 0) {
                i3 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i10 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                } else {
                    i10 = 33554432;
                }
                i3 |= i10;
            }
            if ((38347923 & i3) == 38347922) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i14 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i4 != 0) {
                        caretProperties2 = null;
                    } else {
                        caretProperties2 = caretProperties;
                    }
                    if ((i2 & 4) != 0) {
                        plainTooltipContainerShape = androidx.compose.material3.TooltipDefaults.INSTANCE.getPlainTooltipContainerShape(composerStartRestartGroup, 6);
                        i3 &= -7169;
                    } else {
                        plainTooltipContainerShape = shape2;
                    }
                    if ((i2 & 8) != 0) {
                        plainTooltipContentColor = androidx.compose.material3.TooltipDefaults.INSTANCE.getPlainTooltipContentColor(composerStartRestartGroup, 6);
                        i3 &= -57345;
                    }
                    if ((i2 & 16) != 0) {
                        plainTooltipContainerColor = androidx.compose.material3.TooltipDefaults.INSTANCE.getPlainTooltipContainerColor(composerStartRestartGroup, 6);
                        i3 &= -458753;
                    }
                    if (i6 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f3;
                    }
                    if (i8 != 0) {
                        fM5795constructorimpl2 = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl2 = f2;
                    }
                    j3 = plainTooltipContentColor;
                    i11 = i3;
                    f4 = fM5795constructorimpl;
                } else {
                    if (i14 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i4 != 0) {
                        caretProperties2 = null;
                    } else {
                        caretProperties2 = caretProperties;
                    }
                    if ((i2 & 4) != 0) {
                        plainTooltipContainerShape = androidx.compose.material3.TooltipDefaults.INSTANCE.getPlainTooltipContainerShape(composerStartRestartGroup, 6);
                        i3 &= -7169;
                    } else {
                        plainTooltipContainerShape = shape2;
                    }
                    if ((i2 & 8) != 0) {
                        plainTooltipContentColor = androidx.compose.material3.TooltipDefaults.INSTANCE.getPlainTooltipContentColor(composerStartRestartGroup, 6);
                        i3 &= -57345;
                    }
                    if ((i2 & 16) != 0) {
                        plainTooltipContainerColor = androidx.compose.material3.TooltipDefaults.INSTANCE.getPlainTooltipContainerColor(composerStartRestartGroup, 6);
                        i3 &= -458753;
                    }
                    if (i6 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f3;
                    }
                    if (i8 != 0) {
                        fM5795constructorimpl2 = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl2 = f2;
                    }
                    j3 = plainTooltipContentColor;
                    i11 = i3;
                    f4 = fM5795constructorimpl;
                }
                j4 = plainTooltipContainerColor;
                final long j9 = j3;
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(419109811, i11, -1, "androidx.compose.material3.PlainTooltip (Tooltip.android.kt:67)");
                }
                composerStartRestartGroup.startReplaceableGroup(2067440203);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "70@2893L7,71@2952L7,72@2991L308");
                if (caretProperties2 != null) {
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity4 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume7 = composerStartRestartGroup.consume(localDensity4);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    density = (androidx.compose.ui.unit.Density) objConsume7;
                    androidx.compose.runtime.ProvidableCompositionLocal<android.content.res.Configuration> localConfiguration4 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalConfiguration();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume8 = composerStartRestartGroup.consume(localConfiguration4);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    configuration = (android.content.res.Configuration) objConsume8;
                    androidx.compose.ui.Modifier.Companion companion5 = androidx.compose.ui.Modifier.INSTANCE;
                    composerStartRestartGroup.startReplaceableGroup(2067440371);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Tooltip.android.kt#9igjgp");
                    boolean zChanged4 = ((((i11 & 458752) ^ androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) <= 131072 && composerStartRestartGroup.changed(j4)) || (i11 & androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 131072) | composerStartRestartGroup.changed(density) | composerStartRestartGroup.changedInstance(configuration);
                    if ((i11 & 896) == 256) {
                        z = true;
                    } else {
                        z = false;
                    }
                    z2 = zChanged4 | z;
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z2) {
                        final androidx.compose.material3.CaretProperties caretProperties10 = caretProperties2;
                        objRememberedValue = (kotlin.jvm.functions.Function2) new kotlin.jvm.functions.Function2<androidx.compose.ui.draw.CacheDrawScope, androidx.compose.ui.layout.LayoutCoordinates, androidx.compose.ui.draw.DrawResult>() { // from class: androidx.compose.material3.Tooltip_androidKt$PlainTooltip$customModifier$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final androidx.compose.ui.draw.DrawResult invoke(androidx.compose.ui.draw.CacheDrawScope cacheDrawScope, androidx.compose.ui.layout.LayoutCoordinates layoutCoordinates) {
                                return androidx.compose.material3.Tooltip_androidKt.m2336drawCaretWithPathBx497Mc(cacheDrawScope, density, configuration, j4, caretProperties10, layoutCoordinates);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        final androidx.compose.material3.CaretProperties caretProperties11 = caretProperties2;
                        objRememberedValue = (kotlin.jvm.functions.Function2) new kotlin.jvm.functions.Function2<androidx.compose.ui.draw.CacheDrawScope, androidx.compose.ui.layout.LayoutCoordinates, androidx.compose.ui.draw.DrawResult>() { // from class: androidx.compose.material3.Tooltip_androidKt$PlainTooltip$customModifier$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final androidx.compose.ui.draw.DrawResult invoke(androidx.compose.ui.draw.CacheDrawScope cacheDrawScope, androidx.compose.ui.layout.LayoutCoordinates layoutCoordinates) {
                                return androidx.compose.material3.Tooltip_androidKt.m2336drawCaretWithPathBx497Mc(cacheDrawScope, density, configuration, j4, caretProperties11, layoutCoordinates);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    modifierThen = caretScope.drawCaret(companion5, (kotlin.jvm.functions.Function2) objRememberedValue).then(companion);
                } else {
                    modifierThen = companion;
                }
                composerStartRestartGroup.endReplaceableGroup();
                int i19 = i11 >> 6;
                androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(modifierThen, plainTooltipContainerShape, j4, 0L, f4, fM5795constructorimpl2, null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -705895688, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.Tooltip_androidKt$PlainTooltip$1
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
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C90@3542L580:Tooltip.android.kt#uh7d8r");
                        if ((i110 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-705895688, i110, -1, "androidx.compose.material3.PlainTooltip.<anonymous> (Tooltip.android.kt:90)");
                        }
                        androidx.compose.ui.Modifier modifierPadding = androidx.compose.foundation.layout.PaddingKt.padding(androidx.compose.foundation.layout.SizeKt.m679sizeInqDBjuR0$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.getTooltipMinWidth(), androidx.compose.material3.TooltipKt.getTooltipMinHeight(), androidx.compose.material3.TooltipKt.getPlainTooltipMaxWidth(), 0.0f, 8, null), androidx.compose.material3.TooltipKt.getPlainTooltipContentPadding());
                        long j10 = j9;
                        kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3 = function2;
                        composer2.startReplaceableGroup(733328855);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                        androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                        composer2.startReplaceableGroup(-1323940314);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                        kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                        kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierPadding);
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
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 64550122, "C99@3858L10,101@3931L181:Tooltip.android.kt#uh7d8r");
                        androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(j10)), androidx.compose.material3.TextKt.getLocalTextStyle().provides(androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.PlainTooltipTokens.INSTANCE.getSupportingTextFont()))}, function3, composer2, 0);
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
                }), composerStartRestartGroup, (i19 & 112) | 12582912 | ((i11 >> 9) & 896) | (57344 & i19) | (i19 & 458752), 72);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier2 = companion;
                j5 = j9;
                plainTooltipContainerColor = j4;
                f3 = f4;
                shape2 = plainTooltipContainerShape;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i14 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i4 != 0) {
                        caretProperties2 = null;
                    } else {
                        caretProperties2 = caretProperties;
                    }
                    if ((i2 & 4) != 0) {
                        plainTooltipContainerShape = androidx.compose.material3.TooltipDefaults.INSTANCE.getPlainTooltipContainerShape(composerStartRestartGroup, 6);
                        i3 &= -7169;
                    } else {
                        plainTooltipContainerShape = shape2;
                    }
                    if ((i2 & 8) != 0) {
                        plainTooltipContentColor = androidx.compose.material3.TooltipDefaults.INSTANCE.getPlainTooltipContentColor(composerStartRestartGroup, 6);
                        i3 &= -57345;
                    }
                    if ((i2 & 16) != 0) {
                        plainTooltipContainerColor = androidx.compose.material3.TooltipDefaults.INSTANCE.getPlainTooltipContainerColor(composerStartRestartGroup, 6);
                        i3 &= -458753;
                    }
                    if (i6 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f3;
                    }
                    if (i8 != 0) {
                        fM5795constructorimpl2 = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl2 = f2;
                    }
                    j3 = plainTooltipContentColor;
                    i11 = i3;
                    f4 = fM5795constructorimpl;
                } else {
                    if (i14 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i4 != 0) {
                        caretProperties2 = null;
                    } else {
                        caretProperties2 = caretProperties;
                    }
                    if ((i2 & 4) != 0) {
                        plainTooltipContainerShape = androidx.compose.material3.TooltipDefaults.INSTANCE.getPlainTooltipContainerShape(composerStartRestartGroup, 6);
                        i3 &= -7169;
                    } else {
                        plainTooltipContainerShape = shape2;
                    }
                    if ((i2 & 8) != 0) {
                        plainTooltipContentColor = androidx.compose.material3.TooltipDefaults.INSTANCE.getPlainTooltipContentColor(composerStartRestartGroup, 6);
                        i3 &= -57345;
                    }
                    if ((i2 & 16) != 0) {
                        plainTooltipContainerColor = androidx.compose.material3.TooltipDefaults.INSTANCE.getPlainTooltipContainerColor(composerStartRestartGroup, 6);
                        i3 &= -458753;
                    }
                    if (i6 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f3;
                    }
                    if (i8 != 0) {
                        fM5795constructorimpl2 = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl2 = f2;
                    }
                    j3 = plainTooltipContentColor;
                    i11 = i3;
                    f4 = fM5795constructorimpl;
                }
                j4 = plainTooltipContainerColor;
                final long j10 = j3;
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(419109811, i11, -1, "androidx.compose.material3.PlainTooltip (Tooltip.android.kt:67)");
                }
                composerStartRestartGroup.startReplaceableGroup(2067440203);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "70@2893L7,71@2952L7,72@2991L308");
                if (caretProperties2 != null) {
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity5 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume9 = composerStartRestartGroup.consume(localDensity5);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    density = (androidx.compose.ui.unit.Density) objConsume9;
                    androidx.compose.runtime.ProvidableCompositionLocal<android.content.res.Configuration> localConfiguration5 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalConfiguration();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume10 = composerStartRestartGroup.consume(localConfiguration5);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    configuration = (android.content.res.Configuration) objConsume10;
                    androidx.compose.ui.Modifier.Companion companion6 = androidx.compose.ui.Modifier.INSTANCE;
                    composerStartRestartGroup.startReplaceableGroup(2067440371);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Tooltip.android.kt#9igjgp");
                    boolean zChanged5 = ((((i11 & 458752) ^ androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) <= 131072 && composerStartRestartGroup.changed(j4)) || (i11 & androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 131072) | composerStartRestartGroup.changed(density) | composerStartRestartGroup.changedInstance(configuration);
                    if ((i11 & 896) == 256) {
                        z = true;
                    } else {
                        z = false;
                    }
                    z2 = zChanged5 | z;
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z2) {
                        final androidx.compose.material3.CaretProperties caretProperties12 = caretProperties2;
                        objRememberedValue = (kotlin.jvm.functions.Function2) new kotlin.jvm.functions.Function2<androidx.compose.ui.draw.CacheDrawScope, androidx.compose.ui.layout.LayoutCoordinates, androidx.compose.ui.draw.DrawResult>() { // from class: androidx.compose.material3.Tooltip_androidKt$PlainTooltip$customModifier$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final androidx.compose.ui.draw.DrawResult invoke(androidx.compose.ui.draw.CacheDrawScope cacheDrawScope, androidx.compose.ui.layout.LayoutCoordinates layoutCoordinates) {
                                return androidx.compose.material3.Tooltip_androidKt.m2336drawCaretWithPathBx497Mc(cacheDrawScope, density, configuration, j4, caretProperties12, layoutCoordinates);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        final androidx.compose.material3.CaretProperties caretProperties13 = caretProperties2;
                        objRememberedValue = (kotlin.jvm.functions.Function2) new kotlin.jvm.functions.Function2<androidx.compose.ui.draw.CacheDrawScope, androidx.compose.ui.layout.LayoutCoordinates, androidx.compose.ui.draw.DrawResult>() { // from class: androidx.compose.material3.Tooltip_androidKt$PlainTooltip$customModifier$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final androidx.compose.ui.draw.DrawResult invoke(androidx.compose.ui.draw.CacheDrawScope cacheDrawScope, androidx.compose.ui.layout.LayoutCoordinates layoutCoordinates) {
                                return androidx.compose.material3.Tooltip_androidKt.m2336drawCaretWithPathBx497Mc(cacheDrawScope, density, configuration, j4, caretProperties13, layoutCoordinates);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    modifierThen = caretScope.drawCaret(companion6, (kotlin.jvm.functions.Function2) objRememberedValue).then(companion);
                } else {
                    modifierThen = companion;
                }
                composerStartRestartGroup.endReplaceableGroup();
                int i110 = i11 >> 6;
                androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(modifierThen, plainTooltipContainerShape, j4, 0L, f4, fM5795constructorimpl2, null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -705895688, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.Tooltip_androidKt$PlainTooltip$1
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
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C90@3542L580:Tooltip.android.kt#uh7d8r");
                        if ((i111 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-705895688, i111, -1, "androidx.compose.material3.PlainTooltip.<anonymous> (Tooltip.android.kt:90)");
                        }
                        androidx.compose.ui.Modifier modifierPadding = androidx.compose.foundation.layout.PaddingKt.padding(androidx.compose.foundation.layout.SizeKt.m679sizeInqDBjuR0$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.getTooltipMinWidth(), androidx.compose.material3.TooltipKt.getTooltipMinHeight(), androidx.compose.material3.TooltipKt.getPlainTooltipMaxWidth(), 0.0f, 8, null), androidx.compose.material3.TooltipKt.getPlainTooltipContentPadding());
                        long j11 = j10;
                        kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3 = function2;
                        composer2.startReplaceableGroup(733328855);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                        androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                        composer2.startReplaceableGroup(-1323940314);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                        kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                        kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierPadding);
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
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 64550122, "C99@3858L10,101@3931L181:Tooltip.android.kt#uh7d8r");
                        androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(j11)), androidx.compose.material3.TextKt.getLocalTextStyle().provides(androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.PlainTooltipTokens.INSTANCE.getSupportingTextFont()))}, function3, composer2, 0);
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
                }), composerStartRestartGroup, (i110 & 112) | 12582912 | ((i11 >> 9) & 896) | (57344 & i110) | (i110 & 458752), 72);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier2 = companion;
                j5 = j10;
                plainTooltipContainerColor = j4;
                f3 = f4;
                shape2 = plainTooltipContainerShape;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier5 = modifier2;
                final androidx.compose.material3.CaretProperties caretProperties14 = caretProperties2;
                final androidx.compose.ui.graphics.Shape shape5 = shape2;
                final float f9 = f3;
                final float f10 = fM5795constructorimpl2;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.Tooltip_androidKt$PlainTooltip$2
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
                        androidx.compose.material3.Tooltip_androidKt.m2334PlainTooltipFg7CxbU(caretScope, modifier5, caretProperties14, shape5, j5, plainTooltipContainerColor, f9, f10, function2, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 384;
        if ((i & 3072) == 0) {
            if ((i2 & 4) == 0) {
                shape2 = shape;
                if (composerStartRestartGroup.changed(shape2)) {
                }
                i3 |= i15;
            } else {
                shape2 = shape;
            }
            i3 |= i15;
        } else {
            shape2 = shape;
        }
        if ((i & 24576) == 0) {
            plainTooltipContentColor = j;
            if ((i2 & 8) == 0) {
                i13 = 8192;
            } else {
                i13 = 8192;
            }
            i3 |= i13;
        } else {
            plainTooltipContentColor = j;
        }
        if ((i & androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            plainTooltipContainerColor = j2;
            if ((i2 & 16) == 0) {
                i12 = 65536;
            } else {
                i12 = 65536;
            }
            i3 |= i12;
        } else {
            plainTooltipContainerColor = j2;
        }
        i6 = i2 & 32;
        if (i6 != 0) {
            i3 |= 1572864;
            f3 = f;
        } else {
            f3 = f;
            if ((i & 1572864) == 0) {
                if (composerStartRestartGroup.changed(f3)) {
                    i7 = 1048576;
                } else {
                    i7 = 524288;
                }
                i3 |= i7;
            }
        }
        i8 = i2 & 64;
        if (i8 != 0) {
            i3 |= 12582912;
        } else if ((i & 12582912) == 0) {
            if (composerStartRestartGroup.changed(f2)) {
                i9 = 8388608;
            } else {
                i9 = 4194304;
            }
            i3 |= i9;
        }
        if ((i2 & 128) != 0) {
            i3 |= 100663296;
        } else if ((i & 100663296) == 0) {
            if (composerStartRestartGroup.changedInstance(function2)) {
                i10 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
            } else {
                i10 = 33554432;
            }
            i3 |= i10;
        }
        if ((38347923 & i3) == 38347922) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i14 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if (i4 != 0) {
                    caretProperties2 = null;
                } else {
                    caretProperties2 = caretProperties;
                }
                if ((i2 & 4) != 0) {
                    plainTooltipContainerShape = androidx.compose.material3.TooltipDefaults.INSTANCE.getPlainTooltipContainerShape(composerStartRestartGroup, 6);
                    i3 &= -7169;
                } else {
                    plainTooltipContainerShape = shape2;
                }
                if ((i2 & 8) != 0) {
                    plainTooltipContentColor = androidx.compose.material3.TooltipDefaults.INSTANCE.getPlainTooltipContentColor(composerStartRestartGroup, 6);
                    i3 &= -57345;
                }
                if ((i2 & 16) != 0) {
                    plainTooltipContainerColor = androidx.compose.material3.TooltipDefaults.INSTANCE.getPlainTooltipContainerColor(composerStartRestartGroup, 6);
                    i3 &= -458753;
                }
                if (i6 != 0) {
                    fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                } else {
                    fM5795constructorimpl = f3;
                }
                if (i8 != 0) {
                    fM5795constructorimpl2 = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                } else {
                    fM5795constructorimpl2 = f2;
                }
                j3 = plainTooltipContentColor;
                i11 = i3;
                f4 = fM5795constructorimpl;
            } else {
                if (i14 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if (i4 != 0) {
                    caretProperties2 = null;
                } else {
                    caretProperties2 = caretProperties;
                }
                if ((i2 & 4) != 0) {
                    plainTooltipContainerShape = androidx.compose.material3.TooltipDefaults.INSTANCE.getPlainTooltipContainerShape(composerStartRestartGroup, 6);
                    i3 &= -7169;
                } else {
                    plainTooltipContainerShape = shape2;
                }
                if ((i2 & 8) != 0) {
                    plainTooltipContentColor = androidx.compose.material3.TooltipDefaults.INSTANCE.getPlainTooltipContentColor(composerStartRestartGroup, 6);
                    i3 &= -57345;
                }
                if ((i2 & 16) != 0) {
                    plainTooltipContainerColor = androidx.compose.material3.TooltipDefaults.INSTANCE.getPlainTooltipContainerColor(composerStartRestartGroup, 6);
                    i3 &= -458753;
                }
                if (i6 != 0) {
                    fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                } else {
                    fM5795constructorimpl = f3;
                }
                if (i8 != 0) {
                    fM5795constructorimpl2 = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                } else {
                    fM5795constructorimpl2 = f2;
                }
                j3 = plainTooltipContentColor;
                i11 = i3;
                f4 = fM5795constructorimpl;
            }
            j4 = plainTooltipContainerColor;
            final long j11 = j3;
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(419109811, i11, -1, "androidx.compose.material3.PlainTooltip (Tooltip.android.kt:67)");
            }
            composerStartRestartGroup.startReplaceableGroup(2067440203);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "70@2893L7,71@2952L7,72@2991L308");
            if (caretProperties2 != null) {
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity6 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume11 = composerStartRestartGroup.consume(localDensity6);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                density = (androidx.compose.ui.unit.Density) objConsume11;
                androidx.compose.runtime.ProvidableCompositionLocal<android.content.res.Configuration> localConfiguration6 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalConfiguration();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume12 = composerStartRestartGroup.consume(localConfiguration6);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                configuration = (android.content.res.Configuration) objConsume12;
                androidx.compose.ui.Modifier.Companion companion7 = androidx.compose.ui.Modifier.INSTANCE;
                composerStartRestartGroup.startReplaceableGroup(2067440371);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Tooltip.android.kt#9igjgp");
                boolean zChanged6 = ((((i11 & 458752) ^ androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) <= 131072 && composerStartRestartGroup.changed(j4)) || (i11 & androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 131072) | composerStartRestartGroup.changed(density) | composerStartRestartGroup.changedInstance(configuration);
                if ((i11 & 896) == 256) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = zChanged6 | z;
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z2) {
                    final androidx.compose.material3.CaretProperties caretProperties15 = caretProperties2;
                    objRememberedValue = (kotlin.jvm.functions.Function2) new kotlin.jvm.functions.Function2<androidx.compose.ui.draw.CacheDrawScope, androidx.compose.ui.layout.LayoutCoordinates, androidx.compose.ui.draw.DrawResult>() { // from class: androidx.compose.material3.Tooltip_androidKt$PlainTooltip$customModifier$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final androidx.compose.ui.draw.DrawResult invoke(androidx.compose.ui.draw.CacheDrawScope cacheDrawScope, androidx.compose.ui.layout.LayoutCoordinates layoutCoordinates) {
                            return androidx.compose.material3.Tooltip_androidKt.m2336drawCaretWithPathBx497Mc(cacheDrawScope, density, configuration, j4, caretProperties15, layoutCoordinates);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    final androidx.compose.material3.CaretProperties caretProperties16 = caretProperties2;
                    objRememberedValue = (kotlin.jvm.functions.Function2) new kotlin.jvm.functions.Function2<androidx.compose.ui.draw.CacheDrawScope, androidx.compose.ui.layout.LayoutCoordinates, androidx.compose.ui.draw.DrawResult>() { // from class: androidx.compose.material3.Tooltip_androidKt$PlainTooltip$customModifier$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final androidx.compose.ui.draw.DrawResult invoke(androidx.compose.ui.draw.CacheDrawScope cacheDrawScope, androidx.compose.ui.layout.LayoutCoordinates layoutCoordinates) {
                            return androidx.compose.material3.Tooltip_androidKt.m2336drawCaretWithPathBx497Mc(cacheDrawScope, density, configuration, j4, caretProperties16, layoutCoordinates);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                modifierThen = caretScope.drawCaret(companion7, (kotlin.jvm.functions.Function2) objRememberedValue).then(companion);
            } else {
                modifierThen = companion;
            }
            composerStartRestartGroup.endReplaceableGroup();
            int i111 = i11 >> 6;
            androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(modifierThen, plainTooltipContainerShape, j4, 0L, f4, fM5795constructorimpl2, null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -705895688, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.Tooltip_androidKt$PlainTooltip$1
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
                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C90@3542L580:Tooltip.android.kt#uh7d8r");
                    if ((i112 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-705895688, i112, -1, "androidx.compose.material3.PlainTooltip.<anonymous> (Tooltip.android.kt:90)");
                    }
                    androidx.compose.ui.Modifier modifierPadding = androidx.compose.foundation.layout.PaddingKt.padding(androidx.compose.foundation.layout.SizeKt.m679sizeInqDBjuR0$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.getTooltipMinWidth(), androidx.compose.material3.TooltipKt.getTooltipMinHeight(), androidx.compose.material3.TooltipKt.getPlainTooltipMaxWidth(), 0.0f, 8, null), androidx.compose.material3.TooltipKt.getPlainTooltipContentPadding());
                    long j12 = j11;
                    kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3 = function2;
                    composer2.startReplaceableGroup(733328855);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                    androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                    composer2.startReplaceableGroup(-1323940314);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                    int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                    kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                    kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierPadding);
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
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 64550122, "C99@3858L10,101@3931L181:Tooltip.android.kt#uh7d8r");
                    androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(j12)), androidx.compose.material3.TextKt.getLocalTextStyle().provides(androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.PlainTooltipTokens.INSTANCE.getSupportingTextFont()))}, function3, composer2, 0);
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
            }), composerStartRestartGroup, (i111 & 112) | 12582912 | ((i11 >> 9) & 896) | (57344 & i111) | (i111 & 458752), 72);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            modifier2 = companion;
            j5 = j11;
            plainTooltipContainerColor = j4;
            f3 = f4;
            shape2 = plainTooltipContainerShape;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i14 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if (i4 != 0) {
                    caretProperties2 = null;
                } else {
                    caretProperties2 = caretProperties;
                }
                if ((i2 & 4) != 0) {
                    plainTooltipContainerShape = androidx.compose.material3.TooltipDefaults.INSTANCE.getPlainTooltipContainerShape(composerStartRestartGroup, 6);
                    i3 &= -7169;
                } else {
                    plainTooltipContainerShape = shape2;
                }
                if ((i2 & 8) != 0) {
                    plainTooltipContentColor = androidx.compose.material3.TooltipDefaults.INSTANCE.getPlainTooltipContentColor(composerStartRestartGroup, 6);
                    i3 &= -57345;
                }
                if ((i2 & 16) != 0) {
                    plainTooltipContainerColor = androidx.compose.material3.TooltipDefaults.INSTANCE.getPlainTooltipContainerColor(composerStartRestartGroup, 6);
                    i3 &= -458753;
                }
                if (i6 != 0) {
                    fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                } else {
                    fM5795constructorimpl = f3;
                }
                if (i8 != 0) {
                    fM5795constructorimpl2 = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                } else {
                    fM5795constructorimpl2 = f2;
                }
                j3 = plainTooltipContentColor;
                i11 = i3;
                f4 = fM5795constructorimpl;
            } else {
                if (i14 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if (i4 != 0) {
                    caretProperties2 = null;
                } else {
                    caretProperties2 = caretProperties;
                }
                if ((i2 & 4) != 0) {
                    plainTooltipContainerShape = androidx.compose.material3.TooltipDefaults.INSTANCE.getPlainTooltipContainerShape(composerStartRestartGroup, 6);
                    i3 &= -7169;
                } else {
                    plainTooltipContainerShape = shape2;
                }
                if ((i2 & 8) != 0) {
                    plainTooltipContentColor = androidx.compose.material3.TooltipDefaults.INSTANCE.getPlainTooltipContentColor(composerStartRestartGroup, 6);
                    i3 &= -57345;
                }
                if ((i2 & 16) != 0) {
                    plainTooltipContainerColor = androidx.compose.material3.TooltipDefaults.INSTANCE.getPlainTooltipContainerColor(composerStartRestartGroup, 6);
                    i3 &= -458753;
                }
                if (i6 != 0) {
                    fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                } else {
                    fM5795constructorimpl = f3;
                }
                if (i8 != 0) {
                    fM5795constructorimpl2 = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                } else {
                    fM5795constructorimpl2 = f2;
                }
                j3 = plainTooltipContentColor;
                i11 = i3;
                f4 = fM5795constructorimpl;
            }
            j4 = plainTooltipContainerColor;
            final long j12 = j3;
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(419109811, i11, -1, "androidx.compose.material3.PlainTooltip (Tooltip.android.kt:67)");
            }
            composerStartRestartGroup.startReplaceableGroup(2067440203);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "70@2893L7,71@2952L7,72@2991L308");
            if (caretProperties2 != null) {
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity7 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume13 = composerStartRestartGroup.consume(localDensity7);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                density = (androidx.compose.ui.unit.Density) objConsume13;
                androidx.compose.runtime.ProvidableCompositionLocal<android.content.res.Configuration> localConfiguration7 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalConfiguration();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume14 = composerStartRestartGroup.consume(localConfiguration7);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                configuration = (android.content.res.Configuration) objConsume14;
                androidx.compose.ui.Modifier.Companion companion8 = androidx.compose.ui.Modifier.INSTANCE;
                composerStartRestartGroup.startReplaceableGroup(2067440371);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Tooltip.android.kt#9igjgp");
                boolean zChanged7 = ((((i11 & 458752) ^ androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) <= 131072 && composerStartRestartGroup.changed(j4)) || (i11 & androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 131072) | composerStartRestartGroup.changed(density) | composerStartRestartGroup.changedInstance(configuration);
                if ((i11 & 896) == 256) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = zChanged7 | z;
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z2) {
                    final androidx.compose.material3.CaretProperties caretProperties17 = caretProperties2;
                    objRememberedValue = (kotlin.jvm.functions.Function2) new kotlin.jvm.functions.Function2<androidx.compose.ui.draw.CacheDrawScope, androidx.compose.ui.layout.LayoutCoordinates, androidx.compose.ui.draw.DrawResult>() { // from class: androidx.compose.material3.Tooltip_androidKt$PlainTooltip$customModifier$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final androidx.compose.ui.draw.DrawResult invoke(androidx.compose.ui.draw.CacheDrawScope cacheDrawScope, androidx.compose.ui.layout.LayoutCoordinates layoutCoordinates) {
                            return androidx.compose.material3.Tooltip_androidKt.m2336drawCaretWithPathBx497Mc(cacheDrawScope, density, configuration, j4, caretProperties17, layoutCoordinates);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    final androidx.compose.material3.CaretProperties caretProperties18 = caretProperties2;
                    objRememberedValue = (kotlin.jvm.functions.Function2) new kotlin.jvm.functions.Function2<androidx.compose.ui.draw.CacheDrawScope, androidx.compose.ui.layout.LayoutCoordinates, androidx.compose.ui.draw.DrawResult>() { // from class: androidx.compose.material3.Tooltip_androidKt$PlainTooltip$customModifier$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final androidx.compose.ui.draw.DrawResult invoke(androidx.compose.ui.draw.CacheDrawScope cacheDrawScope, androidx.compose.ui.layout.LayoutCoordinates layoutCoordinates) {
                            return androidx.compose.material3.Tooltip_androidKt.m2336drawCaretWithPathBx497Mc(cacheDrawScope, density, configuration, j4, caretProperties18, layoutCoordinates);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                modifierThen = caretScope.drawCaret(companion8, (kotlin.jvm.functions.Function2) objRememberedValue).then(companion);
            } else {
                modifierThen = companion;
            }
            composerStartRestartGroup.endReplaceableGroup();
            int i112 = i11 >> 6;
            androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(modifierThen, plainTooltipContainerShape, j4, 0L, f4, fM5795constructorimpl2, null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -705895688, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.Tooltip_androidKt$PlainTooltip$1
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
                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C90@3542L580:Tooltip.android.kt#uh7d8r");
                    if ((i113 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-705895688, i113, -1, "androidx.compose.material3.PlainTooltip.<anonymous> (Tooltip.android.kt:90)");
                    }
                    androidx.compose.ui.Modifier modifierPadding = androidx.compose.foundation.layout.PaddingKt.padding(androidx.compose.foundation.layout.SizeKt.m679sizeInqDBjuR0$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.getTooltipMinWidth(), androidx.compose.material3.TooltipKt.getTooltipMinHeight(), androidx.compose.material3.TooltipKt.getPlainTooltipMaxWidth(), 0.0f, 8, null), androidx.compose.material3.TooltipKt.getPlainTooltipContentPadding());
                    long j13 = j12;
                    kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3 = function2;
                    composer2.startReplaceableGroup(733328855);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                    androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                    composer2.startReplaceableGroup(-1323940314);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                    int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                    kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                    kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierPadding);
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
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 64550122, "C99@3858L10,101@3931L181:Tooltip.android.kt#uh7d8r");
                    androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(j13)), androidx.compose.material3.TextKt.getLocalTextStyle().provides(androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.PlainTooltipTokens.INSTANCE.getSupportingTextFont()))}, function3, composer2, 0);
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
            }), composerStartRestartGroup, (i112 & 112) | 12582912 | ((i11 >> 9) & 896) | (57344 & i112) | (i112 & 458752), 72);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            modifier2 = companion;
            j5 = j12;
            plainTooltipContainerColor = j4;
            f3 = f4;
            shape2 = plainTooltipContainerShape;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final androidx.compose.ui.Modifier modifier6 = modifier2;
            final androidx.compose.material3.CaretProperties caretProperties19 = caretProperties2;
            final androidx.compose.ui.graphics.Shape shape6 = shape2;
            final float f11 = f3;
            final float f12 = fM5795constructorimpl2;
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.Tooltip_androidKt$PlainTooltip$2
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
                    androidx.compose.material3.Tooltip_androidKt.m2334PlainTooltipFg7CxbU(caretScope, modifier6, caretProperties19, shape6, j5, plainTooltipContainerColor, f11, f12, function2, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: drawCaretWithPath-Bx497Mc, reason: not valid java name */
    public static final androidx.compose.ui.draw.DrawResult m2336drawCaretWithPathBx497Mc(androidx.compose.ui.draw.CacheDrawScope cacheDrawScope, androidx.compose.ui.unit.Density density, android.content.res.Configuration configuration, final long j, androidx.compose.material3.CaretProperties caretProperties, final androidx.compose.ui.layout.LayoutCoordinates layoutCoordinates) {
        long jOffset;
        final androidx.compose.ui.graphics.Path Path = androidx.compose.ui.graphics.AndroidPath_androidKt.Path();
        if (layoutCoordinates != null) {
            int iMo371roundToPx0680j_4 = density.mo371roundToPx0680j_4(caretProperties.m1363getCaretHeightD9Ej5fM());
            int iMo371roundToPx0680j_5 = density.mo371roundToPx0680j_4(caretProperties.m1364getCaretWidthD9Ej5fM());
            int iMo371roundToPx0680j_6 = density.mo371roundToPx0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(configuration.screenWidthDp));
            int iMo371roundToPx0680j_7 = density.mo371roundToPx0680j_4(androidx.compose.material3.TooltipKt.getSpacingBetweenTooltipAndAnchor());
            androidx.compose.ui.geometry.Rect rectBoundsInWindow = androidx.compose.ui.layout.LayoutCoordinatesKt.boundsInWindow(layoutCoordinates);
            float left = rectBoundsInWindow.getLeft();
            float right = rectBoundsInWindow.getRight();
            float top = rectBoundsInWindow.getTop();
            float f = 2;
            float f2 = (right + left) / f;
            float f3 = right - left;
            float fM3302getWidthimpl = androidx.compose.ui.geometry.Size.m3302getWidthimpl(cacheDrawScope.m3140getSizeNHjbRc());
            float fM3299getHeightimpl = androidx.compose.ui.geometry.Size.m3299getHeightimpl(cacheDrawScope.m3140getSizeNHjbRc());
            boolean z = (top - fM3299getHeightimpl) - ((float) iMo371roundToPx0680j_7) < 0.0f;
            if (z) {
                fM3299getHeightimpl = 0.0f;
            }
            float f4 = iMo371roundToPx0680j_6;
            if ((fM3302getWidthimpl / f) + f2 > f4) {
                jOffset = androidx.compose.ui.geometry.OffsetKt.Offset(fM3302getWidthimpl - (f4 - f2), fM3299getHeightimpl);
            } else {
                jOffset = androidx.compose.ui.geometry.OffsetKt.Offset(f2 - java.lang.Math.max(left - ((androidx.compose.ui.geometry.Size.m3302getWidthimpl(cacheDrawScope.m3140getSizeNHjbRc()) / f) - (f3 / f)), 0.0f), fM3299getHeightimpl);
            }
            if (z) {
                Path.moveTo(androidx.compose.ui.geometry.Offset.m3233getXimpl(jOffset), androidx.compose.ui.geometry.Offset.m3234getYimpl(jOffset));
                float f5 = iMo371roundToPx0680j_5 / 2;
                Path.lineTo(androidx.compose.ui.geometry.Offset.m3233getXimpl(jOffset) + f5, androidx.compose.ui.geometry.Offset.m3234getYimpl(jOffset));
                Path.lineTo(androidx.compose.ui.geometry.Offset.m3233getXimpl(jOffset), androidx.compose.ui.geometry.Offset.m3234getYimpl(jOffset) - iMo371roundToPx0680j_4);
                Path.lineTo(androidx.compose.ui.geometry.Offset.m3233getXimpl(jOffset) - f5, androidx.compose.ui.geometry.Offset.m3234getYimpl(jOffset));
                Path.close();
            } else {
                Path.moveTo(androidx.compose.ui.geometry.Offset.m3233getXimpl(jOffset), androidx.compose.ui.geometry.Offset.m3234getYimpl(jOffset));
                float f6 = iMo371roundToPx0680j_5 / 2;
                Path.lineTo(androidx.compose.ui.geometry.Offset.m3233getXimpl(jOffset) + f6, androidx.compose.ui.geometry.Offset.m3234getYimpl(jOffset));
                Path.lineTo(androidx.compose.ui.geometry.Offset.m3233getXimpl(jOffset), androidx.compose.ui.geometry.Offset.m3234getYimpl(jOffset) + iMo371roundToPx0680j_4);
                Path.lineTo(androidx.compose.ui.geometry.Offset.m3233getXimpl(jOffset) - f6, androidx.compose.ui.geometry.Offset.m3234getYimpl(jOffset));
                Path.close();
            }
        }
        return cacheDrawScope.onDrawWithContent(new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.ContentDrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.Tooltip_androidKt$drawCaretWithPath$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.ContentDrawScope contentDrawScope) {
                invoke2(contentDrawScope);
                return kotlin.Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(androidx.compose.ui.graphics.drawscope.ContentDrawScope contentDrawScope) {
                if (layoutCoordinates != null) {
                    contentDrawScope.drawContent();
                    androidx.compose.ui.graphics.drawscope.DrawScope.m4014drawPathLG529CI$default(contentDrawScope, Path, j, 0.0f, null, null, 0, 60, null);
                }
            }
        });
    }
}
