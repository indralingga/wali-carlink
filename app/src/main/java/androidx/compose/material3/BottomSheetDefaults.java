package androidx.compose.material3;

/* JADX INFO: compiled from: SheetDefaults.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JD\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020\b2\b\b\u0002\u0010!\u001a\u00020\b2\b\b\u0002\u0010\"\u001a\u00020\r2\b\b\u0002\u0010#\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00048Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0007\u001a\u00020\bø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0011\u0010\f\u001a\u00020\r8G¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\r8G¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0012\u001a\u00020\u00048Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0006R\u0019\u0010\u0014\u001a\u00020\bø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u0016\u001a\u00020\bø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u0017\u0010\nR\u0011\u0010\u0018\u001a\u00020\u00198G¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006&"}, d2 = {"Landroidx/compose/material3/BottomSheetDefaults;", "", "()V", "ContainerColor", "Landroidx/compose/ui/graphics/Color;", "getContainerColor", "(Landroidx/compose/runtime/Composer;I)J", "Elevation", "Landroidx/compose/ui/unit/Dp;", "getElevation-D9Ej5fM", "()F", "F", "ExpandedShape", "Landroidx/compose/ui/graphics/Shape;", "getExpandedShape", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "HiddenShape", "getHiddenShape", "ScrimColor", "getScrimColor", "SheetMaxWidth", "getSheetMaxWidth-D9Ej5fM", "SheetPeekHeight", "getSheetPeekHeight-D9Ej5fM", "windowInsets", "Landroidx/compose/foundation/layout/WindowInsets;", "getWindowInsets", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/WindowInsets;", "DragHandle", "", "modifier", "Landroidx/compose/ui/Modifier;", "width", "height", "shape", androidx.constraintlayout.core.motion.utils.TypedValues.Custom.S_COLOR, "DragHandle-lgZ2HuY", "(Landroidx/compose/ui/Modifier;FFLandroidx/compose/ui/graphics/Shape;JLandroidx/compose/runtime/Composer;II)V", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BottomSheetDefaults {
    public static final int $stable = 0;
    public static final androidx.compose.material3.BottomSheetDefaults INSTANCE = new androidx.compose.material3.BottomSheetDefaults();
    private static final float Elevation = androidx.compose.material3.tokens.SheetBottomTokens.INSTANCE.m2849getDockedModalContainerElevationD9Ej5fM();
    private static final float SheetPeekHeight = androidx.compose.ui.unit.Dp.m5795constructorimpl(56);
    private static final float SheetMaxWidth = androidx.compose.ui.unit.Dp.m5795constructorimpl(640);

    /* JADX INFO: renamed from: getElevation-D9Ej5fM, reason: not valid java name */
    public final float m1312getElevationD9Ej5fM() {
        return Elevation;
    }

    /* JADX INFO: renamed from: getSheetMaxWidth-D9Ej5fM, reason: not valid java name */
    public final float m1313getSheetMaxWidthD9Ej5fM() {
        return SheetMaxWidth;
    }

    /* JADX INFO: renamed from: getSheetPeekHeight-D9Ej5fM, reason: not valid java name */
    public final float m1314getSheetPeekHeightD9Ej5fM() {
        return SheetPeekHeight;
    }

    private BottomSheetDefaults() {
    }

    public final androidx.compose.ui.graphics.Shape getHiddenShape(androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(-1971658024);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C348@13417L5:SheetDefaults.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1971658024, i, -1, "androidx.compose.material3.BottomSheetDefaults.<get-HiddenShape> (SheetDefaults.kt:348)");
        }
        androidx.compose.ui.graphics.Shape value = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.SheetBottomTokens.INSTANCE.getDockedMinimizedContainerShape(), composer, 6);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return value;
    }

    public final androidx.compose.ui.graphics.Shape getExpandedShape(androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(1683783414);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C353@13627L5:SheetDefaults.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1683783414, i, -1, "androidx.compose.material3.BottomSheetDefaults.<get-ExpandedShape> (SheetDefaults.kt:353)");
        }
        androidx.compose.ui.graphics.Shape value = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.SheetBottomTokens.INSTANCE.getDockedContainerShape(), composer, 6);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return value;
    }

    public final long getContainerColor(androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(433375448);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C358@13802L5:SheetDefaults.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(433375448, i, -1, "androidx.compose.material3.BottomSheetDefaults.<get-ContainerColor> (SheetDefaults.kt:358)");
        }
        long value = androidx.compose.material3.ColorSchemeKt.getValue(androidx.compose.material3.tokens.SheetBottomTokens.INSTANCE.getDockedContainerColor(), composer, 6);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return value;
    }

    public final long getScrimColor(androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(-2040719176);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C366@14098L5:SheetDefaults.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-2040719176, i, -1, "androidx.compose.material3.BottomSheetDefaults.<get-ScrimColor> (SheetDefaults.kt:366)");
        }
        long jM3473copywmQWz5c$default = androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.getValue(androidx.compose.material3.tokens.ScrimTokens.INSTANCE.getContainerColor(), composer, 6), 0.32f, 0.0f, 0.0f, 0.0f, 14, null);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return jM3473copywmQWz5c$default;
    }

    public final androidx.compose.foundation.layout.WindowInsets getWindowInsets(androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(-511309409);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C383@14561L29:SheetDefaults.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-511309409, i, -1, "androidx.compose.material3.BottomSheetDefaults.<get-windowInsets> (SheetDefaults.kt:383)");
        }
        androidx.compose.foundation.layout.WindowInsets windowInsetsM701onlybOOhFvg = androidx.compose.foundation.layout.WindowInsetsKt.m701onlybOOhFvg(androidx.compose.material3.SystemBarsDefaultInsets_androidKt.getSystemBarsForVisualComponents(androidx.compose.foundation.layout.WindowInsets.INSTANCE, composer, 6), androidx.compose.foundation.layout.WindowInsetsSides.INSTANCE.m727getVerticalJoeWqyM());
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return windowInsetsM701onlybOOhFvg;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0051  */
    /* JADX WARN: Code duplicated, block: B:29:0x0055  */
    /* JADX WARN: Code duplicated, block: B:31:0x005d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x006a  */
    /* JADX WARN: Code duplicated, block: B:39:0x006e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0076  */
    /* JADX WARN: Code duplicated, block: B:42:0x0079  */
    /* JADX WARN: Code duplicated, block: B:45:0x007f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0085  */
    /* JADX WARN: Code duplicated, block: B:50:0x0089  */
    /* JADX WARN: Code duplicated, block: B:52:0x0091  */
    /* JADX WARN: Code duplicated, block: B:53:0x0094  */
    /* JADX WARN: Code duplicated, block: B:56:0x009a  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:65:0x00be  */
    /* JADX WARN: Code duplicated, block: B:76:0x00da A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:88:0x010b  */
    /* JADX WARN: Code duplicated, block: B:91:0x0131  */
    /* JADX WARN: Code duplicated, block: B:94:0x0164  */
    /* JADX WARN: Code duplicated, block: B:96:0x016c  */
    /* JADX WARN: Code duplicated, block: B:99:0x01b2  */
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
    /* JADX INFO: renamed from: DragHandle-lgZ2HuY, reason: not valid java name */
    public final void m1311DragHandlelgZ2HuY(androidx.compose.ui.Modifier modifier, float f, float f2, androidx.compose.ui.graphics.Shape shape, long j, androidx.compose.runtime.Composer composer, final int i, final int i2) {
        androidx.compose.ui.Modifier modifier2;
        int i3;
        final float fM2848getDockedDragHandleWidthD9Ej5fM;
        int i4;
        float fM2847getDockedDragHandleHeightD9Ej5fM;
        int i5;
        androidx.compose.ui.graphics.Shape extraLarge;
        long jM3473copywmQWz5c$default;
        final androidx.compose.ui.Modifier.Companion companion;
        int i6;
        final java.lang.String strM2032getStringNWtq28;
        boolean zChanged;
        java.lang.Object objRememberedValue;
        final androidx.compose.ui.graphics.Shape shape2;
        final float f3;
        final float f4;
        final long j2;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(-1364277227);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(DragHandle)P(2,4:c#ui.unit.Dp,1:c#ui.unit.Dp,3,0:c#ui.graphics.Color)393@14974L6,394@15056L5,397@15168L51,401@15359L46,398@15228L437:SheetDefaults.kt#uh7d8r");
        int i7 = i2 & 1;
        if (i7 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerStartRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        int i8 = i2 & 2;
        if (i8 == 0) {
            if ((i & 48) == 0) {
                fM2848getDockedDragHandleWidthD9Ej5fM = f;
                i3 |= composerStartRestartGroup.changed(fM2848getDockedDragHandleWidthD9Ej5fM) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    fM2847getDockedDragHandleHeightD9Ej5fM = f2;
                    if (composerStartRestartGroup.changed(fM2847getDockedDragHandleHeightD9Ej5fM)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                if ((i & 3072) == 0) {
                    if ((i2 & 8) == 0) {
                        extraLarge = shape;
                        int i9 = composerStartRestartGroup.changed(extraLarge) ? 2048 : 1024;
                        i3 |= i9;
                    } else {
                        extraLarge = shape;
                    }
                    i3 |= i9;
                } else {
                    extraLarge = shape;
                }
                if ((i & 24576) == 0) {
                    if ((i2 & 16) == 0) {
                        jM3473copywmQWz5c$default = j;
                        int i10 = composerStartRestartGroup.changed(jM3473copywmQWz5c$default) ? 16384 : 8192;
                        i3 |= i10;
                    } else {
                        jM3473copywmQWz5c$default = j;
                    }
                    i3 |= i10;
                } else {
                    jM3473copywmQWz5c$default = j;
                }
                if ((i3 & 9363) == 9362 || !composerStartRestartGroup.getSkipping()) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                        if (i7 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i8 != 0) {
                            fM2848getDockedDragHandleWidthD9Ej5fM = androidx.compose.material3.tokens.SheetBottomTokens.INSTANCE.m2848getDockedDragHandleWidthD9Ej5fM();
                        }
                        if (i4 != 0) {
                            fM2847getDockedDragHandleHeightD9Ej5fM = androidx.compose.material3.tokens.SheetBottomTokens.INSTANCE.m2847getDockedDragHandleHeightD9Ej5fM();
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                            extraLarge = androidx.compose.material3.MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getExtraLarge();
                        }
                        if ((i2 & 16) != 0) {
                            jM3473copywmQWz5c$default = androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.getValue(androidx.compose.material3.tokens.SheetBottomTokens.INSTANCE.getDockedDragHandleColor(), composerStartRestartGroup, 6), 0.4f, 0.0f, 0.0f, 0.0f, 14, null);
                            i3 &= -57345;
                        }
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                        }
                        companion = modifier2;
                    }
                    i6 = i3;
                    final float f5 = fM2847getDockedDragHandleHeightD9Ej5fM;
                    androidx.compose.ui.graphics.Shape shape3 = extraLarge;
                    long j3 = jM3473copywmQWz5c$default;
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-1364277227, i6, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle (SheetDefaults.kt:396)");
                    }
                    androidx.compose.material3.Strings.Companion companion2 = androidx.compose.material3.Strings.INSTANCE;
                    strM2032getStringNWtq28 = androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_bottom_sheet_drag_handle_description), composerStartRestartGroup, 0);
                    androidx.compose.ui.Modifier modifierM628paddingVpY3zN4$default = androidx.compose.foundation.layout.PaddingKt.m628paddingVpY3zN4$default(companion, 0.0f, androidx.compose.material3.SheetDefaultsKt.DragHandleVerticalPadding, 1, null);
                    composerStartRestartGroup.startReplaceableGroup(-363350248);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SheetDefaults.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(strM2032getStringNWtq28);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged || objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$1$1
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
                                androidx.compose.ui.semantics.SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, strM2032getStringNWtq28);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    int i11 = i6 >> 6;
                    androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(modifierM628paddingVpY3zN4$default, false, (kotlin.jvm.functions.Function1) objRememberedValue, 1, null), shape3, j3, 0L, 0.0f, 0.0f, null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1039573072, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke(composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i12) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C405@15484L171:SheetDefaults.kt#uh7d8r");
                            if ((i12 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-1039573072, i12, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle.<anonymous> (SheetDefaults.kt:405)");
                                }
                                androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.layout.SizeKt.m677sizeVpY3zN4(androidx.compose.ui.Modifier.INSTANCE, fM2848getDockedDragHandleWidthD9Ej5fM, f5), composer2, 0);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, (i11 & 112) | 12582912 | (i11 & 896), androidx.compose.material3.MenuKt.InTransitionDuration);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    shape2 = shape3;
                    f3 = f5;
                    f4 = fM2848getDockedDragHandleWidthD9Ej5fM;
                    j2 = j3;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    companion = modifier2;
                    f4 = fM2848getDockedDragHandleWidthD9Ej5fM;
                    f3 = fM2847getDockedDragHandleHeightD9Ej5fM;
                    shape2 = extraLarge;
                    j2 = jM3473copywmQWz5c$default;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke(composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i12) {
                            this.$tmp1_rcvr.m1311DragHandlelgZ2HuY(companion, f4, f3, shape2, j2, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 384;
            fM2847getDockedDragHandleHeightD9Ej5fM = f2;
            if ((i & 3072) == 0) {
                if ((i2 & 8) == 0) {
                    extraLarge = shape;
                    if (composerStartRestartGroup.changed(extraLarge)) {
                    }
                    i3 |= i9;
                } else {
                    extraLarge = shape;
                }
                i3 |= i9;
            } else {
                extraLarge = shape;
            }
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    jM3473copywmQWz5c$default = j;
                    if (composerStartRestartGroup.changed(jM3473copywmQWz5c$default)) {
                    }
                    i3 |= i10;
                } else {
                    jM3473copywmQWz5c$default = j;
                }
                i3 |= i10;
            } else {
                jM3473copywmQWz5c$default = j;
            }
            if ((i3 & 9363) == 9362) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i7 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i8 != 0) {
                        fM2848getDockedDragHandleWidthD9Ej5fM = androidx.compose.material3.tokens.SheetBottomTokens.INSTANCE.m2848getDockedDragHandleWidthD9Ej5fM();
                    }
                    if (i4 != 0) {
                        fM2847getDockedDragHandleHeightD9Ej5fM = androidx.compose.material3.tokens.SheetBottomTokens.INSTANCE.m2847getDockedDragHandleHeightD9Ej5fM();
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        extraLarge = androidx.compose.material3.MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getExtraLarge();
                    }
                    if ((i2 & 16) != 0) {
                        jM3473copywmQWz5c$default = androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.getValue(androidx.compose.material3.tokens.SheetBottomTokens.INSTANCE.getDockedDragHandleColor(), composerStartRestartGroup, 6), 0.4f, 0.0f, 0.0f, 0.0f, 14, null);
                        i3 &= -57345;
                    }
                } else {
                    if (i7 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i8 != 0) {
                        fM2848getDockedDragHandleWidthD9Ej5fM = androidx.compose.material3.tokens.SheetBottomTokens.INSTANCE.m2848getDockedDragHandleWidthD9Ej5fM();
                    }
                    if (i4 != 0) {
                        fM2847getDockedDragHandleHeightD9Ej5fM = androidx.compose.material3.tokens.SheetBottomTokens.INSTANCE.m2847getDockedDragHandleHeightD9Ej5fM();
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        extraLarge = androidx.compose.material3.MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getExtraLarge();
                    }
                    if ((i2 & 16) != 0) {
                        jM3473copywmQWz5c$default = androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.getValue(androidx.compose.material3.tokens.SheetBottomTokens.INSTANCE.getDockedDragHandleColor(), composerStartRestartGroup, 6), 0.4f, 0.0f, 0.0f, 0.0f, 14, null);
                        i3 &= -57345;
                    }
                }
                i6 = i3;
                final float f6 = fM2847getDockedDragHandleHeightD9Ej5fM;
                androidx.compose.ui.graphics.Shape shape4 = extraLarge;
                long j4 = jM3473copywmQWz5c$default;
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1364277227, i6, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle (SheetDefaults.kt:396)");
                }
                androidx.compose.material3.Strings.Companion companion3 = androidx.compose.material3.Strings.INSTANCE;
                strM2032getStringNWtq28 = androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_bottom_sheet_drag_handle_description), composerStartRestartGroup, 0);
                androidx.compose.ui.Modifier modifierM628paddingVpY3zN4$default2 = androidx.compose.foundation.layout.PaddingKt.m628paddingVpY3zN4$default(companion, 0.0f, androidx.compose.material3.SheetDefaultsKt.DragHandleVerticalPadding, 1, null);
                composerStartRestartGroup.startReplaceableGroup(-363350248);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SheetDefaults.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(strM2032getStringNWtq28);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$1$1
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
                            androidx.compose.ui.semantics.SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, strM2032getStringNWtq28);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$1$1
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
                            androidx.compose.ui.semantics.SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, strM2032getStringNWtq28);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                int i12 = i6 >> 6;
                androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(modifierM628paddingVpY3zN4$default2, false, (kotlin.jvm.functions.Function1) objRememberedValue, 1, null), shape4, j4, 0L, 0.0f, 0.0f, null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1039573072, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i13) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C405@15484L171:SheetDefaults.kt#uh7d8r");
                        if ((i13 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-1039573072, i13, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle.<anonymous> (SheetDefaults.kt:405)");
                            }
                            androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.layout.SizeKt.m677sizeVpY3zN4(androidx.compose.ui.Modifier.INSTANCE, fM2848getDockedDragHandleWidthD9Ej5fM, f6), composer2, 0);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }), composerStartRestartGroup, (i12 & 112) | 12582912 | (i12 & 896), androidx.compose.material3.MenuKt.InTransitionDuration);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                shape2 = shape4;
                f3 = f6;
                f4 = fM2848getDockedDragHandleWidthD9Ej5fM;
                j2 = j4;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i7 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i8 != 0) {
                        fM2848getDockedDragHandleWidthD9Ej5fM = androidx.compose.material3.tokens.SheetBottomTokens.INSTANCE.m2848getDockedDragHandleWidthD9Ej5fM();
                    }
                    if (i4 != 0) {
                        fM2847getDockedDragHandleHeightD9Ej5fM = androidx.compose.material3.tokens.SheetBottomTokens.INSTANCE.m2847getDockedDragHandleHeightD9Ej5fM();
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        extraLarge = androidx.compose.material3.MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getExtraLarge();
                    }
                    if ((i2 & 16) != 0) {
                        jM3473copywmQWz5c$default = androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.getValue(androidx.compose.material3.tokens.SheetBottomTokens.INSTANCE.getDockedDragHandleColor(), composerStartRestartGroup, 6), 0.4f, 0.0f, 0.0f, 0.0f, 14, null);
                        i3 &= -57345;
                    }
                } else {
                    if (i7 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i8 != 0) {
                        fM2848getDockedDragHandleWidthD9Ej5fM = androidx.compose.material3.tokens.SheetBottomTokens.INSTANCE.m2848getDockedDragHandleWidthD9Ej5fM();
                    }
                    if (i4 != 0) {
                        fM2847getDockedDragHandleHeightD9Ej5fM = androidx.compose.material3.tokens.SheetBottomTokens.INSTANCE.m2847getDockedDragHandleHeightD9Ej5fM();
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        extraLarge = androidx.compose.material3.MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getExtraLarge();
                    }
                    if ((i2 & 16) != 0) {
                        jM3473copywmQWz5c$default = androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.getValue(androidx.compose.material3.tokens.SheetBottomTokens.INSTANCE.getDockedDragHandleColor(), composerStartRestartGroup, 6), 0.4f, 0.0f, 0.0f, 0.0f, 14, null);
                        i3 &= -57345;
                    }
                }
                i6 = i3;
                final float f7 = fM2847getDockedDragHandleHeightD9Ej5fM;
                androidx.compose.ui.graphics.Shape shape5 = extraLarge;
                long j5 = jM3473copywmQWz5c$default;
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1364277227, i6, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle (SheetDefaults.kt:396)");
                }
                androidx.compose.material3.Strings.Companion companion4 = androidx.compose.material3.Strings.INSTANCE;
                strM2032getStringNWtq28 = androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_bottom_sheet_drag_handle_description), composerStartRestartGroup, 0);
                androidx.compose.ui.Modifier modifierM628paddingVpY3zN4$default3 = androidx.compose.foundation.layout.PaddingKt.m628paddingVpY3zN4$default(companion, 0.0f, androidx.compose.material3.SheetDefaultsKt.DragHandleVerticalPadding, 1, null);
                composerStartRestartGroup.startReplaceableGroup(-363350248);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SheetDefaults.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(strM2032getStringNWtq28);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$1$1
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
                            androidx.compose.ui.semantics.SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, strM2032getStringNWtq28);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$1$1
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
                            androidx.compose.ui.semantics.SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, strM2032getStringNWtq28);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                int i13 = i6 >> 6;
                androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(modifierM628paddingVpY3zN4$default3, false, (kotlin.jvm.functions.Function1) objRememberedValue, 1, null), shape5, j5, 0L, 0.0f, 0.0f, null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1039573072, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i14) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C405@15484L171:SheetDefaults.kt#uh7d8r");
                        if ((i14 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-1039573072, i14, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle.<anonymous> (SheetDefaults.kt:405)");
                            }
                            androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.layout.SizeKt.m677sizeVpY3zN4(androidx.compose.ui.Modifier.INSTANCE, fM2848getDockedDragHandleWidthD9Ej5fM, f7), composer2, 0);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }), composerStartRestartGroup, (i13 & 112) | 12582912 | (i13 & 896), androidx.compose.material3.MenuKt.InTransitionDuration);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                shape2 = shape5;
                f3 = f7;
                f4 = fM2848getDockedDragHandleWidthD9Ej5fM;
                j2 = j5;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i14) {
                        this.$tmp1_rcvr.m1311DragHandlelgZ2HuY(companion, f4, f3, shape2, j2, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 48;
        fM2848getDockedDragHandleWidthD9Ej5fM = f;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                fM2847getDockedDragHandleHeightD9Ej5fM = f2;
                if (composerStartRestartGroup.changed(fM2847getDockedDragHandleHeightD9Ej5fM)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            if ((i & 3072) == 0) {
                if ((i2 & 8) == 0) {
                    extraLarge = shape;
                    if (composerStartRestartGroup.changed(extraLarge)) {
                    }
                    i3 |= i9;
                } else {
                    extraLarge = shape;
                }
                i3 |= i9;
            } else {
                extraLarge = shape;
            }
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    jM3473copywmQWz5c$default = j;
                    if (composerStartRestartGroup.changed(jM3473copywmQWz5c$default)) {
                    }
                    i3 |= i10;
                } else {
                    jM3473copywmQWz5c$default = j;
                }
                i3 |= i10;
            } else {
                jM3473copywmQWz5c$default = j;
            }
            if ((i3 & 9363) == 9362) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i7 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i8 != 0) {
                        fM2848getDockedDragHandleWidthD9Ej5fM = androidx.compose.material3.tokens.SheetBottomTokens.INSTANCE.m2848getDockedDragHandleWidthD9Ej5fM();
                    }
                    if (i4 != 0) {
                        fM2847getDockedDragHandleHeightD9Ej5fM = androidx.compose.material3.tokens.SheetBottomTokens.INSTANCE.m2847getDockedDragHandleHeightD9Ej5fM();
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        extraLarge = androidx.compose.material3.MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getExtraLarge();
                    }
                    if ((i2 & 16) != 0) {
                        jM3473copywmQWz5c$default = androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.getValue(androidx.compose.material3.tokens.SheetBottomTokens.INSTANCE.getDockedDragHandleColor(), composerStartRestartGroup, 6), 0.4f, 0.0f, 0.0f, 0.0f, 14, null);
                        i3 &= -57345;
                    }
                } else {
                    if (i7 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i8 != 0) {
                        fM2848getDockedDragHandleWidthD9Ej5fM = androidx.compose.material3.tokens.SheetBottomTokens.INSTANCE.m2848getDockedDragHandleWidthD9Ej5fM();
                    }
                    if (i4 != 0) {
                        fM2847getDockedDragHandleHeightD9Ej5fM = androidx.compose.material3.tokens.SheetBottomTokens.INSTANCE.m2847getDockedDragHandleHeightD9Ej5fM();
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        extraLarge = androidx.compose.material3.MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getExtraLarge();
                    }
                    if ((i2 & 16) != 0) {
                        jM3473copywmQWz5c$default = androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.getValue(androidx.compose.material3.tokens.SheetBottomTokens.INSTANCE.getDockedDragHandleColor(), composerStartRestartGroup, 6), 0.4f, 0.0f, 0.0f, 0.0f, 14, null);
                        i3 &= -57345;
                    }
                }
                i6 = i3;
                final float f8 = fM2847getDockedDragHandleHeightD9Ej5fM;
                androidx.compose.ui.graphics.Shape shape6 = extraLarge;
                long j6 = jM3473copywmQWz5c$default;
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1364277227, i6, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle (SheetDefaults.kt:396)");
                }
                androidx.compose.material3.Strings.Companion companion5 = androidx.compose.material3.Strings.INSTANCE;
                strM2032getStringNWtq28 = androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_bottom_sheet_drag_handle_description), composerStartRestartGroup, 0);
                androidx.compose.ui.Modifier modifierM628paddingVpY3zN4$default4 = androidx.compose.foundation.layout.PaddingKt.m628paddingVpY3zN4$default(companion, 0.0f, androidx.compose.material3.SheetDefaultsKt.DragHandleVerticalPadding, 1, null);
                composerStartRestartGroup.startReplaceableGroup(-363350248);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SheetDefaults.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(strM2032getStringNWtq28);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$1$1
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
                            androidx.compose.ui.semantics.SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, strM2032getStringNWtq28);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$1$1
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
                            androidx.compose.ui.semantics.SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, strM2032getStringNWtq28);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                int i14 = i6 >> 6;
                androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(modifierM628paddingVpY3zN4$default4, false, (kotlin.jvm.functions.Function1) objRememberedValue, 1, null), shape6, j6, 0L, 0.0f, 0.0f, null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1039573072, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$2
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
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C405@15484L171:SheetDefaults.kt#uh7d8r");
                        if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-1039573072, i15, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle.<anonymous> (SheetDefaults.kt:405)");
                            }
                            androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.layout.SizeKt.m677sizeVpY3zN4(androidx.compose.ui.Modifier.INSTANCE, fM2848getDockedDragHandleWidthD9Ej5fM, f8), composer2, 0);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }), composerStartRestartGroup, (i14 & 112) | 12582912 | (i14 & 896), androidx.compose.material3.MenuKt.InTransitionDuration);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                shape2 = shape6;
                f3 = f8;
                f4 = fM2848getDockedDragHandleWidthD9Ej5fM;
                j2 = j6;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i7 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i8 != 0) {
                        fM2848getDockedDragHandleWidthD9Ej5fM = androidx.compose.material3.tokens.SheetBottomTokens.INSTANCE.m2848getDockedDragHandleWidthD9Ej5fM();
                    }
                    if (i4 != 0) {
                        fM2847getDockedDragHandleHeightD9Ej5fM = androidx.compose.material3.tokens.SheetBottomTokens.INSTANCE.m2847getDockedDragHandleHeightD9Ej5fM();
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        extraLarge = androidx.compose.material3.MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getExtraLarge();
                    }
                    if ((i2 & 16) != 0) {
                        jM3473copywmQWz5c$default = androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.getValue(androidx.compose.material3.tokens.SheetBottomTokens.INSTANCE.getDockedDragHandleColor(), composerStartRestartGroup, 6), 0.4f, 0.0f, 0.0f, 0.0f, 14, null);
                        i3 &= -57345;
                    }
                } else {
                    if (i7 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i8 != 0) {
                        fM2848getDockedDragHandleWidthD9Ej5fM = androidx.compose.material3.tokens.SheetBottomTokens.INSTANCE.m2848getDockedDragHandleWidthD9Ej5fM();
                    }
                    if (i4 != 0) {
                        fM2847getDockedDragHandleHeightD9Ej5fM = androidx.compose.material3.tokens.SheetBottomTokens.INSTANCE.m2847getDockedDragHandleHeightD9Ej5fM();
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        extraLarge = androidx.compose.material3.MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getExtraLarge();
                    }
                    if ((i2 & 16) != 0) {
                        jM3473copywmQWz5c$default = androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.getValue(androidx.compose.material3.tokens.SheetBottomTokens.INSTANCE.getDockedDragHandleColor(), composerStartRestartGroup, 6), 0.4f, 0.0f, 0.0f, 0.0f, 14, null);
                        i3 &= -57345;
                    }
                }
                i6 = i3;
                final float f9 = fM2847getDockedDragHandleHeightD9Ej5fM;
                androidx.compose.ui.graphics.Shape shape7 = extraLarge;
                long j7 = jM3473copywmQWz5c$default;
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1364277227, i6, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle (SheetDefaults.kt:396)");
                }
                androidx.compose.material3.Strings.Companion companion6 = androidx.compose.material3.Strings.INSTANCE;
                strM2032getStringNWtq28 = androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_bottom_sheet_drag_handle_description), composerStartRestartGroup, 0);
                androidx.compose.ui.Modifier modifierM628paddingVpY3zN4$default5 = androidx.compose.foundation.layout.PaddingKt.m628paddingVpY3zN4$default(companion, 0.0f, androidx.compose.material3.SheetDefaultsKt.DragHandleVerticalPadding, 1, null);
                composerStartRestartGroup.startReplaceableGroup(-363350248);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SheetDefaults.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(strM2032getStringNWtq28);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$1$1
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
                            androidx.compose.ui.semantics.SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, strM2032getStringNWtq28);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$1$1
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
                            androidx.compose.ui.semantics.SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, strM2032getStringNWtq28);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                int i15 = i6 >> 6;
                androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(modifierM628paddingVpY3zN4$default5, false, (kotlin.jvm.functions.Function1) objRememberedValue, 1, null), shape7, j7, 0L, 0.0f, 0.0f, null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1039573072, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i16) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C405@15484L171:SheetDefaults.kt#uh7d8r");
                        if ((i16 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-1039573072, i16, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle.<anonymous> (SheetDefaults.kt:405)");
                            }
                            androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.layout.SizeKt.m677sizeVpY3zN4(androidx.compose.ui.Modifier.INSTANCE, fM2848getDockedDragHandleWidthD9Ej5fM, f9), composer2, 0);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }), composerStartRestartGroup, (i15 & 112) | 12582912 | (i15 & 896), androidx.compose.material3.MenuKt.InTransitionDuration);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                shape2 = shape7;
                f3 = f9;
                f4 = fM2848getDockedDragHandleWidthD9Ej5fM;
                j2 = j7;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i16) {
                        this.$tmp1_rcvr.m1311DragHandlelgZ2HuY(companion, f4, f3, shape2, j2, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 384;
        fM2847getDockedDragHandleHeightD9Ej5fM = f2;
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                extraLarge = shape;
                if (composerStartRestartGroup.changed(extraLarge)) {
                }
                i3 |= i9;
            } else {
                extraLarge = shape;
            }
            i3 |= i9;
        } else {
            extraLarge = shape;
        }
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                jM3473copywmQWz5c$default = j;
                if (composerStartRestartGroup.changed(jM3473copywmQWz5c$default)) {
                }
                i3 |= i10;
            } else {
                jM3473copywmQWz5c$default = j;
            }
            i3 |= i10;
        } else {
            jM3473copywmQWz5c$default = j;
        }
        if ((i3 & 9363) == 9362) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i7 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i8 != 0) {
                    fM2848getDockedDragHandleWidthD9Ej5fM = androidx.compose.material3.tokens.SheetBottomTokens.INSTANCE.m2848getDockedDragHandleWidthD9Ej5fM();
                }
                if (i4 != 0) {
                    fM2847getDockedDragHandleHeightD9Ej5fM = androidx.compose.material3.tokens.SheetBottomTokens.INSTANCE.m2847getDockedDragHandleHeightD9Ej5fM();
                }
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                    extraLarge = androidx.compose.material3.MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getExtraLarge();
                }
                if ((i2 & 16) != 0) {
                    jM3473copywmQWz5c$default = androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.getValue(androidx.compose.material3.tokens.SheetBottomTokens.INSTANCE.getDockedDragHandleColor(), composerStartRestartGroup, 6), 0.4f, 0.0f, 0.0f, 0.0f, 14, null);
                    i3 &= -57345;
                }
            } else {
                if (i7 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i8 != 0) {
                    fM2848getDockedDragHandleWidthD9Ej5fM = androidx.compose.material3.tokens.SheetBottomTokens.INSTANCE.m2848getDockedDragHandleWidthD9Ej5fM();
                }
                if (i4 != 0) {
                    fM2847getDockedDragHandleHeightD9Ej5fM = androidx.compose.material3.tokens.SheetBottomTokens.INSTANCE.m2847getDockedDragHandleHeightD9Ej5fM();
                }
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                    extraLarge = androidx.compose.material3.MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getExtraLarge();
                }
                if ((i2 & 16) != 0) {
                    jM3473copywmQWz5c$default = androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.getValue(androidx.compose.material3.tokens.SheetBottomTokens.INSTANCE.getDockedDragHandleColor(), composerStartRestartGroup, 6), 0.4f, 0.0f, 0.0f, 0.0f, 14, null);
                    i3 &= -57345;
                }
            }
            i6 = i3;
            final float f10 = fM2847getDockedDragHandleHeightD9Ej5fM;
            androidx.compose.ui.graphics.Shape shape8 = extraLarge;
            long j8 = jM3473copywmQWz5c$default;
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1364277227, i6, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle (SheetDefaults.kt:396)");
            }
            androidx.compose.material3.Strings.Companion companion7 = androidx.compose.material3.Strings.INSTANCE;
            strM2032getStringNWtq28 = androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_bottom_sheet_drag_handle_description), composerStartRestartGroup, 0);
            androidx.compose.ui.Modifier modifierM628paddingVpY3zN4$default6 = androidx.compose.foundation.layout.PaddingKt.m628paddingVpY3zN4$default(companion, 0.0f, androidx.compose.material3.SheetDefaultsKt.DragHandleVerticalPadding, 1, null);
            composerStartRestartGroup.startReplaceableGroup(-363350248);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SheetDefaults.kt#9igjgp");
            zChanged = composerStartRestartGroup.changed(strM2032getStringNWtq28);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$1$1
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
                        androidx.compose.ui.semantics.SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, strM2032getStringNWtq28);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$1$1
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
                        androidx.compose.ui.semantics.SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, strM2032getStringNWtq28);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            int i16 = i6 >> 6;
            androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(modifierM628paddingVpY3zN4$default6, false, (kotlin.jvm.functions.Function1) objRememberedValue, 1, null), shape8, j8, 0L, 0.0f, 0.0f, null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1039573072, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                    invoke(composer2, num.intValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.Composer composer2, int i17) {
                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C405@15484L171:SheetDefaults.kt#uh7d8r");
                    if ((i17 & 3) != 2 || !composer2.getSkipping()) {
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-1039573072, i17, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle.<anonymous> (SheetDefaults.kt:405)");
                        }
                        androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.layout.SizeKt.m677sizeVpY3zN4(androidx.compose.ui.Modifier.INSTANCE, fM2848getDockedDragHandleWidthD9Ej5fM, f10), composer2, 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    composer2.skipToGroupEnd();
                }
            }), composerStartRestartGroup, (i16 & 112) | 12582912 | (i16 & 896), androidx.compose.material3.MenuKt.InTransitionDuration);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            shape2 = shape8;
            f3 = f10;
            f4 = fM2848getDockedDragHandleWidthD9Ej5fM;
            j2 = j8;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i7 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i8 != 0) {
                    fM2848getDockedDragHandleWidthD9Ej5fM = androidx.compose.material3.tokens.SheetBottomTokens.INSTANCE.m2848getDockedDragHandleWidthD9Ej5fM();
                }
                if (i4 != 0) {
                    fM2847getDockedDragHandleHeightD9Ej5fM = androidx.compose.material3.tokens.SheetBottomTokens.INSTANCE.m2847getDockedDragHandleHeightD9Ej5fM();
                }
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                    extraLarge = androidx.compose.material3.MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getExtraLarge();
                }
                if ((i2 & 16) != 0) {
                    jM3473copywmQWz5c$default = androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.getValue(androidx.compose.material3.tokens.SheetBottomTokens.INSTANCE.getDockedDragHandleColor(), composerStartRestartGroup, 6), 0.4f, 0.0f, 0.0f, 0.0f, 14, null);
                    i3 &= -57345;
                }
            } else {
                if (i7 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i8 != 0) {
                    fM2848getDockedDragHandleWidthD9Ej5fM = androidx.compose.material3.tokens.SheetBottomTokens.INSTANCE.m2848getDockedDragHandleWidthD9Ej5fM();
                }
                if (i4 != 0) {
                    fM2847getDockedDragHandleHeightD9Ej5fM = androidx.compose.material3.tokens.SheetBottomTokens.INSTANCE.m2847getDockedDragHandleHeightD9Ej5fM();
                }
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                    extraLarge = androidx.compose.material3.MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getExtraLarge();
                }
                if ((i2 & 16) != 0) {
                    jM3473copywmQWz5c$default = androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.getValue(androidx.compose.material3.tokens.SheetBottomTokens.INSTANCE.getDockedDragHandleColor(), composerStartRestartGroup, 6), 0.4f, 0.0f, 0.0f, 0.0f, 14, null);
                    i3 &= -57345;
                }
            }
            i6 = i3;
            final float f11 = fM2847getDockedDragHandleHeightD9Ej5fM;
            androidx.compose.ui.graphics.Shape shape9 = extraLarge;
            long j9 = jM3473copywmQWz5c$default;
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1364277227, i6, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle (SheetDefaults.kt:396)");
            }
            androidx.compose.material3.Strings.Companion companion8 = androidx.compose.material3.Strings.INSTANCE;
            strM2032getStringNWtq28 = androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_bottom_sheet_drag_handle_description), composerStartRestartGroup, 0);
            androidx.compose.ui.Modifier modifierM628paddingVpY3zN4$default7 = androidx.compose.foundation.layout.PaddingKt.m628paddingVpY3zN4$default(companion, 0.0f, androidx.compose.material3.SheetDefaultsKt.DragHandleVerticalPadding, 1, null);
            composerStartRestartGroup.startReplaceableGroup(-363350248);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SheetDefaults.kt#9igjgp");
            zChanged = composerStartRestartGroup.changed(strM2032getStringNWtq28);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$1$1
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
                        androidx.compose.ui.semantics.SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, strM2032getStringNWtq28);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$1$1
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
                        androidx.compose.ui.semantics.SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, strM2032getStringNWtq28);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            int i17 = i6 >> 6;
            androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(modifierM628paddingVpY3zN4$default7, false, (kotlin.jvm.functions.Function1) objRememberedValue, 1, null), shape9, j9, 0L, 0.0f, 0.0f, null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1039573072, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                    invoke(composer2, num.intValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.Composer composer2, int i18) {
                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C405@15484L171:SheetDefaults.kt#uh7d8r");
                    if ((i18 & 3) != 2 || !composer2.getSkipping()) {
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-1039573072, i18, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle.<anonymous> (SheetDefaults.kt:405)");
                        }
                        androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.layout.SizeKt.m677sizeVpY3zN4(androidx.compose.ui.Modifier.INSTANCE, fM2848getDockedDragHandleWidthD9Ej5fM, f11), composer2, 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    composer2.skipToGroupEnd();
                }
            }), composerStartRestartGroup, (i17 & 112) | 12582912 | (i17 & 896), androidx.compose.material3.MenuKt.InTransitionDuration);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            shape2 = shape9;
            f3 = f11;
            f4 = fM2848getDockedDragHandleWidthD9Ej5fM;
            j2 = j9;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                    invoke(composer2, num.intValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.Composer composer2, int i18) {
                    this.$tmp1_rcvr.m1311DragHandlelgZ2HuY(companion, f4, f3, shape2, j2, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
    }
}
