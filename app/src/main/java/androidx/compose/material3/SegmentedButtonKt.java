package androidx.compose.material3;

/* JADX INFO: compiled from: SegmentedButton.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000v\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aD\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\u001c\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a3\u0010\u0011\u001a\u00020\u00062\u0011\u0010\u0012\u001a\r\u0012\u0004\u0012\u00020\u00060\u0013¢\u0006\u0002\b\r2\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u00060\u0013¢\u0006\u0002\b\rH\u0003¢\u0006\u0002\u0010\u0014\u001aD\u0010\u0015\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\u001c\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0010\u001a\u008f\u0001\u0010\u0018\u001a\u00020\u0006*\u00020\f2\u0006\u0010\u0019\u001a\u00020\u001a2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00060\u000b2\u0006\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\u001e\u001a\u00020\u001a2\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$2\u0013\b\u0002\u0010\u0012\u001a\r\u0012\u0004\u0012\u00020\u00060\u0013¢\u0006\u0002\b\r2\u0011\u0010%\u001a\r\u0012\u0004\u0012\u00020\u00060\u0013¢\u0006\u0002\b\rH\u0007¢\u0006\u0002\u0010&\u001a\u0089\u0001\u0010\u0018\u001a\u00020\u0006*\u00020\u00162\u0006\u0010'\u001a\u00020\u001a2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00060\u00132\u0006\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\u001e\u001a\u00020\u001a2\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$2\u0013\b\u0002\u0010\u0012\u001a\r\u0012\u0004\u0012\u00020\u00060\u0013¢\u0006\u0002\b\r2\u0011\u0010%\u001a\r\u0012\u0004\u0012\u00020\u00060\u0013¢\u0006\u0002\b\rH\u0007¢\u0006\u0002\u0010)\u001a\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+*\u00020-H\u0003¢\u0006\u0002\u0010.\u001a\"\u0010/\u001a\u00020\b*\u00020\b2\u0006\u0010\u0019\u001a\u00020\u001a2\f\u00100\u001a\b\u0012\u0004\u0012\u00020,0+H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00061"}, d2 = {"CheckedZIndexFactor", "", "IconSpacing", "Landroidx/compose/ui/unit/Dp;", "F", "MultiChoiceSegmentedButtonRow", "", "modifier", "Landroidx/compose/ui/Modifier;", "space", "content", "Lkotlin/Function1;", "Landroidx/compose/material3/MultiChoiceSegmentedButtonRowScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "MultiChoiceSegmentedButtonRow-uFdPcIQ", "(Landroidx/compose/ui/Modifier;FLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "SegmentedButtonContent", "icon", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "SingleChoiceSegmentedButtonRow", "Landroidx/compose/material3/SingleChoiceSegmentedButtonRowScope;", "SingleChoiceSegmentedButtonRow-uFdPcIQ", "SegmentedButton", "checked", "", "onCheckedChange", "shape", "Landroidx/compose/ui/graphics/Shape;", "enabled", "colors", "Landroidx/compose/material3/SegmentedButtonColors;", "border", "Landroidx/compose/foundation/BorderStroke;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "label", "(Landroidx/compose/material3/MultiChoiceSegmentedButtonRowScope;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/ui/Modifier;ZLandroidx/compose/material3/SegmentedButtonColors;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "selected", "onClick", "(Landroidx/compose/material3/SingleChoiceSegmentedButtonRowScope;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/ui/Modifier;ZLandroidx/compose/material3/SegmentedButtonColors;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "interactionCountAsState", "Landroidx/compose/runtime/State;", "", "Landroidx/compose/foundation/interaction/InteractionSource;", "(Landroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "interactionZIndex", "interactionCount", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SegmentedButtonKt {
    private static final float CheckedZIndexFactor = 5.0f;
    private static final float IconSpacing = androidx.compose.ui.unit.Dp.m5795constructorimpl(8);

    /* JADX WARN: Code duplicated, block: B:100:0x011d  */
    /* JADX WARN: Code duplicated, block: B:102:0x0123  */
    /* JADX WARN: Code duplicated, block: B:103:0x0126  */
    /* JADX WARN: Code duplicated, block: B:107:0x012e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0131  */
    /* JADX WARN: Code duplicated, block: B:110:0x0135  */
    /* JADX WARN: Code duplicated, block: B:112:0x013b  */
    /* JADX WARN: Code duplicated, block: B:113:0x013d  */
    /* JADX WARN: Code duplicated, block: B:115:0x0141  */
    /* JADX WARN: Code duplicated, block: B:118:0x014d  */
    /* JADX WARN: Code duplicated, block: B:124:0x016c  */
    /* JADX WARN: Code duplicated, block: B:126:0x017a  */
    /* JADX WARN: Code duplicated, block: B:136:0x019f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:137:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:138:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:140:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:141:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:144:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:145:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:148:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:149:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:151:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:153:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:155:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:157:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:158:0x0210  */
    /* JADX WARN: Code duplicated, block: B:162:0x0228  */
    /* JADX WARN: Code duplicated, block: B:165:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:169:0x02df  */
    /* JADX WARN: Code duplicated, block: B:171:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x009f  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:62:0x00af  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:72:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:79:0x00de  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:90:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:92:0x0105  */
    /* JADX WARN: Code duplicated, block: B:93:0x0108  */
    /* JADX WARN: Code duplicated, block: B:97:0x0112  */
    /* JADX WARN: Code duplicated, block: B:98:0x0117  */
    public static final void SegmentedButton(final androidx.compose.material3.MultiChoiceSegmentedButtonRowScope multiChoiceSegmentedButtonRowScope, final boolean z, final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> function1, final androidx.compose.ui.graphics.Shape shape, androidx.compose.ui.Modifier modifier, boolean z2, androidx.compose.material3.SegmentedButtonColors segmentedButtonColors, androidx.compose.foundation.BorderStroke borderStroke, androidx.compose.foundation.interaction.MutableInteractionSource mutableInteractionSource, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function2, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function3, androidx.compose.runtime.Composer composer, final int i, final int i2, final int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        androidx.compose.ui.Modifier.Companion companion;
        boolean z3;
        androidx.compose.material3.SegmentedButtonColors segmentedButtonColorsColors;
        androidx.compose.foundation.BorderStroke borderStrokeM1885borderStrokel07J4OM$default;
        androidx.compose.foundation.interaction.MutableInteractionSource mutableInteractionSource2;
        kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function2ComposableLambda;
        androidx.compose.foundation.interaction.MutableInteractionSource mutableInteractionSource3;
        androidx.compose.ui.Modifier modifier2;
        androidx.compose.material3.SegmentedButtonColors segmentedButtonColors2;
        androidx.compose.foundation.BorderStroke borderStroke2;
        int i13;
        boolean z4;
        java.lang.Object objRememberedValue;
        androidx.compose.runtime.Composer composer2;
        final androidx.compose.material3.SegmentedButtonColors segmentedButtonColors3;
        final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function4;
        final androidx.compose.ui.Modifier modifier3;
        final androidx.compose.foundation.BorderStroke borderStroke3;
        final androidx.compose.foundation.interaction.MutableInteractionSource mutableInteractionSource4;
        final boolean z5;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        int i14;
        int i15;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(-1596038053);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(SegmentedButton)P(1,8,9,7,3,2!1,5)134@6782L8,138@6959L39,144@7288L25,146@7319L585:SegmentedButton.kt#uh7d8r");
        if ((Integer.MIN_VALUE & i3) != 0) {
            i4 = i | 6;
        } else if ((i & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(multiChoiceSegmentedButtonRowScope) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i3 & 1) != 0) {
            i4 |= 48;
        } else if ((i & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i3 & 2) != 0) {
            i4 |= 384;
        } else if ((i & 384) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        if ((i3 & 4) != 0) {
            i4 |= 3072;
        } else if ((i & 3072) == 0) {
            i4 |= composerStartRestartGroup.changed(shape) ? 2048 : 1024;
        }
        int i16 = i3 & 8;
        if (i16 == 0) {
            if ((i & 24576) == 0) {
                i4 |= composerStartRestartGroup.changed(modifier) ? 16384 : 8192;
            }
            i5 = i3 & 16;
            if (i5 != 0) {
                if ((196608 & i) == 0) {
                    if (composerStartRestartGroup.changed(z2)) {
                        i6 = 131072;
                    } else {
                        i6 = 65536;
                    }
                    i4 |= i6;
                }
                if ((i & 1572864) != 0) {
                    if ((i3 & 32) == 0 || !composerStartRestartGroup.changed(segmentedButtonColors)) {
                        i15 = 524288;
                    } else {
                        i15 = 1048576;
                    }
                    i4 |= i15;
                }
                if ((i & 12582912) != 0) {
                    if ((i3 & 64) == 0 || !composerStartRestartGroup.changed(borderStroke)) {
                        i14 = 4194304;
                    } else {
                        i14 = 8388608;
                    }
                    i4 |= i14;
                }
                i7 = i3 & 128;
                if (i7 != 0) {
                    i4 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                        i8 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                    } else {
                        i8 = 33554432;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 256;
                if (i9 != 0) {
                    i4 |= 805306368;
                } else if ((i & 805306368) == 0) {
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i10 = 536870912;
                    } else {
                        i10 = 268435456;
                    }
                    i4 |= i10;
                }
                if ((i3 & 512) != 0) {
                    i11 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i12 = 4;
                    } else {
                        i12 = 2;
                    }
                    i11 = i2 | i12;
                } else {
                    i11 = i2;
                }
                if ((i4 & 306783379) == 306783378 || (i11 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                        if (i16 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i5 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i3 & 32) != 0) {
                            segmentedButtonColorsColors = androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                            i4 &= -3670017;
                        } else {
                            segmentedButtonColorsColors = segmentedButtonColors;
                        }
                        if ((i3 & 64) != 0) {
                            borderStrokeM1885borderStrokel07J4OM$default = androidx.compose.material3.SegmentedButtonDefaults.m1885borderStrokel07J4OM$default(androidx.compose.material3.SegmentedButtonDefaults.INSTANCE, segmentedButtonColorsColors.m1869borderColorWaAFU9c$material3_release(z3, z), 0.0f, 2, null);
                            i4 &= -29360129;
                        } else {
                            borderStrokeM1885borderStrokel07J4OM$default = borderStroke;
                        }
                        if (i7 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(-773603666);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SegmentedButton.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if (i9 != 0) {
                            function2ComposableLambda = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 970447394, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                    invoke(composer3, num.intValue());
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.runtime.Composer composer3, int i17) {
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C139@7061L13:SegmentedButton.kt#uh7d8r");
                                    if ((i17 & 3) == 2 && composer3.getSkipping()) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventStart(970447394, i17, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:139)");
                                    }
                                    androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.Icon(z, null, null, composer3, 3072, 6);
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    }
                                }
                            });
                        } else {
                            function2ComposableLambda = function2;
                        }
                        mutableInteractionSource3 = mutableInteractionSource2;
                        modifier2 = companion;
                        segmentedButtonColors2 = segmentedButtonColorsColors;
                        borderStroke2 = borderStrokeM1885borderStrokel07J4OM$default;
                        boolean z6 = z3;
                        i13 = i4;
                        z4 = z6;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        if ((i3 & 32) != 0) {
                            i4 &= -3670017;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -29360129;
                        }
                        modifier2 = modifier;
                        segmentedButtonColors2 = segmentedButtonColors;
                        borderStroke2 = borderStroke;
                        mutableInteractionSource3 = mutableInteractionSource;
                        function2ComposableLambda = function2;
                        i13 = i4;
                        z4 = z2;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-1596038053, i13, i11, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:141)");
                    }
                    int i17 = i13;
                    int i18 = (i17 >> 24) & 14;
                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function5 = function2ComposableLambda;
                    int i19 = i17 >> 3;
                    int i20 = i19 & 14;
                    androidx.compose.material3.SegmentedButtonColors segmentedButtonColors4 = segmentedButtonColors2;
                    boolean z7 = z4;
                    composer2 = composerStartRestartGroup;
                    androidx.compose.material3.SurfaceKt.m2044Surfaced85dljk(z, function1, androidx.compose.foundation.layout.SizeKt.m659defaultMinSizeVpY3zN4(interactionZIndex(androidx.compose.foundation.layout.RowScope.weight$default(multiChoiceSegmentedButtonRowScope, modifier2, 1.0f, false, 2, null), z, interactionCountAsState(mutableInteractionSource3, composerStartRestartGroup, i18)), androidx.compose.material3.ButtonDefaults.INSTANCE.m1340getMinWidthD9Ej5fM(), androidx.compose.material3.ButtonDefaults.INSTANCE.m1339getMinHeightD9Ej5fM()), z7, shape, segmentedButtonColors2.m1870containerColorWaAFU9c$material3_release(z4, z), segmentedButtonColors2.m1871contentColorWaAFU9c$material3_release(z4, z), 0.0f, 0.0f, borderStroke2, mutableInteractionSource3, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 1635710341, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.3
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
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C163@7863L35:SegmentedButton.kt#uh7d8r");
                            if ((i21 & 3) == 2 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(1635710341, i21, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:163)");
                            }
                            androidx.compose.material3.SegmentedButtonKt.SegmentedButtonContent(function5, function3, composer3, 0);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                        }
                    }), composer2, (i19 & 112) | i20 | ((i17 >> 6) & 7168) | (57344 & (i17 << 3)) | (1879048192 & (i17 << 6)), i18 | 48, 384);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    segmentedButtonColors3 = segmentedButtonColors4;
                    function4 = function5;
                    modifier3 = modifier2;
                    borderStroke3 = borderStroke2;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    z5 = z7;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    z5 = z2;
                    segmentedButtonColors3 = segmentedButtonColors;
                    borderStroke3 = borderStroke;
                    mutableInteractionSource4 = mutableInteractionSource;
                    function4 = function2;
                    composer2 = composerStartRestartGroup;
                    modifier3 = modifier;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.4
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
                            androidx.compose.material3.SegmentedButtonKt.SegmentedButton(multiChoiceSegmentedButtonRowScope, z, function1, shape, modifier3, z5, segmentedButtonColors3, borderStroke3, mutableInteractionSource4, function4, function3, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                        }
                    });
                }
            }
            i4 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            if ((i & 1572864) != 0) {
                if ((i3 & 32) == 0) {
                    i15 = 524288;
                } else {
                    i15 = 524288;
                }
                i4 |= i15;
            }
            if ((i & 12582912) != 0) {
                if ((i3 & 64) == 0) {
                    i14 = 4194304;
                } else {
                    i14 = 4194304;
                }
                i4 |= i14;
            }
            i7 = i3 & 128;
            if (i7 != 0) {
                i4 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                    i8 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                } else {
                    i8 = 33554432;
                }
                i4 |= i8;
            }
            i9 = i3 & 256;
            if (i9 != 0) {
                i4 |= 805306368;
            } else if ((i & 805306368) == 0) {
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i10 = 536870912;
                } else {
                    i10 = 268435456;
                }
                i4 |= i10;
            }
            if ((i3 & 512) != 0) {
                i11 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i12 = 4;
                } else {
                    i12 = 2;
                }
                i11 = i2 | i12;
            } else {
                i11 = i2;
            }
            if ((i4 & 306783379) == 306783378) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i16 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i3 & 32) != 0) {
                        segmentedButtonColorsColors = androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        segmentedButtonColorsColors = segmentedButtonColors;
                    }
                    if ((i3 & 64) != 0) {
                        borderStrokeM1885borderStrokel07J4OM$default = androidx.compose.material3.SegmentedButtonDefaults.m1885borderStrokel07J4OM$default(androidx.compose.material3.SegmentedButtonDefaults.INSTANCE, segmentedButtonColorsColors.m1869borderColorWaAFU9c$material3_release(z3, z), 0.0f, 2, null);
                        i4 &= -29360129;
                    } else {
                        borderStrokeM1885borderStrokel07J4OM$default = borderStroke;
                    }
                    if (i7 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(-773603666);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SegmentedButton.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i9 != 0) {
                        function2ComposableLambda = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 970447394, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                invoke(composer3, num.intValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.runtime.Composer composer3, int i110) {
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C139@7061L13:SegmentedButton.kt#uh7d8r");
                                if ((i110 & 3) == 2 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(970447394, i110, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:139)");
                                }
                                androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.Icon(z, null, null, composer3, 3072, 6);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                }
                            }
                        });
                    } else {
                        function2ComposableLambda = function2;
                    }
                    mutableInteractionSource3 = mutableInteractionSource2;
                    modifier2 = companion;
                    segmentedButtonColors2 = segmentedButtonColorsColors;
                    borderStroke2 = borderStrokeM1885borderStrokel07J4OM$default;
                    boolean z8 = z3;
                    i13 = i4;
                    z4 = z8;
                } else {
                    if (i16 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i3 & 32) != 0) {
                        segmentedButtonColorsColors = androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        segmentedButtonColorsColors = segmentedButtonColors;
                    }
                    if ((i3 & 64) != 0) {
                        borderStrokeM1885borderStrokel07J4OM$default = androidx.compose.material3.SegmentedButtonDefaults.m1885borderStrokel07J4OM$default(androidx.compose.material3.SegmentedButtonDefaults.INSTANCE, segmentedButtonColorsColors.m1869borderColorWaAFU9c$material3_release(z3, z), 0.0f, 2, null);
                        i4 &= -29360129;
                    } else {
                        borderStrokeM1885borderStrokel07J4OM$default = borderStroke;
                    }
                    if (i7 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(-773603666);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SegmentedButton.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i9 != 0) {
                        function2ComposableLambda = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 970447394, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                invoke(composer3, num.intValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.runtime.Composer composer3, int i110) {
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C139@7061L13:SegmentedButton.kt#uh7d8r");
                                if ((i110 & 3) == 2 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(970447394, i110, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:139)");
                                }
                                androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.Icon(z, null, null, composer3, 3072, 6);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                }
                            }
                        });
                    } else {
                        function2ComposableLambda = function2;
                    }
                    mutableInteractionSource3 = mutableInteractionSource2;
                    modifier2 = companion;
                    segmentedButtonColors2 = segmentedButtonColorsColors;
                    borderStroke2 = borderStrokeM1885borderStrokel07J4OM$default;
                    boolean z9 = z3;
                    i13 = i4;
                    z4 = z9;
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1596038053, i13, i11, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:141)");
                }
                int i110 = i13;
                int i111 = (i110 >> 24) & 14;
                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function6 = function2ComposableLambda;
                int i112 = i110 >> 3;
                int i21 = i112 & 14;
                androidx.compose.material3.SegmentedButtonColors segmentedButtonColors5 = segmentedButtonColors2;
                boolean z10 = z4;
                composer2 = composerStartRestartGroup;
                androidx.compose.material3.SurfaceKt.m2044Surfaced85dljk(z, function1, androidx.compose.foundation.layout.SizeKt.m659defaultMinSizeVpY3zN4(interactionZIndex(androidx.compose.foundation.layout.RowScope.weight$default(multiChoiceSegmentedButtonRowScope, modifier2, 1.0f, false, 2, null), z, interactionCountAsState(mutableInteractionSource3, composerStartRestartGroup, i111)), androidx.compose.material3.ButtonDefaults.INSTANCE.m1340getMinWidthD9Ej5fM(), androidx.compose.material3.ButtonDefaults.INSTANCE.m1339getMinHeightD9Ej5fM()), z10, shape, segmentedButtonColors2.m1870containerColorWaAFU9c$material3_release(z4, z), segmentedButtonColors2.m1871contentColorWaAFU9c$material3_release(z4, z), 0.0f, 0.0f, borderStroke2, mutableInteractionSource3, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 1635710341, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.3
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

                    public final void invoke(androidx.compose.runtime.Composer composer3, int i22) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C163@7863L35:SegmentedButton.kt#uh7d8r");
                        if ((i22 & 3) == 2 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(1635710341, i22, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:163)");
                        }
                        androidx.compose.material3.SegmentedButtonKt.SegmentedButtonContent(function6, function3, composer3, 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                    }
                }), composer2, (i112 & 112) | i21 | ((i110 >> 6) & 7168) | (57344 & (i110 << 3)) | (1879048192 & (i110 << 6)), i111 | 48, 384);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                segmentedButtonColors3 = segmentedButtonColors5;
                function4 = function6;
                modifier3 = modifier2;
                borderStroke3 = borderStroke2;
                mutableInteractionSource4 = mutableInteractionSource3;
                z5 = z10;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i16 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i3 & 32) != 0) {
                        segmentedButtonColorsColors = androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        segmentedButtonColorsColors = segmentedButtonColors;
                    }
                    if ((i3 & 64) != 0) {
                        borderStrokeM1885borderStrokel07J4OM$default = androidx.compose.material3.SegmentedButtonDefaults.m1885borderStrokel07J4OM$default(androidx.compose.material3.SegmentedButtonDefaults.INSTANCE, segmentedButtonColorsColors.m1869borderColorWaAFU9c$material3_release(z3, z), 0.0f, 2, null);
                        i4 &= -29360129;
                    } else {
                        borderStrokeM1885borderStrokel07J4OM$default = borderStroke;
                    }
                    if (i7 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(-773603666);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SegmentedButton.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i9 != 0) {
                        function2ComposableLambda = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 970447394, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                invoke(composer3, num.intValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.runtime.Composer composer3, int i113) {
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C139@7061L13:SegmentedButton.kt#uh7d8r");
                                if ((i113 & 3) == 2 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(970447394, i113, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:139)");
                                }
                                androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.Icon(z, null, null, composer3, 3072, 6);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                }
                            }
                        });
                    } else {
                        function2ComposableLambda = function2;
                    }
                    mutableInteractionSource3 = mutableInteractionSource2;
                    modifier2 = companion;
                    segmentedButtonColors2 = segmentedButtonColorsColors;
                    borderStroke2 = borderStrokeM1885borderStrokel07J4OM$default;
                    boolean z11 = z3;
                    i13 = i4;
                    z4 = z11;
                } else {
                    if (i16 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i3 & 32) != 0) {
                        segmentedButtonColorsColors = androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        segmentedButtonColorsColors = segmentedButtonColors;
                    }
                    if ((i3 & 64) != 0) {
                        borderStrokeM1885borderStrokel07J4OM$default = androidx.compose.material3.SegmentedButtonDefaults.m1885borderStrokel07J4OM$default(androidx.compose.material3.SegmentedButtonDefaults.INSTANCE, segmentedButtonColorsColors.m1869borderColorWaAFU9c$material3_release(z3, z), 0.0f, 2, null);
                        i4 &= -29360129;
                    } else {
                        borderStrokeM1885borderStrokel07J4OM$default = borderStroke;
                    }
                    if (i7 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(-773603666);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SegmentedButton.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i9 != 0) {
                        function2ComposableLambda = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 970447394, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                invoke(composer3, num.intValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.runtime.Composer composer3, int i113) {
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C139@7061L13:SegmentedButton.kt#uh7d8r");
                                if ((i113 & 3) == 2 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(970447394, i113, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:139)");
                                }
                                androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.Icon(z, null, null, composer3, 3072, 6);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                }
                            }
                        });
                    } else {
                        function2ComposableLambda = function2;
                    }
                    mutableInteractionSource3 = mutableInteractionSource2;
                    modifier2 = companion;
                    segmentedButtonColors2 = segmentedButtonColorsColors;
                    borderStroke2 = borderStrokeM1885borderStrokel07J4OM$default;
                    boolean z12 = z3;
                    i13 = i4;
                    z4 = z12;
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1596038053, i13, i11, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:141)");
                }
                int i113 = i13;
                int i114 = (i113 >> 24) & 14;
                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function7 = function2ComposableLambda;
                int i115 = i113 >> 3;
                int i22 = i115 & 14;
                androidx.compose.material3.SegmentedButtonColors segmentedButtonColors6 = segmentedButtonColors2;
                boolean z13 = z4;
                composer2 = composerStartRestartGroup;
                androidx.compose.material3.SurfaceKt.m2044Surfaced85dljk(z, function1, androidx.compose.foundation.layout.SizeKt.m659defaultMinSizeVpY3zN4(interactionZIndex(androidx.compose.foundation.layout.RowScope.weight$default(multiChoiceSegmentedButtonRowScope, modifier2, 1.0f, false, 2, null), z, interactionCountAsState(mutableInteractionSource3, composerStartRestartGroup, i114)), androidx.compose.material3.ButtonDefaults.INSTANCE.m1340getMinWidthD9Ej5fM(), androidx.compose.material3.ButtonDefaults.INSTANCE.m1339getMinHeightD9Ej5fM()), z13, shape, segmentedButtonColors2.m1870containerColorWaAFU9c$material3_release(z4, z), segmentedButtonColors2.m1871contentColorWaAFU9c$material3_release(z4, z), 0.0f, 0.0f, borderStroke2, mutableInteractionSource3, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 1635710341, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.3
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
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C163@7863L35:SegmentedButton.kt#uh7d8r");
                        if ((i23 & 3) == 2 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(1635710341, i23, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:163)");
                        }
                        androidx.compose.material3.SegmentedButtonKt.SegmentedButtonContent(function7, function3, composer3, 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                    }
                }), composer2, (i115 & 112) | i22 | ((i113 >> 6) & 7168) | (57344 & (i113 << 3)) | (1879048192 & (i113 << 6)), i114 | 48, 384);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                segmentedButtonColors3 = segmentedButtonColors6;
                function4 = function7;
                modifier3 = modifier2;
                borderStroke3 = borderStroke2;
                mutableInteractionSource4 = mutableInteractionSource3;
                z5 = z13;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.4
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
                        androidx.compose.material3.SegmentedButtonKt.SegmentedButton(multiChoiceSegmentedButtonRowScope, z, function1, shape, modifier3, z5, segmentedButtonColors3, borderStroke3, mutableInteractionSource4, function4, function3, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                    }
                });
            }
        }
        i4 |= 24576;
        i5 = i3 & 16;
        if (i5 != 0) {
            if ((196608 & i) == 0) {
                if (composerStartRestartGroup.changed(z2)) {
                    i6 = 131072;
                } else {
                    i6 = 65536;
                }
                i4 |= i6;
            }
            if ((i & 1572864) != 0) {
                if ((i3 & 32) == 0) {
                    i15 = 524288;
                } else {
                    i15 = 524288;
                }
                i4 |= i15;
            }
            if ((i & 12582912) != 0) {
                if ((i3 & 64) == 0) {
                    i14 = 4194304;
                } else {
                    i14 = 4194304;
                }
                i4 |= i14;
            }
            i7 = i3 & 128;
            if (i7 != 0) {
                i4 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                    i8 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                } else {
                    i8 = 33554432;
                }
                i4 |= i8;
            }
            i9 = i3 & 256;
            if (i9 != 0) {
                i4 |= 805306368;
            } else if ((i & 805306368) == 0) {
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i10 = 536870912;
                } else {
                    i10 = 268435456;
                }
                i4 |= i10;
            }
            if ((i3 & 512) != 0) {
                i11 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i12 = 4;
                } else {
                    i12 = 2;
                }
                i11 = i2 | i12;
            } else {
                i11 = i2;
            }
            if ((i4 & 306783379) == 306783378) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i16 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i3 & 32) != 0) {
                        segmentedButtonColorsColors = androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        segmentedButtonColorsColors = segmentedButtonColors;
                    }
                    if ((i3 & 64) != 0) {
                        borderStrokeM1885borderStrokel07J4OM$default = androidx.compose.material3.SegmentedButtonDefaults.m1885borderStrokel07J4OM$default(androidx.compose.material3.SegmentedButtonDefaults.INSTANCE, segmentedButtonColorsColors.m1869borderColorWaAFU9c$material3_release(z3, z), 0.0f, 2, null);
                        i4 &= -29360129;
                    } else {
                        borderStrokeM1885borderStrokel07J4OM$default = borderStroke;
                    }
                    if (i7 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(-773603666);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SegmentedButton.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i9 != 0) {
                        function2ComposableLambda = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 970447394, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                invoke(composer3, num.intValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.runtime.Composer composer3, int i116) {
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C139@7061L13:SegmentedButton.kt#uh7d8r");
                                if ((i116 & 3) == 2 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(970447394, i116, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:139)");
                                }
                                androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.Icon(z, null, null, composer3, 3072, 6);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                }
                            }
                        });
                    } else {
                        function2ComposableLambda = function2;
                    }
                    mutableInteractionSource3 = mutableInteractionSource2;
                    modifier2 = companion;
                    segmentedButtonColors2 = segmentedButtonColorsColors;
                    borderStroke2 = borderStrokeM1885borderStrokel07J4OM$default;
                    boolean z14 = z3;
                    i13 = i4;
                    z4 = z14;
                } else {
                    if (i16 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i3 & 32) != 0) {
                        segmentedButtonColorsColors = androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        segmentedButtonColorsColors = segmentedButtonColors;
                    }
                    if ((i3 & 64) != 0) {
                        borderStrokeM1885borderStrokel07J4OM$default = androidx.compose.material3.SegmentedButtonDefaults.m1885borderStrokel07J4OM$default(androidx.compose.material3.SegmentedButtonDefaults.INSTANCE, segmentedButtonColorsColors.m1869borderColorWaAFU9c$material3_release(z3, z), 0.0f, 2, null);
                        i4 &= -29360129;
                    } else {
                        borderStrokeM1885borderStrokel07J4OM$default = borderStroke;
                    }
                    if (i7 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(-773603666);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SegmentedButton.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i9 != 0) {
                        function2ComposableLambda = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 970447394, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                invoke(composer3, num.intValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.runtime.Composer composer3, int i116) {
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C139@7061L13:SegmentedButton.kt#uh7d8r");
                                if ((i116 & 3) == 2 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(970447394, i116, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:139)");
                                }
                                androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.Icon(z, null, null, composer3, 3072, 6);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                }
                            }
                        });
                    } else {
                        function2ComposableLambda = function2;
                    }
                    mutableInteractionSource3 = mutableInteractionSource2;
                    modifier2 = companion;
                    segmentedButtonColors2 = segmentedButtonColorsColors;
                    borderStroke2 = borderStrokeM1885borderStrokel07J4OM$default;
                    boolean z15 = z3;
                    i13 = i4;
                    z4 = z15;
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1596038053, i13, i11, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:141)");
                }
                int i116 = i13;
                int i117 = (i116 >> 24) & 14;
                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function8 = function2ComposableLambda;
                int i118 = i116 >> 3;
                int i23 = i118 & 14;
                androidx.compose.material3.SegmentedButtonColors segmentedButtonColors7 = segmentedButtonColors2;
                boolean z16 = z4;
                composer2 = composerStartRestartGroup;
                androidx.compose.material3.SurfaceKt.m2044Surfaced85dljk(z, function1, androidx.compose.foundation.layout.SizeKt.m659defaultMinSizeVpY3zN4(interactionZIndex(androidx.compose.foundation.layout.RowScope.weight$default(multiChoiceSegmentedButtonRowScope, modifier2, 1.0f, false, 2, null), z, interactionCountAsState(mutableInteractionSource3, composerStartRestartGroup, i117)), androidx.compose.material3.ButtonDefaults.INSTANCE.m1340getMinWidthD9Ej5fM(), androidx.compose.material3.ButtonDefaults.INSTANCE.m1339getMinHeightD9Ej5fM()), z16, shape, segmentedButtonColors2.m1870containerColorWaAFU9c$material3_release(z4, z), segmentedButtonColors2.m1871contentColorWaAFU9c$material3_release(z4, z), 0.0f, 0.0f, borderStroke2, mutableInteractionSource3, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 1635710341, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.3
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

                    public final void invoke(androidx.compose.runtime.Composer composer3, int i24) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C163@7863L35:SegmentedButton.kt#uh7d8r");
                        if ((i24 & 3) == 2 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(1635710341, i24, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:163)");
                        }
                        androidx.compose.material3.SegmentedButtonKt.SegmentedButtonContent(function8, function3, composer3, 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                    }
                }), composer2, (i118 & 112) | i23 | ((i116 >> 6) & 7168) | (57344 & (i116 << 3)) | (1879048192 & (i116 << 6)), i117 | 48, 384);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                segmentedButtonColors3 = segmentedButtonColors7;
                function4 = function8;
                modifier3 = modifier2;
                borderStroke3 = borderStroke2;
                mutableInteractionSource4 = mutableInteractionSource3;
                z5 = z16;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i16 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i3 & 32) != 0) {
                        segmentedButtonColorsColors = androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        segmentedButtonColorsColors = segmentedButtonColors;
                    }
                    if ((i3 & 64) != 0) {
                        borderStrokeM1885borderStrokel07J4OM$default = androidx.compose.material3.SegmentedButtonDefaults.m1885borderStrokel07J4OM$default(androidx.compose.material3.SegmentedButtonDefaults.INSTANCE, segmentedButtonColorsColors.m1869borderColorWaAFU9c$material3_release(z3, z), 0.0f, 2, null);
                        i4 &= -29360129;
                    } else {
                        borderStrokeM1885borderStrokel07J4OM$default = borderStroke;
                    }
                    if (i7 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(-773603666);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SegmentedButton.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i9 != 0) {
                        function2ComposableLambda = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 970447394, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                invoke(composer3, num.intValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.runtime.Composer composer3, int i119) {
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C139@7061L13:SegmentedButton.kt#uh7d8r");
                                if ((i119 & 3) == 2 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(970447394, i119, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:139)");
                                }
                                androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.Icon(z, null, null, composer3, 3072, 6);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                }
                            }
                        });
                    } else {
                        function2ComposableLambda = function2;
                    }
                    mutableInteractionSource3 = mutableInteractionSource2;
                    modifier2 = companion;
                    segmentedButtonColors2 = segmentedButtonColorsColors;
                    borderStroke2 = borderStrokeM1885borderStrokel07J4OM$default;
                    boolean z17 = z3;
                    i13 = i4;
                    z4 = z17;
                } else {
                    if (i16 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i3 & 32) != 0) {
                        segmentedButtonColorsColors = androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        segmentedButtonColorsColors = segmentedButtonColors;
                    }
                    if ((i3 & 64) != 0) {
                        borderStrokeM1885borderStrokel07J4OM$default = androidx.compose.material3.SegmentedButtonDefaults.m1885borderStrokel07J4OM$default(androidx.compose.material3.SegmentedButtonDefaults.INSTANCE, segmentedButtonColorsColors.m1869borderColorWaAFU9c$material3_release(z3, z), 0.0f, 2, null);
                        i4 &= -29360129;
                    } else {
                        borderStrokeM1885borderStrokel07J4OM$default = borderStroke;
                    }
                    if (i7 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(-773603666);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SegmentedButton.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i9 != 0) {
                        function2ComposableLambda = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 970447394, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                invoke(composer3, num.intValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.runtime.Composer composer3, int i119) {
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C139@7061L13:SegmentedButton.kt#uh7d8r");
                                if ((i119 & 3) == 2 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(970447394, i119, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:139)");
                                }
                                androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.Icon(z, null, null, composer3, 3072, 6);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                }
                            }
                        });
                    } else {
                        function2ComposableLambda = function2;
                    }
                    mutableInteractionSource3 = mutableInteractionSource2;
                    modifier2 = companion;
                    segmentedButtonColors2 = segmentedButtonColorsColors;
                    borderStroke2 = borderStrokeM1885borderStrokel07J4OM$default;
                    boolean z18 = z3;
                    i13 = i4;
                    z4 = z18;
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1596038053, i13, i11, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:141)");
                }
                int i119 = i13;
                int i1110 = (i119 >> 24) & 14;
                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function9 = function2ComposableLambda;
                int i1111 = i119 >> 3;
                int i24 = i1111 & 14;
                androidx.compose.material3.SegmentedButtonColors segmentedButtonColors8 = segmentedButtonColors2;
                boolean z19 = z4;
                composer2 = composerStartRestartGroup;
                androidx.compose.material3.SurfaceKt.m2044Surfaced85dljk(z, function1, androidx.compose.foundation.layout.SizeKt.m659defaultMinSizeVpY3zN4(interactionZIndex(androidx.compose.foundation.layout.RowScope.weight$default(multiChoiceSegmentedButtonRowScope, modifier2, 1.0f, false, 2, null), z, interactionCountAsState(mutableInteractionSource3, composerStartRestartGroup, i1110)), androidx.compose.material3.ButtonDefaults.INSTANCE.m1340getMinWidthD9Ej5fM(), androidx.compose.material3.ButtonDefaults.INSTANCE.m1339getMinHeightD9Ej5fM()), z19, shape, segmentedButtonColors2.m1870containerColorWaAFU9c$material3_release(z4, z), segmentedButtonColors2.m1871contentColorWaAFU9c$material3_release(z4, z), 0.0f, 0.0f, borderStroke2, mutableInteractionSource3, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 1635710341, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.3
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
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C163@7863L35:SegmentedButton.kt#uh7d8r");
                        if ((i25 & 3) == 2 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(1635710341, i25, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:163)");
                        }
                        androidx.compose.material3.SegmentedButtonKt.SegmentedButtonContent(function9, function3, composer3, 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                    }
                }), composer2, (i1111 & 112) | i24 | ((i119 >> 6) & 7168) | (57344 & (i119 << 3)) | (1879048192 & (i119 << 6)), i1110 | 48, 384);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                segmentedButtonColors3 = segmentedButtonColors8;
                function4 = function9;
                modifier3 = modifier2;
                borderStroke3 = borderStroke2;
                mutableInteractionSource4 = mutableInteractionSource3;
                z5 = z19;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.4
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
                        androidx.compose.material3.SegmentedButtonKt.SegmentedButton(multiChoiceSegmentedButtonRowScope, z, function1, shape, modifier3, z5, segmentedButtonColors3, borderStroke3, mutableInteractionSource4, function4, function3, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                    }
                });
            }
        }
        i4 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        if ((i & 1572864) != 0) {
            if ((i3 & 32) == 0) {
                i15 = 524288;
            } else {
                i15 = 524288;
            }
            i4 |= i15;
        }
        if ((i & 12582912) != 0) {
            if ((i3 & 64) == 0) {
                i14 = 4194304;
            } else {
                i14 = 4194304;
            }
            i4 |= i14;
        }
        i7 = i3 & 128;
        if (i7 != 0) {
            i4 |= 100663296;
        } else if ((i & 100663296) == 0) {
            if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                i8 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
            } else {
                i8 = 33554432;
            }
            i4 |= i8;
        }
        i9 = i3 & 256;
        if (i9 != 0) {
            i4 |= 805306368;
        } else if ((i & 805306368) == 0) {
            if (composerStartRestartGroup.changedInstance(function2)) {
                i10 = 536870912;
            } else {
                i10 = 268435456;
            }
            i4 |= i10;
        }
        if ((i3 & 512) != 0) {
            i11 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            if (composerStartRestartGroup.changedInstance(function3)) {
                i12 = 4;
            } else {
                i12 = 2;
            }
            i11 = i2 | i12;
        } else {
            i11 = i2;
        }
        if ((i4 & 306783379) == 306783378) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i16 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if (i5 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if ((i3 & 32) != 0) {
                    segmentedButtonColorsColors = androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                    i4 &= -3670017;
                } else {
                    segmentedButtonColorsColors = segmentedButtonColors;
                }
                if ((i3 & 64) != 0) {
                    borderStrokeM1885borderStrokel07J4OM$default = androidx.compose.material3.SegmentedButtonDefaults.m1885borderStrokel07J4OM$default(androidx.compose.material3.SegmentedButtonDefaults.INSTANCE, segmentedButtonColorsColors.m1869borderColorWaAFU9c$material3_release(z3, z), 0.0f, 2, null);
                    i4 &= -29360129;
                } else {
                    borderStrokeM1885borderStrokel07J4OM$default = borderStroke;
                }
                if (i7 != 0) {
                    composerStartRestartGroup.startReplaceableGroup(-773603666);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SegmentedButton.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                    composerStartRestartGroup.endReplaceableGroup();
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                if (i9 != 0) {
                    function2ComposableLambda = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 970447394, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                            invoke(composer3, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer3, int i1112) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C139@7061L13:SegmentedButton.kt#uh7d8r");
                            if ((i1112 & 3) == 2 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(970447394, i1112, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:139)");
                            }
                            androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.Icon(z, null, null, composer3, 3072, 6);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                        }
                    });
                } else {
                    function2ComposableLambda = function2;
                }
                mutableInteractionSource3 = mutableInteractionSource2;
                modifier2 = companion;
                segmentedButtonColors2 = segmentedButtonColorsColors;
                borderStroke2 = borderStrokeM1885borderStrokel07J4OM$default;
                boolean z110 = z3;
                i13 = i4;
                z4 = z110;
            } else {
                if (i16 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if (i5 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if ((i3 & 32) != 0) {
                    segmentedButtonColorsColors = androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                    i4 &= -3670017;
                } else {
                    segmentedButtonColorsColors = segmentedButtonColors;
                }
                if ((i3 & 64) != 0) {
                    borderStrokeM1885borderStrokel07J4OM$default = androidx.compose.material3.SegmentedButtonDefaults.m1885borderStrokel07J4OM$default(androidx.compose.material3.SegmentedButtonDefaults.INSTANCE, segmentedButtonColorsColors.m1869borderColorWaAFU9c$material3_release(z3, z), 0.0f, 2, null);
                    i4 &= -29360129;
                } else {
                    borderStrokeM1885borderStrokel07J4OM$default = borderStroke;
                }
                if (i7 != 0) {
                    composerStartRestartGroup.startReplaceableGroup(-773603666);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SegmentedButton.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                    composerStartRestartGroup.endReplaceableGroup();
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                if (i9 != 0) {
                    function2ComposableLambda = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 970447394, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                            invoke(composer3, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer3, int i1112) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C139@7061L13:SegmentedButton.kt#uh7d8r");
                            if ((i1112 & 3) == 2 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(970447394, i1112, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:139)");
                            }
                            androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.Icon(z, null, null, composer3, 3072, 6);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                        }
                    });
                } else {
                    function2ComposableLambda = function2;
                }
                mutableInteractionSource3 = mutableInteractionSource2;
                modifier2 = companion;
                segmentedButtonColors2 = segmentedButtonColorsColors;
                borderStroke2 = borderStrokeM1885borderStrokel07J4OM$default;
                boolean z111 = z3;
                i13 = i4;
                z4 = z111;
            }
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1596038053, i13, i11, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:141)");
            }
            int i1112 = i13;
            int i1113 = (i1112 >> 24) & 14;
            final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function10 = function2ComposableLambda;
            int i1114 = i1112 >> 3;
            int i25 = i1114 & 14;
            androidx.compose.material3.SegmentedButtonColors segmentedButtonColors9 = segmentedButtonColors2;
            boolean z112 = z4;
            composer2 = composerStartRestartGroup;
            androidx.compose.material3.SurfaceKt.m2044Surfaced85dljk(z, function1, androidx.compose.foundation.layout.SizeKt.m659defaultMinSizeVpY3zN4(interactionZIndex(androidx.compose.foundation.layout.RowScope.weight$default(multiChoiceSegmentedButtonRowScope, modifier2, 1.0f, false, 2, null), z, interactionCountAsState(mutableInteractionSource3, composerStartRestartGroup, i1113)), androidx.compose.material3.ButtonDefaults.INSTANCE.m1340getMinWidthD9Ej5fM(), androidx.compose.material3.ButtonDefaults.INSTANCE.m1339getMinHeightD9Ej5fM()), z112, shape, segmentedButtonColors2.m1870containerColorWaAFU9c$material3_release(z4, z), segmentedButtonColors2.m1871contentColorWaAFU9c$material3_release(z4, z), 0.0f, 0.0f, borderStroke2, mutableInteractionSource3, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 1635710341, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.3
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

                public final void invoke(androidx.compose.runtime.Composer composer3, int i26) {
                    androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C163@7863L35:SegmentedButton.kt#uh7d8r");
                    if ((i26 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1635710341, i26, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:163)");
                    }
                    androidx.compose.material3.SegmentedButtonKt.SegmentedButtonContent(function10, function3, composer3, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                }
            }), composer2, (i1114 & 112) | i25 | ((i1112 >> 6) & 7168) | (57344 & (i1112 << 3)) | (1879048192 & (i1112 << 6)), i1113 | 48, 384);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            segmentedButtonColors3 = segmentedButtonColors9;
            function4 = function10;
            modifier3 = modifier2;
            borderStroke3 = borderStroke2;
            mutableInteractionSource4 = mutableInteractionSource3;
            z5 = z112;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i16 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if (i5 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if ((i3 & 32) != 0) {
                    segmentedButtonColorsColors = androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                    i4 &= -3670017;
                } else {
                    segmentedButtonColorsColors = segmentedButtonColors;
                }
                if ((i3 & 64) != 0) {
                    borderStrokeM1885borderStrokel07J4OM$default = androidx.compose.material3.SegmentedButtonDefaults.m1885borderStrokel07J4OM$default(androidx.compose.material3.SegmentedButtonDefaults.INSTANCE, segmentedButtonColorsColors.m1869borderColorWaAFU9c$material3_release(z3, z), 0.0f, 2, null);
                    i4 &= -29360129;
                } else {
                    borderStrokeM1885borderStrokel07J4OM$default = borderStroke;
                }
                if (i7 != 0) {
                    composerStartRestartGroup.startReplaceableGroup(-773603666);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SegmentedButton.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                    composerStartRestartGroup.endReplaceableGroup();
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                if (i9 != 0) {
                    function2ComposableLambda = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 970447394, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                            invoke(composer3, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer3, int i1115) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C139@7061L13:SegmentedButton.kt#uh7d8r");
                            if ((i1115 & 3) == 2 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(970447394, i1115, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:139)");
                            }
                            androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.Icon(z, null, null, composer3, 3072, 6);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                        }
                    });
                } else {
                    function2ComposableLambda = function2;
                }
                mutableInteractionSource3 = mutableInteractionSource2;
                modifier2 = companion;
                segmentedButtonColors2 = segmentedButtonColorsColors;
                borderStroke2 = borderStrokeM1885borderStrokel07J4OM$default;
                boolean z113 = z3;
                i13 = i4;
                z4 = z113;
            } else {
                if (i16 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if (i5 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if ((i3 & 32) != 0) {
                    segmentedButtonColorsColors = androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                    i4 &= -3670017;
                } else {
                    segmentedButtonColorsColors = segmentedButtonColors;
                }
                if ((i3 & 64) != 0) {
                    borderStrokeM1885borderStrokel07J4OM$default = androidx.compose.material3.SegmentedButtonDefaults.m1885borderStrokel07J4OM$default(androidx.compose.material3.SegmentedButtonDefaults.INSTANCE, segmentedButtonColorsColors.m1869borderColorWaAFU9c$material3_release(z3, z), 0.0f, 2, null);
                    i4 &= -29360129;
                } else {
                    borderStrokeM1885borderStrokel07J4OM$default = borderStroke;
                }
                if (i7 != 0) {
                    composerStartRestartGroup.startReplaceableGroup(-773603666);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SegmentedButton.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                    composerStartRestartGroup.endReplaceableGroup();
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                if (i9 != 0) {
                    function2ComposableLambda = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 970447394, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                            invoke(composer3, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer3, int i1115) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C139@7061L13:SegmentedButton.kt#uh7d8r");
                            if ((i1115 & 3) == 2 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(970447394, i1115, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:139)");
                            }
                            androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.Icon(z, null, null, composer3, 3072, 6);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                        }
                    });
                } else {
                    function2ComposableLambda = function2;
                }
                mutableInteractionSource3 = mutableInteractionSource2;
                modifier2 = companion;
                segmentedButtonColors2 = segmentedButtonColorsColors;
                borderStroke2 = borderStrokeM1885borderStrokel07J4OM$default;
                boolean z114 = z3;
                i13 = i4;
                z4 = z114;
            }
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1596038053, i13, i11, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:141)");
            }
            int i1115 = i13;
            int i1116 = (i1115 >> 24) & 14;
            final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11 = function2ComposableLambda;
            int i1117 = i1115 >> 3;
            int i26 = i1117 & 14;
            androidx.compose.material3.SegmentedButtonColors segmentedButtonColors10 = segmentedButtonColors2;
            boolean z115 = z4;
            composer2 = composerStartRestartGroup;
            androidx.compose.material3.SurfaceKt.m2044Surfaced85dljk(z, function1, androidx.compose.foundation.layout.SizeKt.m659defaultMinSizeVpY3zN4(interactionZIndex(androidx.compose.foundation.layout.RowScope.weight$default(multiChoiceSegmentedButtonRowScope, modifier2, 1.0f, false, 2, null), z, interactionCountAsState(mutableInteractionSource3, composerStartRestartGroup, i1116)), androidx.compose.material3.ButtonDefaults.INSTANCE.m1340getMinWidthD9Ej5fM(), androidx.compose.material3.ButtonDefaults.INSTANCE.m1339getMinHeightD9Ej5fM()), z115, shape, segmentedButtonColors2.m1870containerColorWaAFU9c$material3_release(z4, z), segmentedButtonColors2.m1871contentColorWaAFU9c$material3_release(z4, z), 0.0f, 0.0f, borderStroke2, mutableInteractionSource3, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 1635710341, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.3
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
                    androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C163@7863L35:SegmentedButton.kt#uh7d8r");
                    if ((i27 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1635710341, i27, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:163)");
                    }
                    androidx.compose.material3.SegmentedButtonKt.SegmentedButtonContent(function11, function3, composer3, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                }
            }), composer2, (i1117 & 112) | i26 | ((i1115 >> 6) & 7168) | (57344 & (i1115 << 3)) | (1879048192 & (i1115 << 6)), i1116 | 48, 384);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            segmentedButtonColors3 = segmentedButtonColors10;
            function4 = function11;
            modifier3 = modifier2;
            borderStroke3 = borderStroke2;
            mutableInteractionSource4 = mutableInteractionSource3;
            z5 = z115;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.4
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
                    androidx.compose.material3.SegmentedButtonKt.SegmentedButton(multiChoiceSegmentedButtonRowScope, z, function1, shape, modifier3, z5, segmentedButtonColors3, borderStroke3, mutableInteractionSource4, function4, function3, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x011d  */
    /* JADX WARN: Code duplicated, block: B:102:0x0123  */
    /* JADX WARN: Code duplicated, block: B:103:0x0126  */
    /* JADX WARN: Code duplicated, block: B:107:0x012e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0131  */
    /* JADX WARN: Code duplicated, block: B:110:0x0135  */
    /* JADX WARN: Code duplicated, block: B:112:0x013b  */
    /* JADX WARN: Code duplicated, block: B:113:0x013d  */
    /* JADX WARN: Code duplicated, block: B:115:0x0141  */
    /* JADX WARN: Code duplicated, block: B:118:0x014d  */
    /* JADX WARN: Code duplicated, block: B:124:0x016c  */
    /* JADX WARN: Code duplicated, block: B:126:0x017a  */
    /* JADX WARN: Code duplicated, block: B:136:0x019e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:137:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:138:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:140:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:141:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:144:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:145:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:148:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:149:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:151:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:153:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:155:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:157:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:158:0x020f  */
    /* JADX WARN: Code duplicated, block: B:162:0x0223  */
    /* JADX WARN: Code duplicated, block: B:165:0x02db  */
    /* JADX WARN: Code duplicated, block: B:169:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:171:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x009f  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:62:0x00af  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:72:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:79:0x00de  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:90:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:92:0x0105  */
    /* JADX WARN: Code duplicated, block: B:93:0x0108  */
    /* JADX WARN: Code duplicated, block: B:97:0x0112  */
    /* JADX WARN: Code duplicated, block: B:98:0x0117  */
    public static final void SegmentedButton(final androidx.compose.material3.SingleChoiceSegmentedButtonRowScope singleChoiceSegmentedButtonRowScope, final boolean z, final kotlin.jvm.functions.Function0<kotlin.Unit> function0, final androidx.compose.ui.graphics.Shape shape, androidx.compose.ui.Modifier modifier, boolean z2, androidx.compose.material3.SegmentedButtonColors segmentedButtonColors, androidx.compose.foundation.BorderStroke borderStroke, androidx.compose.foundation.interaction.MutableInteractionSource mutableInteractionSource, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function2, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function3, androidx.compose.runtime.Composer composer, final int i, final int i2, final int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        androidx.compose.ui.Modifier.Companion companion;
        boolean z3;
        androidx.compose.material3.SegmentedButtonColors segmentedButtonColorsColors;
        androidx.compose.foundation.BorderStroke borderStrokeM1885borderStrokel07J4OM$default;
        androidx.compose.foundation.interaction.MutableInteractionSource mutableInteractionSource2;
        kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function2ComposableLambda;
        int i13;
        androidx.compose.foundation.interaction.MutableInteractionSource mutableInteractionSource3;
        androidx.compose.ui.Modifier modifier2;
        boolean z4;
        androidx.compose.material3.SegmentedButtonColors segmentedButtonColors2;
        androidx.compose.foundation.BorderStroke borderStroke2;
        java.lang.Object objRememberedValue;
        androidx.compose.runtime.Composer composer2;
        final androidx.compose.material3.SegmentedButtonColors segmentedButtonColors3;
        final boolean z5;
        final androidx.compose.ui.Modifier modifier3;
        final androidx.compose.foundation.BorderStroke borderStroke3;
        final androidx.compose.foundation.interaction.MutableInteractionSource mutableInteractionSource4;
        final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function4;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        int i14;
        int i15;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(-1016574361);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(SegmentedButton)P(8,7,9,6,2,1!1,4)209@10206L8,213@10384L39,219@10716L25,221@10747L623:SegmentedButton.kt#uh7d8r");
        if ((Integer.MIN_VALUE & i3) != 0) {
            i4 = i | 6;
        } else if ((i & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(singleChoiceSegmentedButtonRowScope) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i3 & 1) != 0) {
            i4 |= 48;
        } else if ((i & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i3 & 2) != 0) {
            i4 |= 384;
        } else if ((i & 384) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if ((i3 & 4) != 0) {
            i4 |= 3072;
        } else if ((i & 3072) == 0) {
            i4 |= composerStartRestartGroup.changed(shape) ? 2048 : 1024;
        }
        int i16 = i3 & 8;
        if (i16 == 0) {
            if ((i & 24576) == 0) {
                i4 |= composerStartRestartGroup.changed(modifier) ? 16384 : 8192;
            }
            i5 = i3 & 16;
            if (i5 != 0) {
                if ((196608 & i) == 0) {
                    if (composerStartRestartGroup.changed(z2)) {
                        i6 = 131072;
                    } else {
                        i6 = 65536;
                    }
                    i4 |= i6;
                }
                if ((i & 1572864) != 0) {
                    if ((i3 & 32) == 0 || !composerStartRestartGroup.changed(segmentedButtonColors)) {
                        i15 = 524288;
                    } else {
                        i15 = 1048576;
                    }
                    i4 |= i15;
                }
                if ((i & 12582912) != 0) {
                    if ((i3 & 64) == 0 || !composerStartRestartGroup.changed(borderStroke)) {
                        i14 = 4194304;
                    } else {
                        i14 = 8388608;
                    }
                    i4 |= i14;
                }
                i7 = i3 & 128;
                if (i7 != 0) {
                    i4 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                        i8 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                    } else {
                        i8 = 33554432;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 256;
                if (i9 != 0) {
                    i4 |= 805306368;
                } else if ((i & 805306368) == 0) {
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i10 = 536870912;
                    } else {
                        i10 = 268435456;
                    }
                    i4 |= i10;
                }
                if ((i3 & 512) != 0) {
                    i11 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i12 = 4;
                    } else {
                        i12 = 2;
                    }
                    i11 = i2 | i12;
                } else {
                    i11 = i2;
                }
                if ((i4 & 306783379) == 306783378 || (i11 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                        if (i16 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i5 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i3 & 32) != 0) {
                            segmentedButtonColorsColors = androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                            i4 &= -3670017;
                        } else {
                            segmentedButtonColorsColors = segmentedButtonColors;
                        }
                        if ((i3 & 64) != 0) {
                            borderStrokeM1885borderStrokel07J4OM$default = androidx.compose.material3.SegmentedButtonDefaults.m1885borderStrokel07J4OM$default(androidx.compose.material3.SegmentedButtonDefaults.INSTANCE, segmentedButtonColorsColors.m1869borderColorWaAFU9c$material3_release(z3, z), 0.0f, 2, null);
                            i4 &= -29360129;
                        } else {
                            borderStrokeM1885borderStrokel07J4OM$default = borderStroke;
                        }
                        if (i7 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(-773600241);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SegmentedButton.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if (i9 != 0) {
                            function2ComposableLambda = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 1235063168, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.6
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                    invoke(composer3, num.intValue());
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.runtime.Composer composer3, int i17) {
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C214@10486L14:SegmentedButton.kt#uh7d8r");
                                    if ((i17 & 3) == 2 && composer3.getSkipping()) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventStart(1235063168, i17, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:214)");
                                    }
                                    androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.Icon(z, null, null, composer3, 3072, 6);
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    }
                                }
                            });
                        } else {
                            function2ComposableLambda = function2;
                        }
                        i13 = i4;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        modifier2 = companion;
                        z4 = z3;
                        segmentedButtonColors2 = segmentedButtonColorsColors;
                        borderStroke2 = borderStrokeM1885borderStrokel07J4OM$default;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        if ((i3 & 32) != 0) {
                            i4 &= -3670017;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -29360129;
                        }
                        modifier2 = modifier;
                        segmentedButtonColors2 = segmentedButtonColors;
                        borderStroke2 = borderStroke;
                        mutableInteractionSource3 = mutableInteractionSource;
                        function2ComposableLambda = function2;
                        i13 = i4;
                        z4 = z2;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-1016574361, i13, i11, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:216)");
                    }
                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function5 = function2ComposableLambda;
                    int i17 = (i13 >> 24) & 14;
                    androidx.compose.material3.SegmentedButtonColors segmentedButtonColors4 = segmentedButtonColors2;
                    int i18 = i13;
                    boolean z6 = z4;
                    int i19 = i18 >> 3;
                    composer2 = composerStartRestartGroup;
                    androidx.compose.material3.SurfaceKt.m2043Surfaced85dljk(z, function0, androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(androidx.compose.foundation.layout.SizeKt.m659defaultMinSizeVpY3zN4(interactionZIndex(androidx.compose.foundation.layout.RowScope.weight$default(singleChoiceSegmentedButtonRowScope, modifier2, 1.0f, false, 2, null), z, interactionCountAsState(mutableInteractionSource3, composerStartRestartGroup, i17)), androidx.compose.material3.ButtonDefaults.INSTANCE.m1340getMinWidthD9Ej5fM(), androidx.compose.material3.ButtonDefaults.INSTANCE.m1339getMinHeightD9Ej5fM()), false, new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.7
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            invoke2(semanticsPropertyReceiver);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            androidx.compose.ui.semantics.SemanticsPropertiesKt.m5139setRolekuIjeqM(semanticsPropertyReceiver, androidx.compose.ui.semantics.Role.INSTANCE.m5127getRadioButtono7Vup1c());
                        }
                    }, 1, null), z6, shape, segmentedButtonColors2.m1870containerColorWaAFU9c$material3_release(z4, z), segmentedButtonColors2.m1871contentColorWaAFU9c$material3_release(z4, z), 0.0f, 0.0f, borderStroke2, mutableInteractionSource3, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 383378045, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.8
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

                        public final void invoke(androidx.compose.runtime.Composer composer3, int i20) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C239@11329L35:SegmentedButton.kt#uh7d8r");
                            if ((i20 & 3) == 2 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(383378045, i20, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:239)");
                            }
                            androidx.compose.material3.SegmentedButtonKt.SegmentedButtonContent(function5, function3, composer3, 0);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                        }
                    }), composer2, (i19 & 112) | (i19 & 14) | ((i18 >> 6) & 7168) | (57344 & (i18 << 3)) | ((i18 << 6) & 1879048192), i17 | 48, 384);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    segmentedButtonColors3 = segmentedButtonColors4;
                    z5 = z6;
                    modifier3 = modifier2;
                    borderStroke3 = borderStroke2;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    function4 = function5;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    z5 = z2;
                    segmentedButtonColors3 = segmentedButtonColors;
                    borderStroke3 = borderStroke;
                    mutableInteractionSource4 = mutableInteractionSource;
                    function4 = function2;
                    composer2 = composerStartRestartGroup;
                    modifier3 = modifier;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.9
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

                        public final void invoke(androidx.compose.runtime.Composer composer3, int i20) {
                            androidx.compose.material3.SegmentedButtonKt.SegmentedButton(singleChoiceSegmentedButtonRowScope, z, function0, shape, modifier3, z5, segmentedButtonColors3, borderStroke3, mutableInteractionSource4, function4, function3, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                        }
                    });
                }
            }
            i4 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            if ((i & 1572864) != 0) {
                if ((i3 & 32) == 0) {
                    i15 = 524288;
                } else {
                    i15 = 524288;
                }
                i4 |= i15;
            }
            if ((i & 12582912) != 0) {
                if ((i3 & 64) == 0) {
                    i14 = 4194304;
                } else {
                    i14 = 4194304;
                }
                i4 |= i14;
            }
            i7 = i3 & 128;
            if (i7 != 0) {
                i4 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                    i8 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                } else {
                    i8 = 33554432;
                }
                i4 |= i8;
            }
            i9 = i3 & 256;
            if (i9 != 0) {
                i4 |= 805306368;
            } else if ((i & 805306368) == 0) {
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i10 = 536870912;
                } else {
                    i10 = 268435456;
                }
                i4 |= i10;
            }
            if ((i3 & 512) != 0) {
                i11 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i12 = 4;
                } else {
                    i12 = 2;
                }
                i11 = i2 | i12;
            } else {
                i11 = i2;
            }
            if ((i4 & 306783379) == 306783378) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i16 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i3 & 32) != 0) {
                        segmentedButtonColorsColors = androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        segmentedButtonColorsColors = segmentedButtonColors;
                    }
                    if ((i3 & 64) != 0) {
                        borderStrokeM1885borderStrokel07J4OM$default = androidx.compose.material3.SegmentedButtonDefaults.m1885borderStrokel07J4OM$default(androidx.compose.material3.SegmentedButtonDefaults.INSTANCE, segmentedButtonColorsColors.m1869borderColorWaAFU9c$material3_release(z3, z), 0.0f, 2, null);
                        i4 &= -29360129;
                    } else {
                        borderStrokeM1885borderStrokel07J4OM$default = borderStroke;
                    }
                    if (i7 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(-773600241);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SegmentedButton.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i9 != 0) {
                        function2ComposableLambda = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 1235063168, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.6
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                invoke(composer3, num.intValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.runtime.Composer composer3, int i110) {
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C214@10486L14:SegmentedButton.kt#uh7d8r");
                                if ((i110 & 3) == 2 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(1235063168, i110, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:214)");
                                }
                                androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.Icon(z, null, null, composer3, 3072, 6);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                }
                            }
                        });
                    } else {
                        function2ComposableLambda = function2;
                    }
                    i13 = i4;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    modifier2 = companion;
                    z4 = z3;
                    segmentedButtonColors2 = segmentedButtonColorsColors;
                    borderStroke2 = borderStrokeM1885borderStrokel07J4OM$default;
                } else {
                    if (i16 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i3 & 32) != 0) {
                        segmentedButtonColorsColors = androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        segmentedButtonColorsColors = segmentedButtonColors;
                    }
                    if ((i3 & 64) != 0) {
                        borderStrokeM1885borderStrokel07J4OM$default = androidx.compose.material3.SegmentedButtonDefaults.m1885borderStrokel07J4OM$default(androidx.compose.material3.SegmentedButtonDefaults.INSTANCE, segmentedButtonColorsColors.m1869borderColorWaAFU9c$material3_release(z3, z), 0.0f, 2, null);
                        i4 &= -29360129;
                    } else {
                        borderStrokeM1885borderStrokel07J4OM$default = borderStroke;
                    }
                    if (i7 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(-773600241);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SegmentedButton.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i9 != 0) {
                        function2ComposableLambda = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 1235063168, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.6
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                invoke(composer3, num.intValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.runtime.Composer composer3, int i110) {
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C214@10486L14:SegmentedButton.kt#uh7d8r");
                                if ((i110 & 3) == 2 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(1235063168, i110, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:214)");
                                }
                                androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.Icon(z, null, null, composer3, 3072, 6);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                }
                            }
                        });
                    } else {
                        function2ComposableLambda = function2;
                    }
                    i13 = i4;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    modifier2 = companion;
                    z4 = z3;
                    segmentedButtonColors2 = segmentedButtonColorsColors;
                    borderStroke2 = borderStrokeM1885borderStrokel07J4OM$default;
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1016574361, i13, i11, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:216)");
                }
                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function6 = function2ComposableLambda;
                int i110 = (i13 >> 24) & 14;
                androidx.compose.material3.SegmentedButtonColors segmentedButtonColors5 = segmentedButtonColors2;
                int i111 = i13;
                boolean z7 = z4;
                int i112 = i111 >> 3;
                composer2 = composerStartRestartGroup;
                androidx.compose.material3.SurfaceKt.m2043Surfaced85dljk(z, function0, androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(androidx.compose.foundation.layout.SizeKt.m659defaultMinSizeVpY3zN4(interactionZIndex(androidx.compose.foundation.layout.RowScope.weight$default(singleChoiceSegmentedButtonRowScope, modifier2, 1.0f, false, 2, null), z, interactionCountAsState(mutableInteractionSource3, composerStartRestartGroup, i110)), androidx.compose.material3.ButtonDefaults.INSTANCE.m1340getMinWidthD9Ej5fM(), androidx.compose.material3.ButtonDefaults.INSTANCE.m1339getMinHeightD9Ej5fM()), false, new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.7
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        invoke2(semanticsPropertyReceiver);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        androidx.compose.ui.semantics.SemanticsPropertiesKt.m5139setRolekuIjeqM(semanticsPropertyReceiver, androidx.compose.ui.semantics.Role.INSTANCE.m5127getRadioButtono7Vup1c());
                    }
                }, 1, null), z7, shape, segmentedButtonColors2.m1870containerColorWaAFU9c$material3_release(z4, z), segmentedButtonColors2.m1871contentColorWaAFU9c$material3_release(z4, z), 0.0f, 0.0f, borderStroke2, mutableInteractionSource3, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 383378045, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.8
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

                    public final void invoke(androidx.compose.runtime.Composer composer3, int i20) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C239@11329L35:SegmentedButton.kt#uh7d8r");
                        if ((i20 & 3) == 2 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(383378045, i20, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:239)");
                        }
                        androidx.compose.material3.SegmentedButtonKt.SegmentedButtonContent(function6, function3, composer3, 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                    }
                }), composer2, (i112 & 112) | (i112 & 14) | ((i111 >> 6) & 7168) | (57344 & (i111 << 3)) | ((i111 << 6) & 1879048192), i110 | 48, 384);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                segmentedButtonColors3 = segmentedButtonColors5;
                z5 = z7;
                modifier3 = modifier2;
                borderStroke3 = borderStroke2;
                mutableInteractionSource4 = mutableInteractionSource3;
                function4 = function6;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i16 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i3 & 32) != 0) {
                        segmentedButtonColorsColors = androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        segmentedButtonColorsColors = segmentedButtonColors;
                    }
                    if ((i3 & 64) != 0) {
                        borderStrokeM1885borderStrokel07J4OM$default = androidx.compose.material3.SegmentedButtonDefaults.m1885borderStrokel07J4OM$default(androidx.compose.material3.SegmentedButtonDefaults.INSTANCE, segmentedButtonColorsColors.m1869borderColorWaAFU9c$material3_release(z3, z), 0.0f, 2, null);
                        i4 &= -29360129;
                    } else {
                        borderStrokeM1885borderStrokel07J4OM$default = borderStroke;
                    }
                    if (i7 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(-773600241);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SegmentedButton.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i9 != 0) {
                        function2ComposableLambda = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 1235063168, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.6
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                invoke(composer3, num.intValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.runtime.Composer composer3, int i113) {
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C214@10486L14:SegmentedButton.kt#uh7d8r");
                                if ((i113 & 3) == 2 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(1235063168, i113, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:214)");
                                }
                                androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.Icon(z, null, null, composer3, 3072, 6);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                }
                            }
                        });
                    } else {
                        function2ComposableLambda = function2;
                    }
                    i13 = i4;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    modifier2 = companion;
                    z4 = z3;
                    segmentedButtonColors2 = segmentedButtonColorsColors;
                    borderStroke2 = borderStrokeM1885borderStrokel07J4OM$default;
                } else {
                    if (i16 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i3 & 32) != 0) {
                        segmentedButtonColorsColors = androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        segmentedButtonColorsColors = segmentedButtonColors;
                    }
                    if ((i3 & 64) != 0) {
                        borderStrokeM1885borderStrokel07J4OM$default = androidx.compose.material3.SegmentedButtonDefaults.m1885borderStrokel07J4OM$default(androidx.compose.material3.SegmentedButtonDefaults.INSTANCE, segmentedButtonColorsColors.m1869borderColorWaAFU9c$material3_release(z3, z), 0.0f, 2, null);
                        i4 &= -29360129;
                    } else {
                        borderStrokeM1885borderStrokel07J4OM$default = borderStroke;
                    }
                    if (i7 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(-773600241);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SegmentedButton.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i9 != 0) {
                        function2ComposableLambda = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 1235063168, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.6
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                invoke(composer3, num.intValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.runtime.Composer composer3, int i113) {
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C214@10486L14:SegmentedButton.kt#uh7d8r");
                                if ((i113 & 3) == 2 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(1235063168, i113, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:214)");
                                }
                                androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.Icon(z, null, null, composer3, 3072, 6);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                }
                            }
                        });
                    } else {
                        function2ComposableLambda = function2;
                    }
                    i13 = i4;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    modifier2 = companion;
                    z4 = z3;
                    segmentedButtonColors2 = segmentedButtonColorsColors;
                    borderStroke2 = borderStrokeM1885borderStrokel07J4OM$default;
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1016574361, i13, i11, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:216)");
                }
                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function7 = function2ComposableLambda;
                int i113 = (i13 >> 24) & 14;
                androidx.compose.material3.SegmentedButtonColors segmentedButtonColors6 = segmentedButtonColors2;
                int i114 = i13;
                boolean z8 = z4;
                int i115 = i114 >> 3;
                composer2 = composerStartRestartGroup;
                androidx.compose.material3.SurfaceKt.m2043Surfaced85dljk(z, function0, androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(androidx.compose.foundation.layout.SizeKt.m659defaultMinSizeVpY3zN4(interactionZIndex(androidx.compose.foundation.layout.RowScope.weight$default(singleChoiceSegmentedButtonRowScope, modifier2, 1.0f, false, 2, null), z, interactionCountAsState(mutableInteractionSource3, composerStartRestartGroup, i113)), androidx.compose.material3.ButtonDefaults.INSTANCE.m1340getMinWidthD9Ej5fM(), androidx.compose.material3.ButtonDefaults.INSTANCE.m1339getMinHeightD9Ej5fM()), false, new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.7
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        invoke2(semanticsPropertyReceiver);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        androidx.compose.ui.semantics.SemanticsPropertiesKt.m5139setRolekuIjeqM(semanticsPropertyReceiver, androidx.compose.ui.semantics.Role.INSTANCE.m5127getRadioButtono7Vup1c());
                    }
                }, 1, null), z8, shape, segmentedButtonColors2.m1870containerColorWaAFU9c$material3_release(z4, z), segmentedButtonColors2.m1871contentColorWaAFU9c$material3_release(z4, z), 0.0f, 0.0f, borderStroke2, mutableInteractionSource3, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 383378045, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.8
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

                    public final void invoke(androidx.compose.runtime.Composer composer3, int i20) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C239@11329L35:SegmentedButton.kt#uh7d8r");
                        if ((i20 & 3) == 2 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(383378045, i20, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:239)");
                        }
                        androidx.compose.material3.SegmentedButtonKt.SegmentedButtonContent(function7, function3, composer3, 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                    }
                }), composer2, (i115 & 112) | (i115 & 14) | ((i114 >> 6) & 7168) | (57344 & (i114 << 3)) | ((i114 << 6) & 1879048192), i113 | 48, 384);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                segmentedButtonColors3 = segmentedButtonColors6;
                z5 = z8;
                modifier3 = modifier2;
                borderStroke3 = borderStroke2;
                mutableInteractionSource4 = mutableInteractionSource3;
                function4 = function7;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.9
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

                    public final void invoke(androidx.compose.runtime.Composer composer3, int i20) {
                        androidx.compose.material3.SegmentedButtonKt.SegmentedButton(singleChoiceSegmentedButtonRowScope, z, function0, shape, modifier3, z5, segmentedButtonColors3, borderStroke3, mutableInteractionSource4, function4, function3, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                    }
                });
            }
        }
        i4 |= 24576;
        i5 = i3 & 16;
        if (i5 != 0) {
            if ((196608 & i) == 0) {
                if (composerStartRestartGroup.changed(z2)) {
                    i6 = 131072;
                } else {
                    i6 = 65536;
                }
                i4 |= i6;
            }
            if ((i & 1572864) != 0) {
                if ((i3 & 32) == 0) {
                    i15 = 524288;
                } else {
                    i15 = 524288;
                }
                i4 |= i15;
            }
            if ((i & 12582912) != 0) {
                if ((i3 & 64) == 0) {
                    i14 = 4194304;
                } else {
                    i14 = 4194304;
                }
                i4 |= i14;
            }
            i7 = i3 & 128;
            if (i7 != 0) {
                i4 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                    i8 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                } else {
                    i8 = 33554432;
                }
                i4 |= i8;
            }
            i9 = i3 & 256;
            if (i9 != 0) {
                i4 |= 805306368;
            } else if ((i & 805306368) == 0) {
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i10 = 536870912;
                } else {
                    i10 = 268435456;
                }
                i4 |= i10;
            }
            if ((i3 & 512) != 0) {
                i11 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i12 = 4;
                } else {
                    i12 = 2;
                }
                i11 = i2 | i12;
            } else {
                i11 = i2;
            }
            if ((i4 & 306783379) == 306783378) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i16 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i3 & 32) != 0) {
                        segmentedButtonColorsColors = androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        segmentedButtonColorsColors = segmentedButtonColors;
                    }
                    if ((i3 & 64) != 0) {
                        borderStrokeM1885borderStrokel07J4OM$default = androidx.compose.material3.SegmentedButtonDefaults.m1885borderStrokel07J4OM$default(androidx.compose.material3.SegmentedButtonDefaults.INSTANCE, segmentedButtonColorsColors.m1869borderColorWaAFU9c$material3_release(z3, z), 0.0f, 2, null);
                        i4 &= -29360129;
                    } else {
                        borderStrokeM1885borderStrokel07J4OM$default = borderStroke;
                    }
                    if (i7 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(-773600241);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SegmentedButton.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i9 != 0) {
                        function2ComposableLambda = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 1235063168, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.6
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                invoke(composer3, num.intValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.runtime.Composer composer3, int i116) {
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C214@10486L14:SegmentedButton.kt#uh7d8r");
                                if ((i116 & 3) == 2 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(1235063168, i116, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:214)");
                                }
                                androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.Icon(z, null, null, composer3, 3072, 6);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                }
                            }
                        });
                    } else {
                        function2ComposableLambda = function2;
                    }
                    i13 = i4;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    modifier2 = companion;
                    z4 = z3;
                    segmentedButtonColors2 = segmentedButtonColorsColors;
                    borderStroke2 = borderStrokeM1885borderStrokel07J4OM$default;
                } else {
                    if (i16 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i3 & 32) != 0) {
                        segmentedButtonColorsColors = androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        segmentedButtonColorsColors = segmentedButtonColors;
                    }
                    if ((i3 & 64) != 0) {
                        borderStrokeM1885borderStrokel07J4OM$default = androidx.compose.material3.SegmentedButtonDefaults.m1885borderStrokel07J4OM$default(androidx.compose.material3.SegmentedButtonDefaults.INSTANCE, segmentedButtonColorsColors.m1869borderColorWaAFU9c$material3_release(z3, z), 0.0f, 2, null);
                        i4 &= -29360129;
                    } else {
                        borderStrokeM1885borderStrokel07J4OM$default = borderStroke;
                    }
                    if (i7 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(-773600241);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SegmentedButton.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i9 != 0) {
                        function2ComposableLambda = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 1235063168, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.6
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                invoke(composer3, num.intValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.runtime.Composer composer3, int i116) {
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C214@10486L14:SegmentedButton.kt#uh7d8r");
                                if ((i116 & 3) == 2 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(1235063168, i116, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:214)");
                                }
                                androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.Icon(z, null, null, composer3, 3072, 6);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                }
                            }
                        });
                    } else {
                        function2ComposableLambda = function2;
                    }
                    i13 = i4;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    modifier2 = companion;
                    z4 = z3;
                    segmentedButtonColors2 = segmentedButtonColorsColors;
                    borderStroke2 = borderStrokeM1885borderStrokel07J4OM$default;
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1016574361, i13, i11, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:216)");
                }
                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function8 = function2ComposableLambda;
                int i116 = (i13 >> 24) & 14;
                androidx.compose.material3.SegmentedButtonColors segmentedButtonColors7 = segmentedButtonColors2;
                int i117 = i13;
                boolean z9 = z4;
                int i118 = i117 >> 3;
                composer2 = composerStartRestartGroup;
                androidx.compose.material3.SurfaceKt.m2043Surfaced85dljk(z, function0, androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(androidx.compose.foundation.layout.SizeKt.m659defaultMinSizeVpY3zN4(interactionZIndex(androidx.compose.foundation.layout.RowScope.weight$default(singleChoiceSegmentedButtonRowScope, modifier2, 1.0f, false, 2, null), z, interactionCountAsState(mutableInteractionSource3, composerStartRestartGroup, i116)), androidx.compose.material3.ButtonDefaults.INSTANCE.m1340getMinWidthD9Ej5fM(), androidx.compose.material3.ButtonDefaults.INSTANCE.m1339getMinHeightD9Ej5fM()), false, new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.7
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        invoke2(semanticsPropertyReceiver);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        androidx.compose.ui.semantics.SemanticsPropertiesKt.m5139setRolekuIjeqM(semanticsPropertyReceiver, androidx.compose.ui.semantics.Role.INSTANCE.m5127getRadioButtono7Vup1c());
                    }
                }, 1, null), z9, shape, segmentedButtonColors2.m1870containerColorWaAFU9c$material3_release(z4, z), segmentedButtonColors2.m1871contentColorWaAFU9c$material3_release(z4, z), 0.0f, 0.0f, borderStroke2, mutableInteractionSource3, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 383378045, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.8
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

                    public final void invoke(androidx.compose.runtime.Composer composer3, int i20) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C239@11329L35:SegmentedButton.kt#uh7d8r");
                        if ((i20 & 3) == 2 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(383378045, i20, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:239)");
                        }
                        androidx.compose.material3.SegmentedButtonKt.SegmentedButtonContent(function8, function3, composer3, 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                    }
                }), composer2, (i118 & 112) | (i118 & 14) | ((i117 >> 6) & 7168) | (57344 & (i117 << 3)) | ((i117 << 6) & 1879048192), i116 | 48, 384);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                segmentedButtonColors3 = segmentedButtonColors7;
                z5 = z9;
                modifier3 = modifier2;
                borderStroke3 = borderStroke2;
                mutableInteractionSource4 = mutableInteractionSource3;
                function4 = function8;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i16 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i3 & 32) != 0) {
                        segmentedButtonColorsColors = androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        segmentedButtonColorsColors = segmentedButtonColors;
                    }
                    if ((i3 & 64) != 0) {
                        borderStrokeM1885borderStrokel07J4OM$default = androidx.compose.material3.SegmentedButtonDefaults.m1885borderStrokel07J4OM$default(androidx.compose.material3.SegmentedButtonDefaults.INSTANCE, segmentedButtonColorsColors.m1869borderColorWaAFU9c$material3_release(z3, z), 0.0f, 2, null);
                        i4 &= -29360129;
                    } else {
                        borderStrokeM1885borderStrokel07J4OM$default = borderStroke;
                    }
                    if (i7 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(-773600241);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SegmentedButton.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i9 != 0) {
                        function2ComposableLambda = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 1235063168, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.6
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                invoke(composer3, num.intValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.runtime.Composer composer3, int i119) {
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C214@10486L14:SegmentedButton.kt#uh7d8r");
                                if ((i119 & 3) == 2 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(1235063168, i119, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:214)");
                                }
                                androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.Icon(z, null, null, composer3, 3072, 6);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                }
                            }
                        });
                    } else {
                        function2ComposableLambda = function2;
                    }
                    i13 = i4;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    modifier2 = companion;
                    z4 = z3;
                    segmentedButtonColors2 = segmentedButtonColorsColors;
                    borderStroke2 = borderStrokeM1885borderStrokel07J4OM$default;
                } else {
                    if (i16 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i3 & 32) != 0) {
                        segmentedButtonColorsColors = androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        segmentedButtonColorsColors = segmentedButtonColors;
                    }
                    if ((i3 & 64) != 0) {
                        borderStrokeM1885borderStrokel07J4OM$default = androidx.compose.material3.SegmentedButtonDefaults.m1885borderStrokel07J4OM$default(androidx.compose.material3.SegmentedButtonDefaults.INSTANCE, segmentedButtonColorsColors.m1869borderColorWaAFU9c$material3_release(z3, z), 0.0f, 2, null);
                        i4 &= -29360129;
                    } else {
                        borderStrokeM1885borderStrokel07J4OM$default = borderStroke;
                    }
                    if (i7 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(-773600241);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SegmentedButton.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i9 != 0) {
                        function2ComposableLambda = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 1235063168, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.6
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                invoke(composer3, num.intValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.runtime.Composer composer3, int i119) {
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C214@10486L14:SegmentedButton.kt#uh7d8r");
                                if ((i119 & 3) == 2 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(1235063168, i119, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:214)");
                                }
                                androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.Icon(z, null, null, composer3, 3072, 6);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                }
                            }
                        });
                    } else {
                        function2ComposableLambda = function2;
                    }
                    i13 = i4;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    modifier2 = companion;
                    z4 = z3;
                    segmentedButtonColors2 = segmentedButtonColorsColors;
                    borderStroke2 = borderStrokeM1885borderStrokel07J4OM$default;
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1016574361, i13, i11, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:216)");
                }
                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function9 = function2ComposableLambda;
                int i119 = (i13 >> 24) & 14;
                androidx.compose.material3.SegmentedButtonColors segmentedButtonColors8 = segmentedButtonColors2;
                int i1110 = i13;
                boolean z10 = z4;
                int i1111 = i1110 >> 3;
                composer2 = composerStartRestartGroup;
                androidx.compose.material3.SurfaceKt.m2043Surfaced85dljk(z, function0, androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(androidx.compose.foundation.layout.SizeKt.m659defaultMinSizeVpY3zN4(interactionZIndex(androidx.compose.foundation.layout.RowScope.weight$default(singleChoiceSegmentedButtonRowScope, modifier2, 1.0f, false, 2, null), z, interactionCountAsState(mutableInteractionSource3, composerStartRestartGroup, i119)), androidx.compose.material3.ButtonDefaults.INSTANCE.m1340getMinWidthD9Ej5fM(), androidx.compose.material3.ButtonDefaults.INSTANCE.m1339getMinHeightD9Ej5fM()), false, new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.7
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        invoke2(semanticsPropertyReceiver);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        androidx.compose.ui.semantics.SemanticsPropertiesKt.m5139setRolekuIjeqM(semanticsPropertyReceiver, androidx.compose.ui.semantics.Role.INSTANCE.m5127getRadioButtono7Vup1c());
                    }
                }, 1, null), z10, shape, segmentedButtonColors2.m1870containerColorWaAFU9c$material3_release(z4, z), segmentedButtonColors2.m1871contentColorWaAFU9c$material3_release(z4, z), 0.0f, 0.0f, borderStroke2, mutableInteractionSource3, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 383378045, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.8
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

                    public final void invoke(androidx.compose.runtime.Composer composer3, int i20) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C239@11329L35:SegmentedButton.kt#uh7d8r");
                        if ((i20 & 3) == 2 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(383378045, i20, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:239)");
                        }
                        androidx.compose.material3.SegmentedButtonKt.SegmentedButtonContent(function9, function3, composer3, 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                    }
                }), composer2, (i1111 & 112) | (i1111 & 14) | ((i1110 >> 6) & 7168) | (57344 & (i1110 << 3)) | ((i1110 << 6) & 1879048192), i119 | 48, 384);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                segmentedButtonColors3 = segmentedButtonColors8;
                z5 = z10;
                modifier3 = modifier2;
                borderStroke3 = borderStroke2;
                mutableInteractionSource4 = mutableInteractionSource3;
                function4 = function9;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.9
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

                    public final void invoke(androidx.compose.runtime.Composer composer3, int i20) {
                        androidx.compose.material3.SegmentedButtonKt.SegmentedButton(singleChoiceSegmentedButtonRowScope, z, function0, shape, modifier3, z5, segmentedButtonColors3, borderStroke3, mutableInteractionSource4, function4, function3, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                    }
                });
            }
        }
        i4 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        if ((i & 1572864) != 0) {
            if ((i3 & 32) == 0) {
                i15 = 524288;
            } else {
                i15 = 524288;
            }
            i4 |= i15;
        }
        if ((i & 12582912) != 0) {
            if ((i3 & 64) == 0) {
                i14 = 4194304;
            } else {
                i14 = 4194304;
            }
            i4 |= i14;
        }
        i7 = i3 & 128;
        if (i7 != 0) {
            i4 |= 100663296;
        } else if ((i & 100663296) == 0) {
            if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                i8 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
            } else {
                i8 = 33554432;
            }
            i4 |= i8;
        }
        i9 = i3 & 256;
        if (i9 != 0) {
            i4 |= 805306368;
        } else if ((i & 805306368) == 0) {
            if (composerStartRestartGroup.changedInstance(function2)) {
                i10 = 536870912;
            } else {
                i10 = 268435456;
            }
            i4 |= i10;
        }
        if ((i3 & 512) != 0) {
            i11 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            if (composerStartRestartGroup.changedInstance(function3)) {
                i12 = 4;
            } else {
                i12 = 2;
            }
            i11 = i2 | i12;
        } else {
            i11 = i2;
        }
        if ((i4 & 306783379) == 306783378) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i16 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if (i5 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if ((i3 & 32) != 0) {
                    segmentedButtonColorsColors = androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                    i4 &= -3670017;
                } else {
                    segmentedButtonColorsColors = segmentedButtonColors;
                }
                if ((i3 & 64) != 0) {
                    borderStrokeM1885borderStrokel07J4OM$default = androidx.compose.material3.SegmentedButtonDefaults.m1885borderStrokel07J4OM$default(androidx.compose.material3.SegmentedButtonDefaults.INSTANCE, segmentedButtonColorsColors.m1869borderColorWaAFU9c$material3_release(z3, z), 0.0f, 2, null);
                    i4 &= -29360129;
                } else {
                    borderStrokeM1885borderStrokel07J4OM$default = borderStroke;
                }
                if (i7 != 0) {
                    composerStartRestartGroup.startReplaceableGroup(-773600241);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SegmentedButton.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                    composerStartRestartGroup.endReplaceableGroup();
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                if (i9 != 0) {
                    function2ComposableLambda = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 1235063168, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                            invoke(composer3, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer3, int i1112) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C214@10486L14:SegmentedButton.kt#uh7d8r");
                            if ((i1112 & 3) == 2 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(1235063168, i1112, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:214)");
                            }
                            androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.Icon(z, null, null, composer3, 3072, 6);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                        }
                    });
                } else {
                    function2ComposableLambda = function2;
                }
                i13 = i4;
                mutableInteractionSource3 = mutableInteractionSource2;
                modifier2 = companion;
                z4 = z3;
                segmentedButtonColors2 = segmentedButtonColorsColors;
                borderStroke2 = borderStrokeM1885borderStrokel07J4OM$default;
            } else {
                if (i16 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if (i5 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if ((i3 & 32) != 0) {
                    segmentedButtonColorsColors = androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                    i4 &= -3670017;
                } else {
                    segmentedButtonColorsColors = segmentedButtonColors;
                }
                if ((i3 & 64) != 0) {
                    borderStrokeM1885borderStrokel07J4OM$default = androidx.compose.material3.SegmentedButtonDefaults.m1885borderStrokel07J4OM$default(androidx.compose.material3.SegmentedButtonDefaults.INSTANCE, segmentedButtonColorsColors.m1869borderColorWaAFU9c$material3_release(z3, z), 0.0f, 2, null);
                    i4 &= -29360129;
                } else {
                    borderStrokeM1885borderStrokel07J4OM$default = borderStroke;
                }
                if (i7 != 0) {
                    composerStartRestartGroup.startReplaceableGroup(-773600241);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SegmentedButton.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                    composerStartRestartGroup.endReplaceableGroup();
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                if (i9 != 0) {
                    function2ComposableLambda = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 1235063168, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                            invoke(composer3, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer3, int i1112) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C214@10486L14:SegmentedButton.kt#uh7d8r");
                            if ((i1112 & 3) == 2 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(1235063168, i1112, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:214)");
                            }
                            androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.Icon(z, null, null, composer3, 3072, 6);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                        }
                    });
                } else {
                    function2ComposableLambda = function2;
                }
                i13 = i4;
                mutableInteractionSource3 = mutableInteractionSource2;
                modifier2 = companion;
                z4 = z3;
                segmentedButtonColors2 = segmentedButtonColorsColors;
                borderStroke2 = borderStrokeM1885borderStrokel07J4OM$default;
            }
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1016574361, i13, i11, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:216)");
            }
            final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function10 = function2ComposableLambda;
            int i1112 = (i13 >> 24) & 14;
            androidx.compose.material3.SegmentedButtonColors segmentedButtonColors9 = segmentedButtonColors2;
            int i1113 = i13;
            boolean z11 = z4;
            int i1114 = i1113 >> 3;
            composer2 = composerStartRestartGroup;
            androidx.compose.material3.SurfaceKt.m2043Surfaced85dljk(z, function0, androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(androidx.compose.foundation.layout.SizeKt.m659defaultMinSizeVpY3zN4(interactionZIndex(androidx.compose.foundation.layout.RowScope.weight$default(singleChoiceSegmentedButtonRowScope, modifier2, 1.0f, false, 2, null), z, interactionCountAsState(mutableInteractionSource3, composerStartRestartGroup, i1112)), androidx.compose.material3.ButtonDefaults.INSTANCE.m1340getMinWidthD9Ej5fM(), androidx.compose.material3.ButtonDefaults.INSTANCE.m1339getMinHeightD9Ej5fM()), false, new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.7
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    invoke2(semanticsPropertyReceiver);
                    return kotlin.Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    androidx.compose.ui.semantics.SemanticsPropertiesKt.m5139setRolekuIjeqM(semanticsPropertyReceiver, androidx.compose.ui.semantics.Role.INSTANCE.m5127getRadioButtono7Vup1c());
                }
            }, 1, null), z11, shape, segmentedButtonColors2.m1870containerColorWaAFU9c$material3_release(z4, z), segmentedButtonColors2.m1871contentColorWaAFU9c$material3_release(z4, z), 0.0f, 0.0f, borderStroke2, mutableInteractionSource3, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 383378045, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.8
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

                public final void invoke(androidx.compose.runtime.Composer composer3, int i20) {
                    androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C239@11329L35:SegmentedButton.kt#uh7d8r");
                    if ((i20 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(383378045, i20, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:239)");
                    }
                    androidx.compose.material3.SegmentedButtonKt.SegmentedButtonContent(function10, function3, composer3, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                }
            }), composer2, (i1114 & 112) | (i1114 & 14) | ((i1113 >> 6) & 7168) | (57344 & (i1113 << 3)) | ((i1113 << 6) & 1879048192), i1112 | 48, 384);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            segmentedButtonColors3 = segmentedButtonColors9;
            z5 = z11;
            modifier3 = modifier2;
            borderStroke3 = borderStroke2;
            mutableInteractionSource4 = mutableInteractionSource3;
            function4 = function10;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i16 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if (i5 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if ((i3 & 32) != 0) {
                    segmentedButtonColorsColors = androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                    i4 &= -3670017;
                } else {
                    segmentedButtonColorsColors = segmentedButtonColors;
                }
                if ((i3 & 64) != 0) {
                    borderStrokeM1885borderStrokel07J4OM$default = androidx.compose.material3.SegmentedButtonDefaults.m1885borderStrokel07J4OM$default(androidx.compose.material3.SegmentedButtonDefaults.INSTANCE, segmentedButtonColorsColors.m1869borderColorWaAFU9c$material3_release(z3, z), 0.0f, 2, null);
                    i4 &= -29360129;
                } else {
                    borderStrokeM1885borderStrokel07J4OM$default = borderStroke;
                }
                if (i7 != 0) {
                    composerStartRestartGroup.startReplaceableGroup(-773600241);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SegmentedButton.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                    composerStartRestartGroup.endReplaceableGroup();
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                if (i9 != 0) {
                    function2ComposableLambda = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 1235063168, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                            invoke(composer3, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer3, int i1115) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C214@10486L14:SegmentedButton.kt#uh7d8r");
                            if ((i1115 & 3) == 2 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(1235063168, i1115, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:214)");
                            }
                            androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.Icon(z, null, null, composer3, 3072, 6);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                        }
                    });
                } else {
                    function2ComposableLambda = function2;
                }
                i13 = i4;
                mutableInteractionSource3 = mutableInteractionSource2;
                modifier2 = companion;
                z4 = z3;
                segmentedButtonColors2 = segmentedButtonColorsColors;
                borderStroke2 = borderStrokeM1885borderStrokel07J4OM$default;
            } else {
                if (i16 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if (i5 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if ((i3 & 32) != 0) {
                    segmentedButtonColorsColors = androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                    i4 &= -3670017;
                } else {
                    segmentedButtonColorsColors = segmentedButtonColors;
                }
                if ((i3 & 64) != 0) {
                    borderStrokeM1885borderStrokel07J4OM$default = androidx.compose.material3.SegmentedButtonDefaults.m1885borderStrokel07J4OM$default(androidx.compose.material3.SegmentedButtonDefaults.INSTANCE, segmentedButtonColorsColors.m1869borderColorWaAFU9c$material3_release(z3, z), 0.0f, 2, null);
                    i4 &= -29360129;
                } else {
                    borderStrokeM1885borderStrokel07J4OM$default = borderStroke;
                }
                if (i7 != 0) {
                    composerStartRestartGroup.startReplaceableGroup(-773600241);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SegmentedButton.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                    composerStartRestartGroup.endReplaceableGroup();
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                if (i9 != 0) {
                    function2ComposableLambda = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 1235063168, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                            invoke(composer3, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer3, int i1115) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C214@10486L14:SegmentedButton.kt#uh7d8r");
                            if ((i1115 & 3) == 2 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(1235063168, i1115, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:214)");
                            }
                            androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.Icon(z, null, null, composer3, 3072, 6);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                        }
                    });
                } else {
                    function2ComposableLambda = function2;
                }
                i13 = i4;
                mutableInteractionSource3 = mutableInteractionSource2;
                modifier2 = companion;
                z4 = z3;
                segmentedButtonColors2 = segmentedButtonColorsColors;
                borderStroke2 = borderStrokeM1885borderStrokel07J4OM$default;
            }
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1016574361, i13, i11, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:216)");
            }
            final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11 = function2ComposableLambda;
            int i1115 = (i13 >> 24) & 14;
            androidx.compose.material3.SegmentedButtonColors segmentedButtonColors10 = segmentedButtonColors2;
            int i1116 = i13;
            boolean z12 = z4;
            int i1117 = i1116 >> 3;
            composer2 = composerStartRestartGroup;
            androidx.compose.material3.SurfaceKt.m2043Surfaced85dljk(z, function0, androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(androidx.compose.foundation.layout.SizeKt.m659defaultMinSizeVpY3zN4(interactionZIndex(androidx.compose.foundation.layout.RowScope.weight$default(singleChoiceSegmentedButtonRowScope, modifier2, 1.0f, false, 2, null), z, interactionCountAsState(mutableInteractionSource3, composerStartRestartGroup, i1115)), androidx.compose.material3.ButtonDefaults.INSTANCE.m1340getMinWidthD9Ej5fM(), androidx.compose.material3.ButtonDefaults.INSTANCE.m1339getMinHeightD9Ej5fM()), false, new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.7
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    invoke2(semanticsPropertyReceiver);
                    return kotlin.Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    androidx.compose.ui.semantics.SemanticsPropertiesKt.m5139setRolekuIjeqM(semanticsPropertyReceiver, androidx.compose.ui.semantics.Role.INSTANCE.m5127getRadioButtono7Vup1c());
                }
            }, 1, null), z12, shape, segmentedButtonColors2.m1870containerColorWaAFU9c$material3_release(z4, z), segmentedButtonColors2.m1871contentColorWaAFU9c$material3_release(z4, z), 0.0f, 0.0f, borderStroke2, mutableInteractionSource3, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 383378045, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.8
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

                public final void invoke(androidx.compose.runtime.Composer composer3, int i20) {
                    androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C239@11329L35:SegmentedButton.kt#uh7d8r");
                    if ((i20 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(383378045, i20, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:239)");
                    }
                    androidx.compose.material3.SegmentedButtonKt.SegmentedButtonContent(function11, function3, composer3, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                }
            }), composer2, (i1117 & 112) | (i1117 & 14) | ((i1116 >> 6) & 7168) | (57344 & (i1116 << 3)) | ((i1116 << 6) & 1879048192), i1115 | 48, 384);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            segmentedButtonColors3 = segmentedButtonColors10;
            z5 = z12;
            modifier3 = modifier2;
            borderStroke3 = borderStroke2;
            mutableInteractionSource4 = mutableInteractionSource3;
            function4 = function11;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButton.9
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

                public final void invoke(androidx.compose.runtime.Composer composer3, int i20) {
                    androidx.compose.material3.SegmentedButtonKt.SegmentedButton(singleChoiceSegmentedButtonRowScope, z, function0, shape, modifier3, z5, segmentedButtonColors3, borderStroke3, mutableInteractionSource4, function4, function3, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                }
            });
        }
    }

    /* JADX INFO: renamed from: SingleChoiceSegmentedButtonRow-uFdPcIQ, reason: not valid java name */
    public static final void m1891SingleChoiceSegmentedButtonRowuFdPcIQ(androidx.compose.ui.Modifier modifier, float f, final kotlin.jvm.functions.Function3<? super androidx.compose.material3.SingleChoiceSegmentedButtonRowScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function3, androidx.compose.runtime.Composer composer, final int i, final int i2) {
        int i3;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(-1520863498);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(SingleChoiceSegmentedButtonRow)P(1,2:c#ui.unit.Dp)266@12418L423:SegmentedButton.kt#uh7d8r");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(f) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function3) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = androidx.compose.ui.Modifier.INSTANCE;
            }
            if (i5 != 0) {
                f = androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.m1888getBorderWidthD9Ej5fM();
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1520863498, i3, -1, "androidx.compose.material3.SingleChoiceSegmentedButtonRow (SegmentedButton.kt:265)");
            }
            androidx.compose.ui.Modifier modifierWidth = androidx.compose.foundation.layout.IntrinsicKt.width(androidx.compose.foundation.layout.SizeKt.m660defaultMinSizeVpY3zN4$default(androidx.compose.foundation.selection.SelectableGroupKt.selectableGroup(modifier), 0.0f, androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens.INSTANCE.m2728getContainerHeightD9Ej5fM(), 1, null), androidx.compose.foundation.layout.IntrinsicSize.Min);
            androidx.compose.foundation.layout.Arrangement.HorizontalOrVertical horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(-f));
            androidx.compose.ui.Alignment.Vertical centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Row)P(2,1,3)90@4553L58,91@4616L130:Row.kt#2w3rfo");
            androidx.compose.ui.layout.MeasurePolicy measurePolicyRowMeasurePolicy = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(horizontalOrVerticalM535spacedBy0680j_4, centerVertically, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
            int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierWidth);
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
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyRowMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -326681643, "C92@4661L9:Row.kt#2w3rfo");
            androidx.compose.foundation.layout.RowScopeInstance rowScopeInstance = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE;
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -181589436, "C274@12753L58,275@12826L9:SegmentedButton.kt#uh7d8r");
            composerStartRestartGroup.startReplaceableGroup(-181589424);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SegmentedButton.kt#9igjgp");
            java.lang.Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new androidx.compose.material3.SingleChoiceSegmentedButtonScopeWrapper(rowScopeInstance);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            function3.invoke((androidx.compose.material3.SingleChoiceSegmentedButtonScopeWrapper) objRememberedValue, composerStartRestartGroup, java.lang.Integer.valueOf(((i3 >> 3) & 112) | 6));
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        final androidx.compose.ui.Modifier modifier2 = modifier;
        final float f2 = f;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SingleChoiceSegmentedButtonRow$2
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

                public final void invoke(androidx.compose.runtime.Composer composer2, int i6) {
                    androidx.compose.material3.SegmentedButtonKt.m1891SingleChoiceSegmentedButtonRowuFdPcIQ(modifier2, f2, function3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: MultiChoiceSegmentedButtonRow-uFdPcIQ, reason: not valid java name */
    public static final void m1890MultiChoiceSegmentedButtonRowuFdPcIQ(androidx.compose.ui.Modifier modifier, float f, final kotlin.jvm.functions.Function3<? super androidx.compose.material3.MultiChoiceSegmentedButtonRowScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function3, androidx.compose.runtime.Composer composer, final int i, final int i2) {
        int i3;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(155922315);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(MultiChoiceSegmentedButtonRow)P(1,2:c#ui.unit.Dp)304@13910L391:SegmentedButton.kt#uh7d8r");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(f) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function3) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = androidx.compose.ui.Modifier.INSTANCE;
            }
            if (i5 != 0) {
                f = androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.m1888getBorderWidthD9Ej5fM();
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(155922315, i3, -1, "androidx.compose.material3.MultiChoiceSegmentedButtonRow (SegmentedButton.kt:303)");
            }
            androidx.compose.ui.Modifier modifierWidth = androidx.compose.foundation.layout.IntrinsicKt.width(androidx.compose.foundation.layout.SizeKt.m660defaultMinSizeVpY3zN4$default(modifier, 0.0f, androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens.INSTANCE.m2728getContainerHeightD9Ej5fM(), 1, null), androidx.compose.foundation.layout.IntrinsicSize.Min);
            androidx.compose.foundation.layout.Arrangement.HorizontalOrVertical horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(-f));
            androidx.compose.ui.Alignment.Vertical centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Row)P(2,1,3)90@4553L58,91@4616L130:Row.kt#2w3rfo");
            androidx.compose.ui.layout.MeasurePolicy measurePolicyRowMeasurePolicy = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(horizontalOrVerticalM535spacedBy0680j_4, centerVertically, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
            int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierWidth);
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
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyRowMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -326681643, "C92@4661L9:Row.kt#2w3rfo");
            androidx.compose.foundation.layout.RowScopeInstance rowScopeInstance = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE;
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 573415822, "C311@14214L57,312@14286L9:SegmentedButton.kt#uh7d8r");
            composerStartRestartGroup.startReplaceableGroup(573415834);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SegmentedButton.kt#9igjgp");
            java.lang.Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new androidx.compose.material3.MultiChoiceSegmentedButtonScopeWrapper(rowScopeInstance);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            function3.invoke((androidx.compose.material3.MultiChoiceSegmentedButtonScopeWrapper) objRememberedValue, composerStartRestartGroup, java.lang.Integer.valueOf(((i3 >> 3) & 112) | 6));
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        final androidx.compose.ui.Modifier modifier2 = modifier;
        final float f2 = f;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$MultiChoiceSegmentedButtonRow$2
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

                public final void invoke(androidx.compose.runtime.Composer composer2, int i6) {
                    androidx.compose.material3.SegmentedButtonKt.m1890MultiChoiceSegmentedButtonRowuFdPcIQ(modifier2, f2, function3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SegmentedButtonContent(final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function2, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function3, androidx.compose.runtime.Composer composer, final int i) {
        int i2;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(1464121570);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(SegmentedButtonContent)P(1)322@14458L637:SegmentedButton.kt#uh7d8r");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function3) ? 32 : 16;
        }
        if ((i2 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1464121570, i2, -1, "androidx.compose.material3.SegmentedButtonContent (SegmentedButton.kt:321)");
            }
            androidx.compose.ui.Alignment center = androidx.compose.ui.Alignment.INSTANCE.getCenter();
            androidx.compose.ui.Modifier modifierPadding = androidx.compose.foundation.layout.PaddingKt.padding(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.ButtonDefaults.INSTANCE.getTextButtonContentPadding());
            composerStartRestartGroup.startReplaceableGroup(733328855);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(center, false, composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
            int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierPadding);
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
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
            androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 372432274, "C327@14644L10,328@14718L371:SegmentedButton.kt#uh7d8r");
            androidx.compose.material3.TextKt.ProvideTextStyle(androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6), androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens.INSTANCE.getLabelTextFont()), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 1420592651, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButtonContent$1$1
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

                public final void invoke(androidx.compose.runtime.Composer composer2, int i3) {
                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C329@14773L24,330@14830L55,332@14899L180:SegmentedButton.kt#uh7d8r");
                    if ((i3 & 3) != 2 || !composer2.getSkipping()) {
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(1420592651, i3, -1, "androidx.compose.material3.SegmentedButtonContent.<anonymous>.<anonymous> (SegmentedButton.kt:329)");
                        }
                        composer2.startReplaceableGroup(773894976);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                        composer2.startReplaceableGroup(-492369756);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Composables.kt#9igjgp");
                        java.lang.Object objRememberedValue = composer2.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            java.lang.Object compositionScopedCoroutineScopeCanceller = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composer2));
                            composer2.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                            objRememberedValue = compositionScopedCoroutineScopeCanceller;
                        }
                        composer2.endReplaceableGroup();
                        kotlinx.coroutines.CoroutineScope coroutineScope = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                        composer2.endReplaceableGroup();
                        composer2.startReplaceableGroup(-1468900584);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):SegmentedButton.kt#9igjgp");
                        java.lang.Object objRememberedValue2 = composer2.rememberedValue();
                        if (objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new androidx.compose.material3.SegmentedButtonContentMeasurePolicy(coroutineScope);
                            composer2.updateRememberedValue(objRememberedValue2);
                        }
                        composer2.endReplaceableGroup();
                        androidx.compose.ui.Modifier modifierHeight = androidx.compose.foundation.layout.IntrinsicKt.height(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.foundation.layout.IntrinsicSize.Min);
                        java.util.List listListOf = kotlin.collections.CollectionsKt.listOf((java.lang.Object[]) new kotlin.jvm.functions.Function2[]{function2, function3});
                        composer2.startReplaceableGroup(1399185516);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)171@6874L62,168@6760L182:Layout.kt#80mrfh");
                        kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function2CombineAsVirtualLayouts = androidx.compose.ui.layout.LayoutKt.combineAsVirtualLayouts(listListOf);
                        composer2.startReplaceableGroup(1157296644);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember)P(1):Composables.kt#9igjgp");
                        androidx.compose.material3.SegmentedButtonContentMeasurePolicy segmentedButtonContentMeasurePolicy = (androidx.compose.material3.SegmentedButtonContentMeasurePolicy) objRememberedValue2;
                        boolean zChanged = composer2.changed(segmentedButtonContentMeasurePolicy);
                        java.lang.Object objRememberedValue3 = composer2.rememberedValue();
                        if (zChanged || objRememberedValue3 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = androidx.compose.ui.layout.MultiContentMeasurePolicyKt.createMeasurePolicy(segmentedButtonContentMeasurePolicy);
                            composer2.updateRememberedValue(objRememberedValue3);
                        }
                        composer2.endReplaceableGroup();
                        androidx.compose.ui.layout.MeasurePolicy measurePolicy = (androidx.compose.ui.layout.MeasurePolicy) objRememberedValue3;
                        composer2.startReplaceableGroup(-1323940314);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                        int currentCompositeKeyHash2 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                        kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                        kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf2 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierHeight);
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
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, measurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, currentCompositionLocalMap2, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3004constructorimpl2.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl2.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash2))) {
                            composerM3004constructorimpl2.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash2));
                            composerM3004constructorimpl2.apply(java.lang.Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        }
                        function3ModifierMaterializerOf2.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                        composer2.startReplaceableGroup(2058660585);
                        function2CombineAsVirtualLayouts.invoke(composer2, 0);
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
            }), composerStartRestartGroup, 48);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.SegmentedButtonContent.2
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

                public final void invoke(androidx.compose.runtime.Composer composer2, int i3) {
                    androidx.compose.material3.SegmentedButtonKt.SegmentedButtonContent(function2, function3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1));
                }
            });
        }
    }

    private static final androidx.compose.runtime.State<java.lang.Integer> interactionCountAsState(androidx.compose.foundation.interaction.InteractionSource interactionSource, androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(281890131);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(interactionCountAsState)399@17334L33,400@17393L500,400@17372L521:SegmentedButton.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(281890131, i, -1, "androidx.compose.material3.interactionCountAsState (SegmentedButton.kt:398)");
        }
        composer.startReplaceableGroup(-1372284393);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "CC(remember):SegmentedButton.kt#9igjgp");
        java.lang.Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
            objRememberedValue = androidx.compose.runtime.SnapshotIntStateKt.mutableIntStateOf(0);
            composer.updateRememberedValue(objRememberedValue);
        }
        androidx.compose.runtime.MutableIntState mutableIntState = (androidx.compose.runtime.MutableIntState) objRememberedValue;
        composer.endReplaceableGroup();
        composer.startReplaceableGroup(-1372284334);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "CC(remember):SegmentedButton.kt#9igjgp");
        int i2 = i & 14;
        boolean z = ((i2 ^ 6) > 4 && composer.changed(interactionSource)) || (i & 6) == 4;
        androidx.compose.material3.SegmentedButtonKt$interactionCountAsState$1$1 segmentedButtonKt$interactionCountAsState$1$1RememberedValue = composer.rememberedValue();
        if (z || segmentedButtonKt$interactionCountAsState$1$1RememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
            segmentedButtonKt$interactionCountAsState$1$1RememberedValue = new androidx.compose.material3.SegmentedButtonKt$interactionCountAsState$1$1(interactionSource, mutableIntState, null);
            composer.updateRememberedValue(segmentedButtonKt$interactionCountAsState$1$1RememberedValue);
        }
        composer.endReplaceableGroup();
        androidx.compose.runtime.EffectsKt.LaunchedEffect(interactionSource, (kotlin.jvm.functions.Function2<? super kotlinx.coroutines.CoroutineScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>) segmentedButtonKt$interactionCountAsState$1$1RememberedValue, composer, i2);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return mutableIntState;
    }

    private static final androidx.compose.ui.Modifier interactionZIndex(androidx.compose.ui.Modifier modifier, final boolean z, final androidx.compose.runtime.State<java.lang.Integer> state) {
        return androidx.compose.ui.layout.LayoutModifierKt.layout(modifier, new kotlin.jvm.functions.Function3<androidx.compose.ui.layout.MeasureScope, androidx.compose.ui.layout.Measurable, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult>() { // from class: androidx.compose.material3.SegmentedButtonKt.interactionZIndex.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ androidx.compose.ui.layout.MeasureResult invoke(androidx.compose.ui.layout.MeasureScope measureScope, androidx.compose.ui.layout.Measurable measurable, androidx.compose.ui.unit.Constraints constraints) {
                return m1892invoke3p2s80s(measureScope, measurable, constraints.getValue());
            }

            /* JADX INFO: renamed from: invoke-3p2s80s, reason: not valid java name */
            public final androidx.compose.ui.layout.MeasureResult m1892invoke3p2s80s(androidx.compose.ui.layout.MeasureScope measureScope, androidx.compose.ui.layout.Measurable measurable, long j) {
                final androidx.compose.ui.layout.Placeable placeableMo4744measureBRTryo0 = measurable.mo4744measureBRTryo0(j);
                int width = placeableMo4744measureBRTryo0.getWidth();
                int height = placeableMo4744measureBRTryo0.getHeight();
                final androidx.compose.runtime.State<java.lang.Integer> state2 = state;
                final boolean z2 = z;
                return androidx.compose.ui.layout.MeasureScope.layout$default(measureScope, width, height, null, new kotlin.jvm.functions.Function1<androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt.interactionZIndex.1.1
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
                        placementScope.place(placeableMo4744measureBRTryo0, 0, 0, state2.getValue().floatValue() + (z2 ? androidx.compose.material3.SegmentedButtonKt.CheckedZIndexFactor : 0.0f));
                    }
                }, 4, null);
            }
        });
    }
}
