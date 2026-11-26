package androidx.compose.foundation.pager;

/* JADX INFO: compiled from: Pager.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000 \u0001\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u001aØ\u0001\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00012\b\b\u0002\u0010\u0017\u001a\u00020\u00012%\b\u0002\u0010\u0018\u001a\u001f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u00192\b\b\u0002\u0010\u001e\u001a\u00020\u001f21\u0010 \u001a-\u0012\u0004\u0012\u00020\"\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\u00060!¢\u0006\u0002\b$¢\u0006\u0002\b%H\u0007ø\u0001\u0000¢\u0006\u0004\b&\u0010'\u001a.\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\b2\u0006\u0010+\u001a\u00020,2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020/0.2\u0006\u00100\u001a\u00020/H\u0002\u001aØ\u0001\u00101\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u00102\u001a\u0002032\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00012\b\b\u0002\u0010\u0017\u001a\u00020\u00012%\b\u0002\u0010\u0018\u001a\u001f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u00192\b\b\u0002\u0010\u001e\u001a\u00020\u001f21\u0010 \u001a-\u0012\u0004\u0012\u00020\"\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\u00060!¢\u0006\u0002\b$¢\u0006\u0002\b%H\u0007ø\u0001\u0000¢\u0006\u0004\b4\u00105\u001a\u0017\u00106\u001a\u00020\u00062\f\u00107\u001a\b\u0012\u0004\u0012\u00020908H\u0082\b\u001a\f\u0010:\u001a\u00020/*\u00020\bH\u0002\u001a\f\u0010;\u001a\u00020\u0001*\u00020\bH\u0002\u001a!\u0010<\u001a\u00020\n*\u00020\n2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010=\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010>\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006?"}, d2 = {"DEBUG", "", "LowVelocityAnimationDefaultDuration", "", "PagerDebugEnable", "HorizontalPager", "", "state", "Landroidx/compose/foundation/pager/PagerState;", "modifier", "Landroidx/compose/ui/Modifier;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "pageSize", "Landroidx/compose/foundation/pager/PageSize;", "beyondBoundsPageCount", "pageSpacing", "Landroidx/compose/ui/unit/Dp;", "verticalAlignment", "Landroidx/compose/ui/Alignment$Vertical;", "flingBehavior", "Landroidx/compose/foundation/gestures/snapping/SnapFlingBehavior;", "userScrollEnabled", "reverseLayout", "key", "Lkotlin/Function1;", "Lkotlin/ParameterName;", androidx.autofill.HintConstants.AUTOFILL_HINT_NAME, "index", "", "pageNestedScrollConnection", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "pageContent", "Lkotlin/Function2;", "Landroidx/compose/foundation/pager/PagerScope;", "page", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "HorizontalPager-xYaah8o", "(Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/pager/PageSize;IFLandroidx/compose/ui/Alignment$Vertical;Landroidx/compose/foundation/gestures/snapping/SnapFlingBehavior;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;III)V", "SnapLayoutInfoProvider", "Landroidx/compose/foundation/gestures/snapping/SnapLayoutInfoProvider;", "pagerState", "pagerSnapDistance", "Landroidx/compose/foundation/pager/PagerSnapDistance;", "decayAnimationSpec", "Landroidx/compose/animation/core/DecayAnimationSpec;", "", "snapPositionalThreshold", "VerticalPager", "horizontalAlignment", "Landroidx/compose/ui/Alignment$Horizontal;", "VerticalPager-xYaah8o", "(Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/pager/PageSize;IFLandroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/foundation/gestures/snapping/SnapFlingBehavior;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;III)V", "debugLog", "generateMsg", "Lkotlin/Function0;", "", "dragGestureDelta", "isScrollingForward", "pagerSemantics", "isVertical", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/pager/PagerState;ZLandroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PagerKt {
    private static final boolean DEBUG = false;
    private static final int LowVelocityAnimationDefaultDuration = 500;
    public static final boolean PagerDebugEnable = false;

    private static final void debugLog(kotlin.jvm.functions.Function0<java.lang.String> function0) {
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0128  */
    /* JADX WARN: Code duplicated, block: B:101:0x0133  */
    /* JADX WARN: Code duplicated, block: B:103:0x0139  */
    /* JADX WARN: Code duplicated, block: B:105:0x0143  */
    /* JADX WARN: Code duplicated, block: B:106:0x0146  */
    /* JADX WARN: Code duplicated, block: B:108:0x014b  */
    /* JADX WARN: Code duplicated, block: B:112:0x0155  */
    /* JADX WARN: Code duplicated, block: B:113:0x015a  */
    /* JADX WARN: Code duplicated, block: B:115:0x0160  */
    /* JADX WARN: Code duplicated, block: B:117:0x0166  */
    /* JADX WARN: Code duplicated, block: B:118:0x0169  */
    /* JADX WARN: Code duplicated, block: B:120:0x016e  */
    /* JADX WARN: Code duplicated, block: B:123:0x0174  */
    /* JADX WARN: Code duplicated, block: B:126:0x017e  */
    /* JADX WARN: Code duplicated, block: B:127:0x0181  */
    /* JADX WARN: Code duplicated, block: B:129:0x0185  */
    /* JADX WARN: Code duplicated, block: B:131:0x018d  */
    /* JADX WARN: Code duplicated, block: B:132:0x0190  */
    /* JADX WARN: Code duplicated, block: B:134:0x0195  */
    /* JADX WARN: Code duplicated, block: B:137:0x019b  */
    /* JADX WARN: Code duplicated, block: B:145:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:147:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:156:0x0203 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:157:0x0205  */
    /* JADX WARN: Code duplicated, block: B:158:0x020c  */
    /* JADX WARN: Code duplicated, block: B:161:0x0211  */
    /* JADX WARN: Code duplicated, block: B:162:0x021d  */
    /* JADX WARN: Code duplicated, block: B:164:0x0221  */
    /* JADX WARN: Code duplicated, block: B:165:0x0228  */
    /* JADX WARN: Code duplicated, block: B:167:0x022c  */
    /* JADX WARN: Code duplicated, block: B:168:0x022f  */
    /* JADX WARN: Code duplicated, block: B:170:0x0233  */
    /* JADX WARN: Code duplicated, block: B:171:0x023b  */
    /* JADX WARN: Code duplicated, block: B:173:0x023f  */
    /* JADX WARN: Code duplicated, block: B:176:0x024a  */
    /* JADX WARN: Code duplicated, block: B:177:0x0273  */
    /* JADX WARN: Code duplicated, block: B:179:0x027d  */
    /* JADX WARN: Code duplicated, block: B:180:0x027f  */
    /* JADX WARN: Code duplicated, block: B:183:0x0284  */
    /* JADX WARN: Code duplicated, block: B:185:0x0288  */
    /* JADX WARN: Code duplicated, block: B:186:0x028a  */
    /* JADX WARN: Code duplicated, block: B:188:0x028e  */
    /* JADX WARN: Code duplicated, block: B:190:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:192:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:194:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:198:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:201:0x0361  */
    /* JADX WARN: Code duplicated, block: B:205:0x0380  */
    /* JADX WARN: Code duplicated, block: B:207:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0050  */
    /* JADX WARN: Code duplicated, block: B:29:0x0054  */
    /* JADX WARN: Code duplicated, block: B:31:0x005c  */
    /* JADX WARN: Code duplicated, block: B:32:0x005f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0069  */
    /* JADX WARN: Code duplicated, block: B:38:0x006c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0070  */
    /* JADX WARN: Code duplicated, block: B:42:0x0078  */
    /* JADX WARN: Code duplicated, block: B:43:0x007b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0089  */
    /* JADX WARN: Code duplicated, block: B:49:0x008e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0094  */
    /* JADX WARN: Code duplicated, block: B:53:0x009a  */
    /* JADX WARN: Code duplicated, block: B:54:0x009d  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00da  */
    /* JADX WARN: Code duplicated, block: B:74:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:80:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:86:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:89:0x0103  */
    /* JADX WARN: Code duplicated, block: B:90:0x0108  */
    /* JADX WARN: Code duplicated, block: B:92:0x010e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0118  */
    /* JADX WARN: Code duplicated, block: B:95:0x011b  */
    /* JADX INFO: renamed from: HorizontalPager-xYaah8o, reason: not valid java name */
    public static final void m853HorizontalPagerxYaah8o(final androidx.compose.foundation.pager.PagerState pagerState, androidx.compose.ui.Modifier modifier, androidx.compose.foundation.layout.PaddingValues paddingValues, androidx.compose.foundation.pager.PageSize pageSize, int i, float f, androidx.compose.ui.Alignment.Vertical vertical, androidx.compose.foundation.gestures.snapping.SnapFlingBehavior snapFlingBehavior, boolean z, boolean z2, kotlin.jvm.functions.Function1<? super java.lang.Integer, ? extends java.lang.Object> function1, androidx.compose.ui.input.nestedscroll.NestedScrollConnection nestedScrollConnection, final kotlin.jvm.functions.Function4<? super androidx.compose.foundation.pager.PagerScope, ? super java.lang.Integer, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function4, androidx.compose.runtime.Composer composer, final int i2, final int i3, final int i4) {
        int i5;
        androidx.compose.ui.Modifier modifier2;
        int i6;
        androidx.compose.foundation.layout.PaddingValues paddingValues2;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        float f2;
        int i13;
        int i14;
        androidx.compose.ui.Alignment.Vertical centerVertically;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        androidx.compose.ui.Modifier modifier3;
        androidx.compose.foundation.layout.PaddingValues paddingValuesM619PaddingValues0680j_4;
        androidx.compose.foundation.pager.PageSize pageSize2;
        int i27;
        float fM5795constructorimpl;
        androidx.compose.foundation.gestures.snapping.SnapFlingBehavior snapFlingBehaviorFlingBehavior;
        boolean z3;
        boolean z4;
        kotlin.jvm.functions.Function1<? super java.lang.Integer, ? extends java.lang.Object> function2;
        androidx.compose.ui.input.nestedscroll.NestedScrollConnection nestedScrollConnection2;
        float f3;
        androidx.compose.foundation.layout.PaddingValues paddingValues3;
        androidx.compose.ui.Modifier modifier4;
        boolean z5;
        int i28;
        boolean zChanged;
        java.lang.Object objRememberedValue;
        androidx.compose.runtime.Composer composer2;
        final androidx.compose.ui.Modifier modifier5;
        final androidx.compose.foundation.layout.PaddingValues paddingValues4;
        final androidx.compose.foundation.pager.PageSize pageSize3;
        final int i29;
        final float f4;
        final androidx.compose.ui.Alignment.Vertical vertical2;
        final androidx.compose.foundation.gestures.snapping.SnapFlingBehavior snapFlingBehavior2;
        final boolean z6;
        final kotlin.jvm.functions.Function1<? super java.lang.Integer, ? extends java.lang.Object> function3;
        final boolean z7;
        final androidx.compose.ui.input.nestedscroll.NestedScrollConnection nestedScrollConnection3;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(1491175841);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(HorizontalPager)P(10,4,1,7!1,8:c#ui.unit.Dp,12!1,11,9!1,6)116@6471L28,120@6673L103,125@6846L620:Pager.kt#g6yjnt");
        if ((i4 & 1) != 0) {
            i5 = i2 | 6;
        } else if ((i2 & 14) == 0) {
            i5 = (composerStartRestartGroup.changed(pagerState) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        int i30 = i4 & 2;
        if (i30 == 0) {
            if ((i2 & 112) == 0) {
                modifier2 = modifier;
                i5 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            i6 = i4 & 4;
            if (i6 != 0) {
                if ((i2 & 896) == 0) {
                    paddingValues2 = paddingValues;
                    if (composerStartRestartGroup.changed(paddingValues2)) {
                        i7 = 256;
                    } else {
                        i7 = 128;
                    }
                    i5 |= i7;
                }
                i8 = i4 & 8;
                if (i8 != 0) {
                    if ((i2 & 7168) == 0) {
                        if (composerStartRestartGroup.changed(pageSize)) {
                            i9 = 2048;
                        } else {
                            i9 = 1024;
                        }
                        i5 |= i9;
                    }
                    i10 = i4 & 16;
                    if (i10 != 0) {
                        i5 |= 24576;
                    } else if ((i2 & 57344) == 0) {
                        if (composerStartRestartGroup.changed(i)) {
                            i11 = 16384;
                        } else {
                            i11 = 8192;
                        }
                        i5 |= i11;
                    }
                    i12 = i4 & 32;
                    if (i12 != 0) {
                        i5 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                        f2 = f;
                    } else {
                        f2 = f;
                        if ((i2 & 458752) == 0) {
                            if (composerStartRestartGroup.changed(f2)) {
                                i13 = 131072;
                            } else {
                                i13 = 65536;
                            }
                            i5 |= i13;
                        }
                    }
                    i14 = i4 & 64;
                    if (i14 != 0) {
                        i5 |= 1572864;
                        centerVertically = vertical;
                    } else {
                        centerVertically = vertical;
                        if ((i2 & 3670016) == 0) {
                            if (composerStartRestartGroup.changed(centerVertically)) {
                                i15 = 1048576;
                            } else {
                                i15 = 524288;
                            }
                            i5 |= i15;
                        }
                    }
                    if ((i2 & 29360128) != 0) {
                        i5 |= ((i4 & 128) == 0 || !composerStartRestartGroup.changed(snapFlingBehavior)) ? 4194304 : 8388608;
                    }
                    i16 = i4 & 256;
                    if (i16 != 0) {
                        if ((i2 & 234881024) == 0) {
                            if (composerStartRestartGroup.changed(z)) {
                                i17 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                            } else {
                                i17 = 33554432;
                            }
                            i5 |= i17;
                        }
                        i18 = i4 & 512;
                        if (i18 != 0) {
                            i19 = i5 | 805306368;
                            i18 = i18;
                        } else {
                            if ((i2 & 1879048192) != 0) {
                                if (composerStartRestartGroup.changed(z2)) {
                                    i20 = 536870912;
                                } else {
                                    i20 = 268435456;
                                }
                                i5 |= i20;
                            }
                            i19 = i5;
                        }
                        i21 = i4 & 1024;
                        if (i21 != 0) {
                            i22 = i3 | 6;
                        } else if ((i3 & 14) == 0) {
                            if (composerStartRestartGroup.changedInstance(function1)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i3 | i23;
                        } else {
                            i22 = i3;
                        }
                        i24 = i4 & 2048;
                        if (i24 != 0) {
                            i22 |= 16;
                        }
                        i25 = i22;
                        if ((i4 & 4096) != 0) {
                            i25 |= 384;
                        } else if ((i3 & 896) != 0) {
                            if (composerStartRestartGroup.changedInstance(function4)) {
                                i26 = 256;
                            } else {
                                i26 = 128;
                            }
                            i25 |= i26;
                        }
                        if (i24 == 2048 || (i19 & 1533916891) != 306783378 || (i25 & 731) != 146 || !composerStartRestartGroup.getSkipping()) {
                            composerStartRestartGroup.startDefaults();
                            if ((i2 & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                if (i30 != 0) {
                                    modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                                } else {
                                    modifier3 = modifier2;
                                }
                                if (i6 != 0) {
                                    paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                                } else {
                                    paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                                }
                                if (i8 != 0) {
                                    pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                                } else {
                                    pageSize2 = pageSize;
                                }
                                if (i10 != 0) {
                                    i27 = 0;
                                } else {
                                    i27 = i;
                                }
                                if (i12 != 0) {
                                    fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                                } else {
                                    fM5795constructorimpl = f2;
                                }
                                if (i14 != 0) {
                                    centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                                }
                                if ((i4 & 128) != 0) {
                                    snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                                    i19 &= -29360129;
                                } else {
                                    snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                                }
                                if (i16 != 0) {
                                    z3 = true;
                                } else {
                                    z3 = z;
                                }
                                z4 = i18 == 0 ? z2 : false;
                                if (i21 != 0) {
                                    function2 = null;
                                } else {
                                    function2 = function1;
                                }
                                if (i24 != 0) {
                                    composerStartRestartGroup.startReplaceableGroup(1157296644);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                                    zChanged = composerStartRestartGroup.changed(pagerState);
                                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                                    if (!zChanged || objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                    }
                                    composerStartRestartGroup.endReplaceableGroup();
                                    i25 &= -113;
                                    nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                                } else {
                                    nestedScrollConnection2 = nestedScrollConnection;
                                    i25 = i25;
                                }
                                f3 = fM5795constructorimpl;
                                paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                                modifier4 = modifier3;
                                int i31 = i19;
                                z5 = z3;
                                i28 = i31;
                            } else {
                                composerStartRestartGroup.skipToGroupEnd();
                                if ((i4 & 128) != 0) {
                                    i19 &= -29360129;
                                }
                                if (i24 != 0) {
                                    i25 &= -113;
                                }
                                pageSize2 = pageSize;
                                i27 = i;
                                snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                                z4 = z2;
                                function2 = function1;
                                nestedScrollConnection2 = nestedScrollConnection;
                                modifier4 = modifier2;
                                f3 = f2;
                                paddingValues3 = paddingValues2;
                                centerVertically = centerVertically;
                                i28 = i19;
                                z5 = z;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(1491175841, i28, i25, "androidx.compose.foundation.pager.HorizontalPager (Pager.kt:124)");
                            }
                            composer2 = composerStartRestartGroup;
                            int i32 = i28 >> 6;
                            int i33 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i32 & 458752) | (i32 & 3670016);
                            int i34 = i28 << 9;
                            androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Horizontal, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally(), centerVertically, function4, composer2, i33 | (29360128 & i34) | (i34 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 9) & 7168) | ((i25 << 3) & 112) | 392 | ((i25 << 6) & 57344), 0);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                            modifier5 = modifier4;
                            paddingValues4 = paddingValues3;
                            pageSize3 = pageSize2;
                            i29 = i27;
                            f4 = f3;
                            vertical2 = centerVertically;
                            snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                            z6 = z5;
                            function3 = function2;
                            z7 = z4;
                            nestedScrollConnection3 = nestedScrollConnection2;
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            i29 = i;
                            z6 = z;
                            function3 = function1;
                            modifier5 = modifier2;
                            f4 = f2;
                            paddingValues4 = paddingValues2;
                            vertical2 = centerVertically;
                            composer2 = composerStartRestartGroup;
                            pageSize3 = pageSize;
                            snapFlingBehavior2 = snapFlingBehavior;
                            z7 = z2;
                            nestedScrollConnection3 = nestedScrollConnection;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.pager.PagerKt$HorizontalPager$2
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

                                public final void invoke(androidx.compose.runtime.Composer composer3, int i35) {
                                    androidx.compose.foundation.pager.PagerKt.m853HorizontalPagerxYaah8o(pagerState, modifier5, paddingValues4, pageSize3, i29, f4, vertical2, snapFlingBehavior2, z6, z7, function3, nestedScrollConnection3, function4, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i3), i4);
                                }
                            });
                        }
                    }
                    i5 |= 100663296;
                    i18 = i4 & 512;
                    if (i18 != 0) {
                        i19 = i5 | 805306368;
                        i18 = i18;
                    } else {
                        if ((i2 & 1879048192) != 0) {
                            if (composerStartRestartGroup.changed(z2)) {
                                i20 = 536870912;
                            } else {
                                i20 = 268435456;
                            }
                            i5 |= i20;
                        }
                        i19 = i5;
                    }
                    i21 = i4 & 1024;
                    if (i21 != 0) {
                        i22 = i3 | 6;
                    } else if ((i3 & 14) == 0) {
                        if (composerStartRestartGroup.changedInstance(function1)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i3 | i23;
                    } else {
                        i22 = i3;
                    }
                    i24 = i4 & 2048;
                    if (i24 != 0) {
                        i22 |= 16;
                    }
                    i25 = i22;
                    if ((i4 & 4096) != 0) {
                        i25 |= 384;
                    } else if ((i3 & 896) != 0) {
                        if (composerStartRestartGroup.changedInstance(function4)) {
                            i26 = 256;
                        } else {
                            i26 = 128;
                        }
                        i25 |= i26;
                    }
                    if (i24 == 2048) {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i30 != 0) {
                                modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i8 != 0) {
                                pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                            } else {
                                pageSize2 = pageSize;
                            }
                            if (i10 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i;
                            }
                            if (i12 != 0) {
                                fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                            } else {
                                fM5795constructorimpl = f2;
                            }
                            if (i14 != 0) {
                                centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                            }
                            if ((i4 & 128) != 0) {
                                snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                                i19 &= -29360129;
                            } else {
                                snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                            }
                            if (i16 != 0) {
                                z3 = true;
                            } else {
                                z3 = z;
                            }
                            if (i18 == 0) {
                            }
                            if (i21 != 0) {
                                function2 = null;
                            } else {
                                function2 = function1;
                            }
                            if (i24 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1157296644);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                                zChanged = composerStartRestartGroup.changed(pagerState);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged) {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                } else {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                i25 &= -113;
                                nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                            } else {
                                nestedScrollConnection2 = nestedScrollConnection;
                                i25 = i25;
                            }
                            f3 = fM5795constructorimpl;
                            paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                            modifier4 = modifier3;
                            int i35 = i19;
                            z5 = z3;
                            i28 = i35;
                        } else {
                            if (i30 != 0) {
                                modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i8 != 0) {
                                pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                            } else {
                                pageSize2 = pageSize;
                            }
                            if (i10 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i;
                            }
                            if (i12 != 0) {
                                fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                            } else {
                                fM5795constructorimpl = f2;
                            }
                            if (i14 != 0) {
                                centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                            }
                            if ((i4 & 128) != 0) {
                                snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                                i19 &= -29360129;
                            } else {
                                snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                            }
                            if (i16 != 0) {
                                z3 = true;
                            } else {
                                z3 = z;
                            }
                            if (i18 == 0) {
                            }
                            if (i21 != 0) {
                                function2 = null;
                            } else {
                                function2 = function1;
                            }
                            if (i24 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1157296644);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                                zChanged = composerStartRestartGroup.changed(pagerState);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged) {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                } else {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                i25 &= -113;
                                nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                            } else {
                                nestedScrollConnection2 = nestedScrollConnection;
                                i25 = i25;
                            }
                            f3 = fM5795constructorimpl;
                            paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                            modifier4 = modifier3;
                            int i36 = i19;
                            z5 = z3;
                            i28 = i36;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(1491175841, i28, i25, "androidx.compose.foundation.pager.HorizontalPager (Pager.kt:124)");
                        }
                        composer2 = composerStartRestartGroup;
                        int i37 = i28 >> 6;
                        int i38 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i37 & 458752) | (i37 & 3670016);
                        int i39 = i28 << 9;
                        androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Horizontal, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally(), centerVertically, function4, composer2, i38 | (29360128 & i39) | (i39 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 9) & 7168) | ((i25 << 3) & 112) | 392 | ((i25 << 6) & 57344), 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        modifier5 = modifier4;
                        paddingValues4 = paddingValues3;
                        pageSize3 = pageSize2;
                        i29 = i27;
                        f4 = f3;
                        vertical2 = centerVertically;
                        snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                        z6 = z5;
                        function3 = function2;
                        z7 = z4;
                        nestedScrollConnection3 = nestedScrollConnection2;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i30 != 0) {
                                modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i8 != 0) {
                                pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                            } else {
                                pageSize2 = pageSize;
                            }
                            if (i10 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i;
                            }
                            if (i12 != 0) {
                                fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                            } else {
                                fM5795constructorimpl = f2;
                            }
                            if (i14 != 0) {
                                centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                            }
                            if ((i4 & 128) != 0) {
                                snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                                i19 &= -29360129;
                            } else {
                                snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                            }
                            if (i16 != 0) {
                                z3 = true;
                            } else {
                                z3 = z;
                            }
                            if (i18 == 0) {
                            }
                            if (i21 != 0) {
                                function2 = null;
                            } else {
                                function2 = function1;
                            }
                            if (i24 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1157296644);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                                zChanged = composerStartRestartGroup.changed(pagerState);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged) {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                } else {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                i25 &= -113;
                                nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                            } else {
                                nestedScrollConnection2 = nestedScrollConnection;
                                i25 = i25;
                            }
                            f3 = fM5795constructorimpl;
                            paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                            modifier4 = modifier3;
                            int i310 = i19;
                            z5 = z3;
                            i28 = i310;
                        } else {
                            if (i30 != 0) {
                                modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i8 != 0) {
                                pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                            } else {
                                pageSize2 = pageSize;
                            }
                            if (i10 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i;
                            }
                            if (i12 != 0) {
                                fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                            } else {
                                fM5795constructorimpl = f2;
                            }
                            if (i14 != 0) {
                                centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                            }
                            if ((i4 & 128) != 0) {
                                snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                                i19 &= -29360129;
                            } else {
                                snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                            }
                            if (i16 != 0) {
                                z3 = true;
                            } else {
                                z3 = z;
                            }
                            if (i18 == 0) {
                            }
                            if (i21 != 0) {
                                function2 = null;
                            } else {
                                function2 = function1;
                            }
                            if (i24 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1157296644);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                                zChanged = composerStartRestartGroup.changed(pagerState);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged) {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                } else {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                i25 &= -113;
                                nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                            } else {
                                nestedScrollConnection2 = nestedScrollConnection;
                                i25 = i25;
                            }
                            f3 = fM5795constructorimpl;
                            paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                            modifier4 = modifier3;
                            int i311 = i19;
                            z5 = z3;
                            i28 = i311;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(1491175841, i28, i25, "androidx.compose.foundation.pager.HorizontalPager (Pager.kt:124)");
                        }
                        composer2 = composerStartRestartGroup;
                        int i312 = i28 >> 6;
                        int i313 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i312 & 458752) | (i312 & 3670016);
                        int i314 = i28 << 9;
                        androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Horizontal, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally(), centerVertically, function4, composer2, i313 | (29360128 & i314) | (i314 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 9) & 7168) | ((i25 << 3) & 112) | 392 | ((i25 << 6) & 57344), 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        modifier5 = modifier4;
                        paddingValues4 = paddingValues3;
                        pageSize3 = pageSize2;
                        i29 = i27;
                        f4 = f3;
                        vertical2 = centerVertically;
                        snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                        z6 = z5;
                        function3 = function2;
                        z7 = z4;
                        nestedScrollConnection3 = nestedScrollConnection2;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.pager.PagerKt$HorizontalPager$2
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

                            public final void invoke(androidx.compose.runtime.Composer composer3, int i315) {
                                androidx.compose.foundation.pager.PagerKt.m853HorizontalPagerxYaah8o(pagerState, modifier5, paddingValues4, pageSize3, i29, f4, vertical2, snapFlingBehavior2, z6, z7, function3, nestedScrollConnection3, function4, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i3), i4);
                            }
                        });
                    }
                }
                i5 |= 3072;
                i10 = i4 & 16;
                if (i10 != 0) {
                    i5 |= 24576;
                } else if ((i2 & 57344) == 0) {
                    if (composerStartRestartGroup.changed(i)) {
                        i11 = 16384;
                    } else {
                        i11 = 8192;
                    }
                    i5 |= i11;
                }
                i12 = i4 & 32;
                if (i12 != 0) {
                    i5 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    f2 = f;
                } else {
                    f2 = f;
                    if ((i2 & 458752) == 0) {
                        if (composerStartRestartGroup.changed(f2)) {
                            i13 = 131072;
                        } else {
                            i13 = 65536;
                        }
                        i5 |= i13;
                    }
                }
                i14 = i4 & 64;
                if (i14 != 0) {
                    i5 |= 1572864;
                    centerVertically = vertical;
                } else {
                    centerVertically = vertical;
                    if ((i2 & 3670016) == 0) {
                        if (composerStartRestartGroup.changed(centerVertically)) {
                            i15 = 1048576;
                        } else {
                            i15 = 524288;
                        }
                        i5 |= i15;
                    }
                }
                if ((i2 & 29360128) != 0) {
                    i5 |= ((i4 & 128) == 0 || !composerStartRestartGroup.changed(snapFlingBehavior)) ? 4194304 : 8388608;
                }
                i16 = i4 & 256;
                if (i16 != 0) {
                    if ((i2 & 234881024) == 0) {
                        if (composerStartRestartGroup.changed(z)) {
                            i17 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                        } else {
                            i17 = 33554432;
                        }
                        i5 |= i17;
                    }
                    i18 = i4 & 512;
                    if (i18 != 0) {
                        i19 = i5 | 805306368;
                        i18 = i18;
                    } else {
                        if ((i2 & 1879048192) != 0) {
                            if (composerStartRestartGroup.changed(z2)) {
                                i20 = 536870912;
                            } else {
                                i20 = 268435456;
                            }
                            i5 |= i20;
                        }
                        i19 = i5;
                    }
                    i21 = i4 & 1024;
                    if (i21 != 0) {
                        i22 = i3 | 6;
                    } else if ((i3 & 14) == 0) {
                        if (composerStartRestartGroup.changedInstance(function1)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i3 | i23;
                    } else {
                        i22 = i3;
                    }
                    i24 = i4 & 2048;
                    if (i24 != 0) {
                        i22 |= 16;
                    }
                    i25 = i22;
                    if ((i4 & 4096) != 0) {
                        i25 |= 384;
                    } else if ((i3 & 896) != 0) {
                        if (composerStartRestartGroup.changedInstance(function4)) {
                            i26 = 256;
                        } else {
                            i26 = 128;
                        }
                        i25 |= i26;
                    }
                    if (i24 == 2048) {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i30 != 0) {
                                modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i8 != 0) {
                                pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                            } else {
                                pageSize2 = pageSize;
                            }
                            if (i10 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i;
                            }
                            if (i12 != 0) {
                                fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                            } else {
                                fM5795constructorimpl = f2;
                            }
                            if (i14 != 0) {
                                centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                            }
                            if ((i4 & 128) != 0) {
                                snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                                i19 &= -29360129;
                            } else {
                                snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                            }
                            if (i16 != 0) {
                                z3 = true;
                            } else {
                                z3 = z;
                            }
                            if (i18 == 0) {
                            }
                            if (i21 != 0) {
                                function2 = null;
                            } else {
                                function2 = function1;
                            }
                            if (i24 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1157296644);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                                zChanged = composerStartRestartGroup.changed(pagerState);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged) {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                } else {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                i25 &= -113;
                                nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                            } else {
                                nestedScrollConnection2 = nestedScrollConnection;
                                i25 = i25;
                            }
                            f3 = fM5795constructorimpl;
                            paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                            modifier4 = modifier3;
                            int i315 = i19;
                            z5 = z3;
                            i28 = i315;
                        } else {
                            if (i30 != 0) {
                                modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i8 != 0) {
                                pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                            } else {
                                pageSize2 = pageSize;
                            }
                            if (i10 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i;
                            }
                            if (i12 != 0) {
                                fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                            } else {
                                fM5795constructorimpl = f2;
                            }
                            if (i14 != 0) {
                                centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                            }
                            if ((i4 & 128) != 0) {
                                snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                                i19 &= -29360129;
                            } else {
                                snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                            }
                            if (i16 != 0) {
                                z3 = true;
                            } else {
                                z3 = z;
                            }
                            if (i18 == 0) {
                            }
                            if (i21 != 0) {
                                function2 = null;
                            } else {
                                function2 = function1;
                            }
                            if (i24 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1157296644);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                                zChanged = composerStartRestartGroup.changed(pagerState);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged) {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                } else {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                i25 &= -113;
                                nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                            } else {
                                nestedScrollConnection2 = nestedScrollConnection;
                                i25 = i25;
                            }
                            f3 = fM5795constructorimpl;
                            paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                            modifier4 = modifier3;
                            int i316 = i19;
                            z5 = z3;
                            i28 = i316;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(1491175841, i28, i25, "androidx.compose.foundation.pager.HorizontalPager (Pager.kt:124)");
                        }
                        composer2 = composerStartRestartGroup;
                        int i317 = i28 >> 6;
                        int i318 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i317 & 458752) | (i317 & 3670016);
                        int i319 = i28 << 9;
                        androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Horizontal, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally(), centerVertically, function4, composer2, i318 | (29360128 & i319) | (i319 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 9) & 7168) | ((i25 << 3) & 112) | 392 | ((i25 << 6) & 57344), 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        modifier5 = modifier4;
                        paddingValues4 = paddingValues3;
                        pageSize3 = pageSize2;
                        i29 = i27;
                        f4 = f3;
                        vertical2 = centerVertically;
                        snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                        z6 = z5;
                        function3 = function2;
                        z7 = z4;
                        nestedScrollConnection3 = nestedScrollConnection2;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i30 != 0) {
                                modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i8 != 0) {
                                pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                            } else {
                                pageSize2 = pageSize;
                            }
                            if (i10 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i;
                            }
                            if (i12 != 0) {
                                fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                            } else {
                                fM5795constructorimpl = f2;
                            }
                            if (i14 != 0) {
                                centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                            }
                            if ((i4 & 128) != 0) {
                                snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                                i19 &= -29360129;
                            } else {
                                snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                            }
                            if (i16 != 0) {
                                z3 = true;
                            } else {
                                z3 = z;
                            }
                            if (i18 == 0) {
                            }
                            if (i21 != 0) {
                                function2 = null;
                            } else {
                                function2 = function1;
                            }
                            if (i24 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1157296644);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                                zChanged = composerStartRestartGroup.changed(pagerState);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged) {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                } else {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                i25 &= -113;
                                nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                            } else {
                                nestedScrollConnection2 = nestedScrollConnection;
                                i25 = i25;
                            }
                            f3 = fM5795constructorimpl;
                            paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                            modifier4 = modifier3;
                            int i3110 = i19;
                            z5 = z3;
                            i28 = i3110;
                        } else {
                            if (i30 != 0) {
                                modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i8 != 0) {
                                pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                            } else {
                                pageSize2 = pageSize;
                            }
                            if (i10 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i;
                            }
                            if (i12 != 0) {
                                fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                            } else {
                                fM5795constructorimpl = f2;
                            }
                            if (i14 != 0) {
                                centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                            }
                            if ((i4 & 128) != 0) {
                                snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                                i19 &= -29360129;
                            } else {
                                snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                            }
                            if (i16 != 0) {
                                z3 = true;
                            } else {
                                z3 = z;
                            }
                            if (i18 == 0) {
                            }
                            if (i21 != 0) {
                                function2 = null;
                            } else {
                                function2 = function1;
                            }
                            if (i24 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1157296644);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                                zChanged = composerStartRestartGroup.changed(pagerState);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged) {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                } else {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                i25 &= -113;
                                nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                            } else {
                                nestedScrollConnection2 = nestedScrollConnection;
                                i25 = i25;
                            }
                            f3 = fM5795constructorimpl;
                            paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                            modifier4 = modifier3;
                            int i3111 = i19;
                            z5 = z3;
                            i28 = i3111;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(1491175841, i28, i25, "androidx.compose.foundation.pager.HorizontalPager (Pager.kt:124)");
                        }
                        composer2 = composerStartRestartGroup;
                        int i3112 = i28 >> 6;
                        int i3113 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i3112 & 458752) | (i3112 & 3670016);
                        int i3114 = i28 << 9;
                        androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Horizontal, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally(), centerVertically, function4, composer2, i3113 | (29360128 & i3114) | (i3114 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 9) & 7168) | ((i25 << 3) & 112) | 392 | ((i25 << 6) & 57344), 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        modifier5 = modifier4;
                        paddingValues4 = paddingValues3;
                        pageSize3 = pageSize2;
                        i29 = i27;
                        f4 = f3;
                        vertical2 = centerVertically;
                        snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                        z6 = z5;
                        function3 = function2;
                        z7 = z4;
                        nestedScrollConnection3 = nestedScrollConnection2;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.pager.PagerKt$HorizontalPager$2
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

                            public final void invoke(androidx.compose.runtime.Composer composer3, int i3115) {
                                androidx.compose.foundation.pager.PagerKt.m853HorizontalPagerxYaah8o(pagerState, modifier5, paddingValues4, pageSize3, i29, f4, vertical2, snapFlingBehavior2, z6, z7, function3, nestedScrollConnection3, function4, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i3), i4);
                            }
                        });
                    }
                }
                i5 |= 100663296;
                i18 = i4 & 512;
                if (i18 != 0) {
                    i19 = i5 | 805306368;
                    i18 = i18;
                } else {
                    if ((i2 & 1879048192) != 0) {
                        if (composerStartRestartGroup.changed(z2)) {
                            i20 = 536870912;
                        } else {
                            i20 = 268435456;
                        }
                        i5 |= i20;
                    }
                    i19 = i5;
                }
                i21 = i4 & 1024;
                if (i21 != 0) {
                    i22 = i3 | 6;
                } else if ((i3 & 14) == 0) {
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i3 | i23;
                } else {
                    i22 = i3;
                }
                i24 = i4 & 2048;
                if (i24 != 0) {
                    i22 |= 16;
                }
                i25 = i22;
                if ((i4 & 4096) != 0) {
                    i25 |= 384;
                } else if ((i3 & 896) != 0) {
                    if (composerStartRestartGroup.changedInstance(function4)) {
                        i26 = 256;
                    } else {
                        i26 = 128;
                    }
                    i25 |= i26;
                }
                if (i24 == 2048) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i30 != 0) {
                            modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i8 != 0) {
                            pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                        } else {
                            pageSize2 = pageSize;
                        }
                        if (i10 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i;
                        }
                        if (i12 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i14 != 0) {
                            centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                        }
                        if ((i4 & 128) != 0) {
                            snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                            i19 &= -29360129;
                        } else {
                            snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                        }
                        if (i16 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i18 == 0) {
                        }
                        if (i21 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i24 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(pagerState);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            i25 &= -113;
                            nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                        } else {
                            nestedScrollConnection2 = nestedScrollConnection;
                            i25 = i25;
                        }
                        f3 = fM5795constructorimpl;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        modifier4 = modifier3;
                        int i3115 = i19;
                        z5 = z3;
                        i28 = i3115;
                    } else {
                        if (i30 != 0) {
                            modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i8 != 0) {
                            pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                        } else {
                            pageSize2 = pageSize;
                        }
                        if (i10 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i;
                        }
                        if (i12 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i14 != 0) {
                            centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                        }
                        if ((i4 & 128) != 0) {
                            snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                            i19 &= -29360129;
                        } else {
                            snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                        }
                        if (i16 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i18 == 0) {
                        }
                        if (i21 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i24 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(pagerState);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            i25 &= -113;
                            nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                        } else {
                            nestedScrollConnection2 = nestedScrollConnection;
                            i25 = i25;
                        }
                        f3 = fM5795constructorimpl;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        modifier4 = modifier3;
                        int i3116 = i19;
                        z5 = z3;
                        i28 = i3116;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1491175841, i28, i25, "androidx.compose.foundation.pager.HorizontalPager (Pager.kt:124)");
                    }
                    composer2 = composerStartRestartGroup;
                    int i3117 = i28 >> 6;
                    int i3118 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i3117 & 458752) | (i3117 & 3670016);
                    int i3119 = i28 << 9;
                    androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Horizontal, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally(), centerVertically, function4, composer2, i3118 | (29360128 & i3119) | (i3119 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 9) & 7168) | ((i25 << 3) & 112) | 392 | ((i25 << 6) & 57344), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier5 = modifier4;
                    paddingValues4 = paddingValues3;
                    pageSize3 = pageSize2;
                    i29 = i27;
                    f4 = f3;
                    vertical2 = centerVertically;
                    snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                    z6 = z5;
                    function3 = function2;
                    z7 = z4;
                    nestedScrollConnection3 = nestedScrollConnection2;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i30 != 0) {
                            modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i8 != 0) {
                            pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                        } else {
                            pageSize2 = pageSize;
                        }
                        if (i10 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i;
                        }
                        if (i12 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i14 != 0) {
                            centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                        }
                        if ((i4 & 128) != 0) {
                            snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                            i19 &= -29360129;
                        } else {
                            snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                        }
                        if (i16 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i18 == 0) {
                        }
                        if (i21 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i24 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(pagerState);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            i25 &= -113;
                            nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                        } else {
                            nestedScrollConnection2 = nestedScrollConnection;
                            i25 = i25;
                        }
                        f3 = fM5795constructorimpl;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        modifier4 = modifier3;
                        int i31110 = i19;
                        z5 = z3;
                        i28 = i31110;
                    } else {
                        if (i30 != 0) {
                            modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i8 != 0) {
                            pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                        } else {
                            pageSize2 = pageSize;
                        }
                        if (i10 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i;
                        }
                        if (i12 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i14 != 0) {
                            centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                        }
                        if ((i4 & 128) != 0) {
                            snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                            i19 &= -29360129;
                        } else {
                            snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                        }
                        if (i16 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i18 == 0) {
                        }
                        if (i21 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i24 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(pagerState);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            i25 &= -113;
                            nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                        } else {
                            nestedScrollConnection2 = nestedScrollConnection;
                            i25 = i25;
                        }
                        f3 = fM5795constructorimpl;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        modifier4 = modifier3;
                        int i31111 = i19;
                        z5 = z3;
                        i28 = i31111;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1491175841, i28, i25, "androidx.compose.foundation.pager.HorizontalPager (Pager.kt:124)");
                    }
                    composer2 = composerStartRestartGroup;
                    int i31112 = i28 >> 6;
                    int i31113 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i31112 & 458752) | (i31112 & 3670016);
                    int i31114 = i28 << 9;
                    androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Horizontal, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally(), centerVertically, function4, composer2, i31113 | (29360128 & i31114) | (i31114 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 9) & 7168) | ((i25 << 3) & 112) | 392 | ((i25 << 6) & 57344), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier5 = modifier4;
                    paddingValues4 = paddingValues3;
                    pageSize3 = pageSize2;
                    i29 = i27;
                    f4 = f3;
                    vertical2 = centerVertically;
                    snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                    z6 = z5;
                    function3 = function2;
                    z7 = z4;
                    nestedScrollConnection3 = nestedScrollConnection2;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.pager.PagerKt$HorizontalPager$2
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

                        public final void invoke(androidx.compose.runtime.Composer composer3, int i31115) {
                            androidx.compose.foundation.pager.PagerKt.m853HorizontalPagerxYaah8o(pagerState, modifier5, paddingValues4, pageSize3, i29, f4, vertical2, snapFlingBehavior2, z6, z7, function3, nestedScrollConnection3, function4, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i3), i4);
                        }
                    });
                }
            }
            i5 |= 384;
            paddingValues2 = paddingValues;
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i2 & 7168) == 0) {
                    if (composerStartRestartGroup.changed(pageSize)) {
                        i9 = 2048;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 16;
                if (i10 != 0) {
                    i5 |= 24576;
                } else if ((i2 & 57344) == 0) {
                    if (composerStartRestartGroup.changed(i)) {
                        i11 = 16384;
                    } else {
                        i11 = 8192;
                    }
                    i5 |= i11;
                }
                i12 = i4 & 32;
                if (i12 != 0) {
                    i5 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    f2 = f;
                } else {
                    f2 = f;
                    if ((i2 & 458752) == 0) {
                        if (composerStartRestartGroup.changed(f2)) {
                            i13 = 131072;
                        } else {
                            i13 = 65536;
                        }
                        i5 |= i13;
                    }
                }
                i14 = i4 & 64;
                if (i14 != 0) {
                    i5 |= 1572864;
                    centerVertically = vertical;
                } else {
                    centerVertically = vertical;
                    if ((i2 & 3670016) == 0) {
                        if (composerStartRestartGroup.changed(centerVertically)) {
                            i15 = 1048576;
                        } else {
                            i15 = 524288;
                        }
                        i5 |= i15;
                    }
                }
                if ((i2 & 29360128) != 0) {
                    i5 |= ((i4 & 128) == 0 || !composerStartRestartGroup.changed(snapFlingBehavior)) ? 4194304 : 8388608;
                }
                i16 = i4 & 256;
                if (i16 != 0) {
                    if ((i2 & 234881024) == 0) {
                        if (composerStartRestartGroup.changed(z)) {
                            i17 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                        } else {
                            i17 = 33554432;
                        }
                        i5 |= i17;
                    }
                    i18 = i4 & 512;
                    if (i18 != 0) {
                        i19 = i5 | 805306368;
                        i18 = i18;
                    } else {
                        if ((i2 & 1879048192) != 0) {
                            if (composerStartRestartGroup.changed(z2)) {
                                i20 = 536870912;
                            } else {
                                i20 = 268435456;
                            }
                            i5 |= i20;
                        }
                        i19 = i5;
                    }
                    i21 = i4 & 1024;
                    if (i21 != 0) {
                        i22 = i3 | 6;
                    } else if ((i3 & 14) == 0) {
                        if (composerStartRestartGroup.changedInstance(function1)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i3 | i23;
                    } else {
                        i22 = i3;
                    }
                    i24 = i4 & 2048;
                    if (i24 != 0) {
                        i22 |= 16;
                    }
                    i25 = i22;
                    if ((i4 & 4096) != 0) {
                        i25 |= 384;
                    } else if ((i3 & 896) != 0) {
                        if (composerStartRestartGroup.changedInstance(function4)) {
                            i26 = 256;
                        } else {
                            i26 = 128;
                        }
                        i25 |= i26;
                    }
                    if (i24 == 2048) {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i30 != 0) {
                                modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i8 != 0) {
                                pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                            } else {
                                pageSize2 = pageSize;
                            }
                            if (i10 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i;
                            }
                            if (i12 != 0) {
                                fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                            } else {
                                fM5795constructorimpl = f2;
                            }
                            if (i14 != 0) {
                                centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                            }
                            if ((i4 & 128) != 0) {
                                snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                                i19 &= -29360129;
                            } else {
                                snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                            }
                            if (i16 != 0) {
                                z3 = true;
                            } else {
                                z3 = z;
                            }
                            if (i18 == 0) {
                            }
                            if (i21 != 0) {
                                function2 = null;
                            } else {
                                function2 = function1;
                            }
                            if (i24 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1157296644);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                                zChanged = composerStartRestartGroup.changed(pagerState);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged) {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                } else {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                i25 &= -113;
                                nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                            } else {
                                nestedScrollConnection2 = nestedScrollConnection;
                                i25 = i25;
                            }
                            f3 = fM5795constructorimpl;
                            paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                            modifier4 = modifier3;
                            int i31115 = i19;
                            z5 = z3;
                            i28 = i31115;
                        } else {
                            if (i30 != 0) {
                                modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i8 != 0) {
                                pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                            } else {
                                pageSize2 = pageSize;
                            }
                            if (i10 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i;
                            }
                            if (i12 != 0) {
                                fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                            } else {
                                fM5795constructorimpl = f2;
                            }
                            if (i14 != 0) {
                                centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                            }
                            if ((i4 & 128) != 0) {
                                snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                                i19 &= -29360129;
                            } else {
                                snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                            }
                            if (i16 != 0) {
                                z3 = true;
                            } else {
                                z3 = z;
                            }
                            if (i18 == 0) {
                            }
                            if (i21 != 0) {
                                function2 = null;
                            } else {
                                function2 = function1;
                            }
                            if (i24 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1157296644);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                                zChanged = composerStartRestartGroup.changed(pagerState);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged) {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                } else {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                i25 &= -113;
                                nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                            } else {
                                nestedScrollConnection2 = nestedScrollConnection;
                                i25 = i25;
                            }
                            f3 = fM5795constructorimpl;
                            paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                            modifier4 = modifier3;
                            int i31116 = i19;
                            z5 = z3;
                            i28 = i31116;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(1491175841, i28, i25, "androidx.compose.foundation.pager.HorizontalPager (Pager.kt:124)");
                        }
                        composer2 = composerStartRestartGroup;
                        int i31117 = i28 >> 6;
                        int i31118 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i31117 & 458752) | (i31117 & 3670016);
                        int i31119 = i28 << 9;
                        androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Horizontal, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally(), centerVertically, function4, composer2, i31118 | (29360128 & i31119) | (i31119 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 9) & 7168) | ((i25 << 3) & 112) | 392 | ((i25 << 6) & 57344), 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        modifier5 = modifier4;
                        paddingValues4 = paddingValues3;
                        pageSize3 = pageSize2;
                        i29 = i27;
                        f4 = f3;
                        vertical2 = centerVertically;
                        snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                        z6 = z5;
                        function3 = function2;
                        z7 = z4;
                        nestedScrollConnection3 = nestedScrollConnection2;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i30 != 0) {
                                modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i8 != 0) {
                                pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                            } else {
                                pageSize2 = pageSize;
                            }
                            if (i10 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i;
                            }
                            if (i12 != 0) {
                                fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                            } else {
                                fM5795constructorimpl = f2;
                            }
                            if (i14 != 0) {
                                centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                            }
                            if ((i4 & 128) != 0) {
                                snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                                i19 &= -29360129;
                            } else {
                                snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                            }
                            if (i16 != 0) {
                                z3 = true;
                            } else {
                                z3 = z;
                            }
                            if (i18 == 0) {
                            }
                            if (i21 != 0) {
                                function2 = null;
                            } else {
                                function2 = function1;
                            }
                            if (i24 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1157296644);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                                zChanged = composerStartRestartGroup.changed(pagerState);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged) {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                } else {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                i25 &= -113;
                                nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                            } else {
                                nestedScrollConnection2 = nestedScrollConnection;
                                i25 = i25;
                            }
                            f3 = fM5795constructorimpl;
                            paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                            modifier4 = modifier3;
                            int i311110 = i19;
                            z5 = z3;
                            i28 = i311110;
                        } else {
                            if (i30 != 0) {
                                modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i8 != 0) {
                                pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                            } else {
                                pageSize2 = pageSize;
                            }
                            if (i10 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i;
                            }
                            if (i12 != 0) {
                                fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                            } else {
                                fM5795constructorimpl = f2;
                            }
                            if (i14 != 0) {
                                centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                            }
                            if ((i4 & 128) != 0) {
                                snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                                i19 &= -29360129;
                            } else {
                                snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                            }
                            if (i16 != 0) {
                                z3 = true;
                            } else {
                                z3 = z;
                            }
                            if (i18 == 0) {
                            }
                            if (i21 != 0) {
                                function2 = null;
                            } else {
                                function2 = function1;
                            }
                            if (i24 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1157296644);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                                zChanged = composerStartRestartGroup.changed(pagerState);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged) {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                } else {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                i25 &= -113;
                                nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                            } else {
                                nestedScrollConnection2 = nestedScrollConnection;
                                i25 = i25;
                            }
                            f3 = fM5795constructorimpl;
                            paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                            modifier4 = modifier3;
                            int i311111 = i19;
                            z5 = z3;
                            i28 = i311111;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(1491175841, i28, i25, "androidx.compose.foundation.pager.HorizontalPager (Pager.kt:124)");
                        }
                        composer2 = composerStartRestartGroup;
                        int i311112 = i28 >> 6;
                        int i311113 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i311112 & 458752) | (i311112 & 3670016);
                        int i311114 = i28 << 9;
                        androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Horizontal, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally(), centerVertically, function4, composer2, i311113 | (29360128 & i311114) | (i311114 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 9) & 7168) | ((i25 << 3) & 112) | 392 | ((i25 << 6) & 57344), 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        modifier5 = modifier4;
                        paddingValues4 = paddingValues3;
                        pageSize3 = pageSize2;
                        i29 = i27;
                        f4 = f3;
                        vertical2 = centerVertically;
                        snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                        z6 = z5;
                        function3 = function2;
                        z7 = z4;
                        nestedScrollConnection3 = nestedScrollConnection2;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.pager.PagerKt$HorizontalPager$2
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

                            public final void invoke(androidx.compose.runtime.Composer composer3, int i311115) {
                                androidx.compose.foundation.pager.PagerKt.m853HorizontalPagerxYaah8o(pagerState, modifier5, paddingValues4, pageSize3, i29, f4, vertical2, snapFlingBehavior2, z6, z7, function3, nestedScrollConnection3, function4, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i3), i4);
                            }
                        });
                    }
                }
                i5 |= 100663296;
                i18 = i4 & 512;
                if (i18 != 0) {
                    i19 = i5 | 805306368;
                    i18 = i18;
                } else {
                    if ((i2 & 1879048192) != 0) {
                        if (composerStartRestartGroup.changed(z2)) {
                            i20 = 536870912;
                        } else {
                            i20 = 268435456;
                        }
                        i5 |= i20;
                    }
                    i19 = i5;
                }
                i21 = i4 & 1024;
                if (i21 != 0) {
                    i22 = i3 | 6;
                } else if ((i3 & 14) == 0) {
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i3 | i23;
                } else {
                    i22 = i3;
                }
                i24 = i4 & 2048;
                if (i24 != 0) {
                    i22 |= 16;
                }
                i25 = i22;
                if ((i4 & 4096) != 0) {
                    i25 |= 384;
                } else if ((i3 & 896) != 0) {
                    if (composerStartRestartGroup.changedInstance(function4)) {
                        i26 = 256;
                    } else {
                        i26 = 128;
                    }
                    i25 |= i26;
                }
                if (i24 == 2048) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i30 != 0) {
                            modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i8 != 0) {
                            pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                        } else {
                            pageSize2 = pageSize;
                        }
                        if (i10 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i;
                        }
                        if (i12 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i14 != 0) {
                            centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                        }
                        if ((i4 & 128) != 0) {
                            snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                            i19 &= -29360129;
                        } else {
                            snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                        }
                        if (i16 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i18 == 0) {
                        }
                        if (i21 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i24 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(pagerState);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            i25 &= -113;
                            nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                        } else {
                            nestedScrollConnection2 = nestedScrollConnection;
                            i25 = i25;
                        }
                        f3 = fM5795constructorimpl;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        modifier4 = modifier3;
                        int i311115 = i19;
                        z5 = z3;
                        i28 = i311115;
                    } else {
                        if (i30 != 0) {
                            modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i8 != 0) {
                            pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                        } else {
                            pageSize2 = pageSize;
                        }
                        if (i10 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i;
                        }
                        if (i12 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i14 != 0) {
                            centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                        }
                        if ((i4 & 128) != 0) {
                            snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                            i19 &= -29360129;
                        } else {
                            snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                        }
                        if (i16 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i18 == 0) {
                        }
                        if (i21 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i24 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(pagerState);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            i25 &= -113;
                            nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                        } else {
                            nestedScrollConnection2 = nestedScrollConnection;
                            i25 = i25;
                        }
                        f3 = fM5795constructorimpl;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        modifier4 = modifier3;
                        int i311116 = i19;
                        z5 = z3;
                        i28 = i311116;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1491175841, i28, i25, "androidx.compose.foundation.pager.HorizontalPager (Pager.kt:124)");
                    }
                    composer2 = composerStartRestartGroup;
                    int i311117 = i28 >> 6;
                    int i311118 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i311117 & 458752) | (i311117 & 3670016);
                    int i311119 = i28 << 9;
                    androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Horizontal, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally(), centerVertically, function4, composer2, i311118 | (29360128 & i311119) | (i311119 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 9) & 7168) | ((i25 << 3) & 112) | 392 | ((i25 << 6) & 57344), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier5 = modifier4;
                    paddingValues4 = paddingValues3;
                    pageSize3 = pageSize2;
                    i29 = i27;
                    f4 = f3;
                    vertical2 = centerVertically;
                    snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                    z6 = z5;
                    function3 = function2;
                    z7 = z4;
                    nestedScrollConnection3 = nestedScrollConnection2;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i30 != 0) {
                            modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i8 != 0) {
                            pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                        } else {
                            pageSize2 = pageSize;
                        }
                        if (i10 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i;
                        }
                        if (i12 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i14 != 0) {
                            centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                        }
                        if ((i4 & 128) != 0) {
                            snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                            i19 &= -29360129;
                        } else {
                            snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                        }
                        if (i16 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i18 == 0) {
                        }
                        if (i21 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i24 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(pagerState);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            i25 &= -113;
                            nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                        } else {
                            nestedScrollConnection2 = nestedScrollConnection;
                            i25 = i25;
                        }
                        f3 = fM5795constructorimpl;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        modifier4 = modifier3;
                        int i3111110 = i19;
                        z5 = z3;
                        i28 = i3111110;
                    } else {
                        if (i30 != 0) {
                            modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i8 != 0) {
                            pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                        } else {
                            pageSize2 = pageSize;
                        }
                        if (i10 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i;
                        }
                        if (i12 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i14 != 0) {
                            centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                        }
                        if ((i4 & 128) != 0) {
                            snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                            i19 &= -29360129;
                        } else {
                            snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                        }
                        if (i16 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i18 == 0) {
                        }
                        if (i21 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i24 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(pagerState);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            i25 &= -113;
                            nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                        } else {
                            nestedScrollConnection2 = nestedScrollConnection;
                            i25 = i25;
                        }
                        f3 = fM5795constructorimpl;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        modifier4 = modifier3;
                        int i3111111 = i19;
                        z5 = z3;
                        i28 = i3111111;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1491175841, i28, i25, "androidx.compose.foundation.pager.HorizontalPager (Pager.kt:124)");
                    }
                    composer2 = composerStartRestartGroup;
                    int i3111112 = i28 >> 6;
                    int i3111113 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i3111112 & 458752) | (i3111112 & 3670016);
                    int i3111114 = i28 << 9;
                    androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Horizontal, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally(), centerVertically, function4, composer2, i3111113 | (29360128 & i3111114) | (i3111114 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 9) & 7168) | ((i25 << 3) & 112) | 392 | ((i25 << 6) & 57344), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier5 = modifier4;
                    paddingValues4 = paddingValues3;
                    pageSize3 = pageSize2;
                    i29 = i27;
                    f4 = f3;
                    vertical2 = centerVertically;
                    snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                    z6 = z5;
                    function3 = function2;
                    z7 = z4;
                    nestedScrollConnection3 = nestedScrollConnection2;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.pager.PagerKt$HorizontalPager$2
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

                        public final void invoke(androidx.compose.runtime.Composer composer3, int i3111115) {
                            androidx.compose.foundation.pager.PagerKt.m853HorizontalPagerxYaah8o(pagerState, modifier5, paddingValues4, pageSize3, i29, f4, vertical2, snapFlingBehavior2, z6, z7, function3, nestedScrollConnection3, function4, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i3), i4);
                        }
                    });
                }
            }
            i5 |= 3072;
            i10 = i4 & 16;
            if (i10 != 0) {
                i5 |= 24576;
            } else if ((i2 & 57344) == 0) {
                if (composerStartRestartGroup.changed(i)) {
                    i11 = 16384;
                } else {
                    i11 = 8192;
                }
                i5 |= i11;
            }
            i12 = i4 & 32;
            if (i12 != 0) {
                i5 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                f2 = f;
            } else {
                f2 = f;
                if ((i2 & 458752) == 0) {
                    if (composerStartRestartGroup.changed(f2)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i5 |= i13;
                }
            }
            i14 = i4 & 64;
            if (i14 != 0) {
                i5 |= 1572864;
                centerVertically = vertical;
            } else {
                centerVertically = vertical;
                if ((i2 & 3670016) == 0) {
                    if (composerStartRestartGroup.changed(centerVertically)) {
                        i15 = 1048576;
                    } else {
                        i15 = 524288;
                    }
                    i5 |= i15;
                }
            }
            if ((i2 & 29360128) != 0) {
                i5 |= ((i4 & 128) == 0 || !composerStartRestartGroup.changed(snapFlingBehavior)) ? 4194304 : 8388608;
            }
            i16 = i4 & 256;
            if (i16 != 0) {
                if ((i2 & 234881024) == 0) {
                    if (composerStartRestartGroup.changed(z)) {
                        i17 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                    } else {
                        i17 = 33554432;
                    }
                    i5 |= i17;
                }
                i18 = i4 & 512;
                if (i18 != 0) {
                    i19 = i5 | 805306368;
                    i18 = i18;
                } else {
                    if ((i2 & 1879048192) != 0) {
                        if (composerStartRestartGroup.changed(z2)) {
                            i20 = 536870912;
                        } else {
                            i20 = 268435456;
                        }
                        i5 |= i20;
                    }
                    i19 = i5;
                }
                i21 = i4 & 1024;
                if (i21 != 0) {
                    i22 = i3 | 6;
                } else if ((i3 & 14) == 0) {
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i3 | i23;
                } else {
                    i22 = i3;
                }
                i24 = i4 & 2048;
                if (i24 != 0) {
                    i22 |= 16;
                }
                i25 = i22;
                if ((i4 & 4096) != 0) {
                    i25 |= 384;
                } else if ((i3 & 896) != 0) {
                    if (composerStartRestartGroup.changedInstance(function4)) {
                        i26 = 256;
                    } else {
                        i26 = 128;
                    }
                    i25 |= i26;
                }
                if (i24 == 2048) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i30 != 0) {
                            modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i8 != 0) {
                            pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                        } else {
                            pageSize2 = pageSize;
                        }
                        if (i10 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i;
                        }
                        if (i12 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i14 != 0) {
                            centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                        }
                        if ((i4 & 128) != 0) {
                            snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                            i19 &= -29360129;
                        } else {
                            snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                        }
                        if (i16 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i18 == 0) {
                        }
                        if (i21 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i24 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(pagerState);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            i25 &= -113;
                            nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                        } else {
                            nestedScrollConnection2 = nestedScrollConnection;
                            i25 = i25;
                        }
                        f3 = fM5795constructorimpl;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        modifier4 = modifier3;
                        int i3111115 = i19;
                        z5 = z3;
                        i28 = i3111115;
                    } else {
                        if (i30 != 0) {
                            modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i8 != 0) {
                            pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                        } else {
                            pageSize2 = pageSize;
                        }
                        if (i10 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i;
                        }
                        if (i12 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i14 != 0) {
                            centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                        }
                        if ((i4 & 128) != 0) {
                            snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                            i19 &= -29360129;
                        } else {
                            snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                        }
                        if (i16 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i18 == 0) {
                        }
                        if (i21 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i24 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(pagerState);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            i25 &= -113;
                            nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                        } else {
                            nestedScrollConnection2 = nestedScrollConnection;
                            i25 = i25;
                        }
                        f3 = fM5795constructorimpl;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        modifier4 = modifier3;
                        int i3111116 = i19;
                        z5 = z3;
                        i28 = i3111116;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1491175841, i28, i25, "androidx.compose.foundation.pager.HorizontalPager (Pager.kt:124)");
                    }
                    composer2 = composerStartRestartGroup;
                    int i3111117 = i28 >> 6;
                    int i3111118 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i3111117 & 458752) | (i3111117 & 3670016);
                    int i3111119 = i28 << 9;
                    androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Horizontal, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally(), centerVertically, function4, composer2, i3111118 | (29360128 & i3111119) | (i3111119 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 9) & 7168) | ((i25 << 3) & 112) | 392 | ((i25 << 6) & 57344), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier5 = modifier4;
                    paddingValues4 = paddingValues3;
                    pageSize3 = pageSize2;
                    i29 = i27;
                    f4 = f3;
                    vertical2 = centerVertically;
                    snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                    z6 = z5;
                    function3 = function2;
                    z7 = z4;
                    nestedScrollConnection3 = nestedScrollConnection2;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i30 != 0) {
                            modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i8 != 0) {
                            pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                        } else {
                            pageSize2 = pageSize;
                        }
                        if (i10 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i;
                        }
                        if (i12 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i14 != 0) {
                            centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                        }
                        if ((i4 & 128) != 0) {
                            snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                            i19 &= -29360129;
                        } else {
                            snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                        }
                        if (i16 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i18 == 0) {
                        }
                        if (i21 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i24 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(pagerState);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            i25 &= -113;
                            nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                        } else {
                            nestedScrollConnection2 = nestedScrollConnection;
                            i25 = i25;
                        }
                        f3 = fM5795constructorimpl;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        modifier4 = modifier3;
                        int i31111110 = i19;
                        z5 = z3;
                        i28 = i31111110;
                    } else {
                        if (i30 != 0) {
                            modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i8 != 0) {
                            pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                        } else {
                            pageSize2 = pageSize;
                        }
                        if (i10 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i;
                        }
                        if (i12 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i14 != 0) {
                            centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                        }
                        if ((i4 & 128) != 0) {
                            snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                            i19 &= -29360129;
                        } else {
                            snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                        }
                        if (i16 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i18 == 0) {
                        }
                        if (i21 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i24 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(pagerState);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            i25 &= -113;
                            nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                        } else {
                            nestedScrollConnection2 = nestedScrollConnection;
                            i25 = i25;
                        }
                        f3 = fM5795constructorimpl;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        modifier4 = modifier3;
                        int i31111111 = i19;
                        z5 = z3;
                        i28 = i31111111;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1491175841, i28, i25, "androidx.compose.foundation.pager.HorizontalPager (Pager.kt:124)");
                    }
                    composer2 = composerStartRestartGroup;
                    int i31111112 = i28 >> 6;
                    int i31111113 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i31111112 & 458752) | (i31111112 & 3670016);
                    int i31111114 = i28 << 9;
                    androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Horizontal, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally(), centerVertically, function4, composer2, i31111113 | (29360128 & i31111114) | (i31111114 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 9) & 7168) | ((i25 << 3) & 112) | 392 | ((i25 << 6) & 57344), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier5 = modifier4;
                    paddingValues4 = paddingValues3;
                    pageSize3 = pageSize2;
                    i29 = i27;
                    f4 = f3;
                    vertical2 = centerVertically;
                    snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                    z6 = z5;
                    function3 = function2;
                    z7 = z4;
                    nestedScrollConnection3 = nestedScrollConnection2;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.pager.PagerKt$HorizontalPager$2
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

                        public final void invoke(androidx.compose.runtime.Composer composer3, int i31111115) {
                            androidx.compose.foundation.pager.PagerKt.m853HorizontalPagerxYaah8o(pagerState, modifier5, paddingValues4, pageSize3, i29, f4, vertical2, snapFlingBehavior2, z6, z7, function3, nestedScrollConnection3, function4, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i3), i4);
                        }
                    });
                }
            }
            i5 |= 100663296;
            i18 = i4 & 512;
            if (i18 != 0) {
                i19 = i5 | 805306368;
                i18 = i18;
            } else {
                if ((i2 & 1879048192) != 0) {
                    if (composerStartRestartGroup.changed(z2)) {
                        i20 = 536870912;
                    } else {
                        i20 = 268435456;
                    }
                    i5 |= i20;
                }
                i19 = i5;
            }
            i21 = i4 & 1024;
            if (i21 != 0) {
                i22 = i3 | 6;
            } else if ((i3 & 14) == 0) {
                if (composerStartRestartGroup.changedInstance(function1)) {
                    i23 = 4;
                } else {
                    i23 = 2;
                }
                i22 = i3 | i23;
            } else {
                i22 = i3;
            }
            i24 = i4 & 2048;
            if (i24 != 0) {
                i22 |= 16;
            }
            i25 = i22;
            if ((i4 & 4096) != 0) {
                i25 |= 384;
            } else if ((i3 & 896) != 0) {
                if (composerStartRestartGroup.changedInstance(function4)) {
                    i26 = 256;
                } else {
                    i26 = 128;
                }
                i25 |= i26;
            }
            if (i24 == 2048) {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i30 != 0) {
                        modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i8 != 0) {
                        pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                    } else {
                        pageSize2 = pageSize;
                    }
                    if (i10 != 0) {
                        i27 = 0;
                    } else {
                        i27 = i;
                    }
                    if (i12 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f2;
                    }
                    if (i14 != 0) {
                        centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                    }
                    if ((i4 & 128) != 0) {
                        snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                        i19 &= -29360129;
                    } else {
                        snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                    }
                    if (i16 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i18 == 0) {
                    }
                    if (i21 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    if (i24 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1157296644);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(pagerState);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        i25 &= -113;
                        nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                    } else {
                        nestedScrollConnection2 = nestedScrollConnection;
                        i25 = i25;
                    }
                    f3 = fM5795constructorimpl;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    modifier4 = modifier3;
                    int i31111115 = i19;
                    z5 = z3;
                    i28 = i31111115;
                } else {
                    if (i30 != 0) {
                        modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i8 != 0) {
                        pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                    } else {
                        pageSize2 = pageSize;
                    }
                    if (i10 != 0) {
                        i27 = 0;
                    } else {
                        i27 = i;
                    }
                    if (i12 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f2;
                    }
                    if (i14 != 0) {
                        centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                    }
                    if ((i4 & 128) != 0) {
                        snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                        i19 &= -29360129;
                    } else {
                        snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                    }
                    if (i16 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i18 == 0) {
                    }
                    if (i21 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    if (i24 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1157296644);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(pagerState);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        i25 &= -113;
                        nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                    } else {
                        nestedScrollConnection2 = nestedScrollConnection;
                        i25 = i25;
                    }
                    f3 = fM5795constructorimpl;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    modifier4 = modifier3;
                    int i31111116 = i19;
                    z5 = z3;
                    i28 = i31111116;
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(1491175841, i28, i25, "androidx.compose.foundation.pager.HorizontalPager (Pager.kt:124)");
                }
                composer2 = composerStartRestartGroup;
                int i31111117 = i28 >> 6;
                int i31111118 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i31111117 & 458752) | (i31111117 & 3670016);
                int i31111119 = i28 << 9;
                androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Horizontal, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally(), centerVertically, function4, composer2, i31111118 | (29360128 & i31111119) | (i31111119 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 9) & 7168) | ((i25 << 3) & 112) | 392 | ((i25 << 6) & 57344), 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier5 = modifier4;
                paddingValues4 = paddingValues3;
                pageSize3 = pageSize2;
                i29 = i27;
                f4 = f3;
                vertical2 = centerVertically;
                snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                z6 = z5;
                function3 = function2;
                z7 = z4;
                nestedScrollConnection3 = nestedScrollConnection2;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i30 != 0) {
                        modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i8 != 0) {
                        pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                    } else {
                        pageSize2 = pageSize;
                    }
                    if (i10 != 0) {
                        i27 = 0;
                    } else {
                        i27 = i;
                    }
                    if (i12 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f2;
                    }
                    if (i14 != 0) {
                        centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                    }
                    if ((i4 & 128) != 0) {
                        snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                        i19 &= -29360129;
                    } else {
                        snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                    }
                    if (i16 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i18 == 0) {
                    }
                    if (i21 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    if (i24 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1157296644);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(pagerState);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        i25 &= -113;
                        nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                    } else {
                        nestedScrollConnection2 = nestedScrollConnection;
                        i25 = i25;
                    }
                    f3 = fM5795constructorimpl;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    modifier4 = modifier3;
                    int i311111110 = i19;
                    z5 = z3;
                    i28 = i311111110;
                } else {
                    if (i30 != 0) {
                        modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i8 != 0) {
                        pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                    } else {
                        pageSize2 = pageSize;
                    }
                    if (i10 != 0) {
                        i27 = 0;
                    } else {
                        i27 = i;
                    }
                    if (i12 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f2;
                    }
                    if (i14 != 0) {
                        centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                    }
                    if ((i4 & 128) != 0) {
                        snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                        i19 &= -29360129;
                    } else {
                        snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                    }
                    if (i16 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i18 == 0) {
                    }
                    if (i21 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    if (i24 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1157296644);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(pagerState);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        i25 &= -113;
                        nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                    } else {
                        nestedScrollConnection2 = nestedScrollConnection;
                        i25 = i25;
                    }
                    f3 = fM5795constructorimpl;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    modifier4 = modifier3;
                    int i311111111 = i19;
                    z5 = z3;
                    i28 = i311111111;
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(1491175841, i28, i25, "androidx.compose.foundation.pager.HorizontalPager (Pager.kt:124)");
                }
                composer2 = composerStartRestartGroup;
                int i311111112 = i28 >> 6;
                int i311111113 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i311111112 & 458752) | (i311111112 & 3670016);
                int i311111114 = i28 << 9;
                androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Horizontal, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally(), centerVertically, function4, composer2, i311111113 | (29360128 & i311111114) | (i311111114 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 9) & 7168) | ((i25 << 3) & 112) | 392 | ((i25 << 6) & 57344), 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier5 = modifier4;
                paddingValues4 = paddingValues3;
                pageSize3 = pageSize2;
                i29 = i27;
                f4 = f3;
                vertical2 = centerVertically;
                snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                z6 = z5;
                function3 = function2;
                z7 = z4;
                nestedScrollConnection3 = nestedScrollConnection2;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.pager.PagerKt$HorizontalPager$2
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

                    public final void invoke(androidx.compose.runtime.Composer composer3, int i311111115) {
                        androidx.compose.foundation.pager.PagerKt.m853HorizontalPagerxYaah8o(pagerState, modifier5, paddingValues4, pageSize3, i29, f4, vertical2, snapFlingBehavior2, z6, z7, function3, nestedScrollConnection3, function4, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i3), i4);
                    }
                });
            }
        }
        i5 |= 48;
        modifier2 = modifier;
        i6 = i4 & 4;
        if (i6 != 0) {
            if ((i2 & 896) == 0) {
                paddingValues2 = paddingValues;
                if (composerStartRestartGroup.changed(paddingValues2)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i5 |= i7;
            }
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i2 & 7168) == 0) {
                    if (composerStartRestartGroup.changed(pageSize)) {
                        i9 = 2048;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 16;
                if (i10 != 0) {
                    i5 |= 24576;
                } else if ((i2 & 57344) == 0) {
                    if (composerStartRestartGroup.changed(i)) {
                        i11 = 16384;
                    } else {
                        i11 = 8192;
                    }
                    i5 |= i11;
                }
                i12 = i4 & 32;
                if (i12 != 0) {
                    i5 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    f2 = f;
                } else {
                    f2 = f;
                    if ((i2 & 458752) == 0) {
                        if (composerStartRestartGroup.changed(f2)) {
                            i13 = 131072;
                        } else {
                            i13 = 65536;
                        }
                        i5 |= i13;
                    }
                }
                i14 = i4 & 64;
                if (i14 != 0) {
                    i5 |= 1572864;
                    centerVertically = vertical;
                } else {
                    centerVertically = vertical;
                    if ((i2 & 3670016) == 0) {
                        if (composerStartRestartGroup.changed(centerVertically)) {
                            i15 = 1048576;
                        } else {
                            i15 = 524288;
                        }
                        i5 |= i15;
                    }
                }
                if ((i2 & 29360128) != 0) {
                    i5 |= ((i4 & 128) == 0 || !composerStartRestartGroup.changed(snapFlingBehavior)) ? 4194304 : 8388608;
                }
                i16 = i4 & 256;
                if (i16 != 0) {
                    if ((i2 & 234881024) == 0) {
                        if (composerStartRestartGroup.changed(z)) {
                            i17 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                        } else {
                            i17 = 33554432;
                        }
                        i5 |= i17;
                    }
                    i18 = i4 & 512;
                    if (i18 != 0) {
                        i19 = i5 | 805306368;
                        i18 = i18;
                    } else {
                        if ((i2 & 1879048192) != 0) {
                            if (composerStartRestartGroup.changed(z2)) {
                                i20 = 536870912;
                            } else {
                                i20 = 268435456;
                            }
                            i5 |= i20;
                        }
                        i19 = i5;
                    }
                    i21 = i4 & 1024;
                    if (i21 != 0) {
                        i22 = i3 | 6;
                    } else if ((i3 & 14) == 0) {
                        if (composerStartRestartGroup.changedInstance(function1)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i3 | i23;
                    } else {
                        i22 = i3;
                    }
                    i24 = i4 & 2048;
                    if (i24 != 0) {
                        i22 |= 16;
                    }
                    i25 = i22;
                    if ((i4 & 4096) != 0) {
                        i25 |= 384;
                    } else if ((i3 & 896) != 0) {
                        if (composerStartRestartGroup.changedInstance(function4)) {
                            i26 = 256;
                        } else {
                            i26 = 128;
                        }
                        i25 |= i26;
                    }
                    if (i24 == 2048) {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i30 != 0) {
                                modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i8 != 0) {
                                pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                            } else {
                                pageSize2 = pageSize;
                            }
                            if (i10 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i;
                            }
                            if (i12 != 0) {
                                fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                            } else {
                                fM5795constructorimpl = f2;
                            }
                            if (i14 != 0) {
                                centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                            }
                            if ((i4 & 128) != 0) {
                                snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                                i19 &= -29360129;
                            } else {
                                snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                            }
                            if (i16 != 0) {
                                z3 = true;
                            } else {
                                z3 = z;
                            }
                            if (i18 == 0) {
                            }
                            if (i21 != 0) {
                                function2 = null;
                            } else {
                                function2 = function1;
                            }
                            if (i24 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1157296644);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                                zChanged = composerStartRestartGroup.changed(pagerState);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged) {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                } else {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                i25 &= -113;
                                nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                            } else {
                                nestedScrollConnection2 = nestedScrollConnection;
                                i25 = i25;
                            }
                            f3 = fM5795constructorimpl;
                            paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                            modifier4 = modifier3;
                            int i311111115 = i19;
                            z5 = z3;
                            i28 = i311111115;
                        } else {
                            if (i30 != 0) {
                                modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i8 != 0) {
                                pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                            } else {
                                pageSize2 = pageSize;
                            }
                            if (i10 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i;
                            }
                            if (i12 != 0) {
                                fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                            } else {
                                fM5795constructorimpl = f2;
                            }
                            if (i14 != 0) {
                                centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                            }
                            if ((i4 & 128) != 0) {
                                snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                                i19 &= -29360129;
                            } else {
                                snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                            }
                            if (i16 != 0) {
                                z3 = true;
                            } else {
                                z3 = z;
                            }
                            if (i18 == 0) {
                            }
                            if (i21 != 0) {
                                function2 = null;
                            } else {
                                function2 = function1;
                            }
                            if (i24 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1157296644);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                                zChanged = composerStartRestartGroup.changed(pagerState);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged) {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                } else {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                i25 &= -113;
                                nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                            } else {
                                nestedScrollConnection2 = nestedScrollConnection;
                                i25 = i25;
                            }
                            f3 = fM5795constructorimpl;
                            paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                            modifier4 = modifier3;
                            int i311111116 = i19;
                            z5 = z3;
                            i28 = i311111116;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(1491175841, i28, i25, "androidx.compose.foundation.pager.HorizontalPager (Pager.kt:124)");
                        }
                        composer2 = composerStartRestartGroup;
                        int i311111117 = i28 >> 6;
                        int i311111118 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i311111117 & 458752) | (i311111117 & 3670016);
                        int i311111119 = i28 << 9;
                        androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Horizontal, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally(), centerVertically, function4, composer2, i311111118 | (29360128 & i311111119) | (i311111119 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 9) & 7168) | ((i25 << 3) & 112) | 392 | ((i25 << 6) & 57344), 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        modifier5 = modifier4;
                        paddingValues4 = paddingValues3;
                        pageSize3 = pageSize2;
                        i29 = i27;
                        f4 = f3;
                        vertical2 = centerVertically;
                        snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                        z6 = z5;
                        function3 = function2;
                        z7 = z4;
                        nestedScrollConnection3 = nestedScrollConnection2;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i30 != 0) {
                                modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i8 != 0) {
                                pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                            } else {
                                pageSize2 = pageSize;
                            }
                            if (i10 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i;
                            }
                            if (i12 != 0) {
                                fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                            } else {
                                fM5795constructorimpl = f2;
                            }
                            if (i14 != 0) {
                                centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                            }
                            if ((i4 & 128) != 0) {
                                snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                                i19 &= -29360129;
                            } else {
                                snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                            }
                            if (i16 != 0) {
                                z3 = true;
                            } else {
                                z3 = z;
                            }
                            if (i18 == 0) {
                            }
                            if (i21 != 0) {
                                function2 = null;
                            } else {
                                function2 = function1;
                            }
                            if (i24 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1157296644);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                                zChanged = composerStartRestartGroup.changed(pagerState);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged) {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                } else {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                i25 &= -113;
                                nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                            } else {
                                nestedScrollConnection2 = nestedScrollConnection;
                                i25 = i25;
                            }
                            f3 = fM5795constructorimpl;
                            paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                            modifier4 = modifier3;
                            int i3111111110 = i19;
                            z5 = z3;
                            i28 = i3111111110;
                        } else {
                            if (i30 != 0) {
                                modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i8 != 0) {
                                pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                            } else {
                                pageSize2 = pageSize;
                            }
                            if (i10 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i;
                            }
                            if (i12 != 0) {
                                fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                            } else {
                                fM5795constructorimpl = f2;
                            }
                            if (i14 != 0) {
                                centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                            }
                            if ((i4 & 128) != 0) {
                                snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                                i19 &= -29360129;
                            } else {
                                snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                            }
                            if (i16 != 0) {
                                z3 = true;
                            } else {
                                z3 = z;
                            }
                            if (i18 == 0) {
                            }
                            if (i21 != 0) {
                                function2 = null;
                            } else {
                                function2 = function1;
                            }
                            if (i24 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1157296644);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                                zChanged = composerStartRestartGroup.changed(pagerState);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged) {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                } else {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                i25 &= -113;
                                nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                            } else {
                                nestedScrollConnection2 = nestedScrollConnection;
                                i25 = i25;
                            }
                            f3 = fM5795constructorimpl;
                            paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                            modifier4 = modifier3;
                            int i3111111111 = i19;
                            z5 = z3;
                            i28 = i3111111111;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(1491175841, i28, i25, "androidx.compose.foundation.pager.HorizontalPager (Pager.kt:124)");
                        }
                        composer2 = composerStartRestartGroup;
                        int i3111111112 = i28 >> 6;
                        int i3111111113 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i3111111112 & 458752) | (i3111111112 & 3670016);
                        int i3111111114 = i28 << 9;
                        androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Horizontal, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally(), centerVertically, function4, composer2, i3111111113 | (29360128 & i3111111114) | (i3111111114 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 9) & 7168) | ((i25 << 3) & 112) | 392 | ((i25 << 6) & 57344), 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        modifier5 = modifier4;
                        paddingValues4 = paddingValues3;
                        pageSize3 = pageSize2;
                        i29 = i27;
                        f4 = f3;
                        vertical2 = centerVertically;
                        snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                        z6 = z5;
                        function3 = function2;
                        z7 = z4;
                        nestedScrollConnection3 = nestedScrollConnection2;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.pager.PagerKt$HorizontalPager$2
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

                            public final void invoke(androidx.compose.runtime.Composer composer3, int i3111111115) {
                                androidx.compose.foundation.pager.PagerKt.m853HorizontalPagerxYaah8o(pagerState, modifier5, paddingValues4, pageSize3, i29, f4, vertical2, snapFlingBehavior2, z6, z7, function3, nestedScrollConnection3, function4, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i3), i4);
                            }
                        });
                    }
                }
                i5 |= 100663296;
                i18 = i4 & 512;
                if (i18 != 0) {
                    i19 = i5 | 805306368;
                    i18 = i18;
                } else {
                    if ((i2 & 1879048192) != 0) {
                        if (composerStartRestartGroup.changed(z2)) {
                            i20 = 536870912;
                        } else {
                            i20 = 268435456;
                        }
                        i5 |= i20;
                    }
                    i19 = i5;
                }
                i21 = i4 & 1024;
                if (i21 != 0) {
                    i22 = i3 | 6;
                } else if ((i3 & 14) == 0) {
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i3 | i23;
                } else {
                    i22 = i3;
                }
                i24 = i4 & 2048;
                if (i24 != 0) {
                    i22 |= 16;
                }
                i25 = i22;
                if ((i4 & 4096) != 0) {
                    i25 |= 384;
                } else if ((i3 & 896) != 0) {
                    if (composerStartRestartGroup.changedInstance(function4)) {
                        i26 = 256;
                    } else {
                        i26 = 128;
                    }
                    i25 |= i26;
                }
                if (i24 == 2048) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i30 != 0) {
                            modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i8 != 0) {
                            pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                        } else {
                            pageSize2 = pageSize;
                        }
                        if (i10 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i;
                        }
                        if (i12 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i14 != 0) {
                            centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                        }
                        if ((i4 & 128) != 0) {
                            snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                            i19 &= -29360129;
                        } else {
                            snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                        }
                        if (i16 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i18 == 0) {
                        }
                        if (i21 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i24 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(pagerState);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            i25 &= -113;
                            nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                        } else {
                            nestedScrollConnection2 = nestedScrollConnection;
                            i25 = i25;
                        }
                        f3 = fM5795constructorimpl;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        modifier4 = modifier3;
                        int i3111111115 = i19;
                        z5 = z3;
                        i28 = i3111111115;
                    } else {
                        if (i30 != 0) {
                            modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i8 != 0) {
                            pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                        } else {
                            pageSize2 = pageSize;
                        }
                        if (i10 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i;
                        }
                        if (i12 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i14 != 0) {
                            centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                        }
                        if ((i4 & 128) != 0) {
                            snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                            i19 &= -29360129;
                        } else {
                            snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                        }
                        if (i16 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i18 == 0) {
                        }
                        if (i21 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i24 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(pagerState);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            i25 &= -113;
                            nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                        } else {
                            nestedScrollConnection2 = nestedScrollConnection;
                            i25 = i25;
                        }
                        f3 = fM5795constructorimpl;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        modifier4 = modifier3;
                        int i3111111116 = i19;
                        z5 = z3;
                        i28 = i3111111116;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1491175841, i28, i25, "androidx.compose.foundation.pager.HorizontalPager (Pager.kt:124)");
                    }
                    composer2 = composerStartRestartGroup;
                    int i3111111117 = i28 >> 6;
                    int i3111111118 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i3111111117 & 458752) | (i3111111117 & 3670016);
                    int i3111111119 = i28 << 9;
                    androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Horizontal, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally(), centerVertically, function4, composer2, i3111111118 | (29360128 & i3111111119) | (i3111111119 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 9) & 7168) | ((i25 << 3) & 112) | 392 | ((i25 << 6) & 57344), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier5 = modifier4;
                    paddingValues4 = paddingValues3;
                    pageSize3 = pageSize2;
                    i29 = i27;
                    f4 = f3;
                    vertical2 = centerVertically;
                    snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                    z6 = z5;
                    function3 = function2;
                    z7 = z4;
                    nestedScrollConnection3 = nestedScrollConnection2;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i30 != 0) {
                            modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i8 != 0) {
                            pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                        } else {
                            pageSize2 = pageSize;
                        }
                        if (i10 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i;
                        }
                        if (i12 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i14 != 0) {
                            centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                        }
                        if ((i4 & 128) != 0) {
                            snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                            i19 &= -29360129;
                        } else {
                            snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                        }
                        if (i16 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i18 == 0) {
                        }
                        if (i21 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i24 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(pagerState);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            i25 &= -113;
                            nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                        } else {
                            nestedScrollConnection2 = nestedScrollConnection;
                            i25 = i25;
                        }
                        f3 = fM5795constructorimpl;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        modifier4 = modifier3;
                        int i31111111110 = i19;
                        z5 = z3;
                        i28 = i31111111110;
                    } else {
                        if (i30 != 0) {
                            modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i8 != 0) {
                            pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                        } else {
                            pageSize2 = pageSize;
                        }
                        if (i10 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i;
                        }
                        if (i12 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i14 != 0) {
                            centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                        }
                        if ((i4 & 128) != 0) {
                            snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                            i19 &= -29360129;
                        } else {
                            snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                        }
                        if (i16 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i18 == 0) {
                        }
                        if (i21 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i24 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(pagerState);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            i25 &= -113;
                            nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                        } else {
                            nestedScrollConnection2 = nestedScrollConnection;
                            i25 = i25;
                        }
                        f3 = fM5795constructorimpl;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        modifier4 = modifier3;
                        int i31111111111 = i19;
                        z5 = z3;
                        i28 = i31111111111;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1491175841, i28, i25, "androidx.compose.foundation.pager.HorizontalPager (Pager.kt:124)");
                    }
                    composer2 = composerStartRestartGroup;
                    int i31111111112 = i28 >> 6;
                    int i31111111113 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i31111111112 & 458752) | (i31111111112 & 3670016);
                    int i31111111114 = i28 << 9;
                    androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Horizontal, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally(), centerVertically, function4, composer2, i31111111113 | (29360128 & i31111111114) | (i31111111114 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 9) & 7168) | ((i25 << 3) & 112) | 392 | ((i25 << 6) & 57344), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier5 = modifier4;
                    paddingValues4 = paddingValues3;
                    pageSize3 = pageSize2;
                    i29 = i27;
                    f4 = f3;
                    vertical2 = centerVertically;
                    snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                    z6 = z5;
                    function3 = function2;
                    z7 = z4;
                    nestedScrollConnection3 = nestedScrollConnection2;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.pager.PagerKt$HorizontalPager$2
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

                        public final void invoke(androidx.compose.runtime.Composer composer3, int i31111111115) {
                            androidx.compose.foundation.pager.PagerKt.m853HorizontalPagerxYaah8o(pagerState, modifier5, paddingValues4, pageSize3, i29, f4, vertical2, snapFlingBehavior2, z6, z7, function3, nestedScrollConnection3, function4, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i3), i4);
                        }
                    });
                }
            }
            i5 |= 3072;
            i10 = i4 & 16;
            if (i10 != 0) {
                i5 |= 24576;
            } else if ((i2 & 57344) == 0) {
                if (composerStartRestartGroup.changed(i)) {
                    i11 = 16384;
                } else {
                    i11 = 8192;
                }
                i5 |= i11;
            }
            i12 = i4 & 32;
            if (i12 != 0) {
                i5 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                f2 = f;
            } else {
                f2 = f;
                if ((i2 & 458752) == 0) {
                    if (composerStartRestartGroup.changed(f2)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i5 |= i13;
                }
            }
            i14 = i4 & 64;
            if (i14 != 0) {
                i5 |= 1572864;
                centerVertically = vertical;
            } else {
                centerVertically = vertical;
                if ((i2 & 3670016) == 0) {
                    if (composerStartRestartGroup.changed(centerVertically)) {
                        i15 = 1048576;
                    } else {
                        i15 = 524288;
                    }
                    i5 |= i15;
                }
            }
            if ((i2 & 29360128) != 0) {
                i5 |= ((i4 & 128) == 0 || !composerStartRestartGroup.changed(snapFlingBehavior)) ? 4194304 : 8388608;
            }
            i16 = i4 & 256;
            if (i16 != 0) {
                if ((i2 & 234881024) == 0) {
                    if (composerStartRestartGroup.changed(z)) {
                        i17 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                    } else {
                        i17 = 33554432;
                    }
                    i5 |= i17;
                }
                i18 = i4 & 512;
                if (i18 != 0) {
                    i19 = i5 | 805306368;
                    i18 = i18;
                } else {
                    if ((i2 & 1879048192) != 0) {
                        if (composerStartRestartGroup.changed(z2)) {
                            i20 = 536870912;
                        } else {
                            i20 = 268435456;
                        }
                        i5 |= i20;
                    }
                    i19 = i5;
                }
                i21 = i4 & 1024;
                if (i21 != 0) {
                    i22 = i3 | 6;
                } else if ((i3 & 14) == 0) {
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i3 | i23;
                } else {
                    i22 = i3;
                }
                i24 = i4 & 2048;
                if (i24 != 0) {
                    i22 |= 16;
                }
                i25 = i22;
                if ((i4 & 4096) != 0) {
                    i25 |= 384;
                } else if ((i3 & 896) != 0) {
                    if (composerStartRestartGroup.changedInstance(function4)) {
                        i26 = 256;
                    } else {
                        i26 = 128;
                    }
                    i25 |= i26;
                }
                if (i24 == 2048) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i30 != 0) {
                            modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i8 != 0) {
                            pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                        } else {
                            pageSize2 = pageSize;
                        }
                        if (i10 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i;
                        }
                        if (i12 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i14 != 0) {
                            centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                        }
                        if ((i4 & 128) != 0) {
                            snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                            i19 &= -29360129;
                        } else {
                            snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                        }
                        if (i16 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i18 == 0) {
                        }
                        if (i21 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i24 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(pagerState);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            i25 &= -113;
                            nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                        } else {
                            nestedScrollConnection2 = nestedScrollConnection;
                            i25 = i25;
                        }
                        f3 = fM5795constructorimpl;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        modifier4 = modifier3;
                        int i31111111115 = i19;
                        z5 = z3;
                        i28 = i31111111115;
                    } else {
                        if (i30 != 0) {
                            modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i8 != 0) {
                            pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                        } else {
                            pageSize2 = pageSize;
                        }
                        if (i10 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i;
                        }
                        if (i12 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i14 != 0) {
                            centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                        }
                        if ((i4 & 128) != 0) {
                            snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                            i19 &= -29360129;
                        } else {
                            snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                        }
                        if (i16 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i18 == 0) {
                        }
                        if (i21 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i24 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(pagerState);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            i25 &= -113;
                            nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                        } else {
                            nestedScrollConnection2 = nestedScrollConnection;
                            i25 = i25;
                        }
                        f3 = fM5795constructorimpl;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        modifier4 = modifier3;
                        int i31111111116 = i19;
                        z5 = z3;
                        i28 = i31111111116;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1491175841, i28, i25, "androidx.compose.foundation.pager.HorizontalPager (Pager.kt:124)");
                    }
                    composer2 = composerStartRestartGroup;
                    int i31111111117 = i28 >> 6;
                    int i31111111118 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i31111111117 & 458752) | (i31111111117 & 3670016);
                    int i31111111119 = i28 << 9;
                    androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Horizontal, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally(), centerVertically, function4, composer2, i31111111118 | (29360128 & i31111111119) | (i31111111119 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 9) & 7168) | ((i25 << 3) & 112) | 392 | ((i25 << 6) & 57344), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier5 = modifier4;
                    paddingValues4 = paddingValues3;
                    pageSize3 = pageSize2;
                    i29 = i27;
                    f4 = f3;
                    vertical2 = centerVertically;
                    snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                    z6 = z5;
                    function3 = function2;
                    z7 = z4;
                    nestedScrollConnection3 = nestedScrollConnection2;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i30 != 0) {
                            modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i8 != 0) {
                            pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                        } else {
                            pageSize2 = pageSize;
                        }
                        if (i10 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i;
                        }
                        if (i12 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i14 != 0) {
                            centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                        }
                        if ((i4 & 128) != 0) {
                            snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                            i19 &= -29360129;
                        } else {
                            snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                        }
                        if (i16 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i18 == 0) {
                        }
                        if (i21 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i24 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(pagerState);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            i25 &= -113;
                            nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                        } else {
                            nestedScrollConnection2 = nestedScrollConnection;
                            i25 = i25;
                        }
                        f3 = fM5795constructorimpl;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        modifier4 = modifier3;
                        int i311111111110 = i19;
                        z5 = z3;
                        i28 = i311111111110;
                    } else {
                        if (i30 != 0) {
                            modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i8 != 0) {
                            pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                        } else {
                            pageSize2 = pageSize;
                        }
                        if (i10 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i;
                        }
                        if (i12 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i14 != 0) {
                            centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                        }
                        if ((i4 & 128) != 0) {
                            snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                            i19 &= -29360129;
                        } else {
                            snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                        }
                        if (i16 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i18 == 0) {
                        }
                        if (i21 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i24 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(pagerState);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            i25 &= -113;
                            nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                        } else {
                            nestedScrollConnection2 = nestedScrollConnection;
                            i25 = i25;
                        }
                        f3 = fM5795constructorimpl;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        modifier4 = modifier3;
                        int i311111111111 = i19;
                        z5 = z3;
                        i28 = i311111111111;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1491175841, i28, i25, "androidx.compose.foundation.pager.HorizontalPager (Pager.kt:124)");
                    }
                    composer2 = composerStartRestartGroup;
                    int i311111111112 = i28 >> 6;
                    int i311111111113 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i311111111112 & 458752) | (i311111111112 & 3670016);
                    int i311111111114 = i28 << 9;
                    androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Horizontal, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally(), centerVertically, function4, composer2, i311111111113 | (29360128 & i311111111114) | (i311111111114 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 9) & 7168) | ((i25 << 3) & 112) | 392 | ((i25 << 6) & 57344), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier5 = modifier4;
                    paddingValues4 = paddingValues3;
                    pageSize3 = pageSize2;
                    i29 = i27;
                    f4 = f3;
                    vertical2 = centerVertically;
                    snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                    z6 = z5;
                    function3 = function2;
                    z7 = z4;
                    nestedScrollConnection3 = nestedScrollConnection2;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.pager.PagerKt$HorizontalPager$2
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

                        public final void invoke(androidx.compose.runtime.Composer composer3, int i311111111115) {
                            androidx.compose.foundation.pager.PagerKt.m853HorizontalPagerxYaah8o(pagerState, modifier5, paddingValues4, pageSize3, i29, f4, vertical2, snapFlingBehavior2, z6, z7, function3, nestedScrollConnection3, function4, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i3), i4);
                        }
                    });
                }
            }
            i5 |= 100663296;
            i18 = i4 & 512;
            if (i18 != 0) {
                i19 = i5 | 805306368;
                i18 = i18;
            } else {
                if ((i2 & 1879048192) != 0) {
                    if (composerStartRestartGroup.changed(z2)) {
                        i20 = 536870912;
                    } else {
                        i20 = 268435456;
                    }
                    i5 |= i20;
                }
                i19 = i5;
            }
            i21 = i4 & 1024;
            if (i21 != 0) {
                i22 = i3 | 6;
            } else if ((i3 & 14) == 0) {
                if (composerStartRestartGroup.changedInstance(function1)) {
                    i23 = 4;
                } else {
                    i23 = 2;
                }
                i22 = i3 | i23;
            } else {
                i22 = i3;
            }
            i24 = i4 & 2048;
            if (i24 != 0) {
                i22 |= 16;
            }
            i25 = i22;
            if ((i4 & 4096) != 0) {
                i25 |= 384;
            } else if ((i3 & 896) != 0) {
                if (composerStartRestartGroup.changedInstance(function4)) {
                    i26 = 256;
                } else {
                    i26 = 128;
                }
                i25 |= i26;
            }
            if (i24 == 2048) {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i30 != 0) {
                        modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i8 != 0) {
                        pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                    } else {
                        pageSize2 = pageSize;
                    }
                    if (i10 != 0) {
                        i27 = 0;
                    } else {
                        i27 = i;
                    }
                    if (i12 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f2;
                    }
                    if (i14 != 0) {
                        centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                    }
                    if ((i4 & 128) != 0) {
                        snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                        i19 &= -29360129;
                    } else {
                        snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                    }
                    if (i16 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i18 == 0) {
                    }
                    if (i21 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    if (i24 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1157296644);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(pagerState);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        i25 &= -113;
                        nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                    } else {
                        nestedScrollConnection2 = nestedScrollConnection;
                        i25 = i25;
                    }
                    f3 = fM5795constructorimpl;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    modifier4 = modifier3;
                    int i311111111115 = i19;
                    z5 = z3;
                    i28 = i311111111115;
                } else {
                    if (i30 != 0) {
                        modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i8 != 0) {
                        pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                    } else {
                        pageSize2 = pageSize;
                    }
                    if (i10 != 0) {
                        i27 = 0;
                    } else {
                        i27 = i;
                    }
                    if (i12 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f2;
                    }
                    if (i14 != 0) {
                        centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                    }
                    if ((i4 & 128) != 0) {
                        snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                        i19 &= -29360129;
                    } else {
                        snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                    }
                    if (i16 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i18 == 0) {
                    }
                    if (i21 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    if (i24 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1157296644);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(pagerState);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        i25 &= -113;
                        nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                    } else {
                        nestedScrollConnection2 = nestedScrollConnection;
                        i25 = i25;
                    }
                    f3 = fM5795constructorimpl;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    modifier4 = modifier3;
                    int i311111111116 = i19;
                    z5 = z3;
                    i28 = i311111111116;
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(1491175841, i28, i25, "androidx.compose.foundation.pager.HorizontalPager (Pager.kt:124)");
                }
                composer2 = composerStartRestartGroup;
                int i311111111117 = i28 >> 6;
                int i311111111118 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i311111111117 & 458752) | (i311111111117 & 3670016);
                int i311111111119 = i28 << 9;
                androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Horizontal, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally(), centerVertically, function4, composer2, i311111111118 | (29360128 & i311111111119) | (i311111111119 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 9) & 7168) | ((i25 << 3) & 112) | 392 | ((i25 << 6) & 57344), 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier5 = modifier4;
                paddingValues4 = paddingValues3;
                pageSize3 = pageSize2;
                i29 = i27;
                f4 = f3;
                vertical2 = centerVertically;
                snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                z6 = z5;
                function3 = function2;
                z7 = z4;
                nestedScrollConnection3 = nestedScrollConnection2;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i30 != 0) {
                        modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i8 != 0) {
                        pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                    } else {
                        pageSize2 = pageSize;
                    }
                    if (i10 != 0) {
                        i27 = 0;
                    } else {
                        i27 = i;
                    }
                    if (i12 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f2;
                    }
                    if (i14 != 0) {
                        centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                    }
                    if ((i4 & 128) != 0) {
                        snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                        i19 &= -29360129;
                    } else {
                        snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                    }
                    if (i16 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i18 == 0) {
                    }
                    if (i21 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    if (i24 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1157296644);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(pagerState);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        i25 &= -113;
                        nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                    } else {
                        nestedScrollConnection2 = nestedScrollConnection;
                        i25 = i25;
                    }
                    f3 = fM5795constructorimpl;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    modifier4 = modifier3;
                    int i3111111111110 = i19;
                    z5 = z3;
                    i28 = i3111111111110;
                } else {
                    if (i30 != 0) {
                        modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i8 != 0) {
                        pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                    } else {
                        pageSize2 = pageSize;
                    }
                    if (i10 != 0) {
                        i27 = 0;
                    } else {
                        i27 = i;
                    }
                    if (i12 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f2;
                    }
                    if (i14 != 0) {
                        centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                    }
                    if ((i4 & 128) != 0) {
                        snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                        i19 &= -29360129;
                    } else {
                        snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                    }
                    if (i16 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i18 == 0) {
                    }
                    if (i21 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    if (i24 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1157296644);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(pagerState);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        i25 &= -113;
                        nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                    } else {
                        nestedScrollConnection2 = nestedScrollConnection;
                        i25 = i25;
                    }
                    f3 = fM5795constructorimpl;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    modifier4 = modifier3;
                    int i3111111111111 = i19;
                    z5 = z3;
                    i28 = i3111111111111;
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(1491175841, i28, i25, "androidx.compose.foundation.pager.HorizontalPager (Pager.kt:124)");
                }
                composer2 = composerStartRestartGroup;
                int i3111111111112 = i28 >> 6;
                int i3111111111113 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i3111111111112 & 458752) | (i3111111111112 & 3670016);
                int i3111111111114 = i28 << 9;
                androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Horizontal, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally(), centerVertically, function4, composer2, i3111111111113 | (29360128 & i3111111111114) | (i3111111111114 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 9) & 7168) | ((i25 << 3) & 112) | 392 | ((i25 << 6) & 57344), 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier5 = modifier4;
                paddingValues4 = paddingValues3;
                pageSize3 = pageSize2;
                i29 = i27;
                f4 = f3;
                vertical2 = centerVertically;
                snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                z6 = z5;
                function3 = function2;
                z7 = z4;
                nestedScrollConnection3 = nestedScrollConnection2;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.pager.PagerKt$HorizontalPager$2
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

                    public final void invoke(androidx.compose.runtime.Composer composer3, int i3111111111115) {
                        androidx.compose.foundation.pager.PagerKt.m853HorizontalPagerxYaah8o(pagerState, modifier5, paddingValues4, pageSize3, i29, f4, vertical2, snapFlingBehavior2, z6, z7, function3, nestedScrollConnection3, function4, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i3), i4);
                    }
                });
            }
        }
        i5 |= 384;
        paddingValues2 = paddingValues;
        i8 = i4 & 8;
        if (i8 != 0) {
            if ((i2 & 7168) == 0) {
                if (composerStartRestartGroup.changed(pageSize)) {
                    i9 = 2048;
                } else {
                    i9 = 1024;
                }
                i5 |= i9;
            }
            i10 = i4 & 16;
            if (i10 != 0) {
                i5 |= 24576;
            } else if ((i2 & 57344) == 0) {
                if (composerStartRestartGroup.changed(i)) {
                    i11 = 16384;
                } else {
                    i11 = 8192;
                }
                i5 |= i11;
            }
            i12 = i4 & 32;
            if (i12 != 0) {
                i5 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                f2 = f;
            } else {
                f2 = f;
                if ((i2 & 458752) == 0) {
                    if (composerStartRestartGroup.changed(f2)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i5 |= i13;
                }
            }
            i14 = i4 & 64;
            if (i14 != 0) {
                i5 |= 1572864;
                centerVertically = vertical;
            } else {
                centerVertically = vertical;
                if ((i2 & 3670016) == 0) {
                    if (composerStartRestartGroup.changed(centerVertically)) {
                        i15 = 1048576;
                    } else {
                        i15 = 524288;
                    }
                    i5 |= i15;
                }
            }
            if ((i2 & 29360128) != 0) {
                i5 |= ((i4 & 128) == 0 || !composerStartRestartGroup.changed(snapFlingBehavior)) ? 4194304 : 8388608;
            }
            i16 = i4 & 256;
            if (i16 != 0) {
                if ((i2 & 234881024) == 0) {
                    if (composerStartRestartGroup.changed(z)) {
                        i17 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                    } else {
                        i17 = 33554432;
                    }
                    i5 |= i17;
                }
                i18 = i4 & 512;
                if (i18 != 0) {
                    i19 = i5 | 805306368;
                    i18 = i18;
                } else {
                    if ((i2 & 1879048192) != 0) {
                        if (composerStartRestartGroup.changed(z2)) {
                            i20 = 536870912;
                        } else {
                            i20 = 268435456;
                        }
                        i5 |= i20;
                    }
                    i19 = i5;
                }
                i21 = i4 & 1024;
                if (i21 != 0) {
                    i22 = i3 | 6;
                } else if ((i3 & 14) == 0) {
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i3 | i23;
                } else {
                    i22 = i3;
                }
                i24 = i4 & 2048;
                if (i24 != 0) {
                    i22 |= 16;
                }
                i25 = i22;
                if ((i4 & 4096) != 0) {
                    i25 |= 384;
                } else if ((i3 & 896) != 0) {
                    if (composerStartRestartGroup.changedInstance(function4)) {
                        i26 = 256;
                    } else {
                        i26 = 128;
                    }
                    i25 |= i26;
                }
                if (i24 == 2048) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i30 != 0) {
                            modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i8 != 0) {
                            pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                        } else {
                            pageSize2 = pageSize;
                        }
                        if (i10 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i;
                        }
                        if (i12 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i14 != 0) {
                            centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                        }
                        if ((i4 & 128) != 0) {
                            snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                            i19 &= -29360129;
                        } else {
                            snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                        }
                        if (i16 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i18 == 0) {
                        }
                        if (i21 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i24 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(pagerState);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            i25 &= -113;
                            nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                        } else {
                            nestedScrollConnection2 = nestedScrollConnection;
                            i25 = i25;
                        }
                        f3 = fM5795constructorimpl;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        modifier4 = modifier3;
                        int i3111111111115 = i19;
                        z5 = z3;
                        i28 = i3111111111115;
                    } else {
                        if (i30 != 0) {
                            modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i8 != 0) {
                            pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                        } else {
                            pageSize2 = pageSize;
                        }
                        if (i10 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i;
                        }
                        if (i12 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i14 != 0) {
                            centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                        }
                        if ((i4 & 128) != 0) {
                            snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                            i19 &= -29360129;
                        } else {
                            snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                        }
                        if (i16 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i18 == 0) {
                        }
                        if (i21 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i24 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(pagerState);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            i25 &= -113;
                            nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                        } else {
                            nestedScrollConnection2 = nestedScrollConnection;
                            i25 = i25;
                        }
                        f3 = fM5795constructorimpl;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        modifier4 = modifier3;
                        int i3111111111116 = i19;
                        z5 = z3;
                        i28 = i3111111111116;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1491175841, i28, i25, "androidx.compose.foundation.pager.HorizontalPager (Pager.kt:124)");
                    }
                    composer2 = composerStartRestartGroup;
                    int i3111111111117 = i28 >> 6;
                    int i3111111111118 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i3111111111117 & 458752) | (i3111111111117 & 3670016);
                    int i3111111111119 = i28 << 9;
                    androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Horizontal, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally(), centerVertically, function4, composer2, i3111111111118 | (29360128 & i3111111111119) | (i3111111111119 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 9) & 7168) | ((i25 << 3) & 112) | 392 | ((i25 << 6) & 57344), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier5 = modifier4;
                    paddingValues4 = paddingValues3;
                    pageSize3 = pageSize2;
                    i29 = i27;
                    f4 = f3;
                    vertical2 = centerVertically;
                    snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                    z6 = z5;
                    function3 = function2;
                    z7 = z4;
                    nestedScrollConnection3 = nestedScrollConnection2;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i30 != 0) {
                            modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i8 != 0) {
                            pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                        } else {
                            pageSize2 = pageSize;
                        }
                        if (i10 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i;
                        }
                        if (i12 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i14 != 0) {
                            centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                        }
                        if ((i4 & 128) != 0) {
                            snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                            i19 &= -29360129;
                        } else {
                            snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                        }
                        if (i16 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i18 == 0) {
                        }
                        if (i21 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i24 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(pagerState);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            i25 &= -113;
                            nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                        } else {
                            nestedScrollConnection2 = nestedScrollConnection;
                            i25 = i25;
                        }
                        f3 = fM5795constructorimpl;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        modifier4 = modifier3;
                        int i31111111111110 = i19;
                        z5 = z3;
                        i28 = i31111111111110;
                    } else {
                        if (i30 != 0) {
                            modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i8 != 0) {
                            pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                        } else {
                            pageSize2 = pageSize;
                        }
                        if (i10 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i;
                        }
                        if (i12 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i14 != 0) {
                            centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                        }
                        if ((i4 & 128) != 0) {
                            snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                            i19 &= -29360129;
                        } else {
                            snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                        }
                        if (i16 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i18 == 0) {
                        }
                        if (i21 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i24 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(pagerState);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            i25 &= -113;
                            nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                        } else {
                            nestedScrollConnection2 = nestedScrollConnection;
                            i25 = i25;
                        }
                        f3 = fM5795constructorimpl;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        modifier4 = modifier3;
                        int i31111111111111 = i19;
                        z5 = z3;
                        i28 = i31111111111111;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1491175841, i28, i25, "androidx.compose.foundation.pager.HorizontalPager (Pager.kt:124)");
                    }
                    composer2 = composerStartRestartGroup;
                    int i31111111111112 = i28 >> 6;
                    int i31111111111113 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i31111111111112 & 458752) | (i31111111111112 & 3670016);
                    int i31111111111114 = i28 << 9;
                    androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Horizontal, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally(), centerVertically, function4, composer2, i31111111111113 | (29360128 & i31111111111114) | (i31111111111114 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 9) & 7168) | ((i25 << 3) & 112) | 392 | ((i25 << 6) & 57344), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier5 = modifier4;
                    paddingValues4 = paddingValues3;
                    pageSize3 = pageSize2;
                    i29 = i27;
                    f4 = f3;
                    vertical2 = centerVertically;
                    snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                    z6 = z5;
                    function3 = function2;
                    z7 = z4;
                    nestedScrollConnection3 = nestedScrollConnection2;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.pager.PagerKt$HorizontalPager$2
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

                        public final void invoke(androidx.compose.runtime.Composer composer3, int i31111111111115) {
                            androidx.compose.foundation.pager.PagerKt.m853HorizontalPagerxYaah8o(pagerState, modifier5, paddingValues4, pageSize3, i29, f4, vertical2, snapFlingBehavior2, z6, z7, function3, nestedScrollConnection3, function4, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i3), i4);
                        }
                    });
                }
            }
            i5 |= 100663296;
            i18 = i4 & 512;
            if (i18 != 0) {
                i19 = i5 | 805306368;
                i18 = i18;
            } else {
                if ((i2 & 1879048192) != 0) {
                    if (composerStartRestartGroup.changed(z2)) {
                        i20 = 536870912;
                    } else {
                        i20 = 268435456;
                    }
                    i5 |= i20;
                }
                i19 = i5;
            }
            i21 = i4 & 1024;
            if (i21 != 0) {
                i22 = i3 | 6;
            } else if ((i3 & 14) == 0) {
                if (composerStartRestartGroup.changedInstance(function1)) {
                    i23 = 4;
                } else {
                    i23 = 2;
                }
                i22 = i3 | i23;
            } else {
                i22 = i3;
            }
            i24 = i4 & 2048;
            if (i24 != 0) {
                i22 |= 16;
            }
            i25 = i22;
            if ((i4 & 4096) != 0) {
                i25 |= 384;
            } else if ((i3 & 896) != 0) {
                if (composerStartRestartGroup.changedInstance(function4)) {
                    i26 = 256;
                } else {
                    i26 = 128;
                }
                i25 |= i26;
            }
            if (i24 == 2048) {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i30 != 0) {
                        modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i8 != 0) {
                        pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                    } else {
                        pageSize2 = pageSize;
                    }
                    if (i10 != 0) {
                        i27 = 0;
                    } else {
                        i27 = i;
                    }
                    if (i12 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f2;
                    }
                    if (i14 != 0) {
                        centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                    }
                    if ((i4 & 128) != 0) {
                        snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                        i19 &= -29360129;
                    } else {
                        snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                    }
                    if (i16 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i18 == 0) {
                    }
                    if (i21 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    if (i24 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1157296644);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(pagerState);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        i25 &= -113;
                        nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                    } else {
                        nestedScrollConnection2 = nestedScrollConnection;
                        i25 = i25;
                    }
                    f3 = fM5795constructorimpl;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    modifier4 = modifier3;
                    int i31111111111115 = i19;
                    z5 = z3;
                    i28 = i31111111111115;
                } else {
                    if (i30 != 0) {
                        modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i8 != 0) {
                        pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                    } else {
                        pageSize2 = pageSize;
                    }
                    if (i10 != 0) {
                        i27 = 0;
                    } else {
                        i27 = i;
                    }
                    if (i12 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f2;
                    }
                    if (i14 != 0) {
                        centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                    }
                    if ((i4 & 128) != 0) {
                        snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                        i19 &= -29360129;
                    } else {
                        snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                    }
                    if (i16 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i18 == 0) {
                    }
                    if (i21 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    if (i24 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1157296644);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(pagerState);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        i25 &= -113;
                        nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                    } else {
                        nestedScrollConnection2 = nestedScrollConnection;
                        i25 = i25;
                    }
                    f3 = fM5795constructorimpl;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    modifier4 = modifier3;
                    int i31111111111116 = i19;
                    z5 = z3;
                    i28 = i31111111111116;
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(1491175841, i28, i25, "androidx.compose.foundation.pager.HorizontalPager (Pager.kt:124)");
                }
                composer2 = composerStartRestartGroup;
                int i31111111111117 = i28 >> 6;
                int i31111111111118 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i31111111111117 & 458752) | (i31111111111117 & 3670016);
                int i31111111111119 = i28 << 9;
                androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Horizontal, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally(), centerVertically, function4, composer2, i31111111111118 | (29360128 & i31111111111119) | (i31111111111119 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 9) & 7168) | ((i25 << 3) & 112) | 392 | ((i25 << 6) & 57344), 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier5 = modifier4;
                paddingValues4 = paddingValues3;
                pageSize3 = pageSize2;
                i29 = i27;
                f4 = f3;
                vertical2 = centerVertically;
                snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                z6 = z5;
                function3 = function2;
                z7 = z4;
                nestedScrollConnection3 = nestedScrollConnection2;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i30 != 0) {
                        modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i8 != 0) {
                        pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                    } else {
                        pageSize2 = pageSize;
                    }
                    if (i10 != 0) {
                        i27 = 0;
                    } else {
                        i27 = i;
                    }
                    if (i12 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f2;
                    }
                    if (i14 != 0) {
                        centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                    }
                    if ((i4 & 128) != 0) {
                        snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                        i19 &= -29360129;
                    } else {
                        snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                    }
                    if (i16 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i18 == 0) {
                    }
                    if (i21 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    if (i24 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1157296644);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(pagerState);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        i25 &= -113;
                        nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                    } else {
                        nestedScrollConnection2 = nestedScrollConnection;
                        i25 = i25;
                    }
                    f3 = fM5795constructorimpl;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    modifier4 = modifier3;
                    int i311111111111110 = i19;
                    z5 = z3;
                    i28 = i311111111111110;
                } else {
                    if (i30 != 0) {
                        modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i8 != 0) {
                        pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                    } else {
                        pageSize2 = pageSize;
                    }
                    if (i10 != 0) {
                        i27 = 0;
                    } else {
                        i27 = i;
                    }
                    if (i12 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f2;
                    }
                    if (i14 != 0) {
                        centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                    }
                    if ((i4 & 128) != 0) {
                        snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                        i19 &= -29360129;
                    } else {
                        snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                    }
                    if (i16 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i18 == 0) {
                    }
                    if (i21 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    if (i24 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1157296644);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(pagerState);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        i25 &= -113;
                        nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                    } else {
                        nestedScrollConnection2 = nestedScrollConnection;
                        i25 = i25;
                    }
                    f3 = fM5795constructorimpl;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    modifier4 = modifier3;
                    int i311111111111111 = i19;
                    z5 = z3;
                    i28 = i311111111111111;
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(1491175841, i28, i25, "androidx.compose.foundation.pager.HorizontalPager (Pager.kt:124)");
                }
                composer2 = composerStartRestartGroup;
                int i311111111111112 = i28 >> 6;
                int i311111111111113 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i311111111111112 & 458752) | (i311111111111112 & 3670016);
                int i311111111111114 = i28 << 9;
                androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Horizontal, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally(), centerVertically, function4, composer2, i311111111111113 | (29360128 & i311111111111114) | (i311111111111114 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 9) & 7168) | ((i25 << 3) & 112) | 392 | ((i25 << 6) & 57344), 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier5 = modifier4;
                paddingValues4 = paddingValues3;
                pageSize3 = pageSize2;
                i29 = i27;
                f4 = f3;
                vertical2 = centerVertically;
                snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                z6 = z5;
                function3 = function2;
                z7 = z4;
                nestedScrollConnection3 = nestedScrollConnection2;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.pager.PagerKt$HorizontalPager$2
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

                    public final void invoke(androidx.compose.runtime.Composer composer3, int i311111111111115) {
                        androidx.compose.foundation.pager.PagerKt.m853HorizontalPagerxYaah8o(pagerState, modifier5, paddingValues4, pageSize3, i29, f4, vertical2, snapFlingBehavior2, z6, z7, function3, nestedScrollConnection3, function4, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i3), i4);
                    }
                });
            }
        }
        i5 |= 3072;
        i10 = i4 & 16;
        if (i10 != 0) {
            i5 |= 24576;
        } else if ((i2 & 57344) == 0) {
            if (composerStartRestartGroup.changed(i)) {
                i11 = 16384;
            } else {
                i11 = 8192;
            }
            i5 |= i11;
        }
        i12 = i4 & 32;
        if (i12 != 0) {
            i5 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            f2 = f;
        } else {
            f2 = f;
            if ((i2 & 458752) == 0) {
                if (composerStartRestartGroup.changed(f2)) {
                    i13 = 131072;
                } else {
                    i13 = 65536;
                }
                i5 |= i13;
            }
        }
        i14 = i4 & 64;
        if (i14 != 0) {
            i5 |= 1572864;
            centerVertically = vertical;
        } else {
            centerVertically = vertical;
            if ((i2 & 3670016) == 0) {
                if (composerStartRestartGroup.changed(centerVertically)) {
                    i15 = 1048576;
                } else {
                    i15 = 524288;
                }
                i5 |= i15;
            }
        }
        if ((i2 & 29360128) != 0) {
            i5 |= ((i4 & 128) == 0 || !composerStartRestartGroup.changed(snapFlingBehavior)) ? 4194304 : 8388608;
        }
        i16 = i4 & 256;
        if (i16 != 0) {
            if ((i2 & 234881024) == 0) {
                if (composerStartRestartGroup.changed(z)) {
                    i17 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                } else {
                    i17 = 33554432;
                }
                i5 |= i17;
            }
            i18 = i4 & 512;
            if (i18 != 0) {
                i19 = i5 | 805306368;
                i18 = i18;
            } else {
                if ((i2 & 1879048192) != 0) {
                    if (composerStartRestartGroup.changed(z2)) {
                        i20 = 536870912;
                    } else {
                        i20 = 268435456;
                    }
                    i5 |= i20;
                }
                i19 = i5;
            }
            i21 = i4 & 1024;
            if (i21 != 0) {
                i22 = i3 | 6;
            } else if ((i3 & 14) == 0) {
                if (composerStartRestartGroup.changedInstance(function1)) {
                    i23 = 4;
                } else {
                    i23 = 2;
                }
                i22 = i3 | i23;
            } else {
                i22 = i3;
            }
            i24 = i4 & 2048;
            if (i24 != 0) {
                i22 |= 16;
            }
            i25 = i22;
            if ((i4 & 4096) != 0) {
                i25 |= 384;
            } else if ((i3 & 896) != 0) {
                if (composerStartRestartGroup.changedInstance(function4)) {
                    i26 = 256;
                } else {
                    i26 = 128;
                }
                i25 |= i26;
            }
            if (i24 == 2048) {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i30 != 0) {
                        modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i8 != 0) {
                        pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                    } else {
                        pageSize2 = pageSize;
                    }
                    if (i10 != 0) {
                        i27 = 0;
                    } else {
                        i27 = i;
                    }
                    if (i12 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f2;
                    }
                    if (i14 != 0) {
                        centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                    }
                    if ((i4 & 128) != 0) {
                        snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                        i19 &= -29360129;
                    } else {
                        snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                    }
                    if (i16 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i18 == 0) {
                    }
                    if (i21 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    if (i24 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1157296644);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(pagerState);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        i25 &= -113;
                        nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                    } else {
                        nestedScrollConnection2 = nestedScrollConnection;
                        i25 = i25;
                    }
                    f3 = fM5795constructorimpl;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    modifier4 = modifier3;
                    int i311111111111115 = i19;
                    z5 = z3;
                    i28 = i311111111111115;
                } else {
                    if (i30 != 0) {
                        modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i8 != 0) {
                        pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                    } else {
                        pageSize2 = pageSize;
                    }
                    if (i10 != 0) {
                        i27 = 0;
                    } else {
                        i27 = i;
                    }
                    if (i12 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f2;
                    }
                    if (i14 != 0) {
                        centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                    }
                    if ((i4 & 128) != 0) {
                        snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                        i19 &= -29360129;
                    } else {
                        snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                    }
                    if (i16 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i18 == 0) {
                    }
                    if (i21 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    if (i24 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1157296644);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(pagerState);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        i25 &= -113;
                        nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                    } else {
                        nestedScrollConnection2 = nestedScrollConnection;
                        i25 = i25;
                    }
                    f3 = fM5795constructorimpl;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    modifier4 = modifier3;
                    int i311111111111116 = i19;
                    z5 = z3;
                    i28 = i311111111111116;
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(1491175841, i28, i25, "androidx.compose.foundation.pager.HorizontalPager (Pager.kt:124)");
                }
                composer2 = composerStartRestartGroup;
                int i311111111111117 = i28 >> 6;
                int i311111111111118 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i311111111111117 & 458752) | (i311111111111117 & 3670016);
                int i311111111111119 = i28 << 9;
                androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Horizontal, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally(), centerVertically, function4, composer2, i311111111111118 | (29360128 & i311111111111119) | (i311111111111119 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 9) & 7168) | ((i25 << 3) & 112) | 392 | ((i25 << 6) & 57344), 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier5 = modifier4;
                paddingValues4 = paddingValues3;
                pageSize3 = pageSize2;
                i29 = i27;
                f4 = f3;
                vertical2 = centerVertically;
                snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                z6 = z5;
                function3 = function2;
                z7 = z4;
                nestedScrollConnection3 = nestedScrollConnection2;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i30 != 0) {
                        modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i8 != 0) {
                        pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                    } else {
                        pageSize2 = pageSize;
                    }
                    if (i10 != 0) {
                        i27 = 0;
                    } else {
                        i27 = i;
                    }
                    if (i12 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f2;
                    }
                    if (i14 != 0) {
                        centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                    }
                    if ((i4 & 128) != 0) {
                        snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                        i19 &= -29360129;
                    } else {
                        snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                    }
                    if (i16 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i18 == 0) {
                    }
                    if (i21 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    if (i24 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1157296644);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(pagerState);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        i25 &= -113;
                        nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                    } else {
                        nestedScrollConnection2 = nestedScrollConnection;
                        i25 = i25;
                    }
                    f3 = fM5795constructorimpl;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    modifier4 = modifier3;
                    int i3111111111111110 = i19;
                    z5 = z3;
                    i28 = i3111111111111110;
                } else {
                    if (i30 != 0) {
                        modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i8 != 0) {
                        pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                    } else {
                        pageSize2 = pageSize;
                    }
                    if (i10 != 0) {
                        i27 = 0;
                    } else {
                        i27 = i;
                    }
                    if (i12 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f2;
                    }
                    if (i14 != 0) {
                        centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                    }
                    if ((i4 & 128) != 0) {
                        snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                        i19 &= -29360129;
                    } else {
                        snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                    }
                    if (i16 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i18 == 0) {
                    }
                    if (i21 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    if (i24 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1157296644);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(pagerState);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        i25 &= -113;
                        nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                    } else {
                        nestedScrollConnection2 = nestedScrollConnection;
                        i25 = i25;
                    }
                    f3 = fM5795constructorimpl;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    modifier4 = modifier3;
                    int i3111111111111111 = i19;
                    z5 = z3;
                    i28 = i3111111111111111;
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(1491175841, i28, i25, "androidx.compose.foundation.pager.HorizontalPager (Pager.kt:124)");
                }
                composer2 = composerStartRestartGroup;
                int i3111111111111112 = i28 >> 6;
                int i3111111111111113 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i3111111111111112 & 458752) | (i3111111111111112 & 3670016);
                int i3111111111111114 = i28 << 9;
                androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Horizontal, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally(), centerVertically, function4, composer2, i3111111111111113 | (29360128 & i3111111111111114) | (i3111111111111114 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 9) & 7168) | ((i25 << 3) & 112) | 392 | ((i25 << 6) & 57344), 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier5 = modifier4;
                paddingValues4 = paddingValues3;
                pageSize3 = pageSize2;
                i29 = i27;
                f4 = f3;
                vertical2 = centerVertically;
                snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                z6 = z5;
                function3 = function2;
                z7 = z4;
                nestedScrollConnection3 = nestedScrollConnection2;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.pager.PagerKt$HorizontalPager$2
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

                    public final void invoke(androidx.compose.runtime.Composer composer3, int i3111111111111115) {
                        androidx.compose.foundation.pager.PagerKt.m853HorizontalPagerxYaah8o(pagerState, modifier5, paddingValues4, pageSize3, i29, f4, vertical2, snapFlingBehavior2, z6, z7, function3, nestedScrollConnection3, function4, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i3), i4);
                    }
                });
            }
        }
        i5 |= 100663296;
        i18 = i4 & 512;
        if (i18 != 0) {
            i19 = i5 | 805306368;
            i18 = i18;
        } else {
            if ((i2 & 1879048192) != 0) {
                if (composerStartRestartGroup.changed(z2)) {
                    i20 = 536870912;
                } else {
                    i20 = 268435456;
                }
                i5 |= i20;
            }
            i19 = i5;
        }
        i21 = i4 & 1024;
        if (i21 != 0) {
            i22 = i3 | 6;
        } else if ((i3 & 14) == 0) {
            if (composerStartRestartGroup.changedInstance(function1)) {
                i23 = 4;
            } else {
                i23 = 2;
            }
            i22 = i3 | i23;
        } else {
            i22 = i3;
        }
        i24 = i4 & 2048;
        if (i24 != 0) {
            i22 |= 16;
        }
        i25 = i22;
        if ((i4 & 4096) != 0) {
            i25 |= 384;
        } else if ((i3 & 896) != 0) {
            if (composerStartRestartGroup.changedInstance(function4)) {
                i26 = 256;
            } else {
                i26 = 128;
            }
            i25 |= i26;
        }
        if (i24 == 2048) {
            composerStartRestartGroup.startDefaults();
            if ((i2 & 1) != 0) {
                if (i30 != 0) {
                    modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                } else {
                    paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                }
                if (i8 != 0) {
                    pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                } else {
                    pageSize2 = pageSize;
                }
                if (i10 != 0) {
                    i27 = 0;
                } else {
                    i27 = i;
                }
                if (i12 != 0) {
                    fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                } else {
                    fM5795constructorimpl = f2;
                }
                if (i14 != 0) {
                    centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                }
                if ((i4 & 128) != 0) {
                    snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                    i19 &= -29360129;
                } else {
                    snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                }
                if (i16 != 0) {
                    z3 = true;
                } else {
                    z3 = z;
                }
                if (i18 == 0) {
                }
                if (i21 != 0) {
                    function2 = null;
                } else {
                    function2 = function1;
                }
                if (i24 != 0) {
                    composerStartRestartGroup.startReplaceableGroup(1157296644);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(pagerState);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    i25 &= -113;
                    nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                } else {
                    nestedScrollConnection2 = nestedScrollConnection;
                    i25 = i25;
                }
                f3 = fM5795constructorimpl;
                paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                modifier4 = modifier3;
                int i3111111111111115 = i19;
                z5 = z3;
                i28 = i3111111111111115;
            } else {
                if (i30 != 0) {
                    modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                } else {
                    paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                }
                if (i8 != 0) {
                    pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                } else {
                    pageSize2 = pageSize;
                }
                if (i10 != 0) {
                    i27 = 0;
                } else {
                    i27 = i;
                }
                if (i12 != 0) {
                    fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                } else {
                    fM5795constructorimpl = f2;
                }
                if (i14 != 0) {
                    centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                }
                if ((i4 & 128) != 0) {
                    snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                    i19 &= -29360129;
                } else {
                    snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                }
                if (i16 != 0) {
                    z3 = true;
                } else {
                    z3 = z;
                }
                if (i18 == 0) {
                }
                if (i21 != 0) {
                    function2 = null;
                } else {
                    function2 = function1;
                }
                if (i24 != 0) {
                    composerStartRestartGroup.startReplaceableGroup(1157296644);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(pagerState);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    i25 &= -113;
                    nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                } else {
                    nestedScrollConnection2 = nestedScrollConnection;
                    i25 = i25;
                }
                f3 = fM5795constructorimpl;
                paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                modifier4 = modifier3;
                int i3111111111111116 = i19;
                z5 = z3;
                i28 = i3111111111111116;
            }
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1491175841, i28, i25, "androidx.compose.foundation.pager.HorizontalPager (Pager.kt:124)");
            }
            composer2 = composerStartRestartGroup;
            int i3111111111111117 = i28 >> 6;
            int i3111111111111118 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i3111111111111117 & 458752) | (i3111111111111117 & 3670016);
            int i3111111111111119 = i28 << 9;
            androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Horizontal, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally(), centerVertically, function4, composer2, i3111111111111118 | (29360128 & i3111111111111119) | (i3111111111111119 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 9) & 7168) | ((i25 << 3) & 112) | 392 | ((i25 << 6) & 57344), 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            modifier5 = modifier4;
            paddingValues4 = paddingValues3;
            pageSize3 = pageSize2;
            i29 = i27;
            f4 = f3;
            vertical2 = centerVertically;
            snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
            z6 = z5;
            function3 = function2;
            z7 = z4;
            nestedScrollConnection3 = nestedScrollConnection2;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i2 & 1) != 0) {
                if (i30 != 0) {
                    modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                } else {
                    paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                }
                if (i8 != 0) {
                    pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                } else {
                    pageSize2 = pageSize;
                }
                if (i10 != 0) {
                    i27 = 0;
                } else {
                    i27 = i;
                }
                if (i12 != 0) {
                    fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                } else {
                    fM5795constructorimpl = f2;
                }
                if (i14 != 0) {
                    centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                }
                if ((i4 & 128) != 0) {
                    snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                    i19 &= -29360129;
                } else {
                    snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                }
                if (i16 != 0) {
                    z3 = true;
                } else {
                    z3 = z;
                }
                if (i18 == 0) {
                }
                if (i21 != 0) {
                    function2 = null;
                } else {
                    function2 = function1;
                }
                if (i24 != 0) {
                    composerStartRestartGroup.startReplaceableGroup(1157296644);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(pagerState);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    i25 &= -113;
                    nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                } else {
                    nestedScrollConnection2 = nestedScrollConnection;
                    i25 = i25;
                }
                f3 = fM5795constructorimpl;
                paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                modifier4 = modifier3;
                int i31111111111111110 = i19;
                z5 = z3;
                i28 = i31111111111111110;
            } else {
                if (i30 != 0) {
                    modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                } else {
                    paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                }
                if (i8 != 0) {
                    pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                } else {
                    pageSize2 = pageSize;
                }
                if (i10 != 0) {
                    i27 = 0;
                } else {
                    i27 = i;
                }
                if (i12 != 0) {
                    fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                } else {
                    fM5795constructorimpl = f2;
                }
                if (i14 != 0) {
                    centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
                }
                if ((i4 & 128) != 0) {
                    snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                    i19 &= -29360129;
                } else {
                    snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                }
                if (i16 != 0) {
                    z3 = true;
                } else {
                    z3 = z;
                }
                if (i18 == 0) {
                }
                if (i21 != 0) {
                    function2 = null;
                } else {
                    function2 = function1;
                }
                if (i24 != 0) {
                    composerStartRestartGroup.startReplaceableGroup(1157296644);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(pagerState);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Horizontal);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    i25 &= -113;
                    nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                } else {
                    nestedScrollConnection2 = nestedScrollConnection;
                    i25 = i25;
                }
                f3 = fM5795constructorimpl;
                paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                modifier4 = modifier3;
                int i31111111111111111 = i19;
                z5 = z3;
                i28 = i31111111111111111;
            }
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1491175841, i28, i25, "androidx.compose.foundation.pager.HorizontalPager (Pager.kt:124)");
            }
            composer2 = composerStartRestartGroup;
            int i31111111111111112 = i28 >> 6;
            int i31111111111111113 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i31111111111111112 & 458752) | (i31111111111111112 & 3670016);
            int i31111111111111114 = i28 << 9;
            androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Horizontal, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally(), centerVertically, function4, composer2, i31111111111111113 | (29360128 & i31111111111111114) | (i31111111111111114 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 9) & 7168) | ((i25 << 3) & 112) | 392 | ((i25 << 6) & 57344), 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            modifier5 = modifier4;
            paddingValues4 = paddingValues3;
            pageSize3 = pageSize2;
            i29 = i27;
            f4 = f3;
            vertical2 = centerVertically;
            snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
            z6 = z5;
            function3 = function2;
            z7 = z4;
            nestedScrollConnection3 = nestedScrollConnection2;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.pager.PagerKt$HorizontalPager$2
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

                public final void invoke(androidx.compose.runtime.Composer composer3, int i31111111111111115) {
                    androidx.compose.foundation.pager.PagerKt.m853HorizontalPagerxYaah8o(pagerState, modifier5, paddingValues4, pageSize3, i29, f4, vertical2, snapFlingBehavior2, z6, z7, function3, nestedScrollConnection3, function4, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i3), i4);
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0128  */
    /* JADX WARN: Code duplicated, block: B:101:0x0133  */
    /* JADX WARN: Code duplicated, block: B:103:0x0139  */
    /* JADX WARN: Code duplicated, block: B:105:0x0143  */
    /* JADX WARN: Code duplicated, block: B:106:0x0146  */
    /* JADX WARN: Code duplicated, block: B:108:0x014b  */
    /* JADX WARN: Code duplicated, block: B:112:0x0155  */
    /* JADX WARN: Code duplicated, block: B:113:0x015a  */
    /* JADX WARN: Code duplicated, block: B:115:0x0160  */
    /* JADX WARN: Code duplicated, block: B:117:0x0166  */
    /* JADX WARN: Code duplicated, block: B:118:0x0169  */
    /* JADX WARN: Code duplicated, block: B:120:0x016e  */
    /* JADX WARN: Code duplicated, block: B:123:0x0174  */
    /* JADX WARN: Code duplicated, block: B:126:0x017e  */
    /* JADX WARN: Code duplicated, block: B:127:0x0181  */
    /* JADX WARN: Code duplicated, block: B:129:0x0185  */
    /* JADX WARN: Code duplicated, block: B:131:0x018d  */
    /* JADX WARN: Code duplicated, block: B:132:0x0190  */
    /* JADX WARN: Code duplicated, block: B:134:0x0195  */
    /* JADX WARN: Code duplicated, block: B:137:0x019b  */
    /* JADX WARN: Code duplicated, block: B:145:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:147:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:156:0x0203 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:157:0x0205  */
    /* JADX WARN: Code duplicated, block: B:158:0x020c  */
    /* JADX WARN: Code duplicated, block: B:161:0x0211  */
    /* JADX WARN: Code duplicated, block: B:162:0x021d  */
    /* JADX WARN: Code duplicated, block: B:164:0x0221  */
    /* JADX WARN: Code duplicated, block: B:165:0x0228  */
    /* JADX WARN: Code duplicated, block: B:167:0x022c  */
    /* JADX WARN: Code duplicated, block: B:168:0x022f  */
    /* JADX WARN: Code duplicated, block: B:170:0x0233  */
    /* JADX WARN: Code duplicated, block: B:171:0x023b  */
    /* JADX WARN: Code duplicated, block: B:173:0x023f  */
    /* JADX WARN: Code duplicated, block: B:176:0x024a  */
    /* JADX WARN: Code duplicated, block: B:177:0x0273  */
    /* JADX WARN: Code duplicated, block: B:179:0x027d  */
    /* JADX WARN: Code duplicated, block: B:180:0x027f  */
    /* JADX WARN: Code duplicated, block: B:183:0x0284  */
    /* JADX WARN: Code duplicated, block: B:185:0x0288  */
    /* JADX WARN: Code duplicated, block: B:186:0x028a  */
    /* JADX WARN: Code duplicated, block: B:188:0x028e  */
    /* JADX WARN: Code duplicated, block: B:190:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:192:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:194:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:198:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:201:0x0361  */
    /* JADX WARN: Code duplicated, block: B:205:0x0380  */
    /* JADX WARN: Code duplicated, block: B:207:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0050  */
    /* JADX WARN: Code duplicated, block: B:29:0x0054  */
    /* JADX WARN: Code duplicated, block: B:31:0x005c  */
    /* JADX WARN: Code duplicated, block: B:32:0x005f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0069  */
    /* JADX WARN: Code duplicated, block: B:38:0x006c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0070  */
    /* JADX WARN: Code duplicated, block: B:42:0x0078  */
    /* JADX WARN: Code duplicated, block: B:43:0x007b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0089  */
    /* JADX WARN: Code duplicated, block: B:49:0x008e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0094  */
    /* JADX WARN: Code duplicated, block: B:53:0x009a  */
    /* JADX WARN: Code duplicated, block: B:54:0x009d  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00da  */
    /* JADX WARN: Code duplicated, block: B:74:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:80:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:86:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:89:0x0103  */
    /* JADX WARN: Code duplicated, block: B:90:0x0108  */
    /* JADX WARN: Code duplicated, block: B:92:0x010e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0118  */
    /* JADX WARN: Code duplicated, block: B:95:0x011b  */
    /* JADX INFO: renamed from: VerticalPager-xYaah8o, reason: not valid java name */
    public static final void m854VerticalPagerxYaah8o(final androidx.compose.foundation.pager.PagerState pagerState, androidx.compose.ui.Modifier modifier, androidx.compose.foundation.layout.PaddingValues paddingValues, androidx.compose.foundation.pager.PageSize pageSize, int i, float f, androidx.compose.ui.Alignment.Horizontal horizontal, androidx.compose.foundation.gestures.snapping.SnapFlingBehavior snapFlingBehavior, boolean z, boolean z2, kotlin.jvm.functions.Function1<? super java.lang.Integer, ? extends java.lang.Object> function1, androidx.compose.ui.input.nestedscroll.NestedScrollConnection nestedScrollConnection, final kotlin.jvm.functions.Function4<? super androidx.compose.foundation.pager.PagerScope, ? super java.lang.Integer, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function4, androidx.compose.runtime.Composer composer, final int i2, final int i3, final int i4) {
        int i5;
        androidx.compose.ui.Modifier modifier2;
        int i6;
        androidx.compose.foundation.layout.PaddingValues paddingValues2;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        float f2;
        int i13;
        int i14;
        androidx.compose.ui.Alignment.Horizontal centerHorizontally;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        androidx.compose.ui.Modifier modifier3;
        androidx.compose.foundation.layout.PaddingValues paddingValuesM619PaddingValues0680j_4;
        androidx.compose.foundation.pager.PageSize pageSize2;
        int i27;
        float fM5795constructorimpl;
        androidx.compose.foundation.gestures.snapping.SnapFlingBehavior snapFlingBehaviorFlingBehavior;
        boolean z3;
        boolean z4;
        kotlin.jvm.functions.Function1<? super java.lang.Integer, ? extends java.lang.Object> function2;
        androidx.compose.ui.input.nestedscroll.NestedScrollConnection nestedScrollConnection2;
        float f3;
        androidx.compose.foundation.layout.PaddingValues paddingValues3;
        androidx.compose.ui.Modifier modifier4;
        boolean z5;
        int i28;
        boolean zChanged;
        java.lang.Object objRememberedValue;
        androidx.compose.runtime.Composer composer2;
        final androidx.compose.ui.Modifier modifier5;
        final androidx.compose.foundation.layout.PaddingValues paddingValues4;
        final androidx.compose.foundation.pager.PageSize pageSize3;
        final int i29;
        final float f4;
        final androidx.compose.ui.Alignment.Horizontal horizontal2;
        final androidx.compose.foundation.gestures.snapping.SnapFlingBehavior snapFlingBehavior2;
        final boolean z6;
        final kotlin.jvm.functions.Function1<? super java.lang.Integer, ? extends java.lang.Object> function3;
        final boolean z7;
        final androidx.compose.ui.input.nestedscroll.NestedScrollConnection nestedScrollConnection3;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(-1457068767);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(VerticalPager)P(11,5,1,8!1,9:c#ui.unit.Dp,3!1,12,10!1,7)196@10975L28,200@11177L101,205@11348L618:Pager.kt#g6yjnt");
        if ((i4 & 1) != 0) {
            i5 = i2 | 6;
        } else if ((i2 & 14) == 0) {
            i5 = (composerStartRestartGroup.changed(pagerState) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        int i30 = i4 & 2;
        if (i30 == 0) {
            if ((i2 & 112) == 0) {
                modifier2 = modifier;
                i5 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            i6 = i4 & 4;
            if (i6 != 0) {
                if ((i2 & 896) == 0) {
                    paddingValues2 = paddingValues;
                    if (composerStartRestartGroup.changed(paddingValues2)) {
                        i7 = 256;
                    } else {
                        i7 = 128;
                    }
                    i5 |= i7;
                }
                i8 = i4 & 8;
                if (i8 != 0) {
                    if ((i2 & 7168) == 0) {
                        if (composerStartRestartGroup.changed(pageSize)) {
                            i9 = 2048;
                        } else {
                            i9 = 1024;
                        }
                        i5 |= i9;
                    }
                    i10 = i4 & 16;
                    if (i10 != 0) {
                        i5 |= 24576;
                    } else if ((i2 & 57344) == 0) {
                        if (composerStartRestartGroup.changed(i)) {
                            i11 = 16384;
                        } else {
                            i11 = 8192;
                        }
                        i5 |= i11;
                    }
                    i12 = i4 & 32;
                    if (i12 != 0) {
                        i5 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                        f2 = f;
                    } else {
                        f2 = f;
                        if ((i2 & 458752) == 0) {
                            if (composerStartRestartGroup.changed(f2)) {
                                i13 = 131072;
                            } else {
                                i13 = 65536;
                            }
                            i5 |= i13;
                        }
                    }
                    i14 = i4 & 64;
                    if (i14 != 0) {
                        i5 |= 1572864;
                        centerHorizontally = horizontal;
                    } else {
                        centerHorizontally = horizontal;
                        if ((i2 & 3670016) == 0) {
                            if (composerStartRestartGroup.changed(centerHorizontally)) {
                                i15 = 1048576;
                            } else {
                                i15 = 524288;
                            }
                            i5 |= i15;
                        }
                    }
                    if ((i2 & 29360128) != 0) {
                        i5 |= ((i4 & 128) == 0 || !composerStartRestartGroup.changed(snapFlingBehavior)) ? 4194304 : 8388608;
                    }
                    i16 = i4 & 256;
                    if (i16 != 0) {
                        if ((i2 & 234881024) == 0) {
                            if (composerStartRestartGroup.changed(z)) {
                                i17 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                            } else {
                                i17 = 33554432;
                            }
                            i5 |= i17;
                        }
                        i18 = i4 & 512;
                        if (i18 != 0) {
                            i19 = i5 | 805306368;
                            i18 = i18;
                        } else {
                            if ((i2 & 1879048192) != 0) {
                                if (composerStartRestartGroup.changed(z2)) {
                                    i20 = 536870912;
                                } else {
                                    i20 = 268435456;
                                }
                                i5 |= i20;
                            }
                            i19 = i5;
                        }
                        i21 = i4 & 1024;
                        if (i21 != 0) {
                            i22 = i3 | 6;
                        } else if ((i3 & 14) == 0) {
                            if (composerStartRestartGroup.changedInstance(function1)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i3 | i23;
                        } else {
                            i22 = i3;
                        }
                        i24 = i4 & 2048;
                        if (i24 != 0) {
                            i22 |= 16;
                        }
                        i25 = i22;
                        if ((i4 & 4096) != 0) {
                            i25 |= 384;
                        } else if ((i3 & 896) != 0) {
                            if (composerStartRestartGroup.changedInstance(function4)) {
                                i26 = 256;
                            } else {
                                i26 = 128;
                            }
                            i25 |= i26;
                        }
                        if (i24 == 2048 || (i19 & 1533916891) != 306783378 || (i25 & 731) != 146 || !composerStartRestartGroup.getSkipping()) {
                            composerStartRestartGroup.startDefaults();
                            if ((i2 & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                if (i30 != 0) {
                                    modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                                } else {
                                    modifier3 = modifier2;
                                }
                                if (i6 != 0) {
                                    paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                                } else {
                                    paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                                }
                                if (i8 != 0) {
                                    pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                                } else {
                                    pageSize2 = pageSize;
                                }
                                if (i10 != 0) {
                                    i27 = 0;
                                } else {
                                    i27 = i;
                                }
                                if (i12 != 0) {
                                    fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                                } else {
                                    fM5795constructorimpl = f2;
                                }
                                if (i14 != 0) {
                                    centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                                }
                                if ((i4 & 128) != 0) {
                                    snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                                    i19 &= -29360129;
                                } else {
                                    snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                                }
                                if (i16 != 0) {
                                    z3 = true;
                                } else {
                                    z3 = z;
                                }
                                z4 = i18 == 0 ? z2 : false;
                                if (i21 != 0) {
                                    function2 = null;
                                } else {
                                    function2 = function1;
                                }
                                if (i24 != 0) {
                                    composerStartRestartGroup.startReplaceableGroup(1157296644);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                                    zChanged = composerStartRestartGroup.changed(pagerState);
                                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                                    if (!zChanged || objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                    }
                                    composerStartRestartGroup.endReplaceableGroup();
                                    i25 &= -113;
                                    nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                                } else {
                                    nestedScrollConnection2 = nestedScrollConnection;
                                    i25 = i25;
                                }
                                f3 = fM5795constructorimpl;
                                paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                                modifier4 = modifier3;
                                int i31 = i19;
                                z5 = z3;
                                i28 = i31;
                            } else {
                                composerStartRestartGroup.skipToGroupEnd();
                                if ((i4 & 128) != 0) {
                                    i19 &= -29360129;
                                }
                                if (i24 != 0) {
                                    i25 &= -113;
                                }
                                pageSize2 = pageSize;
                                i27 = i;
                                snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                                z4 = z2;
                                function2 = function1;
                                nestedScrollConnection2 = nestedScrollConnection;
                                modifier4 = modifier2;
                                f3 = f2;
                                paddingValues3 = paddingValues2;
                                centerHorizontally = centerHorizontally;
                                i28 = i19;
                                z5 = z;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-1457068767, i28, i25, "androidx.compose.foundation.pager.VerticalPager (Pager.kt:204)");
                            }
                            composer2 = composerStartRestartGroup;
                            int i32 = i28 >> 6;
                            int i33 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i32 & 458752) | (i32 & 3670016);
                            int i34 = i28 << 9;
                            androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Vertical, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, centerHorizontally, androidx.compose.ui.Alignment.INSTANCE.getCenterVertically(), function4, composer2, i33 | (29360128 & i34) | (i34 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 12) & 896) | ((i25 << 3) & 112) | 3080 | ((i25 << 6) & 57344), 0);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                            modifier5 = modifier4;
                            paddingValues4 = paddingValues3;
                            pageSize3 = pageSize2;
                            i29 = i27;
                            f4 = f3;
                            horizontal2 = centerHorizontally;
                            snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                            z6 = z5;
                            function3 = function2;
                            z7 = z4;
                            nestedScrollConnection3 = nestedScrollConnection2;
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            i29 = i;
                            z6 = z;
                            function3 = function1;
                            nestedScrollConnection3 = nestedScrollConnection;
                            modifier5 = modifier2;
                            f4 = f2;
                            paddingValues4 = paddingValues2;
                            horizontal2 = centerHorizontally;
                            composer2 = composerStartRestartGroup;
                            pageSize3 = pageSize;
                            snapFlingBehavior2 = snapFlingBehavior;
                            z7 = z2;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.pager.PagerKt$VerticalPager$2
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

                                public final void invoke(androidx.compose.runtime.Composer composer3, int i35) {
                                    androidx.compose.foundation.pager.PagerKt.m854VerticalPagerxYaah8o(pagerState, modifier5, paddingValues4, pageSize3, i29, f4, horizontal2, snapFlingBehavior2, z6, z7, function3, nestedScrollConnection3, function4, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i3), i4);
                                }
                            });
                        }
                    }
                    i5 |= 100663296;
                    i18 = i4 & 512;
                    if (i18 != 0) {
                        i19 = i5 | 805306368;
                        i18 = i18;
                    } else {
                        if ((i2 & 1879048192) != 0) {
                            if (composerStartRestartGroup.changed(z2)) {
                                i20 = 536870912;
                            } else {
                                i20 = 268435456;
                            }
                            i5 |= i20;
                        }
                        i19 = i5;
                    }
                    i21 = i4 & 1024;
                    if (i21 != 0) {
                        i22 = i3 | 6;
                    } else if ((i3 & 14) == 0) {
                        if (composerStartRestartGroup.changedInstance(function1)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i3 | i23;
                    } else {
                        i22 = i3;
                    }
                    i24 = i4 & 2048;
                    if (i24 != 0) {
                        i22 |= 16;
                    }
                    i25 = i22;
                    if ((i4 & 4096) != 0) {
                        i25 |= 384;
                    } else if ((i3 & 896) != 0) {
                        if (composerStartRestartGroup.changedInstance(function4)) {
                            i26 = 256;
                        } else {
                            i26 = 128;
                        }
                        i25 |= i26;
                    }
                    if (i24 == 2048) {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i30 != 0) {
                                modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i8 != 0) {
                                pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                            } else {
                                pageSize2 = pageSize;
                            }
                            if (i10 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i;
                            }
                            if (i12 != 0) {
                                fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                            } else {
                                fM5795constructorimpl = f2;
                            }
                            if (i14 != 0) {
                                centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                            }
                            if ((i4 & 128) != 0) {
                                snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                                i19 &= -29360129;
                            } else {
                                snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                            }
                            if (i16 != 0) {
                                z3 = true;
                            } else {
                                z3 = z;
                            }
                            if (i18 == 0) {
                            }
                            if (i21 != 0) {
                                function2 = null;
                            } else {
                                function2 = function1;
                            }
                            if (i24 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1157296644);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                                zChanged = composerStartRestartGroup.changed(pagerState);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged) {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                } else {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                i25 &= -113;
                                nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                            } else {
                                nestedScrollConnection2 = nestedScrollConnection;
                                i25 = i25;
                            }
                            f3 = fM5795constructorimpl;
                            paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                            modifier4 = modifier3;
                            int i35 = i19;
                            z5 = z3;
                            i28 = i35;
                        } else {
                            if (i30 != 0) {
                                modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i8 != 0) {
                                pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                            } else {
                                pageSize2 = pageSize;
                            }
                            if (i10 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i;
                            }
                            if (i12 != 0) {
                                fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                            } else {
                                fM5795constructorimpl = f2;
                            }
                            if (i14 != 0) {
                                centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                            }
                            if ((i4 & 128) != 0) {
                                snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                                i19 &= -29360129;
                            } else {
                                snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                            }
                            if (i16 != 0) {
                                z3 = true;
                            } else {
                                z3 = z;
                            }
                            if (i18 == 0) {
                            }
                            if (i21 != 0) {
                                function2 = null;
                            } else {
                                function2 = function1;
                            }
                            if (i24 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1157296644);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                                zChanged = composerStartRestartGroup.changed(pagerState);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged) {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                } else {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                i25 &= -113;
                                nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                            } else {
                                nestedScrollConnection2 = nestedScrollConnection;
                                i25 = i25;
                            }
                            f3 = fM5795constructorimpl;
                            paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                            modifier4 = modifier3;
                            int i36 = i19;
                            z5 = z3;
                            i28 = i36;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-1457068767, i28, i25, "androidx.compose.foundation.pager.VerticalPager (Pager.kt:204)");
                        }
                        composer2 = composerStartRestartGroup;
                        int i37 = i28 >> 6;
                        int i38 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i37 & 458752) | (i37 & 3670016);
                        int i39 = i28 << 9;
                        androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Vertical, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, centerHorizontally, androidx.compose.ui.Alignment.INSTANCE.getCenterVertically(), function4, composer2, i38 | (29360128 & i39) | (i39 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 12) & 896) | ((i25 << 3) & 112) | 3080 | ((i25 << 6) & 57344), 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        modifier5 = modifier4;
                        paddingValues4 = paddingValues3;
                        pageSize3 = pageSize2;
                        i29 = i27;
                        f4 = f3;
                        horizontal2 = centerHorizontally;
                        snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                        z6 = z5;
                        function3 = function2;
                        z7 = z4;
                        nestedScrollConnection3 = nestedScrollConnection2;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i30 != 0) {
                                modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i8 != 0) {
                                pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                            } else {
                                pageSize2 = pageSize;
                            }
                            if (i10 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i;
                            }
                            if (i12 != 0) {
                                fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                            } else {
                                fM5795constructorimpl = f2;
                            }
                            if (i14 != 0) {
                                centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                            }
                            if ((i4 & 128) != 0) {
                                snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                                i19 &= -29360129;
                            } else {
                                snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                            }
                            if (i16 != 0) {
                                z3 = true;
                            } else {
                                z3 = z;
                            }
                            if (i18 == 0) {
                            }
                            if (i21 != 0) {
                                function2 = null;
                            } else {
                                function2 = function1;
                            }
                            if (i24 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1157296644);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                                zChanged = composerStartRestartGroup.changed(pagerState);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged) {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                } else {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                i25 &= -113;
                                nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                            } else {
                                nestedScrollConnection2 = nestedScrollConnection;
                                i25 = i25;
                            }
                            f3 = fM5795constructorimpl;
                            paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                            modifier4 = modifier3;
                            int i310 = i19;
                            z5 = z3;
                            i28 = i310;
                        } else {
                            if (i30 != 0) {
                                modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i8 != 0) {
                                pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                            } else {
                                pageSize2 = pageSize;
                            }
                            if (i10 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i;
                            }
                            if (i12 != 0) {
                                fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                            } else {
                                fM5795constructorimpl = f2;
                            }
                            if (i14 != 0) {
                                centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                            }
                            if ((i4 & 128) != 0) {
                                snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                                i19 &= -29360129;
                            } else {
                                snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                            }
                            if (i16 != 0) {
                                z3 = true;
                            } else {
                                z3 = z;
                            }
                            if (i18 == 0) {
                            }
                            if (i21 != 0) {
                                function2 = null;
                            } else {
                                function2 = function1;
                            }
                            if (i24 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1157296644);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                                zChanged = composerStartRestartGroup.changed(pagerState);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged) {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                } else {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                i25 &= -113;
                                nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                            } else {
                                nestedScrollConnection2 = nestedScrollConnection;
                                i25 = i25;
                            }
                            f3 = fM5795constructorimpl;
                            paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                            modifier4 = modifier3;
                            int i311 = i19;
                            z5 = z3;
                            i28 = i311;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-1457068767, i28, i25, "androidx.compose.foundation.pager.VerticalPager (Pager.kt:204)");
                        }
                        composer2 = composerStartRestartGroup;
                        int i312 = i28 >> 6;
                        int i313 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i312 & 458752) | (i312 & 3670016);
                        int i314 = i28 << 9;
                        androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Vertical, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, centerHorizontally, androidx.compose.ui.Alignment.INSTANCE.getCenterVertically(), function4, composer2, i313 | (29360128 & i314) | (i314 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 12) & 896) | ((i25 << 3) & 112) | 3080 | ((i25 << 6) & 57344), 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        modifier5 = modifier4;
                        paddingValues4 = paddingValues3;
                        pageSize3 = pageSize2;
                        i29 = i27;
                        f4 = f3;
                        horizontal2 = centerHorizontally;
                        snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                        z6 = z5;
                        function3 = function2;
                        z7 = z4;
                        nestedScrollConnection3 = nestedScrollConnection2;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.pager.PagerKt$VerticalPager$2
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

                            public final void invoke(androidx.compose.runtime.Composer composer3, int i315) {
                                androidx.compose.foundation.pager.PagerKt.m854VerticalPagerxYaah8o(pagerState, modifier5, paddingValues4, pageSize3, i29, f4, horizontal2, snapFlingBehavior2, z6, z7, function3, nestedScrollConnection3, function4, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i3), i4);
                            }
                        });
                    }
                }
                i5 |= 3072;
                i10 = i4 & 16;
                if (i10 != 0) {
                    i5 |= 24576;
                } else if ((i2 & 57344) == 0) {
                    if (composerStartRestartGroup.changed(i)) {
                        i11 = 16384;
                    } else {
                        i11 = 8192;
                    }
                    i5 |= i11;
                }
                i12 = i4 & 32;
                if (i12 != 0) {
                    i5 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    f2 = f;
                } else {
                    f2 = f;
                    if ((i2 & 458752) == 0) {
                        if (composerStartRestartGroup.changed(f2)) {
                            i13 = 131072;
                        } else {
                            i13 = 65536;
                        }
                        i5 |= i13;
                    }
                }
                i14 = i4 & 64;
                if (i14 != 0) {
                    i5 |= 1572864;
                    centerHorizontally = horizontal;
                } else {
                    centerHorizontally = horizontal;
                    if ((i2 & 3670016) == 0) {
                        if (composerStartRestartGroup.changed(centerHorizontally)) {
                            i15 = 1048576;
                        } else {
                            i15 = 524288;
                        }
                        i5 |= i15;
                    }
                }
                if ((i2 & 29360128) != 0) {
                    i5 |= ((i4 & 128) == 0 || !composerStartRestartGroup.changed(snapFlingBehavior)) ? 4194304 : 8388608;
                }
                i16 = i4 & 256;
                if (i16 != 0) {
                    if ((i2 & 234881024) == 0) {
                        if (composerStartRestartGroup.changed(z)) {
                            i17 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                        } else {
                            i17 = 33554432;
                        }
                        i5 |= i17;
                    }
                    i18 = i4 & 512;
                    if (i18 != 0) {
                        i19 = i5 | 805306368;
                        i18 = i18;
                    } else {
                        if ((i2 & 1879048192) != 0) {
                            if (composerStartRestartGroup.changed(z2)) {
                                i20 = 536870912;
                            } else {
                                i20 = 268435456;
                            }
                            i5 |= i20;
                        }
                        i19 = i5;
                    }
                    i21 = i4 & 1024;
                    if (i21 != 0) {
                        i22 = i3 | 6;
                    } else if ((i3 & 14) == 0) {
                        if (composerStartRestartGroup.changedInstance(function1)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i3 | i23;
                    } else {
                        i22 = i3;
                    }
                    i24 = i4 & 2048;
                    if (i24 != 0) {
                        i22 |= 16;
                    }
                    i25 = i22;
                    if ((i4 & 4096) != 0) {
                        i25 |= 384;
                    } else if ((i3 & 896) != 0) {
                        if (composerStartRestartGroup.changedInstance(function4)) {
                            i26 = 256;
                        } else {
                            i26 = 128;
                        }
                        i25 |= i26;
                    }
                    if (i24 == 2048) {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i30 != 0) {
                                modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i8 != 0) {
                                pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                            } else {
                                pageSize2 = pageSize;
                            }
                            if (i10 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i;
                            }
                            if (i12 != 0) {
                                fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                            } else {
                                fM5795constructorimpl = f2;
                            }
                            if (i14 != 0) {
                                centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                            }
                            if ((i4 & 128) != 0) {
                                snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                                i19 &= -29360129;
                            } else {
                                snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                            }
                            if (i16 != 0) {
                                z3 = true;
                            } else {
                                z3 = z;
                            }
                            if (i18 == 0) {
                            }
                            if (i21 != 0) {
                                function2 = null;
                            } else {
                                function2 = function1;
                            }
                            if (i24 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1157296644);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                                zChanged = composerStartRestartGroup.changed(pagerState);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged) {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                } else {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                i25 &= -113;
                                nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                            } else {
                                nestedScrollConnection2 = nestedScrollConnection;
                                i25 = i25;
                            }
                            f3 = fM5795constructorimpl;
                            paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                            modifier4 = modifier3;
                            int i315 = i19;
                            z5 = z3;
                            i28 = i315;
                        } else {
                            if (i30 != 0) {
                                modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i8 != 0) {
                                pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                            } else {
                                pageSize2 = pageSize;
                            }
                            if (i10 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i;
                            }
                            if (i12 != 0) {
                                fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                            } else {
                                fM5795constructorimpl = f2;
                            }
                            if (i14 != 0) {
                                centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                            }
                            if ((i4 & 128) != 0) {
                                snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                                i19 &= -29360129;
                            } else {
                                snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                            }
                            if (i16 != 0) {
                                z3 = true;
                            } else {
                                z3 = z;
                            }
                            if (i18 == 0) {
                            }
                            if (i21 != 0) {
                                function2 = null;
                            } else {
                                function2 = function1;
                            }
                            if (i24 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1157296644);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                                zChanged = composerStartRestartGroup.changed(pagerState);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged) {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                } else {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                i25 &= -113;
                                nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                            } else {
                                nestedScrollConnection2 = nestedScrollConnection;
                                i25 = i25;
                            }
                            f3 = fM5795constructorimpl;
                            paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                            modifier4 = modifier3;
                            int i316 = i19;
                            z5 = z3;
                            i28 = i316;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-1457068767, i28, i25, "androidx.compose.foundation.pager.VerticalPager (Pager.kt:204)");
                        }
                        composer2 = composerStartRestartGroup;
                        int i317 = i28 >> 6;
                        int i318 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i317 & 458752) | (i317 & 3670016);
                        int i319 = i28 << 9;
                        androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Vertical, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, centerHorizontally, androidx.compose.ui.Alignment.INSTANCE.getCenterVertically(), function4, composer2, i318 | (29360128 & i319) | (i319 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 12) & 896) | ((i25 << 3) & 112) | 3080 | ((i25 << 6) & 57344), 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        modifier5 = modifier4;
                        paddingValues4 = paddingValues3;
                        pageSize3 = pageSize2;
                        i29 = i27;
                        f4 = f3;
                        horizontal2 = centerHorizontally;
                        snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                        z6 = z5;
                        function3 = function2;
                        z7 = z4;
                        nestedScrollConnection3 = nestedScrollConnection2;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i30 != 0) {
                                modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i8 != 0) {
                                pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                            } else {
                                pageSize2 = pageSize;
                            }
                            if (i10 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i;
                            }
                            if (i12 != 0) {
                                fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                            } else {
                                fM5795constructorimpl = f2;
                            }
                            if (i14 != 0) {
                                centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                            }
                            if ((i4 & 128) != 0) {
                                snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                                i19 &= -29360129;
                            } else {
                                snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                            }
                            if (i16 != 0) {
                                z3 = true;
                            } else {
                                z3 = z;
                            }
                            if (i18 == 0) {
                            }
                            if (i21 != 0) {
                                function2 = null;
                            } else {
                                function2 = function1;
                            }
                            if (i24 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1157296644);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                                zChanged = composerStartRestartGroup.changed(pagerState);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged) {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                } else {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                i25 &= -113;
                                nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                            } else {
                                nestedScrollConnection2 = nestedScrollConnection;
                                i25 = i25;
                            }
                            f3 = fM5795constructorimpl;
                            paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                            modifier4 = modifier3;
                            int i3110 = i19;
                            z5 = z3;
                            i28 = i3110;
                        } else {
                            if (i30 != 0) {
                                modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i8 != 0) {
                                pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                            } else {
                                pageSize2 = pageSize;
                            }
                            if (i10 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i;
                            }
                            if (i12 != 0) {
                                fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                            } else {
                                fM5795constructorimpl = f2;
                            }
                            if (i14 != 0) {
                                centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                            }
                            if ((i4 & 128) != 0) {
                                snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                                i19 &= -29360129;
                            } else {
                                snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                            }
                            if (i16 != 0) {
                                z3 = true;
                            } else {
                                z3 = z;
                            }
                            if (i18 == 0) {
                            }
                            if (i21 != 0) {
                                function2 = null;
                            } else {
                                function2 = function1;
                            }
                            if (i24 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1157296644);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                                zChanged = composerStartRestartGroup.changed(pagerState);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged) {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                } else {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                i25 &= -113;
                                nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                            } else {
                                nestedScrollConnection2 = nestedScrollConnection;
                                i25 = i25;
                            }
                            f3 = fM5795constructorimpl;
                            paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                            modifier4 = modifier3;
                            int i3111 = i19;
                            z5 = z3;
                            i28 = i3111;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-1457068767, i28, i25, "androidx.compose.foundation.pager.VerticalPager (Pager.kt:204)");
                        }
                        composer2 = composerStartRestartGroup;
                        int i3112 = i28 >> 6;
                        int i3113 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i3112 & 458752) | (i3112 & 3670016);
                        int i3114 = i28 << 9;
                        androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Vertical, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, centerHorizontally, androidx.compose.ui.Alignment.INSTANCE.getCenterVertically(), function4, composer2, i3113 | (29360128 & i3114) | (i3114 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 12) & 896) | ((i25 << 3) & 112) | 3080 | ((i25 << 6) & 57344), 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        modifier5 = modifier4;
                        paddingValues4 = paddingValues3;
                        pageSize3 = pageSize2;
                        i29 = i27;
                        f4 = f3;
                        horizontal2 = centerHorizontally;
                        snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                        z6 = z5;
                        function3 = function2;
                        z7 = z4;
                        nestedScrollConnection3 = nestedScrollConnection2;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.pager.PagerKt$VerticalPager$2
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

                            public final void invoke(androidx.compose.runtime.Composer composer3, int i3115) {
                                androidx.compose.foundation.pager.PagerKt.m854VerticalPagerxYaah8o(pagerState, modifier5, paddingValues4, pageSize3, i29, f4, horizontal2, snapFlingBehavior2, z6, z7, function3, nestedScrollConnection3, function4, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i3), i4);
                            }
                        });
                    }
                }
                i5 |= 100663296;
                i18 = i4 & 512;
                if (i18 != 0) {
                    i19 = i5 | 805306368;
                    i18 = i18;
                } else {
                    if ((i2 & 1879048192) != 0) {
                        if (composerStartRestartGroup.changed(z2)) {
                            i20 = 536870912;
                        } else {
                            i20 = 268435456;
                        }
                        i5 |= i20;
                    }
                    i19 = i5;
                }
                i21 = i4 & 1024;
                if (i21 != 0) {
                    i22 = i3 | 6;
                } else if ((i3 & 14) == 0) {
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i3 | i23;
                } else {
                    i22 = i3;
                }
                i24 = i4 & 2048;
                if (i24 != 0) {
                    i22 |= 16;
                }
                i25 = i22;
                if ((i4 & 4096) != 0) {
                    i25 |= 384;
                } else if ((i3 & 896) != 0) {
                    if (composerStartRestartGroup.changedInstance(function4)) {
                        i26 = 256;
                    } else {
                        i26 = 128;
                    }
                    i25 |= i26;
                }
                if (i24 == 2048) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i30 != 0) {
                            modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i8 != 0) {
                            pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                        } else {
                            pageSize2 = pageSize;
                        }
                        if (i10 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i;
                        }
                        if (i12 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i14 != 0) {
                            centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                        }
                        if ((i4 & 128) != 0) {
                            snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                            i19 &= -29360129;
                        } else {
                            snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                        }
                        if (i16 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i18 == 0) {
                        }
                        if (i21 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i24 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(pagerState);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            i25 &= -113;
                            nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                        } else {
                            nestedScrollConnection2 = nestedScrollConnection;
                            i25 = i25;
                        }
                        f3 = fM5795constructorimpl;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        modifier4 = modifier3;
                        int i3115 = i19;
                        z5 = z3;
                        i28 = i3115;
                    } else {
                        if (i30 != 0) {
                            modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i8 != 0) {
                            pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                        } else {
                            pageSize2 = pageSize;
                        }
                        if (i10 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i;
                        }
                        if (i12 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i14 != 0) {
                            centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                        }
                        if ((i4 & 128) != 0) {
                            snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                            i19 &= -29360129;
                        } else {
                            snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                        }
                        if (i16 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i18 == 0) {
                        }
                        if (i21 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i24 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(pagerState);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            i25 &= -113;
                            nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                        } else {
                            nestedScrollConnection2 = nestedScrollConnection;
                            i25 = i25;
                        }
                        f3 = fM5795constructorimpl;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        modifier4 = modifier3;
                        int i3116 = i19;
                        z5 = z3;
                        i28 = i3116;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-1457068767, i28, i25, "androidx.compose.foundation.pager.VerticalPager (Pager.kt:204)");
                    }
                    composer2 = composerStartRestartGroup;
                    int i3117 = i28 >> 6;
                    int i3118 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i3117 & 458752) | (i3117 & 3670016);
                    int i3119 = i28 << 9;
                    androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Vertical, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, centerHorizontally, androidx.compose.ui.Alignment.INSTANCE.getCenterVertically(), function4, composer2, i3118 | (29360128 & i3119) | (i3119 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 12) & 896) | ((i25 << 3) & 112) | 3080 | ((i25 << 6) & 57344), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier5 = modifier4;
                    paddingValues4 = paddingValues3;
                    pageSize3 = pageSize2;
                    i29 = i27;
                    f4 = f3;
                    horizontal2 = centerHorizontally;
                    snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                    z6 = z5;
                    function3 = function2;
                    z7 = z4;
                    nestedScrollConnection3 = nestedScrollConnection2;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i30 != 0) {
                            modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i8 != 0) {
                            pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                        } else {
                            pageSize2 = pageSize;
                        }
                        if (i10 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i;
                        }
                        if (i12 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i14 != 0) {
                            centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                        }
                        if ((i4 & 128) != 0) {
                            snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                            i19 &= -29360129;
                        } else {
                            snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                        }
                        if (i16 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i18 == 0) {
                        }
                        if (i21 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i24 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(pagerState);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            i25 &= -113;
                            nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                        } else {
                            nestedScrollConnection2 = nestedScrollConnection;
                            i25 = i25;
                        }
                        f3 = fM5795constructorimpl;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        modifier4 = modifier3;
                        int i31110 = i19;
                        z5 = z3;
                        i28 = i31110;
                    } else {
                        if (i30 != 0) {
                            modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i8 != 0) {
                            pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                        } else {
                            pageSize2 = pageSize;
                        }
                        if (i10 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i;
                        }
                        if (i12 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i14 != 0) {
                            centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                        }
                        if ((i4 & 128) != 0) {
                            snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                            i19 &= -29360129;
                        } else {
                            snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                        }
                        if (i16 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i18 == 0) {
                        }
                        if (i21 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i24 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(pagerState);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            i25 &= -113;
                            nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                        } else {
                            nestedScrollConnection2 = nestedScrollConnection;
                            i25 = i25;
                        }
                        f3 = fM5795constructorimpl;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        modifier4 = modifier3;
                        int i31111 = i19;
                        z5 = z3;
                        i28 = i31111;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-1457068767, i28, i25, "androidx.compose.foundation.pager.VerticalPager (Pager.kt:204)");
                    }
                    composer2 = composerStartRestartGroup;
                    int i31112 = i28 >> 6;
                    int i31113 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i31112 & 458752) | (i31112 & 3670016);
                    int i31114 = i28 << 9;
                    androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Vertical, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, centerHorizontally, androidx.compose.ui.Alignment.INSTANCE.getCenterVertically(), function4, composer2, i31113 | (29360128 & i31114) | (i31114 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 12) & 896) | ((i25 << 3) & 112) | 3080 | ((i25 << 6) & 57344), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier5 = modifier4;
                    paddingValues4 = paddingValues3;
                    pageSize3 = pageSize2;
                    i29 = i27;
                    f4 = f3;
                    horizontal2 = centerHorizontally;
                    snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                    z6 = z5;
                    function3 = function2;
                    z7 = z4;
                    nestedScrollConnection3 = nestedScrollConnection2;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.pager.PagerKt$VerticalPager$2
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

                        public final void invoke(androidx.compose.runtime.Composer composer3, int i31115) {
                            androidx.compose.foundation.pager.PagerKt.m854VerticalPagerxYaah8o(pagerState, modifier5, paddingValues4, pageSize3, i29, f4, horizontal2, snapFlingBehavior2, z6, z7, function3, nestedScrollConnection3, function4, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i3), i4);
                        }
                    });
                }
            }
            i5 |= 384;
            paddingValues2 = paddingValues;
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i2 & 7168) == 0) {
                    if (composerStartRestartGroup.changed(pageSize)) {
                        i9 = 2048;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 16;
                if (i10 != 0) {
                    i5 |= 24576;
                } else if ((i2 & 57344) == 0) {
                    if (composerStartRestartGroup.changed(i)) {
                        i11 = 16384;
                    } else {
                        i11 = 8192;
                    }
                    i5 |= i11;
                }
                i12 = i4 & 32;
                if (i12 != 0) {
                    i5 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    f2 = f;
                } else {
                    f2 = f;
                    if ((i2 & 458752) == 0) {
                        if (composerStartRestartGroup.changed(f2)) {
                            i13 = 131072;
                        } else {
                            i13 = 65536;
                        }
                        i5 |= i13;
                    }
                }
                i14 = i4 & 64;
                if (i14 != 0) {
                    i5 |= 1572864;
                    centerHorizontally = horizontal;
                } else {
                    centerHorizontally = horizontal;
                    if ((i2 & 3670016) == 0) {
                        if (composerStartRestartGroup.changed(centerHorizontally)) {
                            i15 = 1048576;
                        } else {
                            i15 = 524288;
                        }
                        i5 |= i15;
                    }
                }
                if ((i2 & 29360128) != 0) {
                    i5 |= ((i4 & 128) == 0 || !composerStartRestartGroup.changed(snapFlingBehavior)) ? 4194304 : 8388608;
                }
                i16 = i4 & 256;
                if (i16 != 0) {
                    if ((i2 & 234881024) == 0) {
                        if (composerStartRestartGroup.changed(z)) {
                            i17 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                        } else {
                            i17 = 33554432;
                        }
                        i5 |= i17;
                    }
                    i18 = i4 & 512;
                    if (i18 != 0) {
                        i19 = i5 | 805306368;
                        i18 = i18;
                    } else {
                        if ((i2 & 1879048192) != 0) {
                            if (composerStartRestartGroup.changed(z2)) {
                                i20 = 536870912;
                            } else {
                                i20 = 268435456;
                            }
                            i5 |= i20;
                        }
                        i19 = i5;
                    }
                    i21 = i4 & 1024;
                    if (i21 != 0) {
                        i22 = i3 | 6;
                    } else if ((i3 & 14) == 0) {
                        if (composerStartRestartGroup.changedInstance(function1)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i3 | i23;
                    } else {
                        i22 = i3;
                    }
                    i24 = i4 & 2048;
                    if (i24 != 0) {
                        i22 |= 16;
                    }
                    i25 = i22;
                    if ((i4 & 4096) != 0) {
                        i25 |= 384;
                    } else if ((i3 & 896) != 0) {
                        if (composerStartRestartGroup.changedInstance(function4)) {
                            i26 = 256;
                        } else {
                            i26 = 128;
                        }
                        i25 |= i26;
                    }
                    if (i24 == 2048) {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i30 != 0) {
                                modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i8 != 0) {
                                pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                            } else {
                                pageSize2 = pageSize;
                            }
                            if (i10 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i;
                            }
                            if (i12 != 0) {
                                fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                            } else {
                                fM5795constructorimpl = f2;
                            }
                            if (i14 != 0) {
                                centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                            }
                            if ((i4 & 128) != 0) {
                                snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                                i19 &= -29360129;
                            } else {
                                snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                            }
                            if (i16 != 0) {
                                z3 = true;
                            } else {
                                z3 = z;
                            }
                            if (i18 == 0) {
                            }
                            if (i21 != 0) {
                                function2 = null;
                            } else {
                                function2 = function1;
                            }
                            if (i24 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1157296644);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                                zChanged = composerStartRestartGroup.changed(pagerState);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged) {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                } else {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                i25 &= -113;
                                nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                            } else {
                                nestedScrollConnection2 = nestedScrollConnection;
                                i25 = i25;
                            }
                            f3 = fM5795constructorimpl;
                            paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                            modifier4 = modifier3;
                            int i31115 = i19;
                            z5 = z3;
                            i28 = i31115;
                        } else {
                            if (i30 != 0) {
                                modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i8 != 0) {
                                pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                            } else {
                                pageSize2 = pageSize;
                            }
                            if (i10 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i;
                            }
                            if (i12 != 0) {
                                fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                            } else {
                                fM5795constructorimpl = f2;
                            }
                            if (i14 != 0) {
                                centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                            }
                            if ((i4 & 128) != 0) {
                                snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                                i19 &= -29360129;
                            } else {
                                snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                            }
                            if (i16 != 0) {
                                z3 = true;
                            } else {
                                z3 = z;
                            }
                            if (i18 == 0) {
                            }
                            if (i21 != 0) {
                                function2 = null;
                            } else {
                                function2 = function1;
                            }
                            if (i24 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1157296644);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                                zChanged = composerStartRestartGroup.changed(pagerState);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged) {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                } else {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                i25 &= -113;
                                nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                            } else {
                                nestedScrollConnection2 = nestedScrollConnection;
                                i25 = i25;
                            }
                            f3 = fM5795constructorimpl;
                            paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                            modifier4 = modifier3;
                            int i31116 = i19;
                            z5 = z3;
                            i28 = i31116;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-1457068767, i28, i25, "androidx.compose.foundation.pager.VerticalPager (Pager.kt:204)");
                        }
                        composer2 = composerStartRestartGroup;
                        int i31117 = i28 >> 6;
                        int i31118 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i31117 & 458752) | (i31117 & 3670016);
                        int i31119 = i28 << 9;
                        androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Vertical, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, centerHorizontally, androidx.compose.ui.Alignment.INSTANCE.getCenterVertically(), function4, composer2, i31118 | (29360128 & i31119) | (i31119 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 12) & 896) | ((i25 << 3) & 112) | 3080 | ((i25 << 6) & 57344), 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        modifier5 = modifier4;
                        paddingValues4 = paddingValues3;
                        pageSize3 = pageSize2;
                        i29 = i27;
                        f4 = f3;
                        horizontal2 = centerHorizontally;
                        snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                        z6 = z5;
                        function3 = function2;
                        z7 = z4;
                        nestedScrollConnection3 = nestedScrollConnection2;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i30 != 0) {
                                modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i8 != 0) {
                                pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                            } else {
                                pageSize2 = pageSize;
                            }
                            if (i10 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i;
                            }
                            if (i12 != 0) {
                                fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                            } else {
                                fM5795constructorimpl = f2;
                            }
                            if (i14 != 0) {
                                centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                            }
                            if ((i4 & 128) != 0) {
                                snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                                i19 &= -29360129;
                            } else {
                                snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                            }
                            if (i16 != 0) {
                                z3 = true;
                            } else {
                                z3 = z;
                            }
                            if (i18 == 0) {
                            }
                            if (i21 != 0) {
                                function2 = null;
                            } else {
                                function2 = function1;
                            }
                            if (i24 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1157296644);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                                zChanged = composerStartRestartGroup.changed(pagerState);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged) {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                } else {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                i25 &= -113;
                                nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                            } else {
                                nestedScrollConnection2 = nestedScrollConnection;
                                i25 = i25;
                            }
                            f3 = fM5795constructorimpl;
                            paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                            modifier4 = modifier3;
                            int i311110 = i19;
                            z5 = z3;
                            i28 = i311110;
                        } else {
                            if (i30 != 0) {
                                modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i8 != 0) {
                                pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                            } else {
                                pageSize2 = pageSize;
                            }
                            if (i10 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i;
                            }
                            if (i12 != 0) {
                                fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                            } else {
                                fM5795constructorimpl = f2;
                            }
                            if (i14 != 0) {
                                centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                            }
                            if ((i4 & 128) != 0) {
                                snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                                i19 &= -29360129;
                            } else {
                                snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                            }
                            if (i16 != 0) {
                                z3 = true;
                            } else {
                                z3 = z;
                            }
                            if (i18 == 0) {
                            }
                            if (i21 != 0) {
                                function2 = null;
                            } else {
                                function2 = function1;
                            }
                            if (i24 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1157296644);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                                zChanged = composerStartRestartGroup.changed(pagerState);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged) {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                } else {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                i25 &= -113;
                                nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                            } else {
                                nestedScrollConnection2 = nestedScrollConnection;
                                i25 = i25;
                            }
                            f3 = fM5795constructorimpl;
                            paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                            modifier4 = modifier3;
                            int i311111 = i19;
                            z5 = z3;
                            i28 = i311111;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-1457068767, i28, i25, "androidx.compose.foundation.pager.VerticalPager (Pager.kt:204)");
                        }
                        composer2 = composerStartRestartGroup;
                        int i311112 = i28 >> 6;
                        int i311113 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i311112 & 458752) | (i311112 & 3670016);
                        int i311114 = i28 << 9;
                        androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Vertical, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, centerHorizontally, androidx.compose.ui.Alignment.INSTANCE.getCenterVertically(), function4, composer2, i311113 | (29360128 & i311114) | (i311114 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 12) & 896) | ((i25 << 3) & 112) | 3080 | ((i25 << 6) & 57344), 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        modifier5 = modifier4;
                        paddingValues4 = paddingValues3;
                        pageSize3 = pageSize2;
                        i29 = i27;
                        f4 = f3;
                        horizontal2 = centerHorizontally;
                        snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                        z6 = z5;
                        function3 = function2;
                        z7 = z4;
                        nestedScrollConnection3 = nestedScrollConnection2;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.pager.PagerKt$VerticalPager$2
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

                            public final void invoke(androidx.compose.runtime.Composer composer3, int i311115) {
                                androidx.compose.foundation.pager.PagerKt.m854VerticalPagerxYaah8o(pagerState, modifier5, paddingValues4, pageSize3, i29, f4, horizontal2, snapFlingBehavior2, z6, z7, function3, nestedScrollConnection3, function4, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i3), i4);
                            }
                        });
                    }
                }
                i5 |= 100663296;
                i18 = i4 & 512;
                if (i18 != 0) {
                    i19 = i5 | 805306368;
                    i18 = i18;
                } else {
                    if ((i2 & 1879048192) != 0) {
                        if (composerStartRestartGroup.changed(z2)) {
                            i20 = 536870912;
                        } else {
                            i20 = 268435456;
                        }
                        i5 |= i20;
                    }
                    i19 = i5;
                }
                i21 = i4 & 1024;
                if (i21 != 0) {
                    i22 = i3 | 6;
                } else if ((i3 & 14) == 0) {
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i3 | i23;
                } else {
                    i22 = i3;
                }
                i24 = i4 & 2048;
                if (i24 != 0) {
                    i22 |= 16;
                }
                i25 = i22;
                if ((i4 & 4096) != 0) {
                    i25 |= 384;
                } else if ((i3 & 896) != 0) {
                    if (composerStartRestartGroup.changedInstance(function4)) {
                        i26 = 256;
                    } else {
                        i26 = 128;
                    }
                    i25 |= i26;
                }
                if (i24 == 2048) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i30 != 0) {
                            modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i8 != 0) {
                            pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                        } else {
                            pageSize2 = pageSize;
                        }
                        if (i10 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i;
                        }
                        if (i12 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i14 != 0) {
                            centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                        }
                        if ((i4 & 128) != 0) {
                            snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                            i19 &= -29360129;
                        } else {
                            snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                        }
                        if (i16 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i18 == 0) {
                        }
                        if (i21 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i24 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(pagerState);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            i25 &= -113;
                            nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                        } else {
                            nestedScrollConnection2 = nestedScrollConnection;
                            i25 = i25;
                        }
                        f3 = fM5795constructorimpl;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        modifier4 = modifier3;
                        int i311115 = i19;
                        z5 = z3;
                        i28 = i311115;
                    } else {
                        if (i30 != 0) {
                            modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i8 != 0) {
                            pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                        } else {
                            pageSize2 = pageSize;
                        }
                        if (i10 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i;
                        }
                        if (i12 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i14 != 0) {
                            centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                        }
                        if ((i4 & 128) != 0) {
                            snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                            i19 &= -29360129;
                        } else {
                            snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                        }
                        if (i16 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i18 == 0) {
                        }
                        if (i21 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i24 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(pagerState);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            i25 &= -113;
                            nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                        } else {
                            nestedScrollConnection2 = nestedScrollConnection;
                            i25 = i25;
                        }
                        f3 = fM5795constructorimpl;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        modifier4 = modifier3;
                        int i311116 = i19;
                        z5 = z3;
                        i28 = i311116;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-1457068767, i28, i25, "androidx.compose.foundation.pager.VerticalPager (Pager.kt:204)");
                    }
                    composer2 = composerStartRestartGroup;
                    int i311117 = i28 >> 6;
                    int i311118 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i311117 & 458752) | (i311117 & 3670016);
                    int i311119 = i28 << 9;
                    androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Vertical, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, centerHorizontally, androidx.compose.ui.Alignment.INSTANCE.getCenterVertically(), function4, composer2, i311118 | (29360128 & i311119) | (i311119 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 12) & 896) | ((i25 << 3) & 112) | 3080 | ((i25 << 6) & 57344), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier5 = modifier4;
                    paddingValues4 = paddingValues3;
                    pageSize3 = pageSize2;
                    i29 = i27;
                    f4 = f3;
                    horizontal2 = centerHorizontally;
                    snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                    z6 = z5;
                    function3 = function2;
                    z7 = z4;
                    nestedScrollConnection3 = nestedScrollConnection2;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i30 != 0) {
                            modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i8 != 0) {
                            pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                        } else {
                            pageSize2 = pageSize;
                        }
                        if (i10 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i;
                        }
                        if (i12 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i14 != 0) {
                            centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                        }
                        if ((i4 & 128) != 0) {
                            snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                            i19 &= -29360129;
                        } else {
                            snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                        }
                        if (i16 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i18 == 0) {
                        }
                        if (i21 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i24 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(pagerState);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            i25 &= -113;
                            nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                        } else {
                            nestedScrollConnection2 = nestedScrollConnection;
                            i25 = i25;
                        }
                        f3 = fM5795constructorimpl;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        modifier4 = modifier3;
                        int i3111110 = i19;
                        z5 = z3;
                        i28 = i3111110;
                    } else {
                        if (i30 != 0) {
                            modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i8 != 0) {
                            pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                        } else {
                            pageSize2 = pageSize;
                        }
                        if (i10 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i;
                        }
                        if (i12 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i14 != 0) {
                            centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                        }
                        if ((i4 & 128) != 0) {
                            snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                            i19 &= -29360129;
                        } else {
                            snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                        }
                        if (i16 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i18 == 0) {
                        }
                        if (i21 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i24 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(pagerState);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            i25 &= -113;
                            nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                        } else {
                            nestedScrollConnection2 = nestedScrollConnection;
                            i25 = i25;
                        }
                        f3 = fM5795constructorimpl;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        modifier4 = modifier3;
                        int i3111111 = i19;
                        z5 = z3;
                        i28 = i3111111;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-1457068767, i28, i25, "androidx.compose.foundation.pager.VerticalPager (Pager.kt:204)");
                    }
                    composer2 = composerStartRestartGroup;
                    int i3111112 = i28 >> 6;
                    int i3111113 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i3111112 & 458752) | (i3111112 & 3670016);
                    int i3111114 = i28 << 9;
                    androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Vertical, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, centerHorizontally, androidx.compose.ui.Alignment.INSTANCE.getCenterVertically(), function4, composer2, i3111113 | (29360128 & i3111114) | (i3111114 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 12) & 896) | ((i25 << 3) & 112) | 3080 | ((i25 << 6) & 57344), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier5 = modifier4;
                    paddingValues4 = paddingValues3;
                    pageSize3 = pageSize2;
                    i29 = i27;
                    f4 = f3;
                    horizontal2 = centerHorizontally;
                    snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                    z6 = z5;
                    function3 = function2;
                    z7 = z4;
                    nestedScrollConnection3 = nestedScrollConnection2;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.pager.PagerKt$VerticalPager$2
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

                        public final void invoke(androidx.compose.runtime.Composer composer3, int i3111115) {
                            androidx.compose.foundation.pager.PagerKt.m854VerticalPagerxYaah8o(pagerState, modifier5, paddingValues4, pageSize3, i29, f4, horizontal2, snapFlingBehavior2, z6, z7, function3, nestedScrollConnection3, function4, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i3), i4);
                        }
                    });
                }
            }
            i5 |= 3072;
            i10 = i4 & 16;
            if (i10 != 0) {
                i5 |= 24576;
            } else if ((i2 & 57344) == 0) {
                if (composerStartRestartGroup.changed(i)) {
                    i11 = 16384;
                } else {
                    i11 = 8192;
                }
                i5 |= i11;
            }
            i12 = i4 & 32;
            if (i12 != 0) {
                i5 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                f2 = f;
            } else {
                f2 = f;
                if ((i2 & 458752) == 0) {
                    if (composerStartRestartGroup.changed(f2)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i5 |= i13;
                }
            }
            i14 = i4 & 64;
            if (i14 != 0) {
                i5 |= 1572864;
                centerHorizontally = horizontal;
            } else {
                centerHorizontally = horizontal;
                if ((i2 & 3670016) == 0) {
                    if (composerStartRestartGroup.changed(centerHorizontally)) {
                        i15 = 1048576;
                    } else {
                        i15 = 524288;
                    }
                    i5 |= i15;
                }
            }
            if ((i2 & 29360128) != 0) {
                i5 |= ((i4 & 128) == 0 || !composerStartRestartGroup.changed(snapFlingBehavior)) ? 4194304 : 8388608;
            }
            i16 = i4 & 256;
            if (i16 != 0) {
                if ((i2 & 234881024) == 0) {
                    if (composerStartRestartGroup.changed(z)) {
                        i17 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                    } else {
                        i17 = 33554432;
                    }
                    i5 |= i17;
                }
                i18 = i4 & 512;
                if (i18 != 0) {
                    i19 = i5 | 805306368;
                    i18 = i18;
                } else {
                    if ((i2 & 1879048192) != 0) {
                        if (composerStartRestartGroup.changed(z2)) {
                            i20 = 536870912;
                        } else {
                            i20 = 268435456;
                        }
                        i5 |= i20;
                    }
                    i19 = i5;
                }
                i21 = i4 & 1024;
                if (i21 != 0) {
                    i22 = i3 | 6;
                } else if ((i3 & 14) == 0) {
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i3 | i23;
                } else {
                    i22 = i3;
                }
                i24 = i4 & 2048;
                if (i24 != 0) {
                    i22 |= 16;
                }
                i25 = i22;
                if ((i4 & 4096) != 0) {
                    i25 |= 384;
                } else if ((i3 & 896) != 0) {
                    if (composerStartRestartGroup.changedInstance(function4)) {
                        i26 = 256;
                    } else {
                        i26 = 128;
                    }
                    i25 |= i26;
                }
                if (i24 == 2048) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i30 != 0) {
                            modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i8 != 0) {
                            pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                        } else {
                            pageSize2 = pageSize;
                        }
                        if (i10 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i;
                        }
                        if (i12 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i14 != 0) {
                            centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                        }
                        if ((i4 & 128) != 0) {
                            snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                            i19 &= -29360129;
                        } else {
                            snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                        }
                        if (i16 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i18 == 0) {
                        }
                        if (i21 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i24 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(pagerState);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            i25 &= -113;
                            nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                        } else {
                            nestedScrollConnection2 = nestedScrollConnection;
                            i25 = i25;
                        }
                        f3 = fM5795constructorimpl;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        modifier4 = modifier3;
                        int i3111115 = i19;
                        z5 = z3;
                        i28 = i3111115;
                    } else {
                        if (i30 != 0) {
                            modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i8 != 0) {
                            pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                        } else {
                            pageSize2 = pageSize;
                        }
                        if (i10 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i;
                        }
                        if (i12 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i14 != 0) {
                            centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                        }
                        if ((i4 & 128) != 0) {
                            snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                            i19 &= -29360129;
                        } else {
                            snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                        }
                        if (i16 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i18 == 0) {
                        }
                        if (i21 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i24 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(pagerState);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            i25 &= -113;
                            nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                        } else {
                            nestedScrollConnection2 = nestedScrollConnection;
                            i25 = i25;
                        }
                        f3 = fM5795constructorimpl;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        modifier4 = modifier3;
                        int i3111116 = i19;
                        z5 = z3;
                        i28 = i3111116;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-1457068767, i28, i25, "androidx.compose.foundation.pager.VerticalPager (Pager.kt:204)");
                    }
                    composer2 = composerStartRestartGroup;
                    int i3111117 = i28 >> 6;
                    int i3111118 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i3111117 & 458752) | (i3111117 & 3670016);
                    int i3111119 = i28 << 9;
                    androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Vertical, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, centerHorizontally, androidx.compose.ui.Alignment.INSTANCE.getCenterVertically(), function4, composer2, i3111118 | (29360128 & i3111119) | (i3111119 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 12) & 896) | ((i25 << 3) & 112) | 3080 | ((i25 << 6) & 57344), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier5 = modifier4;
                    paddingValues4 = paddingValues3;
                    pageSize3 = pageSize2;
                    i29 = i27;
                    f4 = f3;
                    horizontal2 = centerHorizontally;
                    snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                    z6 = z5;
                    function3 = function2;
                    z7 = z4;
                    nestedScrollConnection3 = nestedScrollConnection2;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i30 != 0) {
                            modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i8 != 0) {
                            pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                        } else {
                            pageSize2 = pageSize;
                        }
                        if (i10 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i;
                        }
                        if (i12 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i14 != 0) {
                            centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                        }
                        if ((i4 & 128) != 0) {
                            snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                            i19 &= -29360129;
                        } else {
                            snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                        }
                        if (i16 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i18 == 0) {
                        }
                        if (i21 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i24 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(pagerState);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            i25 &= -113;
                            nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                        } else {
                            nestedScrollConnection2 = nestedScrollConnection;
                            i25 = i25;
                        }
                        f3 = fM5795constructorimpl;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        modifier4 = modifier3;
                        int i31111110 = i19;
                        z5 = z3;
                        i28 = i31111110;
                    } else {
                        if (i30 != 0) {
                            modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i8 != 0) {
                            pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                        } else {
                            pageSize2 = pageSize;
                        }
                        if (i10 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i;
                        }
                        if (i12 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i14 != 0) {
                            centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                        }
                        if ((i4 & 128) != 0) {
                            snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                            i19 &= -29360129;
                        } else {
                            snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                        }
                        if (i16 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i18 == 0) {
                        }
                        if (i21 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i24 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(pagerState);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            i25 &= -113;
                            nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                        } else {
                            nestedScrollConnection2 = nestedScrollConnection;
                            i25 = i25;
                        }
                        f3 = fM5795constructorimpl;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        modifier4 = modifier3;
                        int i31111111 = i19;
                        z5 = z3;
                        i28 = i31111111;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-1457068767, i28, i25, "androidx.compose.foundation.pager.VerticalPager (Pager.kt:204)");
                    }
                    composer2 = composerStartRestartGroup;
                    int i31111112 = i28 >> 6;
                    int i31111113 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i31111112 & 458752) | (i31111112 & 3670016);
                    int i31111114 = i28 << 9;
                    androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Vertical, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, centerHorizontally, androidx.compose.ui.Alignment.INSTANCE.getCenterVertically(), function4, composer2, i31111113 | (29360128 & i31111114) | (i31111114 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 12) & 896) | ((i25 << 3) & 112) | 3080 | ((i25 << 6) & 57344), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier5 = modifier4;
                    paddingValues4 = paddingValues3;
                    pageSize3 = pageSize2;
                    i29 = i27;
                    f4 = f3;
                    horizontal2 = centerHorizontally;
                    snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                    z6 = z5;
                    function3 = function2;
                    z7 = z4;
                    nestedScrollConnection3 = nestedScrollConnection2;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.pager.PagerKt$VerticalPager$2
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

                        public final void invoke(androidx.compose.runtime.Composer composer3, int i31111115) {
                            androidx.compose.foundation.pager.PagerKt.m854VerticalPagerxYaah8o(pagerState, modifier5, paddingValues4, pageSize3, i29, f4, horizontal2, snapFlingBehavior2, z6, z7, function3, nestedScrollConnection3, function4, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i3), i4);
                        }
                    });
                }
            }
            i5 |= 100663296;
            i18 = i4 & 512;
            if (i18 != 0) {
                i19 = i5 | 805306368;
                i18 = i18;
            } else {
                if ((i2 & 1879048192) != 0) {
                    if (composerStartRestartGroup.changed(z2)) {
                        i20 = 536870912;
                    } else {
                        i20 = 268435456;
                    }
                    i5 |= i20;
                }
                i19 = i5;
            }
            i21 = i4 & 1024;
            if (i21 != 0) {
                i22 = i3 | 6;
            } else if ((i3 & 14) == 0) {
                if (composerStartRestartGroup.changedInstance(function1)) {
                    i23 = 4;
                } else {
                    i23 = 2;
                }
                i22 = i3 | i23;
            } else {
                i22 = i3;
            }
            i24 = i4 & 2048;
            if (i24 != 0) {
                i22 |= 16;
            }
            i25 = i22;
            if ((i4 & 4096) != 0) {
                i25 |= 384;
            } else if ((i3 & 896) != 0) {
                if (composerStartRestartGroup.changedInstance(function4)) {
                    i26 = 256;
                } else {
                    i26 = 128;
                }
                i25 |= i26;
            }
            if (i24 == 2048) {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i30 != 0) {
                        modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i8 != 0) {
                        pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                    } else {
                        pageSize2 = pageSize;
                    }
                    if (i10 != 0) {
                        i27 = 0;
                    } else {
                        i27 = i;
                    }
                    if (i12 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f2;
                    }
                    if (i14 != 0) {
                        centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                    }
                    if ((i4 & 128) != 0) {
                        snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                        i19 &= -29360129;
                    } else {
                        snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                    }
                    if (i16 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i18 == 0) {
                    }
                    if (i21 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    if (i24 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1157296644);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(pagerState);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        i25 &= -113;
                        nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                    } else {
                        nestedScrollConnection2 = nestedScrollConnection;
                        i25 = i25;
                    }
                    f3 = fM5795constructorimpl;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    modifier4 = modifier3;
                    int i31111115 = i19;
                    z5 = z3;
                    i28 = i31111115;
                } else {
                    if (i30 != 0) {
                        modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i8 != 0) {
                        pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                    } else {
                        pageSize2 = pageSize;
                    }
                    if (i10 != 0) {
                        i27 = 0;
                    } else {
                        i27 = i;
                    }
                    if (i12 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f2;
                    }
                    if (i14 != 0) {
                        centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                    }
                    if ((i4 & 128) != 0) {
                        snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                        i19 &= -29360129;
                    } else {
                        snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                    }
                    if (i16 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i18 == 0) {
                    }
                    if (i21 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    if (i24 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1157296644);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(pagerState);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        i25 &= -113;
                        nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                    } else {
                        nestedScrollConnection2 = nestedScrollConnection;
                        i25 = i25;
                    }
                    f3 = fM5795constructorimpl;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    modifier4 = modifier3;
                    int i31111116 = i19;
                    z5 = z3;
                    i28 = i31111116;
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1457068767, i28, i25, "androidx.compose.foundation.pager.VerticalPager (Pager.kt:204)");
                }
                composer2 = composerStartRestartGroup;
                int i31111117 = i28 >> 6;
                int i31111118 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i31111117 & 458752) | (i31111117 & 3670016);
                int i31111119 = i28 << 9;
                androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Vertical, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, centerHorizontally, androidx.compose.ui.Alignment.INSTANCE.getCenterVertically(), function4, composer2, i31111118 | (29360128 & i31111119) | (i31111119 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 12) & 896) | ((i25 << 3) & 112) | 3080 | ((i25 << 6) & 57344), 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier5 = modifier4;
                paddingValues4 = paddingValues3;
                pageSize3 = pageSize2;
                i29 = i27;
                f4 = f3;
                horizontal2 = centerHorizontally;
                snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                z6 = z5;
                function3 = function2;
                z7 = z4;
                nestedScrollConnection3 = nestedScrollConnection2;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i30 != 0) {
                        modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i8 != 0) {
                        pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                    } else {
                        pageSize2 = pageSize;
                    }
                    if (i10 != 0) {
                        i27 = 0;
                    } else {
                        i27 = i;
                    }
                    if (i12 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f2;
                    }
                    if (i14 != 0) {
                        centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                    }
                    if ((i4 & 128) != 0) {
                        snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                        i19 &= -29360129;
                    } else {
                        snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                    }
                    if (i16 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i18 == 0) {
                    }
                    if (i21 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    if (i24 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1157296644);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(pagerState);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        i25 &= -113;
                        nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                    } else {
                        nestedScrollConnection2 = nestedScrollConnection;
                        i25 = i25;
                    }
                    f3 = fM5795constructorimpl;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    modifier4 = modifier3;
                    int i311111110 = i19;
                    z5 = z3;
                    i28 = i311111110;
                } else {
                    if (i30 != 0) {
                        modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i8 != 0) {
                        pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                    } else {
                        pageSize2 = pageSize;
                    }
                    if (i10 != 0) {
                        i27 = 0;
                    } else {
                        i27 = i;
                    }
                    if (i12 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f2;
                    }
                    if (i14 != 0) {
                        centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                    }
                    if ((i4 & 128) != 0) {
                        snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                        i19 &= -29360129;
                    } else {
                        snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                    }
                    if (i16 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i18 == 0) {
                    }
                    if (i21 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    if (i24 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1157296644);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(pagerState);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        i25 &= -113;
                        nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                    } else {
                        nestedScrollConnection2 = nestedScrollConnection;
                        i25 = i25;
                    }
                    f3 = fM5795constructorimpl;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    modifier4 = modifier3;
                    int i311111111 = i19;
                    z5 = z3;
                    i28 = i311111111;
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1457068767, i28, i25, "androidx.compose.foundation.pager.VerticalPager (Pager.kt:204)");
                }
                composer2 = composerStartRestartGroup;
                int i311111112 = i28 >> 6;
                int i311111113 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i311111112 & 458752) | (i311111112 & 3670016);
                int i311111114 = i28 << 9;
                androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Vertical, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, centerHorizontally, androidx.compose.ui.Alignment.INSTANCE.getCenterVertically(), function4, composer2, i311111113 | (29360128 & i311111114) | (i311111114 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 12) & 896) | ((i25 << 3) & 112) | 3080 | ((i25 << 6) & 57344), 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier5 = modifier4;
                paddingValues4 = paddingValues3;
                pageSize3 = pageSize2;
                i29 = i27;
                f4 = f3;
                horizontal2 = centerHorizontally;
                snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                z6 = z5;
                function3 = function2;
                z7 = z4;
                nestedScrollConnection3 = nestedScrollConnection2;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.pager.PagerKt$VerticalPager$2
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

                    public final void invoke(androidx.compose.runtime.Composer composer3, int i311111115) {
                        androidx.compose.foundation.pager.PagerKt.m854VerticalPagerxYaah8o(pagerState, modifier5, paddingValues4, pageSize3, i29, f4, horizontal2, snapFlingBehavior2, z6, z7, function3, nestedScrollConnection3, function4, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i3), i4);
                    }
                });
            }
        }
        i5 |= 48;
        modifier2 = modifier;
        i6 = i4 & 4;
        if (i6 != 0) {
            if ((i2 & 896) == 0) {
                paddingValues2 = paddingValues;
                if (composerStartRestartGroup.changed(paddingValues2)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i5 |= i7;
            }
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i2 & 7168) == 0) {
                    if (composerStartRestartGroup.changed(pageSize)) {
                        i9 = 2048;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 16;
                if (i10 != 0) {
                    i5 |= 24576;
                } else if ((i2 & 57344) == 0) {
                    if (composerStartRestartGroup.changed(i)) {
                        i11 = 16384;
                    } else {
                        i11 = 8192;
                    }
                    i5 |= i11;
                }
                i12 = i4 & 32;
                if (i12 != 0) {
                    i5 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    f2 = f;
                } else {
                    f2 = f;
                    if ((i2 & 458752) == 0) {
                        if (composerStartRestartGroup.changed(f2)) {
                            i13 = 131072;
                        } else {
                            i13 = 65536;
                        }
                        i5 |= i13;
                    }
                }
                i14 = i4 & 64;
                if (i14 != 0) {
                    i5 |= 1572864;
                    centerHorizontally = horizontal;
                } else {
                    centerHorizontally = horizontal;
                    if ((i2 & 3670016) == 0) {
                        if (composerStartRestartGroup.changed(centerHorizontally)) {
                            i15 = 1048576;
                        } else {
                            i15 = 524288;
                        }
                        i5 |= i15;
                    }
                }
                if ((i2 & 29360128) != 0) {
                    i5 |= ((i4 & 128) == 0 || !composerStartRestartGroup.changed(snapFlingBehavior)) ? 4194304 : 8388608;
                }
                i16 = i4 & 256;
                if (i16 != 0) {
                    if ((i2 & 234881024) == 0) {
                        if (composerStartRestartGroup.changed(z)) {
                            i17 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                        } else {
                            i17 = 33554432;
                        }
                        i5 |= i17;
                    }
                    i18 = i4 & 512;
                    if (i18 != 0) {
                        i19 = i5 | 805306368;
                        i18 = i18;
                    } else {
                        if ((i2 & 1879048192) != 0) {
                            if (composerStartRestartGroup.changed(z2)) {
                                i20 = 536870912;
                            } else {
                                i20 = 268435456;
                            }
                            i5 |= i20;
                        }
                        i19 = i5;
                    }
                    i21 = i4 & 1024;
                    if (i21 != 0) {
                        i22 = i3 | 6;
                    } else if ((i3 & 14) == 0) {
                        if (composerStartRestartGroup.changedInstance(function1)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i3 | i23;
                    } else {
                        i22 = i3;
                    }
                    i24 = i4 & 2048;
                    if (i24 != 0) {
                        i22 |= 16;
                    }
                    i25 = i22;
                    if ((i4 & 4096) != 0) {
                        i25 |= 384;
                    } else if ((i3 & 896) != 0) {
                        if (composerStartRestartGroup.changedInstance(function4)) {
                            i26 = 256;
                        } else {
                            i26 = 128;
                        }
                        i25 |= i26;
                    }
                    if (i24 == 2048) {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i30 != 0) {
                                modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i8 != 0) {
                                pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                            } else {
                                pageSize2 = pageSize;
                            }
                            if (i10 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i;
                            }
                            if (i12 != 0) {
                                fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                            } else {
                                fM5795constructorimpl = f2;
                            }
                            if (i14 != 0) {
                                centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                            }
                            if ((i4 & 128) != 0) {
                                snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                                i19 &= -29360129;
                            } else {
                                snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                            }
                            if (i16 != 0) {
                                z3 = true;
                            } else {
                                z3 = z;
                            }
                            if (i18 == 0) {
                            }
                            if (i21 != 0) {
                                function2 = null;
                            } else {
                                function2 = function1;
                            }
                            if (i24 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1157296644);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                                zChanged = composerStartRestartGroup.changed(pagerState);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged) {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                } else {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                i25 &= -113;
                                nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                            } else {
                                nestedScrollConnection2 = nestedScrollConnection;
                                i25 = i25;
                            }
                            f3 = fM5795constructorimpl;
                            paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                            modifier4 = modifier3;
                            int i311111115 = i19;
                            z5 = z3;
                            i28 = i311111115;
                        } else {
                            if (i30 != 0) {
                                modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i8 != 0) {
                                pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                            } else {
                                pageSize2 = pageSize;
                            }
                            if (i10 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i;
                            }
                            if (i12 != 0) {
                                fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                            } else {
                                fM5795constructorimpl = f2;
                            }
                            if (i14 != 0) {
                                centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                            }
                            if ((i4 & 128) != 0) {
                                snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                                i19 &= -29360129;
                            } else {
                                snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                            }
                            if (i16 != 0) {
                                z3 = true;
                            } else {
                                z3 = z;
                            }
                            if (i18 == 0) {
                            }
                            if (i21 != 0) {
                                function2 = null;
                            } else {
                                function2 = function1;
                            }
                            if (i24 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1157296644);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                                zChanged = composerStartRestartGroup.changed(pagerState);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged) {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                } else {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                i25 &= -113;
                                nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                            } else {
                                nestedScrollConnection2 = nestedScrollConnection;
                                i25 = i25;
                            }
                            f3 = fM5795constructorimpl;
                            paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                            modifier4 = modifier3;
                            int i311111116 = i19;
                            z5 = z3;
                            i28 = i311111116;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-1457068767, i28, i25, "androidx.compose.foundation.pager.VerticalPager (Pager.kt:204)");
                        }
                        composer2 = composerStartRestartGroup;
                        int i311111117 = i28 >> 6;
                        int i311111118 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i311111117 & 458752) | (i311111117 & 3670016);
                        int i311111119 = i28 << 9;
                        androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Vertical, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, centerHorizontally, androidx.compose.ui.Alignment.INSTANCE.getCenterVertically(), function4, composer2, i311111118 | (29360128 & i311111119) | (i311111119 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 12) & 896) | ((i25 << 3) & 112) | 3080 | ((i25 << 6) & 57344), 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        modifier5 = modifier4;
                        paddingValues4 = paddingValues3;
                        pageSize3 = pageSize2;
                        i29 = i27;
                        f4 = f3;
                        horizontal2 = centerHorizontally;
                        snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                        z6 = z5;
                        function3 = function2;
                        z7 = z4;
                        nestedScrollConnection3 = nestedScrollConnection2;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i30 != 0) {
                                modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i8 != 0) {
                                pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                            } else {
                                pageSize2 = pageSize;
                            }
                            if (i10 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i;
                            }
                            if (i12 != 0) {
                                fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                            } else {
                                fM5795constructorimpl = f2;
                            }
                            if (i14 != 0) {
                                centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                            }
                            if ((i4 & 128) != 0) {
                                snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                                i19 &= -29360129;
                            } else {
                                snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                            }
                            if (i16 != 0) {
                                z3 = true;
                            } else {
                                z3 = z;
                            }
                            if (i18 == 0) {
                            }
                            if (i21 != 0) {
                                function2 = null;
                            } else {
                                function2 = function1;
                            }
                            if (i24 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1157296644);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                                zChanged = composerStartRestartGroup.changed(pagerState);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged) {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                } else {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                i25 &= -113;
                                nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                            } else {
                                nestedScrollConnection2 = nestedScrollConnection;
                                i25 = i25;
                            }
                            f3 = fM5795constructorimpl;
                            paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                            modifier4 = modifier3;
                            int i3111111110 = i19;
                            z5 = z3;
                            i28 = i3111111110;
                        } else {
                            if (i30 != 0) {
                                modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i8 != 0) {
                                pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                            } else {
                                pageSize2 = pageSize;
                            }
                            if (i10 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i;
                            }
                            if (i12 != 0) {
                                fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                            } else {
                                fM5795constructorimpl = f2;
                            }
                            if (i14 != 0) {
                                centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                            }
                            if ((i4 & 128) != 0) {
                                snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                                i19 &= -29360129;
                            } else {
                                snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                            }
                            if (i16 != 0) {
                                z3 = true;
                            } else {
                                z3 = z;
                            }
                            if (i18 == 0) {
                            }
                            if (i21 != 0) {
                                function2 = null;
                            } else {
                                function2 = function1;
                            }
                            if (i24 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1157296644);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                                zChanged = composerStartRestartGroup.changed(pagerState);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged) {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                } else {
                                    objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                i25 &= -113;
                                nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                            } else {
                                nestedScrollConnection2 = nestedScrollConnection;
                                i25 = i25;
                            }
                            f3 = fM5795constructorimpl;
                            paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                            modifier4 = modifier3;
                            int i3111111111 = i19;
                            z5 = z3;
                            i28 = i3111111111;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-1457068767, i28, i25, "androidx.compose.foundation.pager.VerticalPager (Pager.kt:204)");
                        }
                        composer2 = composerStartRestartGroup;
                        int i3111111112 = i28 >> 6;
                        int i3111111113 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i3111111112 & 458752) | (i3111111112 & 3670016);
                        int i3111111114 = i28 << 9;
                        androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Vertical, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, centerHorizontally, androidx.compose.ui.Alignment.INSTANCE.getCenterVertically(), function4, composer2, i3111111113 | (29360128 & i3111111114) | (i3111111114 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 12) & 896) | ((i25 << 3) & 112) | 3080 | ((i25 << 6) & 57344), 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        modifier5 = modifier4;
                        paddingValues4 = paddingValues3;
                        pageSize3 = pageSize2;
                        i29 = i27;
                        f4 = f3;
                        horizontal2 = centerHorizontally;
                        snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                        z6 = z5;
                        function3 = function2;
                        z7 = z4;
                        nestedScrollConnection3 = nestedScrollConnection2;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.pager.PagerKt$VerticalPager$2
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

                            public final void invoke(androidx.compose.runtime.Composer composer3, int i3111111115) {
                                androidx.compose.foundation.pager.PagerKt.m854VerticalPagerxYaah8o(pagerState, modifier5, paddingValues4, pageSize3, i29, f4, horizontal2, snapFlingBehavior2, z6, z7, function3, nestedScrollConnection3, function4, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i3), i4);
                            }
                        });
                    }
                }
                i5 |= 100663296;
                i18 = i4 & 512;
                if (i18 != 0) {
                    i19 = i5 | 805306368;
                    i18 = i18;
                } else {
                    if ((i2 & 1879048192) != 0) {
                        if (composerStartRestartGroup.changed(z2)) {
                            i20 = 536870912;
                        } else {
                            i20 = 268435456;
                        }
                        i5 |= i20;
                    }
                    i19 = i5;
                }
                i21 = i4 & 1024;
                if (i21 != 0) {
                    i22 = i3 | 6;
                } else if ((i3 & 14) == 0) {
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i3 | i23;
                } else {
                    i22 = i3;
                }
                i24 = i4 & 2048;
                if (i24 != 0) {
                    i22 |= 16;
                }
                i25 = i22;
                if ((i4 & 4096) != 0) {
                    i25 |= 384;
                } else if ((i3 & 896) != 0) {
                    if (composerStartRestartGroup.changedInstance(function4)) {
                        i26 = 256;
                    } else {
                        i26 = 128;
                    }
                    i25 |= i26;
                }
                if (i24 == 2048) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i30 != 0) {
                            modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i8 != 0) {
                            pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                        } else {
                            pageSize2 = pageSize;
                        }
                        if (i10 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i;
                        }
                        if (i12 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i14 != 0) {
                            centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                        }
                        if ((i4 & 128) != 0) {
                            snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                            i19 &= -29360129;
                        } else {
                            snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                        }
                        if (i16 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i18 == 0) {
                        }
                        if (i21 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i24 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(pagerState);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            i25 &= -113;
                            nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                        } else {
                            nestedScrollConnection2 = nestedScrollConnection;
                            i25 = i25;
                        }
                        f3 = fM5795constructorimpl;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        modifier4 = modifier3;
                        int i3111111115 = i19;
                        z5 = z3;
                        i28 = i3111111115;
                    } else {
                        if (i30 != 0) {
                            modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i8 != 0) {
                            pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                        } else {
                            pageSize2 = pageSize;
                        }
                        if (i10 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i;
                        }
                        if (i12 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i14 != 0) {
                            centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                        }
                        if ((i4 & 128) != 0) {
                            snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                            i19 &= -29360129;
                        } else {
                            snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                        }
                        if (i16 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i18 == 0) {
                        }
                        if (i21 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i24 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(pagerState);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            i25 &= -113;
                            nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                        } else {
                            nestedScrollConnection2 = nestedScrollConnection;
                            i25 = i25;
                        }
                        f3 = fM5795constructorimpl;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        modifier4 = modifier3;
                        int i3111111116 = i19;
                        z5 = z3;
                        i28 = i3111111116;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-1457068767, i28, i25, "androidx.compose.foundation.pager.VerticalPager (Pager.kt:204)");
                    }
                    composer2 = composerStartRestartGroup;
                    int i3111111117 = i28 >> 6;
                    int i3111111118 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i3111111117 & 458752) | (i3111111117 & 3670016);
                    int i3111111119 = i28 << 9;
                    androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Vertical, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, centerHorizontally, androidx.compose.ui.Alignment.INSTANCE.getCenterVertically(), function4, composer2, i3111111118 | (29360128 & i3111111119) | (i3111111119 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 12) & 896) | ((i25 << 3) & 112) | 3080 | ((i25 << 6) & 57344), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier5 = modifier4;
                    paddingValues4 = paddingValues3;
                    pageSize3 = pageSize2;
                    i29 = i27;
                    f4 = f3;
                    horizontal2 = centerHorizontally;
                    snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                    z6 = z5;
                    function3 = function2;
                    z7 = z4;
                    nestedScrollConnection3 = nestedScrollConnection2;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i30 != 0) {
                            modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i8 != 0) {
                            pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                        } else {
                            pageSize2 = pageSize;
                        }
                        if (i10 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i;
                        }
                        if (i12 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i14 != 0) {
                            centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                        }
                        if ((i4 & 128) != 0) {
                            snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                            i19 &= -29360129;
                        } else {
                            snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                        }
                        if (i16 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i18 == 0) {
                        }
                        if (i21 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i24 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(pagerState);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            i25 &= -113;
                            nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                        } else {
                            nestedScrollConnection2 = nestedScrollConnection;
                            i25 = i25;
                        }
                        f3 = fM5795constructorimpl;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        modifier4 = modifier3;
                        int i31111111110 = i19;
                        z5 = z3;
                        i28 = i31111111110;
                    } else {
                        if (i30 != 0) {
                            modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i8 != 0) {
                            pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                        } else {
                            pageSize2 = pageSize;
                        }
                        if (i10 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i;
                        }
                        if (i12 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i14 != 0) {
                            centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                        }
                        if ((i4 & 128) != 0) {
                            snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                            i19 &= -29360129;
                        } else {
                            snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                        }
                        if (i16 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i18 == 0) {
                        }
                        if (i21 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i24 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(pagerState);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            i25 &= -113;
                            nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                        } else {
                            nestedScrollConnection2 = nestedScrollConnection;
                            i25 = i25;
                        }
                        f3 = fM5795constructorimpl;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        modifier4 = modifier3;
                        int i31111111111 = i19;
                        z5 = z3;
                        i28 = i31111111111;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-1457068767, i28, i25, "androidx.compose.foundation.pager.VerticalPager (Pager.kt:204)");
                    }
                    composer2 = composerStartRestartGroup;
                    int i31111111112 = i28 >> 6;
                    int i31111111113 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i31111111112 & 458752) | (i31111111112 & 3670016);
                    int i31111111114 = i28 << 9;
                    androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Vertical, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, centerHorizontally, androidx.compose.ui.Alignment.INSTANCE.getCenterVertically(), function4, composer2, i31111111113 | (29360128 & i31111111114) | (i31111111114 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 12) & 896) | ((i25 << 3) & 112) | 3080 | ((i25 << 6) & 57344), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier5 = modifier4;
                    paddingValues4 = paddingValues3;
                    pageSize3 = pageSize2;
                    i29 = i27;
                    f4 = f3;
                    horizontal2 = centerHorizontally;
                    snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                    z6 = z5;
                    function3 = function2;
                    z7 = z4;
                    nestedScrollConnection3 = nestedScrollConnection2;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.pager.PagerKt$VerticalPager$2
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

                        public final void invoke(androidx.compose.runtime.Composer composer3, int i31111111115) {
                            androidx.compose.foundation.pager.PagerKt.m854VerticalPagerxYaah8o(pagerState, modifier5, paddingValues4, pageSize3, i29, f4, horizontal2, snapFlingBehavior2, z6, z7, function3, nestedScrollConnection3, function4, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i3), i4);
                        }
                    });
                }
            }
            i5 |= 3072;
            i10 = i4 & 16;
            if (i10 != 0) {
                i5 |= 24576;
            } else if ((i2 & 57344) == 0) {
                if (composerStartRestartGroup.changed(i)) {
                    i11 = 16384;
                } else {
                    i11 = 8192;
                }
                i5 |= i11;
            }
            i12 = i4 & 32;
            if (i12 != 0) {
                i5 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                f2 = f;
            } else {
                f2 = f;
                if ((i2 & 458752) == 0) {
                    if (composerStartRestartGroup.changed(f2)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i5 |= i13;
                }
            }
            i14 = i4 & 64;
            if (i14 != 0) {
                i5 |= 1572864;
                centerHorizontally = horizontal;
            } else {
                centerHorizontally = horizontal;
                if ((i2 & 3670016) == 0) {
                    if (composerStartRestartGroup.changed(centerHorizontally)) {
                        i15 = 1048576;
                    } else {
                        i15 = 524288;
                    }
                    i5 |= i15;
                }
            }
            if ((i2 & 29360128) != 0) {
                i5 |= ((i4 & 128) == 0 || !composerStartRestartGroup.changed(snapFlingBehavior)) ? 4194304 : 8388608;
            }
            i16 = i4 & 256;
            if (i16 != 0) {
                if ((i2 & 234881024) == 0) {
                    if (composerStartRestartGroup.changed(z)) {
                        i17 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                    } else {
                        i17 = 33554432;
                    }
                    i5 |= i17;
                }
                i18 = i4 & 512;
                if (i18 != 0) {
                    i19 = i5 | 805306368;
                    i18 = i18;
                } else {
                    if ((i2 & 1879048192) != 0) {
                        if (composerStartRestartGroup.changed(z2)) {
                            i20 = 536870912;
                        } else {
                            i20 = 268435456;
                        }
                        i5 |= i20;
                    }
                    i19 = i5;
                }
                i21 = i4 & 1024;
                if (i21 != 0) {
                    i22 = i3 | 6;
                } else if ((i3 & 14) == 0) {
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i3 | i23;
                } else {
                    i22 = i3;
                }
                i24 = i4 & 2048;
                if (i24 != 0) {
                    i22 |= 16;
                }
                i25 = i22;
                if ((i4 & 4096) != 0) {
                    i25 |= 384;
                } else if ((i3 & 896) != 0) {
                    if (composerStartRestartGroup.changedInstance(function4)) {
                        i26 = 256;
                    } else {
                        i26 = 128;
                    }
                    i25 |= i26;
                }
                if (i24 == 2048) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i30 != 0) {
                            modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i8 != 0) {
                            pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                        } else {
                            pageSize2 = pageSize;
                        }
                        if (i10 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i;
                        }
                        if (i12 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i14 != 0) {
                            centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                        }
                        if ((i4 & 128) != 0) {
                            snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                            i19 &= -29360129;
                        } else {
                            snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                        }
                        if (i16 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i18 == 0) {
                        }
                        if (i21 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i24 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(pagerState);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            i25 &= -113;
                            nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                        } else {
                            nestedScrollConnection2 = nestedScrollConnection;
                            i25 = i25;
                        }
                        f3 = fM5795constructorimpl;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        modifier4 = modifier3;
                        int i31111111115 = i19;
                        z5 = z3;
                        i28 = i31111111115;
                    } else {
                        if (i30 != 0) {
                            modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i8 != 0) {
                            pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                        } else {
                            pageSize2 = pageSize;
                        }
                        if (i10 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i;
                        }
                        if (i12 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i14 != 0) {
                            centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                        }
                        if ((i4 & 128) != 0) {
                            snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                            i19 &= -29360129;
                        } else {
                            snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                        }
                        if (i16 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i18 == 0) {
                        }
                        if (i21 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i24 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(pagerState);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            i25 &= -113;
                            nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                        } else {
                            nestedScrollConnection2 = nestedScrollConnection;
                            i25 = i25;
                        }
                        f3 = fM5795constructorimpl;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        modifier4 = modifier3;
                        int i31111111116 = i19;
                        z5 = z3;
                        i28 = i31111111116;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-1457068767, i28, i25, "androidx.compose.foundation.pager.VerticalPager (Pager.kt:204)");
                    }
                    composer2 = composerStartRestartGroup;
                    int i31111111117 = i28 >> 6;
                    int i31111111118 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i31111111117 & 458752) | (i31111111117 & 3670016);
                    int i31111111119 = i28 << 9;
                    androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Vertical, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, centerHorizontally, androidx.compose.ui.Alignment.INSTANCE.getCenterVertically(), function4, composer2, i31111111118 | (29360128 & i31111111119) | (i31111111119 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 12) & 896) | ((i25 << 3) & 112) | 3080 | ((i25 << 6) & 57344), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier5 = modifier4;
                    paddingValues4 = paddingValues3;
                    pageSize3 = pageSize2;
                    i29 = i27;
                    f4 = f3;
                    horizontal2 = centerHorizontally;
                    snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                    z6 = z5;
                    function3 = function2;
                    z7 = z4;
                    nestedScrollConnection3 = nestedScrollConnection2;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i30 != 0) {
                            modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i8 != 0) {
                            pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                        } else {
                            pageSize2 = pageSize;
                        }
                        if (i10 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i;
                        }
                        if (i12 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i14 != 0) {
                            centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                        }
                        if ((i4 & 128) != 0) {
                            snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                            i19 &= -29360129;
                        } else {
                            snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                        }
                        if (i16 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i18 == 0) {
                        }
                        if (i21 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i24 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(pagerState);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            i25 &= -113;
                            nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                        } else {
                            nestedScrollConnection2 = nestedScrollConnection;
                            i25 = i25;
                        }
                        f3 = fM5795constructorimpl;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        modifier4 = modifier3;
                        int i311111111110 = i19;
                        z5 = z3;
                        i28 = i311111111110;
                    } else {
                        if (i30 != 0) {
                            modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i8 != 0) {
                            pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                        } else {
                            pageSize2 = pageSize;
                        }
                        if (i10 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i;
                        }
                        if (i12 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i14 != 0) {
                            centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                        }
                        if ((i4 & 128) != 0) {
                            snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                            i19 &= -29360129;
                        } else {
                            snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                        }
                        if (i16 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i18 == 0) {
                        }
                        if (i21 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i24 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(pagerState);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            i25 &= -113;
                            nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                        } else {
                            nestedScrollConnection2 = nestedScrollConnection;
                            i25 = i25;
                        }
                        f3 = fM5795constructorimpl;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        modifier4 = modifier3;
                        int i311111111111 = i19;
                        z5 = z3;
                        i28 = i311111111111;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-1457068767, i28, i25, "androidx.compose.foundation.pager.VerticalPager (Pager.kt:204)");
                    }
                    composer2 = composerStartRestartGroup;
                    int i311111111112 = i28 >> 6;
                    int i311111111113 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i311111111112 & 458752) | (i311111111112 & 3670016);
                    int i311111111114 = i28 << 9;
                    androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Vertical, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, centerHorizontally, androidx.compose.ui.Alignment.INSTANCE.getCenterVertically(), function4, composer2, i311111111113 | (29360128 & i311111111114) | (i311111111114 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 12) & 896) | ((i25 << 3) & 112) | 3080 | ((i25 << 6) & 57344), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier5 = modifier4;
                    paddingValues4 = paddingValues3;
                    pageSize3 = pageSize2;
                    i29 = i27;
                    f4 = f3;
                    horizontal2 = centerHorizontally;
                    snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                    z6 = z5;
                    function3 = function2;
                    z7 = z4;
                    nestedScrollConnection3 = nestedScrollConnection2;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.pager.PagerKt$VerticalPager$2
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

                        public final void invoke(androidx.compose.runtime.Composer composer3, int i311111111115) {
                            androidx.compose.foundation.pager.PagerKt.m854VerticalPagerxYaah8o(pagerState, modifier5, paddingValues4, pageSize3, i29, f4, horizontal2, snapFlingBehavior2, z6, z7, function3, nestedScrollConnection3, function4, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i3), i4);
                        }
                    });
                }
            }
            i5 |= 100663296;
            i18 = i4 & 512;
            if (i18 != 0) {
                i19 = i5 | 805306368;
                i18 = i18;
            } else {
                if ((i2 & 1879048192) != 0) {
                    if (composerStartRestartGroup.changed(z2)) {
                        i20 = 536870912;
                    } else {
                        i20 = 268435456;
                    }
                    i5 |= i20;
                }
                i19 = i5;
            }
            i21 = i4 & 1024;
            if (i21 != 0) {
                i22 = i3 | 6;
            } else if ((i3 & 14) == 0) {
                if (composerStartRestartGroup.changedInstance(function1)) {
                    i23 = 4;
                } else {
                    i23 = 2;
                }
                i22 = i3 | i23;
            } else {
                i22 = i3;
            }
            i24 = i4 & 2048;
            if (i24 != 0) {
                i22 |= 16;
            }
            i25 = i22;
            if ((i4 & 4096) != 0) {
                i25 |= 384;
            } else if ((i3 & 896) != 0) {
                if (composerStartRestartGroup.changedInstance(function4)) {
                    i26 = 256;
                } else {
                    i26 = 128;
                }
                i25 |= i26;
            }
            if (i24 == 2048) {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i30 != 0) {
                        modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i8 != 0) {
                        pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                    } else {
                        pageSize2 = pageSize;
                    }
                    if (i10 != 0) {
                        i27 = 0;
                    } else {
                        i27 = i;
                    }
                    if (i12 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f2;
                    }
                    if (i14 != 0) {
                        centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                    }
                    if ((i4 & 128) != 0) {
                        snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                        i19 &= -29360129;
                    } else {
                        snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                    }
                    if (i16 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i18 == 0) {
                    }
                    if (i21 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    if (i24 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1157296644);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(pagerState);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        i25 &= -113;
                        nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                    } else {
                        nestedScrollConnection2 = nestedScrollConnection;
                        i25 = i25;
                    }
                    f3 = fM5795constructorimpl;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    modifier4 = modifier3;
                    int i311111111115 = i19;
                    z5 = z3;
                    i28 = i311111111115;
                } else {
                    if (i30 != 0) {
                        modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i8 != 0) {
                        pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                    } else {
                        pageSize2 = pageSize;
                    }
                    if (i10 != 0) {
                        i27 = 0;
                    } else {
                        i27 = i;
                    }
                    if (i12 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f2;
                    }
                    if (i14 != 0) {
                        centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                    }
                    if ((i4 & 128) != 0) {
                        snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                        i19 &= -29360129;
                    } else {
                        snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                    }
                    if (i16 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i18 == 0) {
                    }
                    if (i21 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    if (i24 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1157296644);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(pagerState);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        i25 &= -113;
                        nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                    } else {
                        nestedScrollConnection2 = nestedScrollConnection;
                        i25 = i25;
                    }
                    f3 = fM5795constructorimpl;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    modifier4 = modifier3;
                    int i311111111116 = i19;
                    z5 = z3;
                    i28 = i311111111116;
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1457068767, i28, i25, "androidx.compose.foundation.pager.VerticalPager (Pager.kt:204)");
                }
                composer2 = composerStartRestartGroup;
                int i311111111117 = i28 >> 6;
                int i311111111118 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i311111111117 & 458752) | (i311111111117 & 3670016);
                int i311111111119 = i28 << 9;
                androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Vertical, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, centerHorizontally, androidx.compose.ui.Alignment.INSTANCE.getCenterVertically(), function4, composer2, i311111111118 | (29360128 & i311111111119) | (i311111111119 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 12) & 896) | ((i25 << 3) & 112) | 3080 | ((i25 << 6) & 57344), 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier5 = modifier4;
                paddingValues4 = paddingValues3;
                pageSize3 = pageSize2;
                i29 = i27;
                f4 = f3;
                horizontal2 = centerHorizontally;
                snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                z6 = z5;
                function3 = function2;
                z7 = z4;
                nestedScrollConnection3 = nestedScrollConnection2;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i30 != 0) {
                        modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i8 != 0) {
                        pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                    } else {
                        pageSize2 = pageSize;
                    }
                    if (i10 != 0) {
                        i27 = 0;
                    } else {
                        i27 = i;
                    }
                    if (i12 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f2;
                    }
                    if (i14 != 0) {
                        centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                    }
                    if ((i4 & 128) != 0) {
                        snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                        i19 &= -29360129;
                    } else {
                        snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                    }
                    if (i16 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i18 == 0) {
                    }
                    if (i21 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    if (i24 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1157296644);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(pagerState);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        i25 &= -113;
                        nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                    } else {
                        nestedScrollConnection2 = nestedScrollConnection;
                        i25 = i25;
                    }
                    f3 = fM5795constructorimpl;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    modifier4 = modifier3;
                    int i3111111111110 = i19;
                    z5 = z3;
                    i28 = i3111111111110;
                } else {
                    if (i30 != 0) {
                        modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i8 != 0) {
                        pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                    } else {
                        pageSize2 = pageSize;
                    }
                    if (i10 != 0) {
                        i27 = 0;
                    } else {
                        i27 = i;
                    }
                    if (i12 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f2;
                    }
                    if (i14 != 0) {
                        centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                    }
                    if ((i4 & 128) != 0) {
                        snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                        i19 &= -29360129;
                    } else {
                        snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                    }
                    if (i16 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i18 == 0) {
                    }
                    if (i21 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    if (i24 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1157296644);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(pagerState);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        i25 &= -113;
                        nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                    } else {
                        nestedScrollConnection2 = nestedScrollConnection;
                        i25 = i25;
                    }
                    f3 = fM5795constructorimpl;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    modifier4 = modifier3;
                    int i3111111111111 = i19;
                    z5 = z3;
                    i28 = i3111111111111;
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1457068767, i28, i25, "androidx.compose.foundation.pager.VerticalPager (Pager.kt:204)");
                }
                composer2 = composerStartRestartGroup;
                int i3111111111112 = i28 >> 6;
                int i3111111111113 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i3111111111112 & 458752) | (i3111111111112 & 3670016);
                int i3111111111114 = i28 << 9;
                androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Vertical, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, centerHorizontally, androidx.compose.ui.Alignment.INSTANCE.getCenterVertically(), function4, composer2, i3111111111113 | (29360128 & i3111111111114) | (i3111111111114 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 12) & 896) | ((i25 << 3) & 112) | 3080 | ((i25 << 6) & 57344), 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier5 = modifier4;
                paddingValues4 = paddingValues3;
                pageSize3 = pageSize2;
                i29 = i27;
                f4 = f3;
                horizontal2 = centerHorizontally;
                snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                z6 = z5;
                function3 = function2;
                z7 = z4;
                nestedScrollConnection3 = nestedScrollConnection2;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.pager.PagerKt$VerticalPager$2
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

                    public final void invoke(androidx.compose.runtime.Composer composer3, int i3111111111115) {
                        androidx.compose.foundation.pager.PagerKt.m854VerticalPagerxYaah8o(pagerState, modifier5, paddingValues4, pageSize3, i29, f4, horizontal2, snapFlingBehavior2, z6, z7, function3, nestedScrollConnection3, function4, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i3), i4);
                    }
                });
            }
        }
        i5 |= 384;
        paddingValues2 = paddingValues;
        i8 = i4 & 8;
        if (i8 != 0) {
            if ((i2 & 7168) == 0) {
                if (composerStartRestartGroup.changed(pageSize)) {
                    i9 = 2048;
                } else {
                    i9 = 1024;
                }
                i5 |= i9;
            }
            i10 = i4 & 16;
            if (i10 != 0) {
                i5 |= 24576;
            } else if ((i2 & 57344) == 0) {
                if (composerStartRestartGroup.changed(i)) {
                    i11 = 16384;
                } else {
                    i11 = 8192;
                }
                i5 |= i11;
            }
            i12 = i4 & 32;
            if (i12 != 0) {
                i5 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                f2 = f;
            } else {
                f2 = f;
                if ((i2 & 458752) == 0) {
                    if (composerStartRestartGroup.changed(f2)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i5 |= i13;
                }
            }
            i14 = i4 & 64;
            if (i14 != 0) {
                i5 |= 1572864;
                centerHorizontally = horizontal;
            } else {
                centerHorizontally = horizontal;
                if ((i2 & 3670016) == 0) {
                    if (composerStartRestartGroup.changed(centerHorizontally)) {
                        i15 = 1048576;
                    } else {
                        i15 = 524288;
                    }
                    i5 |= i15;
                }
            }
            if ((i2 & 29360128) != 0) {
                i5 |= ((i4 & 128) == 0 || !composerStartRestartGroup.changed(snapFlingBehavior)) ? 4194304 : 8388608;
            }
            i16 = i4 & 256;
            if (i16 != 0) {
                if ((i2 & 234881024) == 0) {
                    if (composerStartRestartGroup.changed(z)) {
                        i17 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                    } else {
                        i17 = 33554432;
                    }
                    i5 |= i17;
                }
                i18 = i4 & 512;
                if (i18 != 0) {
                    i19 = i5 | 805306368;
                    i18 = i18;
                } else {
                    if ((i2 & 1879048192) != 0) {
                        if (composerStartRestartGroup.changed(z2)) {
                            i20 = 536870912;
                        } else {
                            i20 = 268435456;
                        }
                        i5 |= i20;
                    }
                    i19 = i5;
                }
                i21 = i4 & 1024;
                if (i21 != 0) {
                    i22 = i3 | 6;
                } else if ((i3 & 14) == 0) {
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i3 | i23;
                } else {
                    i22 = i3;
                }
                i24 = i4 & 2048;
                if (i24 != 0) {
                    i22 |= 16;
                }
                i25 = i22;
                if ((i4 & 4096) != 0) {
                    i25 |= 384;
                } else if ((i3 & 896) != 0) {
                    if (composerStartRestartGroup.changedInstance(function4)) {
                        i26 = 256;
                    } else {
                        i26 = 128;
                    }
                    i25 |= i26;
                }
                if (i24 == 2048) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i30 != 0) {
                            modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i8 != 0) {
                            pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                        } else {
                            pageSize2 = pageSize;
                        }
                        if (i10 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i;
                        }
                        if (i12 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i14 != 0) {
                            centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                        }
                        if ((i4 & 128) != 0) {
                            snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                            i19 &= -29360129;
                        } else {
                            snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                        }
                        if (i16 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i18 == 0) {
                        }
                        if (i21 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i24 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(pagerState);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            i25 &= -113;
                            nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                        } else {
                            nestedScrollConnection2 = nestedScrollConnection;
                            i25 = i25;
                        }
                        f3 = fM5795constructorimpl;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        modifier4 = modifier3;
                        int i3111111111115 = i19;
                        z5 = z3;
                        i28 = i3111111111115;
                    } else {
                        if (i30 != 0) {
                            modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i8 != 0) {
                            pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                        } else {
                            pageSize2 = pageSize;
                        }
                        if (i10 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i;
                        }
                        if (i12 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i14 != 0) {
                            centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                        }
                        if ((i4 & 128) != 0) {
                            snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                            i19 &= -29360129;
                        } else {
                            snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                        }
                        if (i16 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i18 == 0) {
                        }
                        if (i21 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i24 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(pagerState);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            i25 &= -113;
                            nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                        } else {
                            nestedScrollConnection2 = nestedScrollConnection;
                            i25 = i25;
                        }
                        f3 = fM5795constructorimpl;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        modifier4 = modifier3;
                        int i3111111111116 = i19;
                        z5 = z3;
                        i28 = i3111111111116;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-1457068767, i28, i25, "androidx.compose.foundation.pager.VerticalPager (Pager.kt:204)");
                    }
                    composer2 = composerStartRestartGroup;
                    int i3111111111117 = i28 >> 6;
                    int i3111111111118 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i3111111111117 & 458752) | (i3111111111117 & 3670016);
                    int i3111111111119 = i28 << 9;
                    androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Vertical, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, centerHorizontally, androidx.compose.ui.Alignment.INSTANCE.getCenterVertically(), function4, composer2, i3111111111118 | (29360128 & i3111111111119) | (i3111111111119 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 12) & 896) | ((i25 << 3) & 112) | 3080 | ((i25 << 6) & 57344), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier5 = modifier4;
                    paddingValues4 = paddingValues3;
                    pageSize3 = pageSize2;
                    i29 = i27;
                    f4 = f3;
                    horizontal2 = centerHorizontally;
                    snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                    z6 = z5;
                    function3 = function2;
                    z7 = z4;
                    nestedScrollConnection3 = nestedScrollConnection2;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i30 != 0) {
                            modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i8 != 0) {
                            pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                        } else {
                            pageSize2 = pageSize;
                        }
                        if (i10 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i;
                        }
                        if (i12 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i14 != 0) {
                            centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                        }
                        if ((i4 & 128) != 0) {
                            snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                            i19 &= -29360129;
                        } else {
                            snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                        }
                        if (i16 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i18 == 0) {
                        }
                        if (i21 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i24 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(pagerState);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            i25 &= -113;
                            nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                        } else {
                            nestedScrollConnection2 = nestedScrollConnection;
                            i25 = i25;
                        }
                        f3 = fM5795constructorimpl;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        modifier4 = modifier3;
                        int i31111111111110 = i19;
                        z5 = z3;
                        i28 = i31111111111110;
                    } else {
                        if (i30 != 0) {
                            modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i8 != 0) {
                            pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                        } else {
                            pageSize2 = pageSize;
                        }
                        if (i10 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i;
                        }
                        if (i12 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i14 != 0) {
                            centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                        }
                        if ((i4 & 128) != 0) {
                            snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                            i19 &= -29360129;
                        } else {
                            snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                        }
                        if (i16 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i18 == 0) {
                        }
                        if (i21 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i24 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(pagerState);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            i25 &= -113;
                            nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                        } else {
                            nestedScrollConnection2 = nestedScrollConnection;
                            i25 = i25;
                        }
                        f3 = fM5795constructorimpl;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        modifier4 = modifier3;
                        int i31111111111111 = i19;
                        z5 = z3;
                        i28 = i31111111111111;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-1457068767, i28, i25, "androidx.compose.foundation.pager.VerticalPager (Pager.kt:204)");
                    }
                    composer2 = composerStartRestartGroup;
                    int i31111111111112 = i28 >> 6;
                    int i31111111111113 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i31111111111112 & 458752) | (i31111111111112 & 3670016);
                    int i31111111111114 = i28 << 9;
                    androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Vertical, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, centerHorizontally, androidx.compose.ui.Alignment.INSTANCE.getCenterVertically(), function4, composer2, i31111111111113 | (29360128 & i31111111111114) | (i31111111111114 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 12) & 896) | ((i25 << 3) & 112) | 3080 | ((i25 << 6) & 57344), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier5 = modifier4;
                    paddingValues4 = paddingValues3;
                    pageSize3 = pageSize2;
                    i29 = i27;
                    f4 = f3;
                    horizontal2 = centerHorizontally;
                    snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                    z6 = z5;
                    function3 = function2;
                    z7 = z4;
                    nestedScrollConnection3 = nestedScrollConnection2;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.pager.PagerKt$VerticalPager$2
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

                        public final void invoke(androidx.compose.runtime.Composer composer3, int i31111111111115) {
                            androidx.compose.foundation.pager.PagerKt.m854VerticalPagerxYaah8o(pagerState, modifier5, paddingValues4, pageSize3, i29, f4, horizontal2, snapFlingBehavior2, z6, z7, function3, nestedScrollConnection3, function4, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i3), i4);
                        }
                    });
                }
            }
            i5 |= 100663296;
            i18 = i4 & 512;
            if (i18 != 0) {
                i19 = i5 | 805306368;
                i18 = i18;
            } else {
                if ((i2 & 1879048192) != 0) {
                    if (composerStartRestartGroup.changed(z2)) {
                        i20 = 536870912;
                    } else {
                        i20 = 268435456;
                    }
                    i5 |= i20;
                }
                i19 = i5;
            }
            i21 = i4 & 1024;
            if (i21 != 0) {
                i22 = i3 | 6;
            } else if ((i3 & 14) == 0) {
                if (composerStartRestartGroup.changedInstance(function1)) {
                    i23 = 4;
                } else {
                    i23 = 2;
                }
                i22 = i3 | i23;
            } else {
                i22 = i3;
            }
            i24 = i4 & 2048;
            if (i24 != 0) {
                i22 |= 16;
            }
            i25 = i22;
            if ((i4 & 4096) != 0) {
                i25 |= 384;
            } else if ((i3 & 896) != 0) {
                if (composerStartRestartGroup.changedInstance(function4)) {
                    i26 = 256;
                } else {
                    i26 = 128;
                }
                i25 |= i26;
            }
            if (i24 == 2048) {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i30 != 0) {
                        modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i8 != 0) {
                        pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                    } else {
                        pageSize2 = pageSize;
                    }
                    if (i10 != 0) {
                        i27 = 0;
                    } else {
                        i27 = i;
                    }
                    if (i12 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f2;
                    }
                    if (i14 != 0) {
                        centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                    }
                    if ((i4 & 128) != 0) {
                        snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                        i19 &= -29360129;
                    } else {
                        snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                    }
                    if (i16 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i18 == 0) {
                    }
                    if (i21 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    if (i24 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1157296644);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(pagerState);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        i25 &= -113;
                        nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                    } else {
                        nestedScrollConnection2 = nestedScrollConnection;
                        i25 = i25;
                    }
                    f3 = fM5795constructorimpl;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    modifier4 = modifier3;
                    int i31111111111115 = i19;
                    z5 = z3;
                    i28 = i31111111111115;
                } else {
                    if (i30 != 0) {
                        modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i8 != 0) {
                        pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                    } else {
                        pageSize2 = pageSize;
                    }
                    if (i10 != 0) {
                        i27 = 0;
                    } else {
                        i27 = i;
                    }
                    if (i12 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f2;
                    }
                    if (i14 != 0) {
                        centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                    }
                    if ((i4 & 128) != 0) {
                        snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                        i19 &= -29360129;
                    } else {
                        snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                    }
                    if (i16 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i18 == 0) {
                    }
                    if (i21 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    if (i24 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1157296644);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(pagerState);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        i25 &= -113;
                        nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                    } else {
                        nestedScrollConnection2 = nestedScrollConnection;
                        i25 = i25;
                    }
                    f3 = fM5795constructorimpl;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    modifier4 = modifier3;
                    int i31111111111116 = i19;
                    z5 = z3;
                    i28 = i31111111111116;
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1457068767, i28, i25, "androidx.compose.foundation.pager.VerticalPager (Pager.kt:204)");
                }
                composer2 = composerStartRestartGroup;
                int i31111111111117 = i28 >> 6;
                int i31111111111118 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i31111111111117 & 458752) | (i31111111111117 & 3670016);
                int i31111111111119 = i28 << 9;
                androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Vertical, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, centerHorizontally, androidx.compose.ui.Alignment.INSTANCE.getCenterVertically(), function4, composer2, i31111111111118 | (29360128 & i31111111111119) | (i31111111111119 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 12) & 896) | ((i25 << 3) & 112) | 3080 | ((i25 << 6) & 57344), 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier5 = modifier4;
                paddingValues4 = paddingValues3;
                pageSize3 = pageSize2;
                i29 = i27;
                f4 = f3;
                horizontal2 = centerHorizontally;
                snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                z6 = z5;
                function3 = function2;
                z7 = z4;
                nestedScrollConnection3 = nestedScrollConnection2;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i30 != 0) {
                        modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i8 != 0) {
                        pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                    } else {
                        pageSize2 = pageSize;
                    }
                    if (i10 != 0) {
                        i27 = 0;
                    } else {
                        i27 = i;
                    }
                    if (i12 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f2;
                    }
                    if (i14 != 0) {
                        centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                    }
                    if ((i4 & 128) != 0) {
                        snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                        i19 &= -29360129;
                    } else {
                        snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                    }
                    if (i16 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i18 == 0) {
                    }
                    if (i21 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    if (i24 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1157296644);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(pagerState);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        i25 &= -113;
                        nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                    } else {
                        nestedScrollConnection2 = nestedScrollConnection;
                        i25 = i25;
                    }
                    f3 = fM5795constructorimpl;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    modifier4 = modifier3;
                    int i311111111111110 = i19;
                    z5 = z3;
                    i28 = i311111111111110;
                } else {
                    if (i30 != 0) {
                        modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i8 != 0) {
                        pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                    } else {
                        pageSize2 = pageSize;
                    }
                    if (i10 != 0) {
                        i27 = 0;
                    } else {
                        i27 = i;
                    }
                    if (i12 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f2;
                    }
                    if (i14 != 0) {
                        centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                    }
                    if ((i4 & 128) != 0) {
                        snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                        i19 &= -29360129;
                    } else {
                        snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                    }
                    if (i16 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i18 == 0) {
                    }
                    if (i21 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    if (i24 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1157296644);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(pagerState);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        i25 &= -113;
                        nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                    } else {
                        nestedScrollConnection2 = nestedScrollConnection;
                        i25 = i25;
                    }
                    f3 = fM5795constructorimpl;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    modifier4 = modifier3;
                    int i311111111111111 = i19;
                    z5 = z3;
                    i28 = i311111111111111;
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1457068767, i28, i25, "androidx.compose.foundation.pager.VerticalPager (Pager.kt:204)");
                }
                composer2 = composerStartRestartGroup;
                int i311111111111112 = i28 >> 6;
                int i311111111111113 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i311111111111112 & 458752) | (i311111111111112 & 3670016);
                int i311111111111114 = i28 << 9;
                androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Vertical, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, centerHorizontally, androidx.compose.ui.Alignment.INSTANCE.getCenterVertically(), function4, composer2, i311111111111113 | (29360128 & i311111111111114) | (i311111111111114 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 12) & 896) | ((i25 << 3) & 112) | 3080 | ((i25 << 6) & 57344), 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier5 = modifier4;
                paddingValues4 = paddingValues3;
                pageSize3 = pageSize2;
                i29 = i27;
                f4 = f3;
                horizontal2 = centerHorizontally;
                snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                z6 = z5;
                function3 = function2;
                z7 = z4;
                nestedScrollConnection3 = nestedScrollConnection2;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.pager.PagerKt$VerticalPager$2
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

                    public final void invoke(androidx.compose.runtime.Composer composer3, int i311111111111115) {
                        androidx.compose.foundation.pager.PagerKt.m854VerticalPagerxYaah8o(pagerState, modifier5, paddingValues4, pageSize3, i29, f4, horizontal2, snapFlingBehavior2, z6, z7, function3, nestedScrollConnection3, function4, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i3), i4);
                    }
                });
            }
        }
        i5 |= 3072;
        i10 = i4 & 16;
        if (i10 != 0) {
            i5 |= 24576;
        } else if ((i2 & 57344) == 0) {
            if (composerStartRestartGroup.changed(i)) {
                i11 = 16384;
            } else {
                i11 = 8192;
            }
            i5 |= i11;
        }
        i12 = i4 & 32;
        if (i12 != 0) {
            i5 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            f2 = f;
        } else {
            f2 = f;
            if ((i2 & 458752) == 0) {
                if (composerStartRestartGroup.changed(f2)) {
                    i13 = 131072;
                } else {
                    i13 = 65536;
                }
                i5 |= i13;
            }
        }
        i14 = i4 & 64;
        if (i14 != 0) {
            i5 |= 1572864;
            centerHorizontally = horizontal;
        } else {
            centerHorizontally = horizontal;
            if ((i2 & 3670016) == 0) {
                if (composerStartRestartGroup.changed(centerHorizontally)) {
                    i15 = 1048576;
                } else {
                    i15 = 524288;
                }
                i5 |= i15;
            }
        }
        if ((i2 & 29360128) != 0) {
            i5 |= ((i4 & 128) == 0 || !composerStartRestartGroup.changed(snapFlingBehavior)) ? 4194304 : 8388608;
        }
        i16 = i4 & 256;
        if (i16 != 0) {
            if ((i2 & 234881024) == 0) {
                if (composerStartRestartGroup.changed(z)) {
                    i17 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                } else {
                    i17 = 33554432;
                }
                i5 |= i17;
            }
            i18 = i4 & 512;
            if (i18 != 0) {
                i19 = i5 | 805306368;
                i18 = i18;
            } else {
                if ((i2 & 1879048192) != 0) {
                    if (composerStartRestartGroup.changed(z2)) {
                        i20 = 536870912;
                    } else {
                        i20 = 268435456;
                    }
                    i5 |= i20;
                }
                i19 = i5;
            }
            i21 = i4 & 1024;
            if (i21 != 0) {
                i22 = i3 | 6;
            } else if ((i3 & 14) == 0) {
                if (composerStartRestartGroup.changedInstance(function1)) {
                    i23 = 4;
                } else {
                    i23 = 2;
                }
                i22 = i3 | i23;
            } else {
                i22 = i3;
            }
            i24 = i4 & 2048;
            if (i24 != 0) {
                i22 |= 16;
            }
            i25 = i22;
            if ((i4 & 4096) != 0) {
                i25 |= 384;
            } else if ((i3 & 896) != 0) {
                if (composerStartRestartGroup.changedInstance(function4)) {
                    i26 = 256;
                } else {
                    i26 = 128;
                }
                i25 |= i26;
            }
            if (i24 == 2048) {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i30 != 0) {
                        modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i8 != 0) {
                        pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                    } else {
                        pageSize2 = pageSize;
                    }
                    if (i10 != 0) {
                        i27 = 0;
                    } else {
                        i27 = i;
                    }
                    if (i12 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f2;
                    }
                    if (i14 != 0) {
                        centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                    }
                    if ((i4 & 128) != 0) {
                        snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                        i19 &= -29360129;
                    } else {
                        snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                    }
                    if (i16 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i18 == 0) {
                    }
                    if (i21 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    if (i24 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1157296644);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(pagerState);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        i25 &= -113;
                        nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                    } else {
                        nestedScrollConnection2 = nestedScrollConnection;
                        i25 = i25;
                    }
                    f3 = fM5795constructorimpl;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    modifier4 = modifier3;
                    int i311111111111115 = i19;
                    z5 = z3;
                    i28 = i311111111111115;
                } else {
                    if (i30 != 0) {
                        modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i8 != 0) {
                        pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                    } else {
                        pageSize2 = pageSize;
                    }
                    if (i10 != 0) {
                        i27 = 0;
                    } else {
                        i27 = i;
                    }
                    if (i12 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f2;
                    }
                    if (i14 != 0) {
                        centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                    }
                    if ((i4 & 128) != 0) {
                        snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                        i19 &= -29360129;
                    } else {
                        snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                    }
                    if (i16 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i18 == 0) {
                    }
                    if (i21 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    if (i24 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1157296644);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(pagerState);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        i25 &= -113;
                        nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                    } else {
                        nestedScrollConnection2 = nestedScrollConnection;
                        i25 = i25;
                    }
                    f3 = fM5795constructorimpl;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    modifier4 = modifier3;
                    int i311111111111116 = i19;
                    z5 = z3;
                    i28 = i311111111111116;
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1457068767, i28, i25, "androidx.compose.foundation.pager.VerticalPager (Pager.kt:204)");
                }
                composer2 = composerStartRestartGroup;
                int i311111111111117 = i28 >> 6;
                int i311111111111118 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i311111111111117 & 458752) | (i311111111111117 & 3670016);
                int i311111111111119 = i28 << 9;
                androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Vertical, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, centerHorizontally, androidx.compose.ui.Alignment.INSTANCE.getCenterVertically(), function4, composer2, i311111111111118 | (29360128 & i311111111111119) | (i311111111111119 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 12) & 896) | ((i25 << 3) & 112) | 3080 | ((i25 << 6) & 57344), 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier5 = modifier4;
                paddingValues4 = paddingValues3;
                pageSize3 = pageSize2;
                i29 = i27;
                f4 = f3;
                horizontal2 = centerHorizontally;
                snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                z6 = z5;
                function3 = function2;
                z7 = z4;
                nestedScrollConnection3 = nestedScrollConnection2;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i30 != 0) {
                        modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i8 != 0) {
                        pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                    } else {
                        pageSize2 = pageSize;
                    }
                    if (i10 != 0) {
                        i27 = 0;
                    } else {
                        i27 = i;
                    }
                    if (i12 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f2;
                    }
                    if (i14 != 0) {
                        centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                    }
                    if ((i4 & 128) != 0) {
                        snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                        i19 &= -29360129;
                    } else {
                        snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                    }
                    if (i16 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i18 == 0) {
                    }
                    if (i21 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    if (i24 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1157296644);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(pagerState);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        i25 &= -113;
                        nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                    } else {
                        nestedScrollConnection2 = nestedScrollConnection;
                        i25 = i25;
                    }
                    f3 = fM5795constructorimpl;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    modifier4 = modifier3;
                    int i3111111111111110 = i19;
                    z5 = z3;
                    i28 = i3111111111111110;
                } else {
                    if (i30 != 0) {
                        modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i8 != 0) {
                        pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                    } else {
                        pageSize2 = pageSize;
                    }
                    if (i10 != 0) {
                        i27 = 0;
                    } else {
                        i27 = i;
                    }
                    if (i12 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f2;
                    }
                    if (i14 != 0) {
                        centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                    }
                    if ((i4 & 128) != 0) {
                        snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                        i19 &= -29360129;
                    } else {
                        snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                    }
                    if (i16 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i18 == 0) {
                    }
                    if (i21 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    if (i24 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1157296644);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(pagerState);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        i25 &= -113;
                        nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                    } else {
                        nestedScrollConnection2 = nestedScrollConnection;
                        i25 = i25;
                    }
                    f3 = fM5795constructorimpl;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    modifier4 = modifier3;
                    int i3111111111111111 = i19;
                    z5 = z3;
                    i28 = i3111111111111111;
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1457068767, i28, i25, "androidx.compose.foundation.pager.VerticalPager (Pager.kt:204)");
                }
                composer2 = composerStartRestartGroup;
                int i3111111111111112 = i28 >> 6;
                int i3111111111111113 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i3111111111111112 & 458752) | (i3111111111111112 & 3670016);
                int i3111111111111114 = i28 << 9;
                androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Vertical, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, centerHorizontally, androidx.compose.ui.Alignment.INSTANCE.getCenterVertically(), function4, composer2, i3111111111111113 | (29360128 & i3111111111111114) | (i3111111111111114 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 12) & 896) | ((i25 << 3) & 112) | 3080 | ((i25 << 6) & 57344), 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier5 = modifier4;
                paddingValues4 = paddingValues3;
                pageSize3 = pageSize2;
                i29 = i27;
                f4 = f3;
                horizontal2 = centerHorizontally;
                snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                z6 = z5;
                function3 = function2;
                z7 = z4;
                nestedScrollConnection3 = nestedScrollConnection2;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.pager.PagerKt$VerticalPager$2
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

                    public final void invoke(androidx.compose.runtime.Composer composer3, int i3111111111111115) {
                        androidx.compose.foundation.pager.PagerKt.m854VerticalPagerxYaah8o(pagerState, modifier5, paddingValues4, pageSize3, i29, f4, horizontal2, snapFlingBehavior2, z6, z7, function3, nestedScrollConnection3, function4, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i3), i4);
                    }
                });
            }
        }
        i5 |= 100663296;
        i18 = i4 & 512;
        if (i18 != 0) {
            i19 = i5 | 805306368;
            i18 = i18;
        } else {
            if ((i2 & 1879048192) != 0) {
                if (composerStartRestartGroup.changed(z2)) {
                    i20 = 536870912;
                } else {
                    i20 = 268435456;
                }
                i5 |= i20;
            }
            i19 = i5;
        }
        i21 = i4 & 1024;
        if (i21 != 0) {
            i22 = i3 | 6;
        } else if ((i3 & 14) == 0) {
            if (composerStartRestartGroup.changedInstance(function1)) {
                i23 = 4;
            } else {
                i23 = 2;
            }
            i22 = i3 | i23;
        } else {
            i22 = i3;
        }
        i24 = i4 & 2048;
        if (i24 != 0) {
            i22 |= 16;
        }
        i25 = i22;
        if ((i4 & 4096) != 0) {
            i25 |= 384;
        } else if ((i3 & 896) != 0) {
            if (composerStartRestartGroup.changedInstance(function4)) {
                i26 = 256;
            } else {
                i26 = 128;
            }
            i25 |= i26;
        }
        if (i24 == 2048) {
            composerStartRestartGroup.startDefaults();
            if ((i2 & 1) != 0) {
                if (i30 != 0) {
                    modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                } else {
                    paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                }
                if (i8 != 0) {
                    pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                } else {
                    pageSize2 = pageSize;
                }
                if (i10 != 0) {
                    i27 = 0;
                } else {
                    i27 = i;
                }
                if (i12 != 0) {
                    fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                } else {
                    fM5795constructorimpl = f2;
                }
                if (i14 != 0) {
                    centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                }
                if ((i4 & 128) != 0) {
                    snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                    i19 &= -29360129;
                } else {
                    snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                }
                if (i16 != 0) {
                    z3 = true;
                } else {
                    z3 = z;
                }
                if (i18 == 0) {
                }
                if (i21 != 0) {
                    function2 = null;
                } else {
                    function2 = function1;
                }
                if (i24 != 0) {
                    composerStartRestartGroup.startReplaceableGroup(1157296644);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(pagerState);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    i25 &= -113;
                    nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                } else {
                    nestedScrollConnection2 = nestedScrollConnection;
                    i25 = i25;
                }
                f3 = fM5795constructorimpl;
                paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                modifier4 = modifier3;
                int i3111111111111115 = i19;
                z5 = z3;
                i28 = i3111111111111115;
            } else {
                if (i30 != 0) {
                    modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                } else {
                    paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                }
                if (i8 != 0) {
                    pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                } else {
                    pageSize2 = pageSize;
                }
                if (i10 != 0) {
                    i27 = 0;
                } else {
                    i27 = i;
                }
                if (i12 != 0) {
                    fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                } else {
                    fM5795constructorimpl = f2;
                }
                if (i14 != 0) {
                    centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                }
                if ((i4 & 128) != 0) {
                    snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                    i19 &= -29360129;
                } else {
                    snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                }
                if (i16 != 0) {
                    z3 = true;
                } else {
                    z3 = z;
                }
                if (i18 == 0) {
                }
                if (i21 != 0) {
                    function2 = null;
                } else {
                    function2 = function1;
                }
                if (i24 != 0) {
                    composerStartRestartGroup.startReplaceableGroup(1157296644);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(pagerState);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    i25 &= -113;
                    nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                } else {
                    nestedScrollConnection2 = nestedScrollConnection;
                    i25 = i25;
                }
                f3 = fM5795constructorimpl;
                paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                modifier4 = modifier3;
                int i3111111111111116 = i19;
                z5 = z3;
                i28 = i3111111111111116;
            }
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1457068767, i28, i25, "androidx.compose.foundation.pager.VerticalPager (Pager.kt:204)");
            }
            composer2 = composerStartRestartGroup;
            int i3111111111111117 = i28 >> 6;
            int i3111111111111118 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i3111111111111117 & 458752) | (i3111111111111117 & 3670016);
            int i3111111111111119 = i28 << 9;
            androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Vertical, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, centerHorizontally, androidx.compose.ui.Alignment.INSTANCE.getCenterVertically(), function4, composer2, i3111111111111118 | (29360128 & i3111111111111119) | (i3111111111111119 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 12) & 896) | ((i25 << 3) & 112) | 3080 | ((i25 << 6) & 57344), 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            modifier5 = modifier4;
            paddingValues4 = paddingValues3;
            pageSize3 = pageSize2;
            i29 = i27;
            f4 = f3;
            horizontal2 = centerHorizontally;
            snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
            z6 = z5;
            function3 = function2;
            z7 = z4;
            nestedScrollConnection3 = nestedScrollConnection2;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i2 & 1) != 0) {
                if (i30 != 0) {
                    modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                } else {
                    paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                }
                if (i8 != 0) {
                    pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                } else {
                    pageSize2 = pageSize;
                }
                if (i10 != 0) {
                    i27 = 0;
                } else {
                    i27 = i;
                }
                if (i12 != 0) {
                    fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                } else {
                    fM5795constructorimpl = f2;
                }
                if (i14 != 0) {
                    centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                }
                if ((i4 & 128) != 0) {
                    snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                    i19 &= -29360129;
                } else {
                    snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                }
                if (i16 != 0) {
                    z3 = true;
                } else {
                    z3 = z;
                }
                if (i18 == 0) {
                }
                if (i21 != 0) {
                    function2 = null;
                } else {
                    function2 = function1;
                }
                if (i24 != 0) {
                    composerStartRestartGroup.startReplaceableGroup(1157296644);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(pagerState);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    i25 &= -113;
                    nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                } else {
                    nestedScrollConnection2 = nestedScrollConnection;
                    i25 = i25;
                }
                f3 = fM5795constructorimpl;
                paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                modifier4 = modifier3;
                int i31111111111111110 = i19;
                z5 = z3;
                i28 = i31111111111111110;
            } else {
                if (i30 != 0) {
                    modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                } else {
                    paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                }
                if (i8 != 0) {
                    pageSize2 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE;
                } else {
                    pageSize2 = pageSize;
                }
                if (i10 != 0) {
                    i27 = 0;
                } else {
                    i27 = i;
                }
                if (i12 != 0) {
                    fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                } else {
                    fM5795constructorimpl = f2;
                }
                if (i14 != 0) {
                    centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                }
                if ((i4 & 128) != 0) {
                    snapFlingBehaviorFlingBehavior = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, null, 0.0f, composerStartRestartGroup, (i19 & 14) | 2097152, 62);
                    i19 &= -29360129;
                } else {
                    snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                }
                if (i16 != 0) {
                    z3 = true;
                } else {
                    z3 = z;
                }
                if (i18 == 0) {
                }
                if (i21 != 0) {
                    function2 = null;
                } else {
                    function2 = function1;
                }
                if (i24 != 0) {
                    composerStartRestartGroup.startReplaceableGroup(1157296644);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(pagerState);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = androidx.compose.foundation.pager.PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, androidx.compose.foundation.gestures.Orientation.Vertical);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    i25 &= -113;
                    nestedScrollConnection2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) objRememberedValue;
                } else {
                    nestedScrollConnection2 = nestedScrollConnection;
                    i25 = i25;
                }
                f3 = fM5795constructorimpl;
                paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                modifier4 = modifier3;
                int i31111111111111111 = i19;
                z5 = z3;
                i28 = i31111111111111111;
            }
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1457068767, i28, i25, "androidx.compose.foundation.pager.VerticalPager (Pager.kt:204)");
            }
            composer2 = composerStartRestartGroup;
            int i31111111111111112 = i28 >> 6;
            int i31111111111111113 = ((i28 >> 3) & 14) | 24576 | ((i28 << 3) & 112) | (i28 & 896) | ((i28 >> 18) & 7168) | (i31111111111111112 & 458752) | (i31111111111111112 & 3670016);
            int i31111111111111114 = i28 << 9;
            androidx.compose.foundation.pager.LazyLayoutPagerKt.m848Pagerfs30GE4(modifier4, pagerState, paddingValues3, z4, androidx.compose.foundation.gestures.Orientation.Vertical, snapFlingBehaviorFlingBehavior, z5, i27, f3, pageSize2, nestedScrollConnection2, function2, centerHorizontally, androidx.compose.ui.Alignment.INSTANCE.getCenterVertically(), function4, composer2, i31111111111111113 | (29360128 & i31111111111111114) | (i31111111111111114 & 234881024) | ((i28 << 18) & 1879048192), ((i28 >> 12) & 896) | ((i25 << 3) & 112) | 3080 | ((i25 << 6) & 57344), 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            modifier5 = modifier4;
            paddingValues4 = paddingValues3;
            pageSize3 = pageSize2;
            i29 = i27;
            f4 = f3;
            horizontal2 = centerHorizontally;
            snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
            z6 = z5;
            function3 = function2;
            z7 = z4;
            nestedScrollConnection3 = nestedScrollConnection2;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.pager.PagerKt$VerticalPager$2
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

                public final void invoke(androidx.compose.runtime.Composer composer3, int i31111111111111115) {
                    androidx.compose.foundation.pager.PagerKt.m854VerticalPagerxYaah8o(pagerState, modifier5, paddingValues4, pageSize3, i29, f4, horizontal2, snapFlingBehavior2, z6, z7, function3, nestedScrollConnection3, function4, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i3), i4);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider SnapLayoutInfoProvider(final androidx.compose.foundation.pager.PagerState pagerState, final androidx.compose.foundation.pager.PagerSnapDistance pagerSnapDistance, final androidx.compose.animation.core.DecayAnimationSpec<java.lang.Float> decayAnimationSpec, final float f) {
        return new androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider() { // from class: androidx.compose.foundation.pager.PagerKt.SnapLayoutInfoProvider.1
            public final boolean isValidDistance(float f2) {
                return (f2 == Float.POSITIVE_INFINITY || f2 == Float.NEGATIVE_INFINITY) ? false : true;
            }

            public final androidx.compose.foundation.pager.PagerLayoutInfo getLayoutInfo() {
                return pagerState.getLayoutInfo();
            }

            @Override // androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider
            public float calculateSnappingOffset(float currentVelocity) {
                kotlin.Pair<java.lang.Float, java.lang.Float> pairSearchForSnappingBounds = searchForSnappingBounds();
                float fFloatValue = pairSearchForSnappingBounds.component1().floatValue();
                float fFloatValue2 = pairSearchForSnappingBounds.component2().floatValue();
                boolean zIsScrollingForward = androidx.compose.foundation.pager.PagerKt.isScrollingForward(pagerState);
                float fDragGestureDelta = androidx.compose.foundation.pager.PagerKt.dragGestureDelta(pagerState) / getLayoutInfo().getPageSize();
                float f2 = fDragGestureDelta - ((int) fDragGestureDelta);
                int iCalculateFinalSnappingItem = androidx.compose.foundation.gestures.snapping.LazyListSnapLayoutInfoProviderKt.calculateFinalSnappingItem(pagerState.getDensity(), currentVelocity);
                if (androidx.compose.foundation.gestures.snapping.FinalSnappingItem.m494equalsimpl0(iCalculateFinalSnappingItem, androidx.compose.foundation.gestures.snapping.FinalSnappingItem.INSTANCE.m498getClosestItembbeMdSM())) {
                    fFloatValue = java.lang.Math.abs(f2) > f ? fFloatValue2 : fFloatValue2;
                } else if (!androidx.compose.foundation.gestures.snapping.FinalSnappingItem.m494equalsimpl0(iCalculateFinalSnappingItem, androidx.compose.foundation.gestures.snapping.FinalSnappingItem.INSTANCE.m499getNextItembbeMdSM())) {
                    if (!androidx.compose.foundation.gestures.snapping.FinalSnappingItem.m494equalsimpl0(iCalculateFinalSnappingItem, androidx.compose.foundation.gestures.snapping.FinalSnappingItem.INSTANCE.m500getPreviousItembbeMdSM())) {
                        fFloatValue = 0.0f;
                    }
                }
                if (isValidDistance(fFloatValue)) {
                    return fFloatValue;
                }
                return 0.0f;
            }

            @Override // androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider
            public float calculateApproachOffset(float initialVelocity) {
                int firstVisiblePage;
                int pageSize$foundation_release = pagerState.getPageSize$foundation_release() + pagerState.getPageSpacing$foundation_release();
                float fCalculateTargetValue = androidx.compose.animation.core.DecayAnimationSpecKt.calculateTargetValue(decayAnimationSpec, 0.0f, initialVelocity);
                if (initialVelocity < 0.0f) {
                    firstVisiblePage = pagerState.getFirstVisiblePage() + 1;
                } else {
                    firstVisiblePage = pagerState.getFirstVisiblePage();
                }
                int iCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast(java.lang.Math.abs((kotlin.ranges.RangesKt.coerceIn(pagerSnapDistance.calculateTargetPage(firstVisiblePage, kotlin.ranges.RangesKt.coerceIn(((int) (fCalculateTargetValue / pageSize$foundation_release)) + firstVisiblePage, 0, pagerState.getPageCount()), initialVelocity, pagerState.getPageSize$foundation_release(), pagerState.getPageSpacing$foundation_release()), 0, pagerState.getPageCount()) - firstVisiblePage) * pageSize$foundation_release) - pageSize$foundation_release, 0);
                if (iCoerceAtLeast == 0) {
                    return iCoerceAtLeast;
                }
                return java.lang.Math.signum(initialVelocity) * iCoerceAtLeast;
            }

            private final kotlin.Pair<java.lang.Float, java.lang.Float> searchForSnappingBounds() {
                int pageSize$foundation_release = pagerState.getPageSize$foundation_release() + pagerState.getPageSpacing$foundation_release();
                int currentPage = pagerState.getCurrentPage();
                int iCalculateCurrentPageLayoutOffset = androidx.compose.foundation.pager.PagerMeasurePolicyKt.calculateCurrentPageLayoutOffset(pagerState, pageSize$foundation_release);
                int size = getLayoutInfo().getVisiblePagesInfo().size() / 2;
                int i = iCalculateCurrentPageLayoutOffset;
                float f2 = Float.NEGATIVE_INFINITY;
                float f3 = Float.POSITIVE_INFINITY;
                for (int i2 = currentPage; i2 >= kotlin.ranges.RangesKt.coerceAtLeast(currentPage - size, 0); i2--) {
                    float fCalculateDistanceToDesiredSnapPosition = androidx.compose.foundation.gestures.snapping.SnapPositionInLayoutKt.calculateDistanceToDesiredSnapPosition(androidx.compose.foundation.pager.PagerLayoutInfoKt.getMainAxisViewportSize(getLayoutInfo()), getLayoutInfo().getBeforeContentPadding(), getLayoutInfo().getAfterContentPadding(), getLayoutInfo().getPageSize(), i, i2, androidx.compose.foundation.pager.PagerStateKt.getSnapAlignmentStartToStart());
                    if (fCalculateDistanceToDesiredSnapPosition <= 0.0f && fCalculateDistanceToDesiredSnapPosition > f2) {
                        f2 = fCalculateDistanceToDesiredSnapPosition;
                    }
                    if (fCalculateDistanceToDesiredSnapPosition >= 0.0f && fCalculateDistanceToDesiredSnapPosition < f3) {
                        f3 = fCalculateDistanceToDesiredSnapPosition;
                    }
                    i -= pageSize$foundation_release;
                }
                int i3 = iCalculateCurrentPageLayoutOffset + pageSize$foundation_release;
                for (int i4 = currentPage + 1; i4 <= kotlin.ranges.RangesKt.coerceAtMost(currentPage + size, pagerState.getPageCount() - 1); i4++) {
                    float fCalculateDistanceToDesiredSnapPosition2 = androidx.compose.foundation.gestures.snapping.SnapPositionInLayoutKt.calculateDistanceToDesiredSnapPosition(androidx.compose.foundation.pager.PagerLayoutInfoKt.getMainAxisViewportSize(getLayoutInfo()), getLayoutInfo().getBeforeContentPadding(), getLayoutInfo().getAfterContentPadding(), getLayoutInfo().getPageSize(), i3, i4, androidx.compose.foundation.pager.PagerStateKt.getSnapAlignmentStartToStart());
                    if (fCalculateDistanceToDesiredSnapPosition2 >= 0.0f && fCalculateDistanceToDesiredSnapPosition2 < f3) {
                        f3 = fCalculateDistanceToDesiredSnapPosition2;
                    }
                    if (fCalculateDistanceToDesiredSnapPosition2 <= 0.0f && fCalculateDistanceToDesiredSnapPosition2 > f2) {
                        f2 = fCalculateDistanceToDesiredSnapPosition2;
                    }
                    i3 += pageSize$foundation_release;
                }
                if (f2 == Float.NEGATIVE_INFINITY) {
                    f2 = f3;
                }
                if (f3 == Float.POSITIVE_INFINITY) {
                    f3 = f2;
                }
                return kotlin.TuplesKt.to(java.lang.Float.valueOf(f2), java.lang.Float.valueOf(f3));
            }
        };
    }

    public static final androidx.compose.ui.Modifier pagerSemantics(androidx.compose.ui.Modifier modifier, final androidx.compose.foundation.pager.PagerState pagerState, final boolean z, androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(1509835088);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(pagerSemantics)P(1)912@43239L24:Pager.kt#g6yjnt");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1509835088, i, -1, "androidx.compose.foundation.pager.pagerSemantics (Pager.kt:911)");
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
        final kotlinx.coroutines.CoroutineScope coroutineScope = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
        composer.endReplaceableGroup();
        androidx.compose.ui.Modifier modifierThen = modifier.then(androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(androidx.compose.ui.Modifier.INSTANCE, false, new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.foundation.pager.PagerKt.pagerSemantics.1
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
                if (z) {
                    final androidx.compose.foundation.pager.PagerState pagerState2 = pagerState;
                    final kotlinx.coroutines.CoroutineScope coroutineScope2 = coroutineScope;
                    androidx.compose.ui.semantics.SemanticsPropertiesKt.pageUp$default(semanticsPropertyReceiver, null, new kotlin.jvm.functions.Function0<java.lang.Boolean>() { // from class: androidx.compose.foundation.pager.PagerKt.pagerSemantics.1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Boolean invoke() {
                            return java.lang.Boolean.valueOf(androidx.compose.foundation.pager.PagerKt.pagerSemantics$performBackwardPaging(pagerState2, coroutineScope2));
                        }
                    }, 1, null);
                    final androidx.compose.foundation.pager.PagerState pagerState3 = pagerState;
                    final kotlinx.coroutines.CoroutineScope coroutineScope3 = coroutineScope;
                    androidx.compose.ui.semantics.SemanticsPropertiesKt.pageDown$default(semanticsPropertyReceiver, null, new kotlin.jvm.functions.Function0<java.lang.Boolean>() { // from class: androidx.compose.foundation.pager.PagerKt.pagerSemantics.1.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Boolean invoke() {
                            return java.lang.Boolean.valueOf(androidx.compose.foundation.pager.PagerKt.pagerSemantics$performForwardPaging(pagerState3, coroutineScope3));
                        }
                    }, 1, null);
                    return;
                }
                final androidx.compose.foundation.pager.PagerState pagerState4 = pagerState;
                final kotlinx.coroutines.CoroutineScope coroutineScope4 = coroutineScope;
                androidx.compose.ui.semantics.SemanticsPropertiesKt.pageLeft$default(semanticsPropertyReceiver, null, new kotlin.jvm.functions.Function0<java.lang.Boolean>() { // from class: androidx.compose.foundation.pager.PagerKt.pagerSemantics.1.3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final java.lang.Boolean invoke() {
                        return java.lang.Boolean.valueOf(androidx.compose.foundation.pager.PagerKt.pagerSemantics$performBackwardPaging(pagerState4, coroutineScope4));
                    }
                }, 1, null);
                final androidx.compose.foundation.pager.PagerState pagerState5 = pagerState;
                final kotlinx.coroutines.CoroutineScope coroutineScope5 = coroutineScope;
                androidx.compose.ui.semantics.SemanticsPropertiesKt.pageRight$default(semanticsPropertyReceiver, null, new kotlin.jvm.functions.Function0<java.lang.Boolean>() { // from class: androidx.compose.foundation.pager.PagerKt.pagerSemantics.1.4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final java.lang.Boolean invoke() {
                        return java.lang.Boolean.valueOf(androidx.compose.foundation.pager.PagerKt.pagerSemantics$performForwardPaging(pagerState5, coroutineScope5));
                    }
                }, 1, null);
            }
        }, 1, null));
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return modifierThen;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean pagerSemantics$performForwardPaging(androidx.compose.foundation.pager.PagerState pagerState, kotlinx.coroutines.CoroutineScope coroutineScope) {
        if (!pagerState.getCanScrollForward()) {
            return false;
        }
        kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new androidx.compose.foundation.pager.PagerKt$pagerSemantics$performForwardPaging$1(pagerState, null), 3, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean pagerSemantics$performBackwardPaging(androidx.compose.foundation.pager.PagerState pagerState, kotlinx.coroutines.CoroutineScope coroutineScope) {
        if (!pagerState.getCanScrollBackward()) {
            return false;
        }
        kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new androidx.compose.foundation.pager.PagerKt$pagerSemantics$performBackwardPaging$1(pagerState, null), 3, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isScrollingForward(androidx.compose.foundation.pager.PagerState pagerState) {
        return dragGestureDelta(pagerState) < 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float dragGestureDelta(androidx.compose.foundation.pager.PagerState pagerState) {
        if (pagerState.getLayoutInfo().getOrientation() == androidx.compose.foundation.gestures.Orientation.Horizontal) {
            return androidx.compose.ui.geometry.Offset.m3233getXimpl(pagerState.m863getUpDownDifferenceF1C5BW0$foundation_release());
        }
        return androidx.compose.ui.geometry.Offset.m3234getYimpl(pagerState.m863getUpDownDifferenceF1C5BW0$foundation_release());
    }
}
