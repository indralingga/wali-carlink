package androidx.compose.foundation.lazy.staggeredgrid;

/* JADX INFO: compiled from: LazyStaggeredGridDsl.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u009a\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0083\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u000b2\u0017\u0010\u0013\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00010\u0014¢\u0006\u0002\b\u0016H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0083\u0001\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\u001b\u001a\u00020\u000f2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u000b2\u0017\u0010\u0013\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00010\u0014¢\u0006\u0002\b\u0016H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a%\u0010 \u001a\u00020!2\u0006\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\b\u001a\u00020\tH\u0003¢\u0006\u0002\u0010\"\u001a%\u0010#\u001a\u00020!2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\tH\u0003¢\u0006\u0002\u0010$\u001aÐ\u0001\u0010%\u001a\u00020\u0001\"\u0004\b\u0000\u0010&*\u00020\u00152\f\u0010%\u001a\b\u0012\u0004\u0012\u0002H&0'2%\b\n\u0010(\u001a\u001f\u0012\u0013\u0012\u0011H&¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0004\u0012\u00020,\u0018\u00010\u00142%\b\u0006\u0010-\u001a\u001f\u0012\u0013\u0012\u0011H&¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0006\u0012\u0004\u0018\u00010,0\u00142%\b\n\u0010.\u001a\u001f\u0012\u0013\u0012\u0011H&¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0004\u0012\u00020/\u0018\u00010\u001423\b\u0004\u00100\u001a-\u0012\u0004\u0012\u000202\u0012\u0013\u0012\u0011H&¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0004\u0012\u00020\u000101¢\u0006\u0002\b3¢\u0006\u0002\b\u0016H\u0086\b¢\u0006\u0002\u00104\u001aÐ\u0001\u0010%\u001a\u00020\u0001\"\u0004\b\u0000\u0010&*\u00020\u00152\f\u0010%\u001a\b\u0012\u0004\u0012\u0002H&052%\b\n\u0010(\u001a\u001f\u0012\u0013\u0012\u0011H&¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0004\u0012\u00020,\u0018\u00010\u00142%\b\u0006\u0010-\u001a\u001f\u0012\u0013\u0012\u0011H&¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0006\u0012\u0004\u0018\u00010,0\u00142%\b\n\u0010.\u001a\u001f\u0012\u0013\u0012\u0011H&¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0004\u0012\u00020/\u0018\u00010\u001423\b\u0004\u00100\u001a-\u0012\u0004\u0012\u000202\u0012\u0013\u0012\u0011H&¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0004\u0012\u00020\u000101¢\u0006\u0002\b3¢\u0006\u0002\b\u0016H\u0086\b¢\u0006\u0002\u00106\u001a¤\u0002\u00107\u001a\u00020\u0001\"\u0004\b\u0000\u0010&*\u00020\u00152\f\u0010%\u001a\b\u0012\u0004\u0012\u0002H&0'2:\b\n\u0010(\u001a4\u0012\u0013\u0012\u001108¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(9\u0012\u0013\u0012\u0011H&¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0004\u0012\u00020,\u0018\u0001012:\b\u0006\u0010-\u001a4\u0012\u0013\u0012\u001108¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(9\u0012\u0013\u0012\u0011H&¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0006\u0012\u0004\u0018\u00010,012:\b\n\u0010.\u001a4\u0012\u0013\u0012\u001108¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(9\u0012\u0013\u0012\u0011H&¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0004\u0012\u00020/\u0018\u0001012H\b\u0004\u00100\u001aB\u0012\u0004\u0012\u000202\u0012\u0013\u0012\u001108¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(9\u0012\u0013\u0012\u0011H&¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0004\u0012\u00020\u00010:¢\u0006\u0002\b3¢\u0006\u0002\b\u0016H\u0086\b¢\u0006\u0002\u0010;\u001a¤\u0002\u00107\u001a\u00020\u0001\"\u0004\b\u0000\u0010&*\u00020\u00152\f\u0010%\u001a\b\u0012\u0004\u0012\u0002H&052:\b\n\u0010(\u001a4\u0012\u0013\u0012\u001108¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(9\u0012\u0013\u0012\u0011H&¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0004\u0012\u00020,\u0018\u0001012:\b\u0006\u0010-\u001a4\u0012\u0013\u0012\u001108¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(9\u0012\u0013\u0012\u0011H&¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0006\u0012\u0004\u0018\u00010,012:\b\n\u0010.\u001a4\u0012\u0013\u0012\u001108¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(9\u0012\u0013\u0012\u0011H&¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0004\u0012\u00020/\u0018\u0001012H\b\u0004\u00100\u001aB\u0012\u0004\u0012\u000202\u0012\u0013\u0012\u001108¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(9\u0012\u0013\u0012\u0011H&¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0004\u0012\u00020\u00010:¢\u0006\u0002\b3¢\u0006\u0002\b\u0016H\u0086\b¢\u0006\u0002\u0010<\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006="}, d2 = {"LazyHorizontalStaggeredGrid", "", "rows", "Landroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridCells;", "modifier", "Landroidx/compose/ui/Modifier;", "state", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "reverseLayout", "", "verticalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "horizontalItemSpacing", "Landroidx/compose/ui/unit/Dp;", "flingBehavior", "Landroidx/compose/foundation/gestures/FlingBehavior;", "userScrollEnabled", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridScope;", "Lkotlin/ExtensionFunctionType;", "LazyHorizontalStaggeredGrid-cJHQLPU", "(Landroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridCells;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/layout/Arrangement$Vertical;FLandroidx/compose/foundation/gestures/FlingBehavior;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "LazyVerticalStaggeredGrid", "columns", "verticalItemSpacing", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "LazyVerticalStaggeredGrid-zadm560", "(Landroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridCells;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;Landroidx/compose/foundation/layout/PaddingValues;ZFLandroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/gestures/FlingBehavior;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "rememberColumnSlots", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyGridStaggeredGridSlotsProvider;", "(Landroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridCells;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/lazy/staggeredgrid/LazyGridStaggeredGridSlotsProvider;", "rememberRowSlots", "(Landroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridCells;Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/lazy/staggeredgrid/LazyGridStaggeredGridSlotsProvider;", "items", "T", "", "key", "Lkotlin/ParameterName;", androidx.autofill.HintConstants.AUTOFILL_HINT_NAME, "item", "", "contentType", "span", "Landroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridItemSpan;", "itemContent", "Lkotlin/Function2;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemScope;", "Landroidx/compose/runtime/Composable;", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridScope;[Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V", "", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridScope;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V", "itemsIndexed", "", "index", "Lkotlin/Function3;", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridScope;[Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function5;)V", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridScope;Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function5;)V", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LazyStaggeredGridDslKt {
    /* JADX WARN: Code duplicated, block: B:100:0x0123  */
    /* JADX WARN: Code duplicated, block: B:103:0x0128  */
    /* JADX WARN: Code duplicated, block: B:109:0x014a  */
    /* JADX WARN: Code duplicated, block: B:111:0x0154  */
    /* JADX WARN: Code duplicated, block: B:122:0x0177 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:123:0x0179  */
    /* JADX WARN: Code duplicated, block: B:124:0x017e  */
    /* JADX WARN: Code duplicated, block: B:127:0x0183  */
    /* JADX WARN: Code duplicated, block: B:128:0x018b  */
    /* JADX WARN: Code duplicated, block: B:130:0x018f  */
    /* JADX WARN: Code duplicated, block: B:131:0x0199  */
    /* JADX WARN: Code duplicated, block: B:133:0x019c  */
    /* JADX WARN: Code duplicated, block: B:135:0x019f  */
    /* JADX WARN: Code duplicated, block: B:136:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:138:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:139:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:142:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:143:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:145:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:146:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:149:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:152:0x023b  */
    /* JADX WARN: Code duplicated, block: B:156:0x0249  */
    /* JADX WARN: Code duplicated, block: B:158:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004b  */
    /* JADX WARN: Code duplicated, block: B:29:0x0051  */
    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Code duplicated, block: B:32:0x0058  */
    /* JADX WARN: Code duplicated, block: B:34:0x0060  */
    /* JADX WARN: Code duplicated, block: B:35:0x0063  */
    /* JADX WARN: Code duplicated, block: B:40:0x0070  */
    /* JADX WARN: Code duplicated, block: B:41:0x0073  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077  */
    /* JADX WARN: Code duplicated, block: B:45:0x007f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0082  */
    /* JADX WARN: Code duplicated, block: B:51:0x008e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0095  */
    /* JADX WARN: Code duplicated, block: B:54:0x009b  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:76:0x00dd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:79:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:87:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:88:0x0102  */
    /* JADX WARN: Code duplicated, block: B:92:0x010a  */
    /* JADX WARN: Code duplicated, block: B:93:0x010e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0113  */
    /* JADX WARN: Code duplicated, block: B:97:0x011b  */
    /* JADX WARN: Code duplicated, block: B:98:0x011e  */
    /* JADX INFO: renamed from: LazyVerticalStaggeredGrid-zadm560, reason: not valid java name */
    public static final void m813LazyVerticalStaggeredGridzadm560(final androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells staggeredGridCells, androidx.compose.ui.Modifier modifier, androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState lazyStaggeredGridState, androidx.compose.foundation.layout.PaddingValues paddingValues, boolean z, float f, androidx.compose.foundation.layout.Arrangement.Horizontal horizontal, androidx.compose.foundation.gestures.FlingBehavior flingBehavior, boolean z2, final kotlin.jvm.functions.Function1<? super androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScope, kotlin.Unit> function1, androidx.compose.runtime.Composer composer, final int i, final int i2) {
        int i3;
        int i4;
        int i5;
        androidx.compose.foundation.layout.PaddingValues paddingValues2;
        int i6;
        int i7;
        boolean z3;
        int i8;
        int i9;
        float f2;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        androidx.compose.ui.Modifier.Companion companion;
        androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState lazyStaggeredGridStateRememberLazyStaggeredGridState;
        androidx.compose.foundation.layout.PaddingValues paddingValuesM619PaddingValues0680j_4;
        float fM5795constructorimpl;
        androidx.compose.foundation.layout.Arrangement.HorizontalOrVertical horizontalOrVerticalM535spacedBy0680j_4;
        androidx.compose.foundation.gestures.FlingBehavior flingBehavior2;
        int i16;
        boolean z4;
        boolean z5;
        final float f3;
        final boolean z6;
        final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState lazyStaggeredGridState2;
        final androidx.compose.foundation.layout.Arrangement.Horizontal horizontal2;
        final boolean z7;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(1695323794);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(LazyVerticalStaggeredGrid)P(!1,5,7,2,6,9:c#ui.unit.Dp,4,3,8)64@3068L32,69@3365L15,83@3878L67,73@3476L502:LazyStaggeredGridDsl.kt#fzvcnm");
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (composerStartRestartGroup.changed(staggeredGridCells) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i17 = i2 & 2;
        if (i17 == 0) {
            if ((i & 112) == 0) {
                i3 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                i3 |= 128;
            }
            i5 = i2 & 8;
            if (i5 != 0) {
                if ((i & 7168) == 0) {
                    paddingValues2 = paddingValues;
                    if (composerStartRestartGroup.changed(paddingValues2)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i3 |= i6;
                }
                i7 = i2 & 16;
                if (i7 != 0) {
                    if ((i & 57344) == 0) {
                        z3 = z;
                        if (composerStartRestartGroup.changed(z3)) {
                            i8 = 16384;
                        } else {
                            i8 = 8192;
                        }
                        i3 |= i8;
                    }
                    i9 = i2 & 32;
                    if (i9 != 0) {
                        i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                        f2 = f;
                    } else {
                        f2 = f;
                        if ((i & 458752) == 0) {
                            if (composerStartRestartGroup.changed(f2)) {
                                i10 = 131072;
                            } else {
                                i10 = 65536;
                            }
                            i3 |= i10;
                        }
                    }
                    i11 = i2 & 64;
                    if (i11 != 0) {
                        i3 |= 1572864;
                    } else if ((i & 3670016) == 0) {
                        if (composerStartRestartGroup.changed(horizontal)) {
                            i12 = 1048576;
                        } else {
                            i12 = 524288;
                        }
                        i3 |= i12;
                    }
                    if ((i & 29360128) != 0) {
                        i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(flingBehavior)) ? 4194304 : 8388608;
                    }
                    i13 = i2 & 256;
                    if (i13 != 0) {
                        i3 |= 100663296;
                    } else if ((i & 234881024) == 0) {
                        if (composerStartRestartGroup.changed(z2)) {
                            i14 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                        } else {
                            i14 = 33554432;
                        }
                        i3 |= i14;
                    }
                    if ((i2 & 512) != 0) {
                        i3 |= 805306368;
                    } else if ((1879048192 & i) != 0) {
                        if (composerStartRestartGroup.changedInstance(function1)) {
                            i15 = 536870912;
                        } else {
                            i15 = 268435456;
                        }
                        i3 |= i15;
                    }
                    if (i4 == 4 || (1533916891 & i3) != 306783378 || !composerStartRestartGroup.getSkipping()) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                            if (i17 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i4 != 0) {
                                lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                                i3 &= -897;
                            } else {
                                lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                            }
                            if (i5 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                            } else {
                                fM5795constructorimpl = f2;
                            }
                            if (i11 != 0) {
                                horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                horizontalOrVerticalM535spacedBy0680j_4 = horizontal;
                            }
                            if ((i2 & 128) != 0) {
                                flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                                i3 &= -29360129;
                            } else {
                                flingBehavior2 = flingBehavior;
                            }
                            if (i13 != 0) {
                                i16 = i3;
                                z4 = true;
                                z5 = z3;
                            } else {
                                i16 = i3;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(1695323794, i16, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                            }
                            int i18 = i16 >> 3;
                            int i19 = i16 << 3;
                            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridKt.m818LazyStaggeredGridLJWHXA8(lazyStaggeredGridStateRememberLazyStaggeredGridState, androidx.compose.foundation.gestures.Orientation.Vertical, rememberColumnSlots(staggeredGridCells, horizontalOrVerticalM535spacedBy0680j_4, paddingValuesM619PaddingValues0680j_4, composerStartRestartGroup, (i18 & 896) | (i16 & 14) | ((i16 >> 15) & 112)), companion, paddingValuesM619PaddingValues0680j_4, z5, flingBehavior2, z4, fM5795constructorimpl, horizontalOrVerticalM535spacedBy0680j_4.getSpacing(), function1, composerStartRestartGroup, ((i16 << 6) & 7168) | 56 | (i19 & 57344) | (i19 & 458752) | (i18 & 3670016) | (i18 & 29360128) | ((i16 << 9) & 234881024), (i16 >> 27) & 14, 0);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                            f3 = fM5795constructorimpl;
                            z6 = z4;
                            lazyStaggeredGridState2 = lazyStaggeredGridStateRememberLazyStaggeredGridState;
                            horizontal2 = horizontalOrVerticalM535spacedBy0680j_4;
                            z7 = z5;
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            if (i4 != 0) {
                                i3 &= -897;
                            }
                            if ((i2 & 128) != 0) {
                                i3 &= -29360129;
                            }
                            companion = modifier;
                            lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                            horizontalOrVerticalM535spacedBy0680j_4 = horizontal;
                            flingBehavior2 = flingBehavior;
                            i16 = i3;
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            fM5795constructorimpl = f2;
                        }
                        z5 = z3;
                        z4 = z2;
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(1695323794, i16, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                        }
                        int i110 = i16 >> 3;
                        int i111 = i16 << 3;
                        androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridKt.m818LazyStaggeredGridLJWHXA8(lazyStaggeredGridStateRememberLazyStaggeredGridState, androidx.compose.foundation.gestures.Orientation.Vertical, rememberColumnSlots(staggeredGridCells, horizontalOrVerticalM535spacedBy0680j_4, paddingValuesM619PaddingValues0680j_4, composerStartRestartGroup, (i110 & 896) | (i16 & 14) | ((i16 >> 15) & 112)), companion, paddingValuesM619PaddingValues0680j_4, z5, flingBehavior2, z4, fM5795constructorimpl, horizontalOrVerticalM535spacedBy0680j_4.getSpacing(), function1, composerStartRestartGroup, ((i16 << 6) & 7168) | 56 | (i111 & 57344) | (i111 & 458752) | (i110 & 3670016) | (i110 & 29360128) | ((i16 << 9) & 234881024), (i16 >> 27) & 14, 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        f3 = fM5795constructorimpl;
                        z6 = z4;
                        lazyStaggeredGridState2 = lazyStaggeredGridStateRememberLazyStaggeredGridState;
                        horizontal2 = horizontalOrVerticalM535spacedBy0680j_4;
                        z7 = z5;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        companion = modifier;
                        lazyStaggeredGridState2 = lazyStaggeredGridState;
                        horizontal2 = horizontal;
                        flingBehavior2 = flingBehavior;
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        f3 = f2;
                        z7 = z3;
                        z6 = z2;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final androidx.compose.ui.Modifier modifier2 = companion;
                        final androidx.compose.foundation.layout.PaddingValues paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        final androidx.compose.foundation.gestures.FlingBehavior flingBehavior3 = flingBehavior2;
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1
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
                                androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.m813LazyVerticalStaggeredGridzadm560(staggeredGridCells, modifier2, lazyStaggeredGridState2, paddingValues3, z7, f3, horizontal2, flingBehavior3, z6, function1, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i3 |= 24576;
                z3 = z;
                i9 = i2 & 32;
                if (i9 != 0) {
                    i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    f2 = f;
                } else {
                    f2 = f;
                    if ((i & 458752) == 0) {
                        if (composerStartRestartGroup.changed(f2)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i3 |= i10;
                    }
                }
                i11 = i2 & 64;
                if (i11 != 0) {
                    i3 |= 1572864;
                } else if ((i & 3670016) == 0) {
                    if (composerStartRestartGroup.changed(horizontal)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i3 |= i12;
                }
                if ((i & 29360128) != 0) {
                    i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(flingBehavior)) ? 4194304 : 8388608;
                }
                i13 = i2 & 256;
                if (i13 != 0) {
                    i3 |= 100663296;
                } else if ((i & 234881024) == 0) {
                    if (composerStartRestartGroup.changed(z2)) {
                        i14 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                    } else {
                        i14 = 33554432;
                    }
                    i3 |= i14;
                }
                if ((i2 & 512) != 0) {
                    i3 |= 805306368;
                } else if ((1879048192 & i) != 0) {
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i15 = 536870912;
                    } else {
                        i15 = 268435456;
                    }
                    i3 |= i15;
                }
                if (i4 == 4) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i17 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i4 != 0) {
                            lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                            i3 &= -897;
                        } else {
                            lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                        }
                        if (i5 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i11 != 0) {
                            horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            horizontalOrVerticalM535spacedBy0680j_4 = horizontal;
                        }
                        if ((i2 & 128) != 0) {
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        if (i13 != 0) {
                            i16 = i3;
                            z4 = true;
                            z5 = z3;
                        } else {
                            i16 = i3;
                            z5 = z3;
                            z4 = z2;
                        }
                    } else {
                        if (i17 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i4 != 0) {
                            lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                            i3 &= -897;
                        } else {
                            lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                        }
                        if (i5 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i11 != 0) {
                            horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            horizontalOrVerticalM535spacedBy0680j_4 = horizontal;
                        }
                        if ((i2 & 128) != 0) {
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        if (i13 != 0) {
                            i16 = i3;
                            z4 = true;
                            z5 = z3;
                        } else {
                            i16 = i3;
                            z5 = z3;
                            z4 = z2;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1695323794, i16, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                    }
                    int i112 = i16 >> 3;
                    int i113 = i16 << 3;
                    androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridKt.m818LazyStaggeredGridLJWHXA8(lazyStaggeredGridStateRememberLazyStaggeredGridState, androidx.compose.foundation.gestures.Orientation.Vertical, rememberColumnSlots(staggeredGridCells, horizontalOrVerticalM535spacedBy0680j_4, paddingValuesM619PaddingValues0680j_4, composerStartRestartGroup, (i112 & 896) | (i16 & 14) | ((i16 >> 15) & 112)), companion, paddingValuesM619PaddingValues0680j_4, z5, flingBehavior2, z4, fM5795constructorimpl, horizontalOrVerticalM535spacedBy0680j_4.getSpacing(), function1, composerStartRestartGroup, ((i16 << 6) & 7168) | 56 | (i113 & 57344) | (i113 & 458752) | (i112 & 3670016) | (i112 & 29360128) | ((i16 << 9) & 234881024), (i16 >> 27) & 14, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    f3 = fM5795constructorimpl;
                    z6 = z4;
                    lazyStaggeredGridState2 = lazyStaggeredGridStateRememberLazyStaggeredGridState;
                    horizontal2 = horizontalOrVerticalM535spacedBy0680j_4;
                    z7 = z5;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i17 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i4 != 0) {
                            lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                            i3 &= -897;
                        } else {
                            lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                        }
                        if (i5 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i11 != 0) {
                            horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            horizontalOrVerticalM535spacedBy0680j_4 = horizontal;
                        }
                        if ((i2 & 128) != 0) {
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        if (i13 != 0) {
                            i16 = i3;
                            z4 = true;
                            z5 = z3;
                        } else {
                            i16 = i3;
                            z5 = z3;
                            z4 = z2;
                        }
                    } else {
                        if (i17 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i4 != 0) {
                            lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                            i3 &= -897;
                        } else {
                            lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                        }
                        if (i5 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i11 != 0) {
                            horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            horizontalOrVerticalM535spacedBy0680j_4 = horizontal;
                        }
                        if ((i2 & 128) != 0) {
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        if (i13 != 0) {
                            i16 = i3;
                            z4 = true;
                            z5 = z3;
                        } else {
                            i16 = i3;
                            z5 = z3;
                            z4 = z2;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1695323794, i16, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                    }
                    int i114 = i16 >> 3;
                    int i115 = i16 << 3;
                    androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridKt.m818LazyStaggeredGridLJWHXA8(lazyStaggeredGridStateRememberLazyStaggeredGridState, androidx.compose.foundation.gestures.Orientation.Vertical, rememberColumnSlots(staggeredGridCells, horizontalOrVerticalM535spacedBy0680j_4, paddingValuesM619PaddingValues0680j_4, composerStartRestartGroup, (i114 & 896) | (i16 & 14) | ((i16 >> 15) & 112)), companion, paddingValuesM619PaddingValues0680j_4, z5, flingBehavior2, z4, fM5795constructorimpl, horizontalOrVerticalM535spacedBy0680j_4.getSpacing(), function1, composerStartRestartGroup, ((i16 << 6) & 7168) | 56 | (i115 & 57344) | (i115 & 458752) | (i114 & 3670016) | (i114 & 29360128) | ((i16 << 9) & 234881024), (i16 >> 27) & 14, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    f3 = fM5795constructorimpl;
                    z6 = z4;
                    lazyStaggeredGridState2 = lazyStaggeredGridStateRememberLazyStaggeredGridState;
                    horizontal2 = horizontalOrVerticalM535spacedBy0680j_4;
                    z7 = z5;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final androidx.compose.ui.Modifier modifier3 = companion;
                    final androidx.compose.foundation.layout.PaddingValues paddingValues4 = paddingValuesM619PaddingValues0680j_4;
                    final androidx.compose.foundation.gestures.FlingBehavior flingBehavior4 = flingBehavior2;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1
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
                            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.m813LazyVerticalStaggeredGridzadm560(staggeredGridCells, modifier3, lazyStaggeredGridState2, paddingValues4, z7, f3, horizontal2, flingBehavior4, z6, function1, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 3072;
            paddingValues2 = paddingValues;
            i7 = i2 & 16;
            if (i7 != 0) {
                if ((i & 57344) == 0) {
                    z3 = z;
                    if (composerStartRestartGroup.changed(z3)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i3 |= i8;
                }
                i9 = i2 & 32;
                if (i9 != 0) {
                    i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    f2 = f;
                } else {
                    f2 = f;
                    if ((i & 458752) == 0) {
                        if (composerStartRestartGroup.changed(f2)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i3 |= i10;
                    }
                }
                i11 = i2 & 64;
                if (i11 != 0) {
                    i3 |= 1572864;
                } else if ((i & 3670016) == 0) {
                    if (composerStartRestartGroup.changed(horizontal)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i3 |= i12;
                }
                if ((i & 29360128) != 0) {
                    i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(flingBehavior)) ? 4194304 : 8388608;
                }
                i13 = i2 & 256;
                if (i13 != 0) {
                    i3 |= 100663296;
                } else if ((i & 234881024) == 0) {
                    if (composerStartRestartGroup.changed(z2)) {
                        i14 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                    } else {
                        i14 = 33554432;
                    }
                    i3 |= i14;
                }
                if ((i2 & 512) != 0) {
                    i3 |= 805306368;
                } else if ((1879048192 & i) != 0) {
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i15 = 536870912;
                    } else {
                        i15 = 268435456;
                    }
                    i3 |= i15;
                }
                if (i4 == 4) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i17 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i4 != 0) {
                            lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                            i3 &= -897;
                        } else {
                            lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                        }
                        if (i5 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i11 != 0) {
                            horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            horizontalOrVerticalM535spacedBy0680j_4 = horizontal;
                        }
                        if ((i2 & 128) != 0) {
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        if (i13 != 0) {
                            i16 = i3;
                            z4 = true;
                            z5 = z3;
                        } else {
                            i16 = i3;
                            z5 = z3;
                            z4 = z2;
                        }
                    } else {
                        if (i17 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i4 != 0) {
                            lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                            i3 &= -897;
                        } else {
                            lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                        }
                        if (i5 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i11 != 0) {
                            horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            horizontalOrVerticalM535spacedBy0680j_4 = horizontal;
                        }
                        if ((i2 & 128) != 0) {
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        if (i13 != 0) {
                            i16 = i3;
                            z4 = true;
                            z5 = z3;
                        } else {
                            i16 = i3;
                            z5 = z3;
                            z4 = z2;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1695323794, i16, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                    }
                    int i116 = i16 >> 3;
                    int i117 = i16 << 3;
                    androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridKt.m818LazyStaggeredGridLJWHXA8(lazyStaggeredGridStateRememberLazyStaggeredGridState, androidx.compose.foundation.gestures.Orientation.Vertical, rememberColumnSlots(staggeredGridCells, horizontalOrVerticalM535spacedBy0680j_4, paddingValuesM619PaddingValues0680j_4, composerStartRestartGroup, (i116 & 896) | (i16 & 14) | ((i16 >> 15) & 112)), companion, paddingValuesM619PaddingValues0680j_4, z5, flingBehavior2, z4, fM5795constructorimpl, horizontalOrVerticalM535spacedBy0680j_4.getSpacing(), function1, composerStartRestartGroup, ((i16 << 6) & 7168) | 56 | (i117 & 57344) | (i117 & 458752) | (i116 & 3670016) | (i116 & 29360128) | ((i16 << 9) & 234881024), (i16 >> 27) & 14, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    f3 = fM5795constructorimpl;
                    z6 = z4;
                    lazyStaggeredGridState2 = lazyStaggeredGridStateRememberLazyStaggeredGridState;
                    horizontal2 = horizontalOrVerticalM535spacedBy0680j_4;
                    z7 = z5;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i17 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i4 != 0) {
                            lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                            i3 &= -897;
                        } else {
                            lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                        }
                        if (i5 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i11 != 0) {
                            horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            horizontalOrVerticalM535spacedBy0680j_4 = horizontal;
                        }
                        if ((i2 & 128) != 0) {
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        if (i13 != 0) {
                            i16 = i3;
                            z4 = true;
                            z5 = z3;
                        } else {
                            i16 = i3;
                            z5 = z3;
                            z4 = z2;
                        }
                    } else {
                        if (i17 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i4 != 0) {
                            lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                            i3 &= -897;
                        } else {
                            lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                        }
                        if (i5 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i11 != 0) {
                            horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            horizontalOrVerticalM535spacedBy0680j_4 = horizontal;
                        }
                        if ((i2 & 128) != 0) {
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        if (i13 != 0) {
                            i16 = i3;
                            z4 = true;
                            z5 = z3;
                        } else {
                            i16 = i3;
                            z5 = z3;
                            z4 = z2;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1695323794, i16, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                    }
                    int i118 = i16 >> 3;
                    int i119 = i16 << 3;
                    androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridKt.m818LazyStaggeredGridLJWHXA8(lazyStaggeredGridStateRememberLazyStaggeredGridState, androidx.compose.foundation.gestures.Orientation.Vertical, rememberColumnSlots(staggeredGridCells, horizontalOrVerticalM535spacedBy0680j_4, paddingValuesM619PaddingValues0680j_4, composerStartRestartGroup, (i118 & 896) | (i16 & 14) | ((i16 >> 15) & 112)), companion, paddingValuesM619PaddingValues0680j_4, z5, flingBehavior2, z4, fM5795constructorimpl, horizontalOrVerticalM535spacedBy0680j_4.getSpacing(), function1, composerStartRestartGroup, ((i16 << 6) & 7168) | 56 | (i119 & 57344) | (i119 & 458752) | (i118 & 3670016) | (i118 & 29360128) | ((i16 << 9) & 234881024), (i16 >> 27) & 14, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    f3 = fM5795constructorimpl;
                    z6 = z4;
                    lazyStaggeredGridState2 = lazyStaggeredGridStateRememberLazyStaggeredGridState;
                    horizontal2 = horizontalOrVerticalM535spacedBy0680j_4;
                    z7 = z5;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final androidx.compose.ui.Modifier modifier4 = companion;
                    final androidx.compose.foundation.layout.PaddingValues paddingValues5 = paddingValuesM619PaddingValues0680j_4;
                    final androidx.compose.foundation.gestures.FlingBehavior flingBehavior5 = flingBehavior2;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1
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
                            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.m813LazyVerticalStaggeredGridzadm560(staggeredGridCells, modifier4, lazyStaggeredGridState2, paddingValues5, z7, f3, horizontal2, flingBehavior5, z6, function1, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 24576;
            z3 = z;
            i9 = i2 & 32;
            if (i9 != 0) {
                i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                f2 = f;
            } else {
                f2 = f;
                if ((i & 458752) == 0) {
                    if (composerStartRestartGroup.changed(f2)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i3 |= i10;
                }
            }
            i11 = i2 & 64;
            if (i11 != 0) {
                i3 |= 1572864;
            } else if ((i & 3670016) == 0) {
                if (composerStartRestartGroup.changed(horizontal)) {
                    i12 = 1048576;
                } else {
                    i12 = 524288;
                }
                i3 |= i12;
            }
            if ((i & 29360128) != 0) {
                i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(flingBehavior)) ? 4194304 : 8388608;
            }
            i13 = i2 & 256;
            if (i13 != 0) {
                i3 |= 100663296;
            } else if ((i & 234881024) == 0) {
                if (composerStartRestartGroup.changed(z2)) {
                    i14 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                } else {
                    i14 = 33554432;
                }
                i3 |= i14;
            }
            if ((i2 & 512) != 0) {
                i3 |= 805306368;
            } else if ((1879048192 & i) != 0) {
                if (composerStartRestartGroup.changedInstance(function1)) {
                    i15 = 536870912;
                } else {
                    i15 = 268435456;
                }
                i3 |= i15;
            }
            if (i4 == 4) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i17 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i4 != 0) {
                        lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                        i3 &= -897;
                    } else {
                        lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                    }
                    if (i5 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f2;
                    }
                    if (i11 != 0) {
                        horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        horizontalOrVerticalM535spacedBy0680j_4 = horizontal;
                    }
                    if ((i2 & 128) != 0) {
                        flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    if (i13 != 0) {
                        i16 = i3;
                        z4 = true;
                        z5 = z3;
                    } else {
                        i16 = i3;
                        z5 = z3;
                        z4 = z2;
                    }
                } else {
                    if (i17 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i4 != 0) {
                        lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                        i3 &= -897;
                    } else {
                        lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                    }
                    if (i5 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f2;
                    }
                    if (i11 != 0) {
                        horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        horizontalOrVerticalM535spacedBy0680j_4 = horizontal;
                    }
                    if ((i2 & 128) != 0) {
                        flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    if (i13 != 0) {
                        i16 = i3;
                        z4 = true;
                        z5 = z3;
                    } else {
                        i16 = i3;
                        z5 = z3;
                        z4 = z2;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(1695323794, i16, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                }
                int i1110 = i16 >> 3;
                int i1111 = i16 << 3;
                androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridKt.m818LazyStaggeredGridLJWHXA8(lazyStaggeredGridStateRememberLazyStaggeredGridState, androidx.compose.foundation.gestures.Orientation.Vertical, rememberColumnSlots(staggeredGridCells, horizontalOrVerticalM535spacedBy0680j_4, paddingValuesM619PaddingValues0680j_4, composerStartRestartGroup, (i1110 & 896) | (i16 & 14) | ((i16 >> 15) & 112)), companion, paddingValuesM619PaddingValues0680j_4, z5, flingBehavior2, z4, fM5795constructorimpl, horizontalOrVerticalM535spacedBy0680j_4.getSpacing(), function1, composerStartRestartGroup, ((i16 << 6) & 7168) | 56 | (i1111 & 57344) | (i1111 & 458752) | (i1110 & 3670016) | (i1110 & 29360128) | ((i16 << 9) & 234881024), (i16 >> 27) & 14, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                f3 = fM5795constructorimpl;
                z6 = z4;
                lazyStaggeredGridState2 = lazyStaggeredGridStateRememberLazyStaggeredGridState;
                horizontal2 = horizontalOrVerticalM535spacedBy0680j_4;
                z7 = z5;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i17 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i4 != 0) {
                        lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                        i3 &= -897;
                    } else {
                        lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                    }
                    if (i5 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f2;
                    }
                    if (i11 != 0) {
                        horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        horizontalOrVerticalM535spacedBy0680j_4 = horizontal;
                    }
                    if ((i2 & 128) != 0) {
                        flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    if (i13 != 0) {
                        i16 = i3;
                        z4 = true;
                        z5 = z3;
                    } else {
                        i16 = i3;
                        z5 = z3;
                        z4 = z2;
                    }
                } else {
                    if (i17 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i4 != 0) {
                        lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                        i3 &= -897;
                    } else {
                        lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                    }
                    if (i5 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f2;
                    }
                    if (i11 != 0) {
                        horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        horizontalOrVerticalM535spacedBy0680j_4 = horizontal;
                    }
                    if ((i2 & 128) != 0) {
                        flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    if (i13 != 0) {
                        i16 = i3;
                        z4 = true;
                        z5 = z3;
                    } else {
                        i16 = i3;
                        z5 = z3;
                        z4 = z2;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(1695323794, i16, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                }
                int i1112 = i16 >> 3;
                int i1113 = i16 << 3;
                androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridKt.m818LazyStaggeredGridLJWHXA8(lazyStaggeredGridStateRememberLazyStaggeredGridState, androidx.compose.foundation.gestures.Orientation.Vertical, rememberColumnSlots(staggeredGridCells, horizontalOrVerticalM535spacedBy0680j_4, paddingValuesM619PaddingValues0680j_4, composerStartRestartGroup, (i1112 & 896) | (i16 & 14) | ((i16 >> 15) & 112)), companion, paddingValuesM619PaddingValues0680j_4, z5, flingBehavior2, z4, fM5795constructorimpl, horizontalOrVerticalM535spacedBy0680j_4.getSpacing(), function1, composerStartRestartGroup, ((i16 << 6) & 7168) | 56 | (i1113 & 57344) | (i1113 & 458752) | (i1112 & 3670016) | (i1112 & 29360128) | ((i16 << 9) & 234881024), (i16 >> 27) & 14, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                f3 = fM5795constructorimpl;
                z6 = z4;
                lazyStaggeredGridState2 = lazyStaggeredGridStateRememberLazyStaggeredGridState;
                horizontal2 = horizontalOrVerticalM535spacedBy0680j_4;
                z7 = z5;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier5 = companion;
                final androidx.compose.foundation.layout.PaddingValues paddingValues6 = paddingValuesM619PaddingValues0680j_4;
                final androidx.compose.foundation.gestures.FlingBehavior flingBehavior6 = flingBehavior2;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1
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
                        androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.m813LazyVerticalStaggeredGridzadm560(staggeredGridCells, modifier5, lazyStaggeredGridState2, paddingValues6, z7, f3, horizontal2, flingBehavior6, z6, function1, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 48;
        i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 128;
        }
        i5 = i2 & 8;
        if (i5 != 0) {
            if ((i & 7168) == 0) {
                paddingValues2 = paddingValues;
                if (composerStartRestartGroup.changed(paddingValues2)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i3 |= i6;
            }
            i7 = i2 & 16;
            if (i7 != 0) {
                if ((i & 57344) == 0) {
                    z3 = z;
                    if (composerStartRestartGroup.changed(z3)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i3 |= i8;
                }
                i9 = i2 & 32;
                if (i9 != 0) {
                    i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    f2 = f;
                } else {
                    f2 = f;
                    if ((i & 458752) == 0) {
                        if (composerStartRestartGroup.changed(f2)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i3 |= i10;
                    }
                }
                i11 = i2 & 64;
                if (i11 != 0) {
                    i3 |= 1572864;
                } else if ((i & 3670016) == 0) {
                    if (composerStartRestartGroup.changed(horizontal)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i3 |= i12;
                }
                if ((i & 29360128) != 0) {
                    i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(flingBehavior)) ? 4194304 : 8388608;
                }
                i13 = i2 & 256;
                if (i13 != 0) {
                    i3 |= 100663296;
                } else if ((i & 234881024) == 0) {
                    if (composerStartRestartGroup.changed(z2)) {
                        i14 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                    } else {
                        i14 = 33554432;
                    }
                    i3 |= i14;
                }
                if ((i2 & 512) != 0) {
                    i3 |= 805306368;
                } else if ((1879048192 & i) != 0) {
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i15 = 536870912;
                    } else {
                        i15 = 268435456;
                    }
                    i3 |= i15;
                }
                if (i4 == 4) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i17 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i4 != 0) {
                            lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                            i3 &= -897;
                        } else {
                            lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                        }
                        if (i5 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i11 != 0) {
                            horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            horizontalOrVerticalM535spacedBy0680j_4 = horizontal;
                        }
                        if ((i2 & 128) != 0) {
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        if (i13 != 0) {
                            i16 = i3;
                            z4 = true;
                            z5 = z3;
                        } else {
                            i16 = i3;
                            z5 = z3;
                            z4 = z2;
                        }
                    } else {
                        if (i17 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i4 != 0) {
                            lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                            i3 &= -897;
                        } else {
                            lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                        }
                        if (i5 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i11 != 0) {
                            horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            horizontalOrVerticalM535spacedBy0680j_4 = horizontal;
                        }
                        if ((i2 & 128) != 0) {
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        if (i13 != 0) {
                            i16 = i3;
                            z4 = true;
                            z5 = z3;
                        } else {
                            i16 = i3;
                            z5 = z3;
                            z4 = z2;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1695323794, i16, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                    }
                    int i1114 = i16 >> 3;
                    int i1115 = i16 << 3;
                    androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridKt.m818LazyStaggeredGridLJWHXA8(lazyStaggeredGridStateRememberLazyStaggeredGridState, androidx.compose.foundation.gestures.Orientation.Vertical, rememberColumnSlots(staggeredGridCells, horizontalOrVerticalM535spacedBy0680j_4, paddingValuesM619PaddingValues0680j_4, composerStartRestartGroup, (i1114 & 896) | (i16 & 14) | ((i16 >> 15) & 112)), companion, paddingValuesM619PaddingValues0680j_4, z5, flingBehavior2, z4, fM5795constructorimpl, horizontalOrVerticalM535spacedBy0680j_4.getSpacing(), function1, composerStartRestartGroup, ((i16 << 6) & 7168) | 56 | (i1115 & 57344) | (i1115 & 458752) | (i1114 & 3670016) | (i1114 & 29360128) | ((i16 << 9) & 234881024), (i16 >> 27) & 14, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    f3 = fM5795constructorimpl;
                    z6 = z4;
                    lazyStaggeredGridState2 = lazyStaggeredGridStateRememberLazyStaggeredGridState;
                    horizontal2 = horizontalOrVerticalM535spacedBy0680j_4;
                    z7 = z5;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i17 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i4 != 0) {
                            lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                            i3 &= -897;
                        } else {
                            lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                        }
                        if (i5 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i11 != 0) {
                            horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            horizontalOrVerticalM535spacedBy0680j_4 = horizontal;
                        }
                        if ((i2 & 128) != 0) {
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        if (i13 != 0) {
                            i16 = i3;
                            z4 = true;
                            z5 = z3;
                        } else {
                            i16 = i3;
                            z5 = z3;
                            z4 = z2;
                        }
                    } else {
                        if (i17 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i4 != 0) {
                            lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                            i3 &= -897;
                        } else {
                            lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                        }
                        if (i5 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f2;
                        }
                        if (i11 != 0) {
                            horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            horizontalOrVerticalM535spacedBy0680j_4 = horizontal;
                        }
                        if ((i2 & 128) != 0) {
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        if (i13 != 0) {
                            i16 = i3;
                            z4 = true;
                            z5 = z3;
                        } else {
                            i16 = i3;
                            z5 = z3;
                            z4 = z2;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1695323794, i16, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                    }
                    int i1116 = i16 >> 3;
                    int i1117 = i16 << 3;
                    androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridKt.m818LazyStaggeredGridLJWHXA8(lazyStaggeredGridStateRememberLazyStaggeredGridState, androidx.compose.foundation.gestures.Orientation.Vertical, rememberColumnSlots(staggeredGridCells, horizontalOrVerticalM535spacedBy0680j_4, paddingValuesM619PaddingValues0680j_4, composerStartRestartGroup, (i1116 & 896) | (i16 & 14) | ((i16 >> 15) & 112)), companion, paddingValuesM619PaddingValues0680j_4, z5, flingBehavior2, z4, fM5795constructorimpl, horizontalOrVerticalM535spacedBy0680j_4.getSpacing(), function1, composerStartRestartGroup, ((i16 << 6) & 7168) | 56 | (i1117 & 57344) | (i1117 & 458752) | (i1116 & 3670016) | (i1116 & 29360128) | ((i16 << 9) & 234881024), (i16 >> 27) & 14, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    f3 = fM5795constructorimpl;
                    z6 = z4;
                    lazyStaggeredGridState2 = lazyStaggeredGridStateRememberLazyStaggeredGridState;
                    horizontal2 = horizontalOrVerticalM535spacedBy0680j_4;
                    z7 = z5;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final androidx.compose.ui.Modifier modifier6 = companion;
                    final androidx.compose.foundation.layout.PaddingValues paddingValues7 = paddingValuesM619PaddingValues0680j_4;
                    final androidx.compose.foundation.gestures.FlingBehavior flingBehavior7 = flingBehavior2;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1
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
                            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.m813LazyVerticalStaggeredGridzadm560(staggeredGridCells, modifier6, lazyStaggeredGridState2, paddingValues7, z7, f3, horizontal2, flingBehavior7, z6, function1, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 24576;
            z3 = z;
            i9 = i2 & 32;
            if (i9 != 0) {
                i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                f2 = f;
            } else {
                f2 = f;
                if ((i & 458752) == 0) {
                    if (composerStartRestartGroup.changed(f2)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i3 |= i10;
                }
            }
            i11 = i2 & 64;
            if (i11 != 0) {
                i3 |= 1572864;
            } else if ((i & 3670016) == 0) {
                if (composerStartRestartGroup.changed(horizontal)) {
                    i12 = 1048576;
                } else {
                    i12 = 524288;
                }
                i3 |= i12;
            }
            if ((i & 29360128) != 0) {
                i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(flingBehavior)) ? 4194304 : 8388608;
            }
            i13 = i2 & 256;
            if (i13 != 0) {
                i3 |= 100663296;
            } else if ((i & 234881024) == 0) {
                if (composerStartRestartGroup.changed(z2)) {
                    i14 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                } else {
                    i14 = 33554432;
                }
                i3 |= i14;
            }
            if ((i2 & 512) != 0) {
                i3 |= 805306368;
            } else if ((1879048192 & i) != 0) {
                if (composerStartRestartGroup.changedInstance(function1)) {
                    i15 = 536870912;
                } else {
                    i15 = 268435456;
                }
                i3 |= i15;
            }
            if (i4 == 4) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i17 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i4 != 0) {
                        lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                        i3 &= -897;
                    } else {
                        lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                    }
                    if (i5 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f2;
                    }
                    if (i11 != 0) {
                        horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        horizontalOrVerticalM535spacedBy0680j_4 = horizontal;
                    }
                    if ((i2 & 128) != 0) {
                        flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    if (i13 != 0) {
                        i16 = i3;
                        z4 = true;
                        z5 = z3;
                    } else {
                        i16 = i3;
                        z5 = z3;
                        z4 = z2;
                    }
                } else {
                    if (i17 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i4 != 0) {
                        lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                        i3 &= -897;
                    } else {
                        lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                    }
                    if (i5 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f2;
                    }
                    if (i11 != 0) {
                        horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        horizontalOrVerticalM535spacedBy0680j_4 = horizontal;
                    }
                    if ((i2 & 128) != 0) {
                        flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    if (i13 != 0) {
                        i16 = i3;
                        z4 = true;
                        z5 = z3;
                    } else {
                        i16 = i3;
                        z5 = z3;
                        z4 = z2;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(1695323794, i16, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                }
                int i1118 = i16 >> 3;
                int i1119 = i16 << 3;
                androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridKt.m818LazyStaggeredGridLJWHXA8(lazyStaggeredGridStateRememberLazyStaggeredGridState, androidx.compose.foundation.gestures.Orientation.Vertical, rememberColumnSlots(staggeredGridCells, horizontalOrVerticalM535spacedBy0680j_4, paddingValuesM619PaddingValues0680j_4, composerStartRestartGroup, (i1118 & 896) | (i16 & 14) | ((i16 >> 15) & 112)), companion, paddingValuesM619PaddingValues0680j_4, z5, flingBehavior2, z4, fM5795constructorimpl, horizontalOrVerticalM535spacedBy0680j_4.getSpacing(), function1, composerStartRestartGroup, ((i16 << 6) & 7168) | 56 | (i1119 & 57344) | (i1119 & 458752) | (i1118 & 3670016) | (i1118 & 29360128) | ((i16 << 9) & 234881024), (i16 >> 27) & 14, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                f3 = fM5795constructorimpl;
                z6 = z4;
                lazyStaggeredGridState2 = lazyStaggeredGridStateRememberLazyStaggeredGridState;
                horizontal2 = horizontalOrVerticalM535spacedBy0680j_4;
                z7 = z5;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i17 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i4 != 0) {
                        lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                        i3 &= -897;
                    } else {
                        lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                    }
                    if (i5 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f2;
                    }
                    if (i11 != 0) {
                        horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        horizontalOrVerticalM535spacedBy0680j_4 = horizontal;
                    }
                    if ((i2 & 128) != 0) {
                        flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    if (i13 != 0) {
                        i16 = i3;
                        z4 = true;
                        z5 = z3;
                    } else {
                        i16 = i3;
                        z5 = z3;
                        z4 = z2;
                    }
                } else {
                    if (i17 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i4 != 0) {
                        lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                        i3 &= -897;
                    } else {
                        lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                    }
                    if (i5 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f2;
                    }
                    if (i11 != 0) {
                        horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        horizontalOrVerticalM535spacedBy0680j_4 = horizontal;
                    }
                    if ((i2 & 128) != 0) {
                        flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    if (i13 != 0) {
                        i16 = i3;
                        z4 = true;
                        z5 = z3;
                    } else {
                        i16 = i3;
                        z5 = z3;
                        z4 = z2;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(1695323794, i16, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                }
                int i11110 = i16 >> 3;
                int i11111 = i16 << 3;
                androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridKt.m818LazyStaggeredGridLJWHXA8(lazyStaggeredGridStateRememberLazyStaggeredGridState, androidx.compose.foundation.gestures.Orientation.Vertical, rememberColumnSlots(staggeredGridCells, horizontalOrVerticalM535spacedBy0680j_4, paddingValuesM619PaddingValues0680j_4, composerStartRestartGroup, (i11110 & 896) | (i16 & 14) | ((i16 >> 15) & 112)), companion, paddingValuesM619PaddingValues0680j_4, z5, flingBehavior2, z4, fM5795constructorimpl, horizontalOrVerticalM535spacedBy0680j_4.getSpacing(), function1, composerStartRestartGroup, ((i16 << 6) & 7168) | 56 | (i11111 & 57344) | (i11111 & 458752) | (i11110 & 3670016) | (i11110 & 29360128) | ((i16 << 9) & 234881024), (i16 >> 27) & 14, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                f3 = fM5795constructorimpl;
                z6 = z4;
                lazyStaggeredGridState2 = lazyStaggeredGridStateRememberLazyStaggeredGridState;
                horizontal2 = horizontalOrVerticalM535spacedBy0680j_4;
                z7 = z5;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier7 = companion;
                final androidx.compose.foundation.layout.PaddingValues paddingValues8 = paddingValuesM619PaddingValues0680j_4;
                final androidx.compose.foundation.gestures.FlingBehavior flingBehavior8 = flingBehavior2;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1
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
                        androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.m813LazyVerticalStaggeredGridzadm560(staggeredGridCells, modifier7, lazyStaggeredGridState2, paddingValues8, z7, f3, horizontal2, flingBehavior8, z6, function1, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 3072;
        paddingValues2 = paddingValues;
        i7 = i2 & 16;
        if (i7 != 0) {
            if ((i & 57344) == 0) {
                z3 = z;
                if (composerStartRestartGroup.changed(z3)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i3 |= i8;
            }
            i9 = i2 & 32;
            if (i9 != 0) {
                i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                f2 = f;
            } else {
                f2 = f;
                if ((i & 458752) == 0) {
                    if (composerStartRestartGroup.changed(f2)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i3 |= i10;
                }
            }
            i11 = i2 & 64;
            if (i11 != 0) {
                i3 |= 1572864;
            } else if ((i & 3670016) == 0) {
                if (composerStartRestartGroup.changed(horizontal)) {
                    i12 = 1048576;
                } else {
                    i12 = 524288;
                }
                i3 |= i12;
            }
            if ((i & 29360128) != 0) {
                i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(flingBehavior)) ? 4194304 : 8388608;
            }
            i13 = i2 & 256;
            if (i13 != 0) {
                i3 |= 100663296;
            } else if ((i & 234881024) == 0) {
                if (composerStartRestartGroup.changed(z2)) {
                    i14 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                } else {
                    i14 = 33554432;
                }
                i3 |= i14;
            }
            if ((i2 & 512) != 0) {
                i3 |= 805306368;
            } else if ((1879048192 & i) != 0) {
                if (composerStartRestartGroup.changedInstance(function1)) {
                    i15 = 536870912;
                } else {
                    i15 = 268435456;
                }
                i3 |= i15;
            }
            if (i4 == 4) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i17 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i4 != 0) {
                        lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                        i3 &= -897;
                    } else {
                        lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                    }
                    if (i5 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f2;
                    }
                    if (i11 != 0) {
                        horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        horizontalOrVerticalM535spacedBy0680j_4 = horizontal;
                    }
                    if ((i2 & 128) != 0) {
                        flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    if (i13 != 0) {
                        i16 = i3;
                        z4 = true;
                        z5 = z3;
                    } else {
                        i16 = i3;
                        z5 = z3;
                        z4 = z2;
                    }
                } else {
                    if (i17 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i4 != 0) {
                        lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                        i3 &= -897;
                    } else {
                        lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                    }
                    if (i5 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f2;
                    }
                    if (i11 != 0) {
                        horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        horizontalOrVerticalM535spacedBy0680j_4 = horizontal;
                    }
                    if ((i2 & 128) != 0) {
                        flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    if (i13 != 0) {
                        i16 = i3;
                        z4 = true;
                        z5 = z3;
                    } else {
                        i16 = i3;
                        z5 = z3;
                        z4 = z2;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(1695323794, i16, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                }
                int i11112 = i16 >> 3;
                int i11113 = i16 << 3;
                androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridKt.m818LazyStaggeredGridLJWHXA8(lazyStaggeredGridStateRememberLazyStaggeredGridState, androidx.compose.foundation.gestures.Orientation.Vertical, rememberColumnSlots(staggeredGridCells, horizontalOrVerticalM535spacedBy0680j_4, paddingValuesM619PaddingValues0680j_4, composerStartRestartGroup, (i11112 & 896) | (i16 & 14) | ((i16 >> 15) & 112)), companion, paddingValuesM619PaddingValues0680j_4, z5, flingBehavior2, z4, fM5795constructorimpl, horizontalOrVerticalM535spacedBy0680j_4.getSpacing(), function1, composerStartRestartGroup, ((i16 << 6) & 7168) | 56 | (i11113 & 57344) | (i11113 & 458752) | (i11112 & 3670016) | (i11112 & 29360128) | ((i16 << 9) & 234881024), (i16 >> 27) & 14, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                f3 = fM5795constructorimpl;
                z6 = z4;
                lazyStaggeredGridState2 = lazyStaggeredGridStateRememberLazyStaggeredGridState;
                horizontal2 = horizontalOrVerticalM535spacedBy0680j_4;
                z7 = z5;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i17 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i4 != 0) {
                        lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                        i3 &= -897;
                    } else {
                        lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                    }
                    if (i5 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f2;
                    }
                    if (i11 != 0) {
                        horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        horizontalOrVerticalM535spacedBy0680j_4 = horizontal;
                    }
                    if ((i2 & 128) != 0) {
                        flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    if (i13 != 0) {
                        i16 = i3;
                        z4 = true;
                        z5 = z3;
                    } else {
                        i16 = i3;
                        z5 = z3;
                        z4 = z2;
                    }
                } else {
                    if (i17 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i4 != 0) {
                        lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                        i3 &= -897;
                    } else {
                        lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                    }
                    if (i5 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f2;
                    }
                    if (i11 != 0) {
                        horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        horizontalOrVerticalM535spacedBy0680j_4 = horizontal;
                    }
                    if ((i2 & 128) != 0) {
                        flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    if (i13 != 0) {
                        i16 = i3;
                        z4 = true;
                        z5 = z3;
                    } else {
                        i16 = i3;
                        z5 = z3;
                        z4 = z2;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(1695323794, i16, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                }
                int i11114 = i16 >> 3;
                int i11115 = i16 << 3;
                androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridKt.m818LazyStaggeredGridLJWHXA8(lazyStaggeredGridStateRememberLazyStaggeredGridState, androidx.compose.foundation.gestures.Orientation.Vertical, rememberColumnSlots(staggeredGridCells, horizontalOrVerticalM535spacedBy0680j_4, paddingValuesM619PaddingValues0680j_4, composerStartRestartGroup, (i11114 & 896) | (i16 & 14) | ((i16 >> 15) & 112)), companion, paddingValuesM619PaddingValues0680j_4, z5, flingBehavior2, z4, fM5795constructorimpl, horizontalOrVerticalM535spacedBy0680j_4.getSpacing(), function1, composerStartRestartGroup, ((i16 << 6) & 7168) | 56 | (i11115 & 57344) | (i11115 & 458752) | (i11114 & 3670016) | (i11114 & 29360128) | ((i16 << 9) & 234881024), (i16 >> 27) & 14, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                f3 = fM5795constructorimpl;
                z6 = z4;
                lazyStaggeredGridState2 = lazyStaggeredGridStateRememberLazyStaggeredGridState;
                horizontal2 = horizontalOrVerticalM535spacedBy0680j_4;
                z7 = z5;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier8 = companion;
                final androidx.compose.foundation.layout.PaddingValues paddingValues9 = paddingValuesM619PaddingValues0680j_4;
                final androidx.compose.foundation.gestures.FlingBehavior flingBehavior9 = flingBehavior2;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1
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
                        androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.m813LazyVerticalStaggeredGridzadm560(staggeredGridCells, modifier8, lazyStaggeredGridState2, paddingValues9, z7, f3, horizontal2, flingBehavior9, z6, function1, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 24576;
        z3 = z;
        i9 = i2 & 32;
        if (i9 != 0) {
            i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            f2 = f;
        } else {
            f2 = f;
            if ((i & 458752) == 0) {
                if (composerStartRestartGroup.changed(f2)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i3 |= i10;
            }
        }
        i11 = i2 & 64;
        if (i11 != 0) {
            i3 |= 1572864;
        } else if ((i & 3670016) == 0) {
            if (composerStartRestartGroup.changed(horizontal)) {
                i12 = 1048576;
            } else {
                i12 = 524288;
            }
            i3 |= i12;
        }
        if ((i & 29360128) != 0) {
            i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(flingBehavior)) ? 4194304 : 8388608;
        }
        i13 = i2 & 256;
        if (i13 != 0) {
            i3 |= 100663296;
        } else if ((i & 234881024) == 0) {
            if (composerStartRestartGroup.changed(z2)) {
                i14 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
            } else {
                i14 = 33554432;
            }
            i3 |= i14;
        }
        if ((i2 & 512) != 0) {
            i3 |= 805306368;
        } else if ((1879048192 & i) != 0) {
            if (composerStartRestartGroup.changedInstance(function1)) {
                i15 = 536870912;
            } else {
                i15 = 268435456;
            }
            i3 |= i15;
        }
        if (i4 == 4) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i17 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if (i4 != 0) {
                    lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                    i3 &= -897;
                } else {
                    lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                }
                if (i5 != 0) {
                    paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                } else {
                    paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                }
                if (i7 != 0) {
                    z3 = false;
                }
                if (i9 != 0) {
                    fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                } else {
                    fM5795constructorimpl = f2;
                }
                if (i11 != 0) {
                    horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                } else {
                    horizontalOrVerticalM535spacedBy0680j_4 = horizontal;
                }
                if ((i2 & 128) != 0) {
                    flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                    i3 &= -29360129;
                } else {
                    flingBehavior2 = flingBehavior;
                }
                if (i13 != 0) {
                    i16 = i3;
                    z4 = true;
                    z5 = z3;
                } else {
                    i16 = i3;
                    z5 = z3;
                    z4 = z2;
                }
            } else {
                if (i17 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if (i4 != 0) {
                    lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                    i3 &= -897;
                } else {
                    lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                }
                if (i5 != 0) {
                    paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                } else {
                    paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                }
                if (i7 != 0) {
                    z3 = false;
                }
                if (i9 != 0) {
                    fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                } else {
                    fM5795constructorimpl = f2;
                }
                if (i11 != 0) {
                    horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                } else {
                    horizontalOrVerticalM535spacedBy0680j_4 = horizontal;
                }
                if ((i2 & 128) != 0) {
                    flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                    i3 &= -29360129;
                } else {
                    flingBehavior2 = flingBehavior;
                }
                if (i13 != 0) {
                    i16 = i3;
                    z4 = true;
                    z5 = z3;
                } else {
                    i16 = i3;
                    z5 = z3;
                    z4 = z2;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1695323794, i16, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
            }
            int i11116 = i16 >> 3;
            int i11117 = i16 << 3;
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridKt.m818LazyStaggeredGridLJWHXA8(lazyStaggeredGridStateRememberLazyStaggeredGridState, androidx.compose.foundation.gestures.Orientation.Vertical, rememberColumnSlots(staggeredGridCells, horizontalOrVerticalM535spacedBy0680j_4, paddingValuesM619PaddingValues0680j_4, composerStartRestartGroup, (i11116 & 896) | (i16 & 14) | ((i16 >> 15) & 112)), companion, paddingValuesM619PaddingValues0680j_4, z5, flingBehavior2, z4, fM5795constructorimpl, horizontalOrVerticalM535spacedBy0680j_4.getSpacing(), function1, composerStartRestartGroup, ((i16 << 6) & 7168) | 56 | (i11117 & 57344) | (i11117 & 458752) | (i11116 & 3670016) | (i11116 & 29360128) | ((i16 << 9) & 234881024), (i16 >> 27) & 14, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            f3 = fM5795constructorimpl;
            z6 = z4;
            lazyStaggeredGridState2 = lazyStaggeredGridStateRememberLazyStaggeredGridState;
            horizontal2 = horizontalOrVerticalM535spacedBy0680j_4;
            z7 = z5;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i17 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if (i4 != 0) {
                    lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                    i3 &= -897;
                } else {
                    lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                }
                if (i5 != 0) {
                    paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                } else {
                    paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                }
                if (i7 != 0) {
                    z3 = false;
                }
                if (i9 != 0) {
                    fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                } else {
                    fM5795constructorimpl = f2;
                }
                if (i11 != 0) {
                    horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                } else {
                    horizontalOrVerticalM535spacedBy0680j_4 = horizontal;
                }
                if ((i2 & 128) != 0) {
                    flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                    i3 &= -29360129;
                } else {
                    flingBehavior2 = flingBehavior;
                }
                if (i13 != 0) {
                    i16 = i3;
                    z4 = true;
                    z5 = z3;
                } else {
                    i16 = i3;
                    z5 = z3;
                    z4 = z2;
                }
            } else {
                if (i17 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if (i4 != 0) {
                    lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                    i3 &= -897;
                } else {
                    lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                }
                if (i5 != 0) {
                    paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                } else {
                    paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                }
                if (i7 != 0) {
                    z3 = false;
                }
                if (i9 != 0) {
                    fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                } else {
                    fM5795constructorimpl = f2;
                }
                if (i11 != 0) {
                    horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                } else {
                    horizontalOrVerticalM535spacedBy0680j_4 = horizontal;
                }
                if ((i2 & 128) != 0) {
                    flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                    i3 &= -29360129;
                } else {
                    flingBehavior2 = flingBehavior;
                }
                if (i13 != 0) {
                    i16 = i3;
                    z4 = true;
                    z5 = z3;
                } else {
                    i16 = i3;
                    z5 = z3;
                    z4 = z2;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1695323794, i16, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
            }
            int i11118 = i16 >> 3;
            int i11119 = i16 << 3;
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridKt.m818LazyStaggeredGridLJWHXA8(lazyStaggeredGridStateRememberLazyStaggeredGridState, androidx.compose.foundation.gestures.Orientation.Vertical, rememberColumnSlots(staggeredGridCells, horizontalOrVerticalM535spacedBy0680j_4, paddingValuesM619PaddingValues0680j_4, composerStartRestartGroup, (i11118 & 896) | (i16 & 14) | ((i16 >> 15) & 112)), companion, paddingValuesM619PaddingValues0680j_4, z5, flingBehavior2, z4, fM5795constructorimpl, horizontalOrVerticalM535spacedBy0680j_4.getSpacing(), function1, composerStartRestartGroup, ((i16 << 6) & 7168) | 56 | (i11119 & 57344) | (i11119 & 458752) | (i11118 & 3670016) | (i11118 & 29360128) | ((i16 << 9) & 234881024), (i16 >> 27) & 14, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            f3 = fM5795constructorimpl;
            z6 = z4;
            lazyStaggeredGridState2 = lazyStaggeredGridStateRememberLazyStaggeredGridState;
            horizontal2 = horizontalOrVerticalM535spacedBy0680j_4;
            z7 = z5;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final androidx.compose.ui.Modifier modifier9 = companion;
            final androidx.compose.foundation.layout.PaddingValues paddingValues10 = paddingValuesM619PaddingValues0680j_4;
            final androidx.compose.foundation.gestures.FlingBehavior flingBehavior10 = flingBehavior2;
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1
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
                    androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.m813LazyVerticalStaggeredGridzadm560(staggeredGridCells, modifier9, lazyStaggeredGridState2, paddingValues10, z7, f3, horizontal2, flingBehavior10, z6, function1, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
    }

    private static final androidx.compose.foundation.lazy.staggeredgrid.LazyGridStaggeredGridSlotsProvider rememberColumnSlots(final androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells staggeredGridCells, final androidx.compose.foundation.layout.Arrangement.Horizontal horizontal, final androidx.compose.foundation.layout.PaddingValues paddingValues, androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(-1267076841);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(rememberColumnSlots)P(!1,2)94@4216L1114:LazyStaggeredGridDsl.kt#fzvcnm");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1267076841, i, -1, "androidx.compose.foundation.lazy.staggeredgrid.rememberColumnSlots (LazyStaggeredGridDsl.kt:94)");
        }
        composer.startReplaceableGroup(1618982084);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "CC(remember)P(1,2,3):Composables.kt#9igjgp");
        boolean zChanged = composer.changed(staggeredGridCells) | composer.changed(horizontal) | composer.changed(paddingValues);
        androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlotCache lazyStaggeredGridSlotCacheRememberedValue = composer.rememberedValue();
        if (zChanged || lazyStaggeredGridSlotCacheRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
            lazyStaggeredGridSlotCacheRememberedValue = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlotCache(new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.Density, androidx.compose.ui.unit.Constraints, androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlots>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$rememberColumnSlots$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlots invoke(androidx.compose.ui.unit.Density density, androidx.compose.ui.unit.Constraints constraints) {
                    return m814invoke0kLqBqw(density, constraints.getValue());
                }

                /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                public final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlots m814invoke0kLqBqw(androidx.compose.ui.unit.Density density, long j) {
                    if (androidx.compose.ui.unit.Constraints.m5751getMaxWidthimpl(j) == Integer.MAX_VALUE) {
                        throw new java.lang.IllegalArgumentException("LazyVerticalStaggeredGrid's width should be bound by parent.".toString());
                    }
                    int iM5751getMaxWidthimpl = androidx.compose.ui.unit.Constraints.m5751getMaxWidthimpl(j) - density.mo371roundToPx0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.foundation.layout.PaddingKt.calculateStartPadding(paddingValues, androidx.compose.ui.unit.LayoutDirection.Ltr) + androidx.compose.foundation.layout.PaddingKt.calculateEndPadding(paddingValues, androidx.compose.ui.unit.LayoutDirection.Ltr)));
                    androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells staggeredGridCells2 = staggeredGridCells;
                    androidx.compose.foundation.layout.Arrangement.Horizontal horizontal2 = horizontal;
                    int[] iArrCalculateCrossAxisCellSizes = staggeredGridCells2.calculateCrossAxisCellSizes(density, iM5751getMaxWidthimpl, density.mo371roundToPx0680j_4(horizontal2.getSpacing()));
                    int[] iArr = new int[iArrCalculateCrossAxisCellSizes.length];
                    horizontal2.arrange(density, iM5751getMaxWidthimpl, iArrCalculateCrossAxisCellSizes, androidx.compose.ui.unit.LayoutDirection.Ltr, iArr);
                    return new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlots(iArr, iArrCalculateCrossAxisCellSizes);
                }
            });
            composer.updateRememberedValue(lazyStaggeredGridSlotCacheRememberedValue);
        }
        composer.endReplaceableGroup();
        androidx.compose.foundation.lazy.staggeredgrid.LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider = (androidx.compose.foundation.lazy.staggeredgrid.LazyGridStaggeredGridSlotsProvider) lazyStaggeredGridSlotCacheRememberedValue;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return lazyGridStaggeredGridSlotsProvider;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0123  */
    /* JADX WARN: Code duplicated, block: B:103:0x0128  */
    /* JADX WARN: Code duplicated, block: B:109:0x014a  */
    /* JADX WARN: Code duplicated, block: B:111:0x0154  */
    /* JADX WARN: Code duplicated, block: B:122:0x0177 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:123:0x0179  */
    /* JADX WARN: Code duplicated, block: B:124:0x017e  */
    /* JADX WARN: Code duplicated, block: B:127:0x0183  */
    /* JADX WARN: Code duplicated, block: B:128:0x018b  */
    /* JADX WARN: Code duplicated, block: B:130:0x018f  */
    /* JADX WARN: Code duplicated, block: B:131:0x0199  */
    /* JADX WARN: Code duplicated, block: B:133:0x019c  */
    /* JADX WARN: Code duplicated, block: B:135:0x019f  */
    /* JADX WARN: Code duplicated, block: B:136:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:138:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:139:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:142:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:143:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:145:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:146:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:149:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:152:0x0239  */
    /* JADX WARN: Code duplicated, block: B:156:0x0247  */
    /* JADX WARN: Code duplicated, block: B:158:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004b  */
    /* JADX WARN: Code duplicated, block: B:29:0x0051  */
    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Code duplicated, block: B:32:0x0058  */
    /* JADX WARN: Code duplicated, block: B:34:0x0060  */
    /* JADX WARN: Code duplicated, block: B:35:0x0063  */
    /* JADX WARN: Code duplicated, block: B:40:0x0070  */
    /* JADX WARN: Code duplicated, block: B:41:0x0073  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077  */
    /* JADX WARN: Code duplicated, block: B:45:0x007f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0082  */
    /* JADX WARN: Code duplicated, block: B:51:0x008e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0095  */
    /* JADX WARN: Code duplicated, block: B:54:0x009b  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:76:0x00dd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:79:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:87:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:88:0x0102  */
    /* JADX WARN: Code duplicated, block: B:92:0x010a  */
    /* JADX WARN: Code duplicated, block: B:93:0x010e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0113  */
    /* JADX WARN: Code duplicated, block: B:97:0x011b  */
    /* JADX WARN: Code duplicated, block: B:98:0x011e  */
    /* JADX INFO: renamed from: LazyHorizontalStaggeredGrid-cJHQLPU, reason: not valid java name */
    public static final void m812LazyHorizontalStaggeredGridcJHQLPU(final androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells staggeredGridCells, androidx.compose.ui.Modifier modifier, androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState lazyStaggeredGridState, androidx.compose.foundation.layout.PaddingValues paddingValues, boolean z, androidx.compose.foundation.layout.Arrangement.Vertical vertical, float f, androidx.compose.foundation.gestures.FlingBehavior flingBehavior, boolean z2, final kotlin.jvm.functions.Function1<? super androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScope, kotlin.Unit> function1, androidx.compose.runtime.Composer composer, final int i, final int i2) {
        int i3;
        int i4;
        int i5;
        androidx.compose.foundation.layout.PaddingValues paddingValues2;
        int i6;
        int i7;
        boolean z3;
        int i8;
        int i9;
        androidx.compose.foundation.layout.Arrangement.Vertical vertical2;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        androidx.compose.ui.Modifier.Companion companion;
        androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState lazyStaggeredGridStateRememberLazyStaggeredGridState;
        androidx.compose.foundation.layout.PaddingValues paddingValuesM619PaddingValues0680j_4;
        androidx.compose.foundation.layout.Arrangement.HorizontalOrVertical horizontalOrVerticalM535spacedBy0680j_4;
        float fM5795constructorimpl;
        androidx.compose.foundation.gestures.FlingBehavior flingBehavior2;
        int i16;
        boolean z4;
        boolean z5;
        final androidx.compose.foundation.layout.Arrangement.Vertical vertical3;
        final boolean z6;
        final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState lazyStaggeredGridState2;
        final float f2;
        final boolean z7;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(-8666074);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(LazyHorizontalStaggeredGrid)P(6,4,7,1,5,9,3:c#ui.unit.Dp,2,8)154@6993L32,159@7288L15,173@7803L59,163@7399L496:LazyStaggeredGridDsl.kt#fzvcnm");
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (composerStartRestartGroup.changed(staggeredGridCells) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i17 = i2 & 2;
        if (i17 == 0) {
            if ((i & 112) == 0) {
                i3 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                i3 |= 128;
            }
            i5 = i2 & 8;
            if (i5 != 0) {
                if ((i & 7168) == 0) {
                    paddingValues2 = paddingValues;
                    if (composerStartRestartGroup.changed(paddingValues2)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i3 |= i6;
                }
                i7 = i2 & 16;
                if (i7 != 0) {
                    if ((i & 57344) == 0) {
                        z3 = z;
                        if (composerStartRestartGroup.changed(z3)) {
                            i8 = 16384;
                        } else {
                            i8 = 8192;
                        }
                        i3 |= i8;
                    }
                    i9 = i2 & 32;
                    if (i9 != 0) {
                        i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                        vertical2 = vertical;
                    } else {
                        vertical2 = vertical;
                        if ((i & 458752) == 0) {
                            if (composerStartRestartGroup.changed(vertical2)) {
                                i10 = 131072;
                            } else {
                                i10 = 65536;
                            }
                            i3 |= i10;
                        }
                    }
                    i11 = i2 & 64;
                    if (i11 != 0) {
                        i3 |= 1572864;
                    } else if ((i & 3670016) == 0) {
                        if (composerStartRestartGroup.changed(f)) {
                            i12 = 1048576;
                        } else {
                            i12 = 524288;
                        }
                        i3 |= i12;
                    }
                    if ((i & 29360128) != 0) {
                        i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(flingBehavior)) ? 4194304 : 8388608;
                    }
                    i13 = i2 & 256;
                    if (i13 != 0) {
                        i3 |= 100663296;
                    } else if ((i & 234881024) == 0) {
                        if (composerStartRestartGroup.changed(z2)) {
                            i14 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                        } else {
                            i14 = 33554432;
                        }
                        i3 |= i14;
                    }
                    if ((i2 & 512) != 0) {
                        i3 |= 805306368;
                    } else if ((1879048192 & i) != 0) {
                        if (composerStartRestartGroup.changedInstance(function1)) {
                            i15 = 536870912;
                        } else {
                            i15 = 268435456;
                        }
                        i3 |= i15;
                    }
                    if (i4 == 4 || (1533916891 & i3) != 306783378 || !composerStartRestartGroup.getSkipping()) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                            if (i17 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i4 != 0) {
                                lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                                i3 &= -897;
                            } else {
                                lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                            }
                            if (i5 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                horizontalOrVerticalM535spacedBy0680j_4 = vertical2;
                            }
                            if (i11 != 0) {
                                fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                            } else {
                                fM5795constructorimpl = f;
                            }
                            if ((i2 & 128) != 0) {
                                flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                                i3 &= -29360129;
                            } else {
                                flingBehavior2 = flingBehavior;
                            }
                            if (i13 != 0) {
                                i16 = i3;
                                z4 = true;
                                z5 = z3;
                            } else {
                                i16 = i3;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-8666074, i16, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                            }
                            int i18 = i16 >> 3;
                            int i19 = i16 << 6;
                            int i20 = i16 << 3;
                            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridKt.m818LazyStaggeredGridLJWHXA8(lazyStaggeredGridStateRememberLazyStaggeredGridState, androidx.compose.foundation.gestures.Orientation.Horizontal, rememberRowSlots(staggeredGridCells, horizontalOrVerticalM535spacedBy0680j_4, paddingValuesM619PaddingValues0680j_4, composerStartRestartGroup, (i18 & 896) | (i16 & 14) | ((i16 >> 12) & 112)), companion, paddingValuesM619PaddingValues0680j_4, z5, flingBehavior2, z4, fM5795constructorimpl, horizontalOrVerticalM535spacedBy0680j_4.getSpacing(), function1, composerStartRestartGroup, (i19 & 7168) | 56 | (i20 & 57344) | (i20 & 458752) | (i18 & 3670016) | (i18 & 29360128) | (i19 & 234881024), (i16 >> 27) & 14, 0);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                            vertical3 = horizontalOrVerticalM535spacedBy0680j_4;
                            z6 = z4;
                            lazyStaggeredGridState2 = lazyStaggeredGridStateRememberLazyStaggeredGridState;
                            f2 = fM5795constructorimpl;
                            z7 = z5;
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            if (i4 != 0) {
                                i3 &= -897;
                            }
                            if ((i2 & 128) != 0) {
                                i3 &= -29360129;
                            }
                            companion = modifier;
                            lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                            fM5795constructorimpl = f;
                            flingBehavior2 = flingBehavior;
                            i16 = i3;
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            horizontalOrVerticalM535spacedBy0680j_4 = vertical2;
                        }
                        z5 = z3;
                        z4 = z2;
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-8666074, i16, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                        }
                        int i110 = i16 >> 3;
                        int i111 = i16 << 6;
                        int i21 = i16 << 3;
                        androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridKt.m818LazyStaggeredGridLJWHXA8(lazyStaggeredGridStateRememberLazyStaggeredGridState, androidx.compose.foundation.gestures.Orientation.Horizontal, rememberRowSlots(staggeredGridCells, horizontalOrVerticalM535spacedBy0680j_4, paddingValuesM619PaddingValues0680j_4, composerStartRestartGroup, (i110 & 896) | (i16 & 14) | ((i16 >> 12) & 112)), companion, paddingValuesM619PaddingValues0680j_4, z5, flingBehavior2, z4, fM5795constructorimpl, horizontalOrVerticalM535spacedBy0680j_4.getSpacing(), function1, composerStartRestartGroup, (i111 & 7168) | 56 | (i21 & 57344) | (i21 & 458752) | (i110 & 3670016) | (i110 & 29360128) | (i111 & 234881024), (i16 >> 27) & 14, 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        vertical3 = horizontalOrVerticalM535spacedBy0680j_4;
                        z6 = z4;
                        lazyStaggeredGridState2 = lazyStaggeredGridStateRememberLazyStaggeredGridState;
                        f2 = fM5795constructorimpl;
                        z7 = z5;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        companion = modifier;
                        lazyStaggeredGridState2 = lazyStaggeredGridState;
                        f2 = f;
                        flingBehavior2 = flingBehavior;
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        vertical3 = vertical2;
                        z7 = z3;
                        z6 = z2;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final androidx.compose.ui.Modifier modifier2 = companion;
                        final androidx.compose.foundation.layout.PaddingValues paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        final androidx.compose.foundation.gestures.FlingBehavior flingBehavior3 = flingBehavior2;
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyHorizontalStaggeredGrid$1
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

                            public final void invoke(androidx.compose.runtime.Composer composer2, int i22) {
                                androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.m812LazyHorizontalStaggeredGridcJHQLPU(staggeredGridCells, modifier2, lazyStaggeredGridState2, paddingValues3, z7, vertical3, f2, flingBehavior3, z6, function1, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i3 |= 24576;
                z3 = z;
                i9 = i2 & 32;
                if (i9 != 0) {
                    i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    vertical2 = vertical;
                } else {
                    vertical2 = vertical;
                    if ((i & 458752) == 0) {
                        if (composerStartRestartGroup.changed(vertical2)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i3 |= i10;
                    }
                }
                i11 = i2 & 64;
                if (i11 != 0) {
                    i3 |= 1572864;
                } else if ((i & 3670016) == 0) {
                    if (composerStartRestartGroup.changed(f)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i3 |= i12;
                }
                if ((i & 29360128) != 0) {
                    i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(flingBehavior)) ? 4194304 : 8388608;
                }
                i13 = i2 & 256;
                if (i13 != 0) {
                    i3 |= 100663296;
                } else if ((i & 234881024) == 0) {
                    if (composerStartRestartGroup.changed(z2)) {
                        i14 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                    } else {
                        i14 = 33554432;
                    }
                    i3 |= i14;
                }
                if ((i2 & 512) != 0) {
                    i3 |= 805306368;
                } else if ((1879048192 & i) != 0) {
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i15 = 536870912;
                    } else {
                        i15 = 268435456;
                    }
                    i3 |= i15;
                }
                if (i4 == 4) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i17 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i4 != 0) {
                            lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                            i3 &= -897;
                        } else {
                            lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                        }
                        if (i5 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            horizontalOrVerticalM535spacedBy0680j_4 = vertical2;
                        }
                        if (i11 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f;
                        }
                        if ((i2 & 128) != 0) {
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        if (i13 != 0) {
                            i16 = i3;
                            z4 = true;
                            z5 = z3;
                        } else {
                            i16 = i3;
                            z5 = z3;
                            z4 = z2;
                        }
                    } else {
                        if (i17 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i4 != 0) {
                            lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                            i3 &= -897;
                        } else {
                            lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                        }
                        if (i5 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            horizontalOrVerticalM535spacedBy0680j_4 = vertical2;
                        }
                        if (i11 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f;
                        }
                        if ((i2 & 128) != 0) {
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        if (i13 != 0) {
                            i16 = i3;
                            z4 = true;
                            z5 = z3;
                        } else {
                            i16 = i3;
                            z5 = z3;
                            z4 = z2;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-8666074, i16, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                    }
                    int i112 = i16 >> 3;
                    int i113 = i16 << 6;
                    int i22 = i16 << 3;
                    androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridKt.m818LazyStaggeredGridLJWHXA8(lazyStaggeredGridStateRememberLazyStaggeredGridState, androidx.compose.foundation.gestures.Orientation.Horizontal, rememberRowSlots(staggeredGridCells, horizontalOrVerticalM535spacedBy0680j_4, paddingValuesM619PaddingValues0680j_4, composerStartRestartGroup, (i112 & 896) | (i16 & 14) | ((i16 >> 12) & 112)), companion, paddingValuesM619PaddingValues0680j_4, z5, flingBehavior2, z4, fM5795constructorimpl, horizontalOrVerticalM535spacedBy0680j_4.getSpacing(), function1, composerStartRestartGroup, (i113 & 7168) | 56 | (i22 & 57344) | (i22 & 458752) | (i112 & 3670016) | (i112 & 29360128) | (i113 & 234881024), (i16 >> 27) & 14, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    vertical3 = horizontalOrVerticalM535spacedBy0680j_4;
                    z6 = z4;
                    lazyStaggeredGridState2 = lazyStaggeredGridStateRememberLazyStaggeredGridState;
                    f2 = fM5795constructorimpl;
                    z7 = z5;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i17 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i4 != 0) {
                            lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                            i3 &= -897;
                        } else {
                            lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                        }
                        if (i5 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            horizontalOrVerticalM535spacedBy0680j_4 = vertical2;
                        }
                        if (i11 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f;
                        }
                        if ((i2 & 128) != 0) {
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        if (i13 != 0) {
                            i16 = i3;
                            z4 = true;
                            z5 = z3;
                        } else {
                            i16 = i3;
                            z5 = z3;
                            z4 = z2;
                        }
                    } else {
                        if (i17 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i4 != 0) {
                            lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                            i3 &= -897;
                        } else {
                            lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                        }
                        if (i5 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            horizontalOrVerticalM535spacedBy0680j_4 = vertical2;
                        }
                        if (i11 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f;
                        }
                        if ((i2 & 128) != 0) {
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        if (i13 != 0) {
                            i16 = i3;
                            z4 = true;
                            z5 = z3;
                        } else {
                            i16 = i3;
                            z5 = z3;
                            z4 = z2;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-8666074, i16, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                    }
                    int i114 = i16 >> 3;
                    int i115 = i16 << 6;
                    int i23 = i16 << 3;
                    androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridKt.m818LazyStaggeredGridLJWHXA8(lazyStaggeredGridStateRememberLazyStaggeredGridState, androidx.compose.foundation.gestures.Orientation.Horizontal, rememberRowSlots(staggeredGridCells, horizontalOrVerticalM535spacedBy0680j_4, paddingValuesM619PaddingValues0680j_4, composerStartRestartGroup, (i114 & 896) | (i16 & 14) | ((i16 >> 12) & 112)), companion, paddingValuesM619PaddingValues0680j_4, z5, flingBehavior2, z4, fM5795constructorimpl, horizontalOrVerticalM535spacedBy0680j_4.getSpacing(), function1, composerStartRestartGroup, (i115 & 7168) | 56 | (i23 & 57344) | (i23 & 458752) | (i114 & 3670016) | (i114 & 29360128) | (i115 & 234881024), (i16 >> 27) & 14, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    vertical3 = horizontalOrVerticalM535spacedBy0680j_4;
                    z6 = z4;
                    lazyStaggeredGridState2 = lazyStaggeredGridStateRememberLazyStaggeredGridState;
                    f2 = fM5795constructorimpl;
                    z7 = z5;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final androidx.compose.ui.Modifier modifier3 = companion;
                    final androidx.compose.foundation.layout.PaddingValues paddingValues4 = paddingValuesM619PaddingValues0680j_4;
                    final androidx.compose.foundation.gestures.FlingBehavior flingBehavior4 = flingBehavior2;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyHorizontalStaggeredGrid$1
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i24) {
                            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.m812LazyHorizontalStaggeredGridcJHQLPU(staggeredGridCells, modifier3, lazyStaggeredGridState2, paddingValues4, z7, vertical3, f2, flingBehavior4, z6, function1, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 3072;
            paddingValues2 = paddingValues;
            i7 = i2 & 16;
            if (i7 != 0) {
                if ((i & 57344) == 0) {
                    z3 = z;
                    if (composerStartRestartGroup.changed(z3)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i3 |= i8;
                }
                i9 = i2 & 32;
                if (i9 != 0) {
                    i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    vertical2 = vertical;
                } else {
                    vertical2 = vertical;
                    if ((i & 458752) == 0) {
                        if (composerStartRestartGroup.changed(vertical2)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i3 |= i10;
                    }
                }
                i11 = i2 & 64;
                if (i11 != 0) {
                    i3 |= 1572864;
                } else if ((i & 3670016) == 0) {
                    if (composerStartRestartGroup.changed(f)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i3 |= i12;
                }
                if ((i & 29360128) != 0) {
                    i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(flingBehavior)) ? 4194304 : 8388608;
                }
                i13 = i2 & 256;
                if (i13 != 0) {
                    i3 |= 100663296;
                } else if ((i & 234881024) == 0) {
                    if (composerStartRestartGroup.changed(z2)) {
                        i14 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                    } else {
                        i14 = 33554432;
                    }
                    i3 |= i14;
                }
                if ((i2 & 512) != 0) {
                    i3 |= 805306368;
                } else if ((1879048192 & i) != 0) {
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i15 = 536870912;
                    } else {
                        i15 = 268435456;
                    }
                    i3 |= i15;
                }
                if (i4 == 4) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i17 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i4 != 0) {
                            lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                            i3 &= -897;
                        } else {
                            lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                        }
                        if (i5 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            horizontalOrVerticalM535spacedBy0680j_4 = vertical2;
                        }
                        if (i11 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f;
                        }
                        if ((i2 & 128) != 0) {
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        if (i13 != 0) {
                            i16 = i3;
                            z4 = true;
                            z5 = z3;
                        } else {
                            i16 = i3;
                            z5 = z3;
                            z4 = z2;
                        }
                    } else {
                        if (i17 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i4 != 0) {
                            lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                            i3 &= -897;
                        } else {
                            lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                        }
                        if (i5 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            horizontalOrVerticalM535spacedBy0680j_4 = vertical2;
                        }
                        if (i11 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f;
                        }
                        if ((i2 & 128) != 0) {
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        if (i13 != 0) {
                            i16 = i3;
                            z4 = true;
                            z5 = z3;
                        } else {
                            i16 = i3;
                            z5 = z3;
                            z4 = z2;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-8666074, i16, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                    }
                    int i116 = i16 >> 3;
                    int i117 = i16 << 6;
                    int i24 = i16 << 3;
                    androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridKt.m818LazyStaggeredGridLJWHXA8(lazyStaggeredGridStateRememberLazyStaggeredGridState, androidx.compose.foundation.gestures.Orientation.Horizontal, rememberRowSlots(staggeredGridCells, horizontalOrVerticalM535spacedBy0680j_4, paddingValuesM619PaddingValues0680j_4, composerStartRestartGroup, (i116 & 896) | (i16 & 14) | ((i16 >> 12) & 112)), companion, paddingValuesM619PaddingValues0680j_4, z5, flingBehavior2, z4, fM5795constructorimpl, horizontalOrVerticalM535spacedBy0680j_4.getSpacing(), function1, composerStartRestartGroup, (i117 & 7168) | 56 | (i24 & 57344) | (i24 & 458752) | (i116 & 3670016) | (i116 & 29360128) | (i117 & 234881024), (i16 >> 27) & 14, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    vertical3 = horizontalOrVerticalM535spacedBy0680j_4;
                    z6 = z4;
                    lazyStaggeredGridState2 = lazyStaggeredGridStateRememberLazyStaggeredGridState;
                    f2 = fM5795constructorimpl;
                    z7 = z5;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i17 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i4 != 0) {
                            lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                            i3 &= -897;
                        } else {
                            lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                        }
                        if (i5 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            horizontalOrVerticalM535spacedBy0680j_4 = vertical2;
                        }
                        if (i11 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f;
                        }
                        if ((i2 & 128) != 0) {
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        if (i13 != 0) {
                            i16 = i3;
                            z4 = true;
                            z5 = z3;
                        } else {
                            i16 = i3;
                            z5 = z3;
                            z4 = z2;
                        }
                    } else {
                        if (i17 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i4 != 0) {
                            lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                            i3 &= -897;
                        } else {
                            lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                        }
                        if (i5 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            horizontalOrVerticalM535spacedBy0680j_4 = vertical2;
                        }
                        if (i11 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f;
                        }
                        if ((i2 & 128) != 0) {
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        if (i13 != 0) {
                            i16 = i3;
                            z4 = true;
                            z5 = z3;
                        } else {
                            i16 = i3;
                            z5 = z3;
                            z4 = z2;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-8666074, i16, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                    }
                    int i118 = i16 >> 3;
                    int i119 = i16 << 6;
                    int i25 = i16 << 3;
                    androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridKt.m818LazyStaggeredGridLJWHXA8(lazyStaggeredGridStateRememberLazyStaggeredGridState, androidx.compose.foundation.gestures.Orientation.Horizontal, rememberRowSlots(staggeredGridCells, horizontalOrVerticalM535spacedBy0680j_4, paddingValuesM619PaddingValues0680j_4, composerStartRestartGroup, (i118 & 896) | (i16 & 14) | ((i16 >> 12) & 112)), companion, paddingValuesM619PaddingValues0680j_4, z5, flingBehavior2, z4, fM5795constructorimpl, horizontalOrVerticalM535spacedBy0680j_4.getSpacing(), function1, composerStartRestartGroup, (i119 & 7168) | 56 | (i25 & 57344) | (i25 & 458752) | (i118 & 3670016) | (i118 & 29360128) | (i119 & 234881024), (i16 >> 27) & 14, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    vertical3 = horizontalOrVerticalM535spacedBy0680j_4;
                    z6 = z4;
                    lazyStaggeredGridState2 = lazyStaggeredGridStateRememberLazyStaggeredGridState;
                    f2 = fM5795constructorimpl;
                    z7 = z5;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final androidx.compose.ui.Modifier modifier4 = companion;
                    final androidx.compose.foundation.layout.PaddingValues paddingValues5 = paddingValuesM619PaddingValues0680j_4;
                    final androidx.compose.foundation.gestures.FlingBehavior flingBehavior5 = flingBehavior2;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyHorizontalStaggeredGrid$1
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i26) {
                            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.m812LazyHorizontalStaggeredGridcJHQLPU(staggeredGridCells, modifier4, lazyStaggeredGridState2, paddingValues5, z7, vertical3, f2, flingBehavior5, z6, function1, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 24576;
            z3 = z;
            i9 = i2 & 32;
            if (i9 != 0) {
                i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                vertical2 = vertical;
            } else {
                vertical2 = vertical;
                if ((i & 458752) == 0) {
                    if (composerStartRestartGroup.changed(vertical2)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i3 |= i10;
                }
            }
            i11 = i2 & 64;
            if (i11 != 0) {
                i3 |= 1572864;
            } else if ((i & 3670016) == 0) {
                if (composerStartRestartGroup.changed(f)) {
                    i12 = 1048576;
                } else {
                    i12 = 524288;
                }
                i3 |= i12;
            }
            if ((i & 29360128) != 0) {
                i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(flingBehavior)) ? 4194304 : 8388608;
            }
            i13 = i2 & 256;
            if (i13 != 0) {
                i3 |= 100663296;
            } else if ((i & 234881024) == 0) {
                if (composerStartRestartGroup.changed(z2)) {
                    i14 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                } else {
                    i14 = 33554432;
                }
                i3 |= i14;
            }
            if ((i2 & 512) != 0) {
                i3 |= 805306368;
            } else if ((1879048192 & i) != 0) {
                if (composerStartRestartGroup.changedInstance(function1)) {
                    i15 = 536870912;
                } else {
                    i15 = 268435456;
                }
                i3 |= i15;
            }
            if (i4 == 4) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i17 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i4 != 0) {
                        lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                        i3 &= -897;
                    } else {
                        lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                    }
                    if (i5 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        horizontalOrVerticalM535spacedBy0680j_4 = vertical2;
                    }
                    if (i11 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f;
                    }
                    if ((i2 & 128) != 0) {
                        flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    if (i13 != 0) {
                        i16 = i3;
                        z4 = true;
                        z5 = z3;
                    } else {
                        i16 = i3;
                        z5 = z3;
                        z4 = z2;
                    }
                } else {
                    if (i17 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i4 != 0) {
                        lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                        i3 &= -897;
                    } else {
                        lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                    }
                    if (i5 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        horizontalOrVerticalM535spacedBy0680j_4 = vertical2;
                    }
                    if (i11 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f;
                    }
                    if ((i2 & 128) != 0) {
                        flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    if (i13 != 0) {
                        i16 = i3;
                        z4 = true;
                        z5 = z3;
                    } else {
                        i16 = i3;
                        z5 = z3;
                        z4 = z2;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-8666074, i16, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                }
                int i1110 = i16 >> 3;
                int i1111 = i16 << 6;
                int i26 = i16 << 3;
                androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridKt.m818LazyStaggeredGridLJWHXA8(lazyStaggeredGridStateRememberLazyStaggeredGridState, androidx.compose.foundation.gestures.Orientation.Horizontal, rememberRowSlots(staggeredGridCells, horizontalOrVerticalM535spacedBy0680j_4, paddingValuesM619PaddingValues0680j_4, composerStartRestartGroup, (i1110 & 896) | (i16 & 14) | ((i16 >> 12) & 112)), companion, paddingValuesM619PaddingValues0680j_4, z5, flingBehavior2, z4, fM5795constructorimpl, horizontalOrVerticalM535spacedBy0680j_4.getSpacing(), function1, composerStartRestartGroup, (i1111 & 7168) | 56 | (i26 & 57344) | (i26 & 458752) | (i1110 & 3670016) | (i1110 & 29360128) | (i1111 & 234881024), (i16 >> 27) & 14, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                vertical3 = horizontalOrVerticalM535spacedBy0680j_4;
                z6 = z4;
                lazyStaggeredGridState2 = lazyStaggeredGridStateRememberLazyStaggeredGridState;
                f2 = fM5795constructorimpl;
                z7 = z5;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i17 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i4 != 0) {
                        lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                        i3 &= -897;
                    } else {
                        lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                    }
                    if (i5 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        horizontalOrVerticalM535spacedBy0680j_4 = vertical2;
                    }
                    if (i11 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f;
                    }
                    if ((i2 & 128) != 0) {
                        flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    if (i13 != 0) {
                        i16 = i3;
                        z4 = true;
                        z5 = z3;
                    } else {
                        i16 = i3;
                        z5 = z3;
                        z4 = z2;
                    }
                } else {
                    if (i17 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i4 != 0) {
                        lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                        i3 &= -897;
                    } else {
                        lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                    }
                    if (i5 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        horizontalOrVerticalM535spacedBy0680j_4 = vertical2;
                    }
                    if (i11 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f;
                    }
                    if ((i2 & 128) != 0) {
                        flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    if (i13 != 0) {
                        i16 = i3;
                        z4 = true;
                        z5 = z3;
                    } else {
                        i16 = i3;
                        z5 = z3;
                        z4 = z2;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-8666074, i16, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                }
                int i1112 = i16 >> 3;
                int i1113 = i16 << 6;
                int i27 = i16 << 3;
                androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridKt.m818LazyStaggeredGridLJWHXA8(lazyStaggeredGridStateRememberLazyStaggeredGridState, androidx.compose.foundation.gestures.Orientation.Horizontal, rememberRowSlots(staggeredGridCells, horizontalOrVerticalM535spacedBy0680j_4, paddingValuesM619PaddingValues0680j_4, composerStartRestartGroup, (i1112 & 896) | (i16 & 14) | ((i16 >> 12) & 112)), companion, paddingValuesM619PaddingValues0680j_4, z5, flingBehavior2, z4, fM5795constructorimpl, horizontalOrVerticalM535spacedBy0680j_4.getSpacing(), function1, composerStartRestartGroup, (i1113 & 7168) | 56 | (i27 & 57344) | (i27 & 458752) | (i1112 & 3670016) | (i1112 & 29360128) | (i1113 & 234881024), (i16 >> 27) & 14, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                vertical3 = horizontalOrVerticalM535spacedBy0680j_4;
                z6 = z4;
                lazyStaggeredGridState2 = lazyStaggeredGridStateRememberLazyStaggeredGridState;
                f2 = fM5795constructorimpl;
                z7 = z5;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier5 = companion;
                final androidx.compose.foundation.layout.PaddingValues paddingValues6 = paddingValuesM619PaddingValues0680j_4;
                final androidx.compose.foundation.gestures.FlingBehavior flingBehavior6 = flingBehavior2;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyHorizontalStaggeredGrid$1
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i28) {
                        androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.m812LazyHorizontalStaggeredGridcJHQLPU(staggeredGridCells, modifier5, lazyStaggeredGridState2, paddingValues6, z7, vertical3, f2, flingBehavior6, z6, function1, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 48;
        i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 128;
        }
        i5 = i2 & 8;
        if (i5 != 0) {
            if ((i & 7168) == 0) {
                paddingValues2 = paddingValues;
                if (composerStartRestartGroup.changed(paddingValues2)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i3 |= i6;
            }
            i7 = i2 & 16;
            if (i7 != 0) {
                if ((i & 57344) == 0) {
                    z3 = z;
                    if (composerStartRestartGroup.changed(z3)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i3 |= i8;
                }
                i9 = i2 & 32;
                if (i9 != 0) {
                    i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    vertical2 = vertical;
                } else {
                    vertical2 = vertical;
                    if ((i & 458752) == 0) {
                        if (composerStartRestartGroup.changed(vertical2)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i3 |= i10;
                    }
                }
                i11 = i2 & 64;
                if (i11 != 0) {
                    i3 |= 1572864;
                } else if ((i & 3670016) == 0) {
                    if (composerStartRestartGroup.changed(f)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i3 |= i12;
                }
                if ((i & 29360128) != 0) {
                    i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(flingBehavior)) ? 4194304 : 8388608;
                }
                i13 = i2 & 256;
                if (i13 != 0) {
                    i3 |= 100663296;
                } else if ((i & 234881024) == 0) {
                    if (composerStartRestartGroup.changed(z2)) {
                        i14 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                    } else {
                        i14 = 33554432;
                    }
                    i3 |= i14;
                }
                if ((i2 & 512) != 0) {
                    i3 |= 805306368;
                } else if ((1879048192 & i) != 0) {
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i15 = 536870912;
                    } else {
                        i15 = 268435456;
                    }
                    i3 |= i15;
                }
                if (i4 == 4) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i17 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i4 != 0) {
                            lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                            i3 &= -897;
                        } else {
                            lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                        }
                        if (i5 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            horizontalOrVerticalM535spacedBy0680j_4 = vertical2;
                        }
                        if (i11 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f;
                        }
                        if ((i2 & 128) != 0) {
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        if (i13 != 0) {
                            i16 = i3;
                            z4 = true;
                            z5 = z3;
                        } else {
                            i16 = i3;
                            z5 = z3;
                            z4 = z2;
                        }
                    } else {
                        if (i17 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i4 != 0) {
                            lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                            i3 &= -897;
                        } else {
                            lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                        }
                        if (i5 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            horizontalOrVerticalM535spacedBy0680j_4 = vertical2;
                        }
                        if (i11 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f;
                        }
                        if ((i2 & 128) != 0) {
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        if (i13 != 0) {
                            i16 = i3;
                            z4 = true;
                            z5 = z3;
                        } else {
                            i16 = i3;
                            z5 = z3;
                            z4 = z2;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-8666074, i16, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                    }
                    int i1114 = i16 >> 3;
                    int i1115 = i16 << 6;
                    int i28 = i16 << 3;
                    androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridKt.m818LazyStaggeredGridLJWHXA8(lazyStaggeredGridStateRememberLazyStaggeredGridState, androidx.compose.foundation.gestures.Orientation.Horizontal, rememberRowSlots(staggeredGridCells, horizontalOrVerticalM535spacedBy0680j_4, paddingValuesM619PaddingValues0680j_4, composerStartRestartGroup, (i1114 & 896) | (i16 & 14) | ((i16 >> 12) & 112)), companion, paddingValuesM619PaddingValues0680j_4, z5, flingBehavior2, z4, fM5795constructorimpl, horizontalOrVerticalM535spacedBy0680j_4.getSpacing(), function1, composerStartRestartGroup, (i1115 & 7168) | 56 | (i28 & 57344) | (i28 & 458752) | (i1114 & 3670016) | (i1114 & 29360128) | (i1115 & 234881024), (i16 >> 27) & 14, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    vertical3 = horizontalOrVerticalM535spacedBy0680j_4;
                    z6 = z4;
                    lazyStaggeredGridState2 = lazyStaggeredGridStateRememberLazyStaggeredGridState;
                    f2 = fM5795constructorimpl;
                    z7 = z5;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i17 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i4 != 0) {
                            lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                            i3 &= -897;
                        } else {
                            lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                        }
                        if (i5 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            horizontalOrVerticalM535spacedBy0680j_4 = vertical2;
                        }
                        if (i11 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f;
                        }
                        if ((i2 & 128) != 0) {
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        if (i13 != 0) {
                            i16 = i3;
                            z4 = true;
                            z5 = z3;
                        } else {
                            i16 = i3;
                            z5 = z3;
                            z4 = z2;
                        }
                    } else {
                        if (i17 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i4 != 0) {
                            lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                            i3 &= -897;
                        } else {
                            lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                        }
                        if (i5 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            horizontalOrVerticalM535spacedBy0680j_4 = vertical2;
                        }
                        if (i11 != 0) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        } else {
                            fM5795constructorimpl = f;
                        }
                        if ((i2 & 128) != 0) {
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        if (i13 != 0) {
                            i16 = i3;
                            z4 = true;
                            z5 = z3;
                        } else {
                            i16 = i3;
                            z5 = z3;
                            z4 = z2;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-8666074, i16, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                    }
                    int i1116 = i16 >> 3;
                    int i1117 = i16 << 6;
                    int i29 = i16 << 3;
                    androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridKt.m818LazyStaggeredGridLJWHXA8(lazyStaggeredGridStateRememberLazyStaggeredGridState, androidx.compose.foundation.gestures.Orientation.Horizontal, rememberRowSlots(staggeredGridCells, horizontalOrVerticalM535spacedBy0680j_4, paddingValuesM619PaddingValues0680j_4, composerStartRestartGroup, (i1116 & 896) | (i16 & 14) | ((i16 >> 12) & 112)), companion, paddingValuesM619PaddingValues0680j_4, z5, flingBehavior2, z4, fM5795constructorimpl, horizontalOrVerticalM535spacedBy0680j_4.getSpacing(), function1, composerStartRestartGroup, (i1117 & 7168) | 56 | (i29 & 57344) | (i29 & 458752) | (i1116 & 3670016) | (i1116 & 29360128) | (i1117 & 234881024), (i16 >> 27) & 14, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    vertical3 = horizontalOrVerticalM535spacedBy0680j_4;
                    z6 = z4;
                    lazyStaggeredGridState2 = lazyStaggeredGridStateRememberLazyStaggeredGridState;
                    f2 = fM5795constructorimpl;
                    z7 = z5;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final androidx.compose.ui.Modifier modifier6 = companion;
                    final androidx.compose.foundation.layout.PaddingValues paddingValues7 = paddingValuesM619PaddingValues0680j_4;
                    final androidx.compose.foundation.gestures.FlingBehavior flingBehavior7 = flingBehavior2;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyHorizontalStaggeredGrid$1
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i210) {
                            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.m812LazyHorizontalStaggeredGridcJHQLPU(staggeredGridCells, modifier6, lazyStaggeredGridState2, paddingValues7, z7, vertical3, f2, flingBehavior7, z6, function1, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 24576;
            z3 = z;
            i9 = i2 & 32;
            if (i9 != 0) {
                i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                vertical2 = vertical;
            } else {
                vertical2 = vertical;
                if ((i & 458752) == 0) {
                    if (composerStartRestartGroup.changed(vertical2)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i3 |= i10;
                }
            }
            i11 = i2 & 64;
            if (i11 != 0) {
                i3 |= 1572864;
            } else if ((i & 3670016) == 0) {
                if (composerStartRestartGroup.changed(f)) {
                    i12 = 1048576;
                } else {
                    i12 = 524288;
                }
                i3 |= i12;
            }
            if ((i & 29360128) != 0) {
                i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(flingBehavior)) ? 4194304 : 8388608;
            }
            i13 = i2 & 256;
            if (i13 != 0) {
                i3 |= 100663296;
            } else if ((i & 234881024) == 0) {
                if (composerStartRestartGroup.changed(z2)) {
                    i14 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                } else {
                    i14 = 33554432;
                }
                i3 |= i14;
            }
            if ((i2 & 512) != 0) {
                i3 |= 805306368;
            } else if ((1879048192 & i) != 0) {
                if (composerStartRestartGroup.changedInstance(function1)) {
                    i15 = 536870912;
                } else {
                    i15 = 268435456;
                }
                i3 |= i15;
            }
            if (i4 == 4) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i17 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i4 != 0) {
                        lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                        i3 &= -897;
                    } else {
                        lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                    }
                    if (i5 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        horizontalOrVerticalM535spacedBy0680j_4 = vertical2;
                    }
                    if (i11 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f;
                    }
                    if ((i2 & 128) != 0) {
                        flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    if (i13 != 0) {
                        i16 = i3;
                        z4 = true;
                        z5 = z3;
                    } else {
                        i16 = i3;
                        z5 = z3;
                        z4 = z2;
                    }
                } else {
                    if (i17 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i4 != 0) {
                        lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                        i3 &= -897;
                    } else {
                        lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                    }
                    if (i5 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        horizontalOrVerticalM535spacedBy0680j_4 = vertical2;
                    }
                    if (i11 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f;
                    }
                    if ((i2 & 128) != 0) {
                        flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    if (i13 != 0) {
                        i16 = i3;
                        z4 = true;
                        z5 = z3;
                    } else {
                        i16 = i3;
                        z5 = z3;
                        z4 = z2;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-8666074, i16, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                }
                int i1118 = i16 >> 3;
                int i1119 = i16 << 6;
                int i210 = i16 << 3;
                androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridKt.m818LazyStaggeredGridLJWHXA8(lazyStaggeredGridStateRememberLazyStaggeredGridState, androidx.compose.foundation.gestures.Orientation.Horizontal, rememberRowSlots(staggeredGridCells, horizontalOrVerticalM535spacedBy0680j_4, paddingValuesM619PaddingValues0680j_4, composerStartRestartGroup, (i1118 & 896) | (i16 & 14) | ((i16 >> 12) & 112)), companion, paddingValuesM619PaddingValues0680j_4, z5, flingBehavior2, z4, fM5795constructorimpl, horizontalOrVerticalM535spacedBy0680j_4.getSpacing(), function1, composerStartRestartGroup, (i1119 & 7168) | 56 | (i210 & 57344) | (i210 & 458752) | (i1118 & 3670016) | (i1118 & 29360128) | (i1119 & 234881024), (i16 >> 27) & 14, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                vertical3 = horizontalOrVerticalM535spacedBy0680j_4;
                z6 = z4;
                lazyStaggeredGridState2 = lazyStaggeredGridStateRememberLazyStaggeredGridState;
                f2 = fM5795constructorimpl;
                z7 = z5;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i17 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i4 != 0) {
                        lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                        i3 &= -897;
                    } else {
                        lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                    }
                    if (i5 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        horizontalOrVerticalM535spacedBy0680j_4 = vertical2;
                    }
                    if (i11 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f;
                    }
                    if ((i2 & 128) != 0) {
                        flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    if (i13 != 0) {
                        i16 = i3;
                        z4 = true;
                        z5 = z3;
                    } else {
                        i16 = i3;
                        z5 = z3;
                        z4 = z2;
                    }
                } else {
                    if (i17 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i4 != 0) {
                        lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                        i3 &= -897;
                    } else {
                        lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                    }
                    if (i5 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        horizontalOrVerticalM535spacedBy0680j_4 = vertical2;
                    }
                    if (i11 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f;
                    }
                    if ((i2 & 128) != 0) {
                        flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    if (i13 != 0) {
                        i16 = i3;
                        z4 = true;
                        z5 = z3;
                    } else {
                        i16 = i3;
                        z5 = z3;
                        z4 = z2;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-8666074, i16, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                }
                int i11110 = i16 >> 3;
                int i11111 = i16 << 6;
                int i211 = i16 << 3;
                androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridKt.m818LazyStaggeredGridLJWHXA8(lazyStaggeredGridStateRememberLazyStaggeredGridState, androidx.compose.foundation.gestures.Orientation.Horizontal, rememberRowSlots(staggeredGridCells, horizontalOrVerticalM535spacedBy0680j_4, paddingValuesM619PaddingValues0680j_4, composerStartRestartGroup, (i11110 & 896) | (i16 & 14) | ((i16 >> 12) & 112)), companion, paddingValuesM619PaddingValues0680j_4, z5, flingBehavior2, z4, fM5795constructorimpl, horizontalOrVerticalM535spacedBy0680j_4.getSpacing(), function1, composerStartRestartGroup, (i11111 & 7168) | 56 | (i211 & 57344) | (i211 & 458752) | (i11110 & 3670016) | (i11110 & 29360128) | (i11111 & 234881024), (i16 >> 27) & 14, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                vertical3 = horizontalOrVerticalM535spacedBy0680j_4;
                z6 = z4;
                lazyStaggeredGridState2 = lazyStaggeredGridStateRememberLazyStaggeredGridState;
                f2 = fM5795constructorimpl;
                z7 = z5;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier7 = companion;
                final androidx.compose.foundation.layout.PaddingValues paddingValues8 = paddingValuesM619PaddingValues0680j_4;
                final androidx.compose.foundation.gestures.FlingBehavior flingBehavior8 = flingBehavior2;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyHorizontalStaggeredGrid$1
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i212) {
                        androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.m812LazyHorizontalStaggeredGridcJHQLPU(staggeredGridCells, modifier7, lazyStaggeredGridState2, paddingValues8, z7, vertical3, f2, flingBehavior8, z6, function1, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 3072;
        paddingValues2 = paddingValues;
        i7 = i2 & 16;
        if (i7 != 0) {
            if ((i & 57344) == 0) {
                z3 = z;
                if (composerStartRestartGroup.changed(z3)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i3 |= i8;
            }
            i9 = i2 & 32;
            if (i9 != 0) {
                i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                vertical2 = vertical;
            } else {
                vertical2 = vertical;
                if ((i & 458752) == 0) {
                    if (composerStartRestartGroup.changed(vertical2)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i3 |= i10;
                }
            }
            i11 = i2 & 64;
            if (i11 != 0) {
                i3 |= 1572864;
            } else if ((i & 3670016) == 0) {
                if (composerStartRestartGroup.changed(f)) {
                    i12 = 1048576;
                } else {
                    i12 = 524288;
                }
                i3 |= i12;
            }
            if ((i & 29360128) != 0) {
                i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(flingBehavior)) ? 4194304 : 8388608;
            }
            i13 = i2 & 256;
            if (i13 != 0) {
                i3 |= 100663296;
            } else if ((i & 234881024) == 0) {
                if (composerStartRestartGroup.changed(z2)) {
                    i14 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                } else {
                    i14 = 33554432;
                }
                i3 |= i14;
            }
            if ((i2 & 512) != 0) {
                i3 |= 805306368;
            } else if ((1879048192 & i) != 0) {
                if (composerStartRestartGroup.changedInstance(function1)) {
                    i15 = 536870912;
                } else {
                    i15 = 268435456;
                }
                i3 |= i15;
            }
            if (i4 == 4) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i17 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i4 != 0) {
                        lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                        i3 &= -897;
                    } else {
                        lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                    }
                    if (i5 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        horizontalOrVerticalM535spacedBy0680j_4 = vertical2;
                    }
                    if (i11 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f;
                    }
                    if ((i2 & 128) != 0) {
                        flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    if (i13 != 0) {
                        i16 = i3;
                        z4 = true;
                        z5 = z3;
                    } else {
                        i16 = i3;
                        z5 = z3;
                        z4 = z2;
                    }
                } else {
                    if (i17 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i4 != 0) {
                        lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                        i3 &= -897;
                    } else {
                        lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                    }
                    if (i5 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        horizontalOrVerticalM535spacedBy0680j_4 = vertical2;
                    }
                    if (i11 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f;
                    }
                    if ((i2 & 128) != 0) {
                        flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    if (i13 != 0) {
                        i16 = i3;
                        z4 = true;
                        z5 = z3;
                    } else {
                        i16 = i3;
                        z5 = z3;
                        z4 = z2;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-8666074, i16, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                }
                int i11112 = i16 >> 3;
                int i11113 = i16 << 6;
                int i212 = i16 << 3;
                androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridKt.m818LazyStaggeredGridLJWHXA8(lazyStaggeredGridStateRememberLazyStaggeredGridState, androidx.compose.foundation.gestures.Orientation.Horizontal, rememberRowSlots(staggeredGridCells, horizontalOrVerticalM535spacedBy0680j_4, paddingValuesM619PaddingValues0680j_4, composerStartRestartGroup, (i11112 & 896) | (i16 & 14) | ((i16 >> 12) & 112)), companion, paddingValuesM619PaddingValues0680j_4, z5, flingBehavior2, z4, fM5795constructorimpl, horizontalOrVerticalM535spacedBy0680j_4.getSpacing(), function1, composerStartRestartGroup, (i11113 & 7168) | 56 | (i212 & 57344) | (i212 & 458752) | (i11112 & 3670016) | (i11112 & 29360128) | (i11113 & 234881024), (i16 >> 27) & 14, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                vertical3 = horizontalOrVerticalM535spacedBy0680j_4;
                z6 = z4;
                lazyStaggeredGridState2 = lazyStaggeredGridStateRememberLazyStaggeredGridState;
                f2 = fM5795constructorimpl;
                z7 = z5;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i17 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i4 != 0) {
                        lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                        i3 &= -897;
                    } else {
                        lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                    }
                    if (i5 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        horizontalOrVerticalM535spacedBy0680j_4 = vertical2;
                    }
                    if (i11 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f;
                    }
                    if ((i2 & 128) != 0) {
                        flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    if (i13 != 0) {
                        i16 = i3;
                        z4 = true;
                        z5 = z3;
                    } else {
                        i16 = i3;
                        z5 = z3;
                        z4 = z2;
                    }
                } else {
                    if (i17 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i4 != 0) {
                        lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                        i3 &= -897;
                    } else {
                        lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                    }
                    if (i5 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        horizontalOrVerticalM535spacedBy0680j_4 = vertical2;
                    }
                    if (i11 != 0) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    } else {
                        fM5795constructorimpl = f;
                    }
                    if ((i2 & 128) != 0) {
                        flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    if (i13 != 0) {
                        i16 = i3;
                        z4 = true;
                        z5 = z3;
                    } else {
                        i16 = i3;
                        z5 = z3;
                        z4 = z2;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-8666074, i16, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                }
                int i11114 = i16 >> 3;
                int i11115 = i16 << 6;
                int i213 = i16 << 3;
                androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridKt.m818LazyStaggeredGridLJWHXA8(lazyStaggeredGridStateRememberLazyStaggeredGridState, androidx.compose.foundation.gestures.Orientation.Horizontal, rememberRowSlots(staggeredGridCells, horizontalOrVerticalM535spacedBy0680j_4, paddingValuesM619PaddingValues0680j_4, composerStartRestartGroup, (i11114 & 896) | (i16 & 14) | ((i16 >> 12) & 112)), companion, paddingValuesM619PaddingValues0680j_4, z5, flingBehavior2, z4, fM5795constructorimpl, horizontalOrVerticalM535spacedBy0680j_4.getSpacing(), function1, composerStartRestartGroup, (i11115 & 7168) | 56 | (i213 & 57344) | (i213 & 458752) | (i11114 & 3670016) | (i11114 & 29360128) | (i11115 & 234881024), (i16 >> 27) & 14, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                vertical3 = horizontalOrVerticalM535spacedBy0680j_4;
                z6 = z4;
                lazyStaggeredGridState2 = lazyStaggeredGridStateRememberLazyStaggeredGridState;
                f2 = fM5795constructorimpl;
                z7 = z5;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier8 = companion;
                final androidx.compose.foundation.layout.PaddingValues paddingValues9 = paddingValuesM619PaddingValues0680j_4;
                final androidx.compose.foundation.gestures.FlingBehavior flingBehavior9 = flingBehavior2;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyHorizontalStaggeredGrid$1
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i214) {
                        androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.m812LazyHorizontalStaggeredGridcJHQLPU(staggeredGridCells, modifier8, lazyStaggeredGridState2, paddingValues9, z7, vertical3, f2, flingBehavior9, z6, function1, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 24576;
        z3 = z;
        i9 = i2 & 32;
        if (i9 != 0) {
            i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            vertical2 = vertical;
        } else {
            vertical2 = vertical;
            if ((i & 458752) == 0) {
                if (composerStartRestartGroup.changed(vertical2)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i3 |= i10;
            }
        }
        i11 = i2 & 64;
        if (i11 != 0) {
            i3 |= 1572864;
        } else if ((i & 3670016) == 0) {
            if (composerStartRestartGroup.changed(f)) {
                i12 = 1048576;
            } else {
                i12 = 524288;
            }
            i3 |= i12;
        }
        if ((i & 29360128) != 0) {
            i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(flingBehavior)) ? 4194304 : 8388608;
        }
        i13 = i2 & 256;
        if (i13 != 0) {
            i3 |= 100663296;
        } else if ((i & 234881024) == 0) {
            if (composerStartRestartGroup.changed(z2)) {
                i14 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
            } else {
                i14 = 33554432;
            }
            i3 |= i14;
        }
        if ((i2 & 512) != 0) {
            i3 |= 805306368;
        } else if ((1879048192 & i) != 0) {
            if (composerStartRestartGroup.changedInstance(function1)) {
                i15 = 536870912;
            } else {
                i15 = 268435456;
            }
            i3 |= i15;
        }
        if (i4 == 4) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i17 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if (i4 != 0) {
                    lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                    i3 &= -897;
                } else {
                    lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                }
                if (i5 != 0) {
                    paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                } else {
                    paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                }
                if (i7 != 0) {
                    z3 = false;
                }
                if (i9 != 0) {
                    horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                } else {
                    horizontalOrVerticalM535spacedBy0680j_4 = vertical2;
                }
                if (i11 != 0) {
                    fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                } else {
                    fM5795constructorimpl = f;
                }
                if ((i2 & 128) != 0) {
                    flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                    i3 &= -29360129;
                } else {
                    flingBehavior2 = flingBehavior;
                }
                if (i13 != 0) {
                    i16 = i3;
                    z4 = true;
                    z5 = z3;
                } else {
                    i16 = i3;
                    z5 = z3;
                    z4 = z2;
                }
            } else {
                if (i17 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if (i4 != 0) {
                    lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                    i3 &= -897;
                } else {
                    lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                }
                if (i5 != 0) {
                    paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                } else {
                    paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                }
                if (i7 != 0) {
                    z3 = false;
                }
                if (i9 != 0) {
                    horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                } else {
                    horizontalOrVerticalM535spacedBy0680j_4 = vertical2;
                }
                if (i11 != 0) {
                    fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                } else {
                    fM5795constructorimpl = f;
                }
                if ((i2 & 128) != 0) {
                    flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                    i3 &= -29360129;
                } else {
                    flingBehavior2 = flingBehavior;
                }
                if (i13 != 0) {
                    i16 = i3;
                    z4 = true;
                    z5 = z3;
                } else {
                    i16 = i3;
                    z5 = z3;
                    z4 = z2;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-8666074, i16, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
            }
            int i11116 = i16 >> 3;
            int i11117 = i16 << 6;
            int i214 = i16 << 3;
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridKt.m818LazyStaggeredGridLJWHXA8(lazyStaggeredGridStateRememberLazyStaggeredGridState, androidx.compose.foundation.gestures.Orientation.Horizontal, rememberRowSlots(staggeredGridCells, horizontalOrVerticalM535spacedBy0680j_4, paddingValuesM619PaddingValues0680j_4, composerStartRestartGroup, (i11116 & 896) | (i16 & 14) | ((i16 >> 12) & 112)), companion, paddingValuesM619PaddingValues0680j_4, z5, flingBehavior2, z4, fM5795constructorimpl, horizontalOrVerticalM535spacedBy0680j_4.getSpacing(), function1, composerStartRestartGroup, (i11117 & 7168) | 56 | (i214 & 57344) | (i214 & 458752) | (i11116 & 3670016) | (i11116 & 29360128) | (i11117 & 234881024), (i16 >> 27) & 14, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            vertical3 = horizontalOrVerticalM535spacedBy0680j_4;
            z6 = z4;
            lazyStaggeredGridState2 = lazyStaggeredGridStateRememberLazyStaggeredGridState;
            f2 = fM5795constructorimpl;
            z7 = z5;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i17 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if (i4 != 0) {
                    lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                    i3 &= -897;
                } else {
                    lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                }
                if (i5 != 0) {
                    paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                } else {
                    paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                }
                if (i7 != 0) {
                    z3 = false;
                }
                if (i9 != 0) {
                    horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                } else {
                    horizontalOrVerticalM535spacedBy0680j_4 = vertical2;
                }
                if (i11 != 0) {
                    fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                } else {
                    fM5795constructorimpl = f;
                }
                if ((i2 & 128) != 0) {
                    flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                    i3 &= -29360129;
                } else {
                    flingBehavior2 = flingBehavior;
                }
                if (i13 != 0) {
                    i16 = i3;
                    z4 = true;
                    z5 = z3;
                } else {
                    i16 = i3;
                    z5 = z3;
                    z4 = z2;
                }
            } else {
                if (i17 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if (i4 != 0) {
                    lazyStaggeredGridStateRememberLazyStaggeredGridState = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, composerStartRestartGroup, 0, 3);
                    i3 &= -897;
                } else {
                    lazyStaggeredGridStateRememberLazyStaggeredGridState = lazyStaggeredGridState;
                }
                if (i5 != 0) {
                    paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                } else {
                    paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                }
                if (i7 != 0) {
                    z3 = false;
                }
                if (i9 != 0) {
                    horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                } else {
                    horizontalOrVerticalM535spacedBy0680j_4 = vertical2;
                }
                if (i11 != 0) {
                    fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                } else {
                    fM5795constructorimpl = f;
                }
                if ((i2 & 128) != 0) {
                    flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                    i3 &= -29360129;
                } else {
                    flingBehavior2 = flingBehavior;
                }
                if (i13 != 0) {
                    i16 = i3;
                    z4 = true;
                    z5 = z3;
                } else {
                    i16 = i3;
                    z5 = z3;
                    z4 = z2;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-8666074, i16, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
            }
            int i11118 = i16 >> 3;
            int i11119 = i16 << 6;
            int i215 = i16 << 3;
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridKt.m818LazyStaggeredGridLJWHXA8(lazyStaggeredGridStateRememberLazyStaggeredGridState, androidx.compose.foundation.gestures.Orientation.Horizontal, rememberRowSlots(staggeredGridCells, horizontalOrVerticalM535spacedBy0680j_4, paddingValuesM619PaddingValues0680j_4, composerStartRestartGroup, (i11118 & 896) | (i16 & 14) | ((i16 >> 12) & 112)), companion, paddingValuesM619PaddingValues0680j_4, z5, flingBehavior2, z4, fM5795constructorimpl, horizontalOrVerticalM535spacedBy0680j_4.getSpacing(), function1, composerStartRestartGroup, (i11119 & 7168) | 56 | (i215 & 57344) | (i215 & 458752) | (i11118 & 3670016) | (i11118 & 29360128) | (i11119 & 234881024), (i16 >> 27) & 14, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            vertical3 = horizontalOrVerticalM535spacedBy0680j_4;
            z6 = z4;
            lazyStaggeredGridState2 = lazyStaggeredGridStateRememberLazyStaggeredGridState;
            f2 = fM5795constructorimpl;
            z7 = z5;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final androidx.compose.ui.Modifier modifier9 = companion;
            final androidx.compose.foundation.layout.PaddingValues paddingValues10 = paddingValuesM619PaddingValues0680j_4;
            final androidx.compose.foundation.gestures.FlingBehavior flingBehavior10 = flingBehavior2;
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyHorizontalStaggeredGrid$1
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

                public final void invoke(androidx.compose.runtime.Composer composer2, int i216) {
                    androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.m812LazyHorizontalStaggeredGridcJHQLPU(staggeredGridCells, modifier9, lazyStaggeredGridState2, paddingValues10, z7, vertical3, f2, flingBehavior10, z6, function1, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
    }

    private static final androidx.compose.foundation.lazy.staggeredgrid.LazyGridStaggeredGridSlotsProvider rememberRowSlots(final androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells staggeredGridCells, final androidx.compose.foundation.layout.Arrangement.Vertical vertical, final androidx.compose.foundation.layout.PaddingValues paddingValues, androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(-1532383053);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(rememberRowSlots)P(1,2)184@8120L940:LazyStaggeredGridDsl.kt#fzvcnm");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1532383053, i, -1, "androidx.compose.foundation.lazy.staggeredgrid.rememberRowSlots (LazyStaggeredGridDsl.kt:184)");
        }
        composer.startReplaceableGroup(1618982084);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "CC(remember)P(1,2,3):Composables.kt#9igjgp");
        boolean zChanged = composer.changed(staggeredGridCells) | composer.changed(vertical) | composer.changed(paddingValues);
        androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlotCache lazyStaggeredGridSlotCacheRememberedValue = composer.rememberedValue();
        if (zChanged || lazyStaggeredGridSlotCacheRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
            lazyStaggeredGridSlotCacheRememberedValue = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlotCache(new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.Density, androidx.compose.ui.unit.Constraints, androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlots>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$rememberRowSlots$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlots invoke(androidx.compose.ui.unit.Density density, androidx.compose.ui.unit.Constraints constraints) {
                    return m815invoke0kLqBqw(density, constraints.getValue());
                }

                /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                public final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlots m815invoke0kLqBqw(androidx.compose.ui.unit.Density density, long j) {
                    if (androidx.compose.ui.unit.Constraints.m5750getMaxHeightimpl(j) == Integer.MAX_VALUE) {
                        throw new java.lang.IllegalArgumentException("LazyHorizontalStaggeredGrid's height should be bound by parent.".toString());
                    }
                    int iM5750getMaxHeightimpl = androidx.compose.ui.unit.Constraints.m5750getMaxHeightimpl(j) - density.mo371roundToPx0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(paddingValues.getTop() + paddingValues.getBottom()));
                    androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells staggeredGridCells2 = staggeredGridCells;
                    androidx.compose.foundation.layout.Arrangement.Vertical vertical2 = vertical;
                    int[] iArrCalculateCrossAxisCellSizes = staggeredGridCells2.calculateCrossAxisCellSizes(density, iM5750getMaxHeightimpl, density.mo371roundToPx0680j_4(vertical2.getSpacing()));
                    int[] iArr = new int[iArrCalculateCrossAxisCellSizes.length];
                    vertical2.arrange(density, iM5750getMaxHeightimpl, iArrCalculateCrossAxisCellSizes, iArr);
                    return new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlots(iArr, iArrCalculateCrossAxisCellSizes);
                }
            });
            composer.updateRememberedValue(lazyStaggeredGridSlotCacheRememberedValue);
        }
        composer.endReplaceableGroup();
        androidx.compose.foundation.lazy.staggeredgrid.LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider = (androidx.compose.foundation.lazy.staggeredgrid.LazyGridStaggeredGridSlotsProvider) lazyStaggeredGridSlotCacheRememberedValue;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return lazyGridStaggeredGridSlotsProvider;
    }

    public static /* synthetic */ void items$default(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScope lazyStaggeredGridScope, java.util.List list, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function1 function2, kotlin.jvm.functions.Function1 function3, kotlin.jvm.functions.Function4 function4, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            function1 = null;
        }
        if ((i & 4) != 0) {
            function2 = new kotlin.jvm.functions.Function1() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.items.1
                @Override // kotlin.jvm.functions.Function1
                public final java.lang.Void invoke(T t) {
                    return null;
                }
            };
        }
        if ((i & 8) != 0) {
            function3 = null;
        }
        lazyStaggeredGridScope.items(list.size(), function1 != null ? new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$2$1(function1, list) : null, new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.AnonymousClass3(function2, list), function3 != null ? new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$4$1(function3, list) : null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-886456479, true, new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.AnonymousClass5(function4, list)));
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$3, reason: invalid class name */
    /* JADX INFO: compiled from: LazyStaggeredGridDsl.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "T", "index", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 176)
    public static final class AnonymousClass3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1<java.lang.Integer, java.lang.Object> {
        final /* synthetic */ kotlin.jvm.functions.Function1<T, java.lang.Object> $contentType;
        final /* synthetic */ java.util.List<T> $items;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass3(kotlin.jvm.functions.Function1<? super T, ? extends java.lang.Object> function1, java.util.List<? extends T> list) {
            super(1);
            this.$contentType = function1;
            this.$items = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Integer num) {
            return invoke(num.intValue());
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public final java.lang.Object invoke(int i) {
            return this.$contentType.invoke((T) this.$items.get(i));
        }
    }

    public static final <T> void items(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScope lazyStaggeredGridScope, java.util.List<? extends T> list, kotlin.jvm.functions.Function1<? super T, ? extends java.lang.Object> function1, kotlin.jvm.functions.Function1<? super T, ? extends java.lang.Object> function2, kotlin.jvm.functions.Function1<? super T, androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan> function3, kotlin.jvm.functions.Function4<? super androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemScope, ? super T, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function4) {
        lazyStaggeredGridScope.items(list.size(), function1 != null ? new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$2$1(function1, list) : null, new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.AnonymousClass3(function2, list), function3 != null ? new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$4$1(function3, list) : null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-886456479, true, new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.AnonymousClass5(function4, list)));
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$5, reason: invalid class name */
    /* JADX INFO: compiled from: LazyStaggeredGridDsl.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u000b¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"<anonymous>", "", "T", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemScope;", "index", "", "invoke", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemScope;ILandroidx/compose/runtime/Composer;I)V"}, k = 3, mv = {1, 8, 0}, xi = 176)
    public static final class AnonymousClass5 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function4<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemScope, java.lang.Integer, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> {
        final /* synthetic */ kotlin.jvm.functions.Function4<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemScope, T, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> $itemContent;
        final /* synthetic */ java.util.List<T> $items;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass5(kotlin.jvm.functions.Function4<? super androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemScope, ? super T, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function4, java.util.List<? extends T> list) {
            super(4);
            this.$itemContent = function4;
            this.$items = list;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemScope lazyStaggeredGridItemScope, java.lang.Integer num, androidx.compose.runtime.Composer composer, java.lang.Integer num2) {
            invoke(lazyStaggeredGridItemScope, num.intValue(), composer, num2.intValue());
            return kotlin.Unit.INSTANCE;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public final void invoke(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemScope lazyStaggeredGridItemScope, int i, androidx.compose.runtime.Composer composer, int i2) {
            int i3;
            androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C342@15096L25:LazyStaggeredGridDsl.kt#fzvcnm");
            if ((i2 & 14) == 0) {
                i3 = (composer.changed(lazyStaggeredGridItemScope) ? 4 : 2) | i2;
            } else {
                i3 = i2;
            }
            if ((i2 & 112) == 0) {
                i3 |= composer.changed(i) ? 32 : 16;
            }
            if ((i3 & 731) == 146 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-886456479, i3, -1, "androidx.compose.foundation.lazy.staggeredgrid.items.<anonymous> (LazyStaggeredGridDsl.kt:342)");
            }
            this.$itemContent.invoke(lazyStaggeredGridItemScope, (T) this.$items.get(i), composer, java.lang.Integer.valueOf(i3 & 14));
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
    }

    public static /* synthetic */ void itemsIndexed$default(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScope lazyStaggeredGridScope, java.util.List list, kotlin.jvm.functions.Function2 function2, kotlin.jvm.functions.Function2 function3, kotlin.jvm.functions.Function2 function4, kotlin.jvm.functions.Function5 function5, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            function2 = null;
        }
        if ((i & 4) != 0) {
            function3 = new kotlin.jvm.functions.Function2() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.itemsIndexed.1
                public final java.lang.Void invoke(int i2, T t) {
                    return null;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj2, java.lang.Object obj3) {
                    return invoke(((java.lang.Number) obj2).intValue(), obj3);
                }
            };
        }
        if ((i & 8) != 0) {
            function4 = null;
        }
        lazyStaggeredGridScope.items(list.size(), function2 != null ? new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$2$1(function2, list) : null, new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.C02923(function3, list), function4 != null ? new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$4$1(function4, list) : null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(284833944, true, new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.C02935(function5, list)));
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyStaggeredGridDsl.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "T", "index", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 176)
    public static final class C02923 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1<java.lang.Integer, java.lang.Object> {
        final /* synthetic */ kotlin.jvm.functions.Function2<java.lang.Integer, T, java.lang.Object> $contentType;
        final /* synthetic */ java.util.List<T> $items;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C02923(kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super T, ? extends java.lang.Object> function2, java.util.List<? extends T> list) {
            super(1);
            this.$contentType = function2;
            this.$items = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Integer num) {
            return invoke(num.intValue());
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public final java.lang.Object invoke(int i) {
            return this.$contentType.invoke(java.lang.Integer.valueOf(i), (T) this.$items.get(i));
        }
    }

    public static final <T> void itemsIndexed(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScope lazyStaggeredGridScope, java.util.List<? extends T> list, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super T, ? extends java.lang.Object> function2, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super T, ? extends java.lang.Object> function3, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super T, androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan> function4, kotlin.jvm.functions.Function5<? super androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemScope, ? super java.lang.Integer, ? super T, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function5) {
        lazyStaggeredGridScope.items(list.size(), function2 != null ? new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$2$1(function2, list) : null, new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.C02923(function3, list), function4 != null ? new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$4$1(function4, list) : null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(284833944, true, new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.C02935(function5, list)));
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$5, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyStaggeredGridDsl.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u000b¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"<anonymous>", "", "T", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemScope;", "index", "", "invoke", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemScope;ILandroidx/compose/runtime/Composer;I)V"}, k = 3, mv = {1, 8, 0}, xi = 176)
    public static final class C02935 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function4<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemScope, java.lang.Integer, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> {
        final /* synthetic */ kotlin.jvm.functions.Function5<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemScope, java.lang.Integer, T, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> $itemContent;
        final /* synthetic */ java.util.List<T> $items;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C02935(kotlin.jvm.functions.Function5<? super androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemScope, ? super java.lang.Integer, ? super T, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function5, java.util.List<? extends T> list) {
            super(4);
            this.$itemContent = function5;
            this.$items = list;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemScope lazyStaggeredGridItemScope, java.lang.Integer num, androidx.compose.runtime.Composer composer, java.lang.Integer num2) {
            invoke(lazyStaggeredGridItemScope, num.intValue(), composer, num2.intValue());
            return kotlin.Unit.INSTANCE;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public final void invoke(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemScope lazyStaggeredGridItemScope, int i, androidx.compose.runtime.Composer composer, int i2) {
            int i3;
            androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C381@16971L32:LazyStaggeredGridDsl.kt#fzvcnm");
            if ((i2 & 14) == 0) {
                i3 = (composer.changed(lazyStaggeredGridItemScope) ? 4 : 2) | i2;
            } else {
                i3 = i2;
            }
            if ((i2 & 112) == 0) {
                i3 |= composer.changed(i) ? 32 : 16;
            }
            if ((i3 & 731) == 146 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(284833944, i3, -1, "androidx.compose.foundation.lazy.staggeredgrid.itemsIndexed.<anonymous> (LazyStaggeredGridDsl.kt:381)");
            }
            this.$itemContent.invoke(lazyStaggeredGridItemScope, java.lang.Integer.valueOf(i), (T) this.$items.get(i), composer, java.lang.Integer.valueOf((i3 & 14) | (i3 & 112)));
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
    }

    public static /* synthetic */ void items$default(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScope lazyStaggeredGridScope, java.lang.Object[] objArr, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function1 function2, kotlin.jvm.functions.Function1 function3, kotlin.jvm.functions.Function4 function4, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            function1 = null;
        }
        if ((i & 4) != 0) {
            function2 = new kotlin.jvm.functions.Function1() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.items.6
                @Override // kotlin.jvm.functions.Function1
                public final java.lang.Void invoke(T t) {
                    return null;
                }
            };
        }
        if ((i & 8) != 0) {
            function3 = null;
        }
        lazyStaggeredGridScope.items(objArr.length, function1 != null ? new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$7$1(function1, objArr) : null, new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.AnonymousClass8(function2, objArr), function3 != null ? new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$9$1(function3, objArr) : null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(2101296000, true, new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.AnonymousClass10(function4, objArr)));
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$8, reason: invalid class name */
    /* JADX INFO: compiled from: LazyStaggeredGridDsl.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "T", "index", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 176)
    public static final class AnonymousClass8 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1<java.lang.Integer, java.lang.Object> {
        final /* synthetic */ kotlin.jvm.functions.Function1<T, java.lang.Object> $contentType;
        final /* synthetic */ T[] $items;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass8(kotlin.jvm.functions.Function1<? super T, ? extends java.lang.Object> function1, T[] tArr) {
            super(1);
            this.$contentType = function1;
            this.$items = tArr;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Integer num) {
            return invoke(num.intValue());
        }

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
        public final java.lang.Object invoke(int i) {
            return this.$contentType.invoke(this.$items[i]);
        }
    }

    public static final <T> void items(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScope lazyStaggeredGridScope, T[] tArr, kotlin.jvm.functions.Function1<? super T, ? extends java.lang.Object> function1, kotlin.jvm.functions.Function1<? super T, ? extends java.lang.Object> function2, kotlin.jvm.functions.Function1<? super T, androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan> function3, kotlin.jvm.functions.Function4<? super androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemScope, ? super T, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function4) {
        lazyStaggeredGridScope.items(tArr.length, function1 != null ? new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$7$1(function1, tArr) : null, new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.AnonymousClass8(function2, tArr), function3 != null ? new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$9$1(function3, tArr) : null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(2101296000, true, new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.AnonymousClass10(function4, tArr)));
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$10, reason: invalid class name */
    /* JADX INFO: compiled from: LazyStaggeredGridDsl.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u000b¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"<anonymous>", "", "T", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemScope;", "index", "", "invoke", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemScope;ILandroidx/compose/runtime/Composer;I)V"}, k = 3, mv = {1, 8, 0}, xi = 176)
    public static final class AnonymousClass10 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function4<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemScope, java.lang.Integer, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> {
        final /* synthetic */ kotlin.jvm.functions.Function4<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemScope, T, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> $itemContent;
        final /* synthetic */ T[] $items;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass10(kotlin.jvm.functions.Function4<? super androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemScope, ? super T, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function4, T[] tArr) {
            super(4);
            this.$itemContent = function4;
            this.$items = tArr;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemScope lazyStaggeredGridItemScope, java.lang.Integer num, androidx.compose.runtime.Composer composer, java.lang.Integer num2) {
            invoke(lazyStaggeredGridItemScope, num.intValue(), composer, num2.intValue());
            return kotlin.Unit.INSTANCE;
        }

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
        public final void invoke(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemScope lazyStaggeredGridItemScope, int i, androidx.compose.runtime.Composer composer, int i2) {
            int i3;
            androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C420@18748L25:LazyStaggeredGridDsl.kt#fzvcnm");
            if ((i2 & 14) == 0) {
                i3 = (composer.changed(lazyStaggeredGridItemScope) ? 4 : 2) | i2;
            } else {
                i3 = i2;
            }
            if ((i2 & 112) == 0) {
                i3 |= composer.changed(i) ? 32 : 16;
            }
            if ((i3 & 731) == 146 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(2101296000, i3, -1, "androidx.compose.foundation.lazy.staggeredgrid.items.<anonymous> (LazyStaggeredGridDsl.kt:420)");
            }
            this.$itemContent.invoke(lazyStaggeredGridItemScope, this.$items[i], composer, java.lang.Integer.valueOf(i3 & 14));
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
    }

    public static /* synthetic */ void itemsIndexed$default(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScope lazyStaggeredGridScope, java.lang.Object[] objArr, kotlin.jvm.functions.Function2 function2, kotlin.jvm.functions.Function2 function3, kotlin.jvm.functions.Function2 function4, kotlin.jvm.functions.Function5 function5, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            function2 = null;
        }
        if ((i & 4) != 0) {
            function3 = new kotlin.jvm.functions.Function2() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.itemsIndexed.6
                public final java.lang.Void invoke(int i2, T t) {
                    return null;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj2, java.lang.Object obj3) {
                    return invoke(((java.lang.Number) obj2).intValue(), obj3);
                }
            };
        }
        if ((i & 8) != 0) {
            function4 = null;
        }
        lazyStaggeredGridScope.items(objArr.length, function2 != null ? new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$7$1(function2, objArr) : null, new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.C02958(function3, objArr), function4 != null ? new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$9$1(function4, objArr) : null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-804487775, true, new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.C029110(function5, objArr)));
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$8, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyStaggeredGridDsl.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "T", "index", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 176)
    public static final class C02958 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1<java.lang.Integer, java.lang.Object> {
        final /* synthetic */ kotlin.jvm.functions.Function2<java.lang.Integer, T, java.lang.Object> $contentType;
        final /* synthetic */ T[] $items;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C02958(kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super T, ? extends java.lang.Object> function2, T[] tArr) {
            super(1);
            this.$contentType = function2;
            this.$items = tArr;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Integer num) {
            return invoke(num.intValue());
        }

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
        public final java.lang.Object invoke(int i) {
            return this.$contentType.invoke(java.lang.Integer.valueOf(i), this.$items[i]);
        }
    }

    public static final <T> void itemsIndexed(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScope lazyStaggeredGridScope, T[] tArr, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super T, ? extends java.lang.Object> function2, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super T, ? extends java.lang.Object> function3, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super T, androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan> function4, kotlin.jvm.functions.Function5<? super androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemScope, ? super java.lang.Integer, ? super T, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function5) {
        lazyStaggeredGridScope.items(tArr.length, function2 != null ? new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$7$1(function2, tArr) : null, new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.C02958(function3, tArr), function4 != null ? new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$9$1(function4, tArr) : null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-804487775, true, new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.C029110(function5, tArr)));
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$10, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyStaggeredGridDsl.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u000b¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"<anonymous>", "", "T", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemScope;", "index", "", "invoke", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemScope;ILandroidx/compose/runtime/Composer;I)V"}, k = 3, mv = {1, 8, 0}, xi = 176)
    public static final class C029110 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function4<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemScope, java.lang.Integer, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> {
        final /* synthetic */ kotlin.jvm.functions.Function5<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemScope, java.lang.Integer, T, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> $itemContent;
        final /* synthetic */ T[] $items;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C029110(kotlin.jvm.functions.Function5<? super androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemScope, ? super java.lang.Integer, ? super T, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function5, T[] tArr) {
            super(4);
            this.$itemContent = function5;
            this.$items = tArr;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemScope lazyStaggeredGridItemScope, java.lang.Integer num, androidx.compose.runtime.Composer composer, java.lang.Integer num2) {
            invoke(lazyStaggeredGridItemScope, num.intValue(), composer, num2.intValue());
            return kotlin.Unit.INSTANCE;
        }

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
        public final void invoke(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemScope lazyStaggeredGridItemScope, int i, androidx.compose.runtime.Composer composer, int i2) {
            int i3;
            androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C459@20627L32:LazyStaggeredGridDsl.kt#fzvcnm");
            if ((i2 & 14) == 0) {
                i3 = (composer.changed(lazyStaggeredGridItemScope) ? 4 : 2) | i2;
            } else {
                i3 = i2;
            }
            if ((i2 & 112) == 0) {
                i3 |= composer.changed(i) ? 32 : 16;
            }
            if ((i3 & 731) == 146 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-804487775, i3, -1, "androidx.compose.foundation.lazy.staggeredgrid.itemsIndexed.<anonymous> (LazyStaggeredGridDsl.kt:459)");
            }
            this.$itemContent.invoke(lazyStaggeredGridItemScope, java.lang.Integer.valueOf(i), this.$items[i], composer, java.lang.Integer.valueOf((i3 & 14) | (i3 & 112)));
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
    }
}
