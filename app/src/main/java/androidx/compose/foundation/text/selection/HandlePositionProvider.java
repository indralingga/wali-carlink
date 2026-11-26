package androidx.compose.foundation.text.selection;

/* JADX INFO: compiled from: AndroidSelectionHandles.android.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J2\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\u00020\bX\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\t\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0015"}, d2 = {"Landroidx/compose/foundation/text/selection/HandlePositionProvider;", "Landroidx/compose/ui/window/PopupPositionProvider;", "handleReferencePoint", "Landroidx/compose/foundation/text/selection/HandleReferencePoint;", "positionProvider", "Landroidx/compose/foundation/text/selection/OffsetProvider;", "(Landroidx/compose/foundation/text/selection/HandleReferencePoint;Landroidx/compose/foundation/text/selection/OffsetProvider;)V", "prevPosition", "Landroidx/compose/ui/geometry/Offset;", "J", "calculatePosition", "Landroidx/compose/ui/unit/IntOffset;", "anchorBounds", "Landroidx/compose/ui/unit/IntRect;", "windowSize", "Landroidx/compose/ui/unit/IntSize;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "popupContentSize", "calculatePosition-llwVHH4", "(Landroidx/compose/ui/unit/IntRect;JLandroidx/compose/ui/unit/LayoutDirection;J)J", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class HandlePositionProvider implements androidx.compose.ui.window.PopupPositionProvider {
    public static final int $stable = 0;
    private final androidx.compose.foundation.text.selection.HandleReferencePoint handleReferencePoint;
    private final androidx.compose.foundation.text.selection.OffsetProvider positionProvider;
    private long prevPosition = androidx.compose.ui.geometry.Offset.INSTANCE.m3249getZeroF1C5BW0();

    /* JADX INFO: compiled from: AndroidSelectionHandles.android.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[androidx.compose.foundation.text.selection.HandleReferencePoint.values().length];
            try {
                iArr[androidx.compose.foundation.text.selection.HandleReferencePoint.TopLeft.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[androidx.compose.foundation.text.selection.HandleReferencePoint.TopMiddle.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[androidx.compose.foundation.text.selection.HandleReferencePoint.TopRight.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public HandlePositionProvider(androidx.compose.foundation.text.selection.HandleReferencePoint handleReferencePoint, androidx.compose.foundation.text.selection.OffsetProvider offsetProvider) {
        this.handleReferencePoint = handleReferencePoint;
        this.positionProvider = offsetProvider;
    }

    @Override // androidx.compose.ui.window.PopupPositionProvider
    /* JADX INFO: renamed from: calculatePosition-llwVHH4, reason: not valid java name */
    public long mo1052calculatePositionllwVHH4(androidx.compose.ui.unit.IntRect anchorBounds, long windowSize, androidx.compose.ui.unit.LayoutDirection layoutDirection, long popupContentSize) {
        int iM5965getWidthimpl;
        long jMo900provideF1C5BW0 = this.positionProvider.mo900provideF1C5BW0();
        if (!androidx.compose.ui.geometry.OffsetKt.m3252isSpecifiedk4lQ0M(jMo900provideF1C5BW0)) {
            jMo900provideF1C5BW0 = this.prevPosition;
        }
        this.prevPosition = jMo900provideF1C5BW0;
        int i = androidx.compose.foundation.text.selection.HandlePositionProvider.WhenMappings.$EnumSwitchMapping$0[this.handleReferencePoint.ordinal()];
        if (i == 1) {
            iM5965getWidthimpl = 0;
        } else if (i == 2) {
            iM5965getWidthimpl = androidx.compose.ui.unit.IntSize.m5965getWidthimpl(popupContentSize) / 2;
        } else {
            if (i != 3) {
                throw new kotlin.NoWhenBranchMatchedException();
            }
            iM5965getWidthimpl = androidx.compose.ui.unit.IntSize.m5965getWidthimpl(popupContentSize);
        }
        long jIntOffset = androidx.compose.ui.unit.IntOffsetKt.IntOffset(kotlin.math.MathKt.roundToInt(androidx.compose.ui.geometry.Offset.m3233getXimpl(jMo900provideF1C5BW0)), kotlin.math.MathKt.roundToInt(androidx.compose.ui.geometry.Offset.m3234getYimpl(jMo900provideF1C5BW0)));
        return androidx.compose.ui.unit.IntOffsetKt.IntOffset((anchorBounds.getLeft() + androidx.compose.ui.unit.IntOffset.m5923getXimpl(jIntOffset)) - iM5965getWidthimpl, anchorBounds.getTop() + androidx.compose.ui.unit.IntOffset.m5924getYimpl(jIntOffset));
    }
}
