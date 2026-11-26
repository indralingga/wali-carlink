package androidx.compose.material3;

/* JADX INFO: compiled from: MenuPosition.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\bÁ\u0002\u0018\u00002\u00020\u0001:\u0002\u0011\u0012B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0006J\u0010\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\b\u001a\u00020\u0006J\u0010\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\b\u001a\u00020\u0006J\u0010\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\u0010\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0006¨\u0006\u0013"}, d2 = {"Landroidx/compose/material3/MenuPosition;", "", "()V", "bottomToAnchorTop", "Landroidx/compose/material3/MenuPosition$Vertical;", androidx.constraintlayout.core.motion.utils.TypedValues.CycleType.S_WAVE_OFFSET, "", "bottomToWindowBottom", "margin", "centerToAnchorTop", "endToAnchorEnd", "Landroidx/compose/material3/MenuPosition$Horizontal;", "leftToWindowLeft", "rightToWindowRight", "startToAnchorStart", "topToAnchorBottom", "topToWindowTop", "Horizontal", "Vertical", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MenuPosition {
    public static final int $stable = 0;
    public static final androidx.compose.material3.MenuPosition INSTANCE = new androidx.compose.material3.MenuPosition();

    /* JADX INFO: compiled from: MenuPosition.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bç\u0080\u0001\u0018\u00002\u00020\u0001J2\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0001"}, d2 = {"Landroidx/compose/material3/MenuPosition$Horizontal;", "", "position", "", "anchorBounds", "Landroidx/compose/ui/unit/IntRect;", "windowSize", "Landroidx/compose/ui/unit/IntSize;", "menuWidth", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "position-95KtPRI", "(Landroidx/compose/ui/unit/IntRect;JILandroidx/compose/ui/unit/LayoutDirection;)I", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface Horizontal {
        /* JADX INFO: renamed from: position-95KtPRI */
        int mo1287position95KtPRI(androidx.compose.ui.unit.IntRect anchorBounds, long windowSize, int menuWidth, androidx.compose.ui.unit.LayoutDirection layoutDirection);
    }

    /* JADX INFO: compiled from: MenuPosition.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bç\u0080\u0001\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0003H&ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Landroidx/compose/material3/MenuPosition$Vertical;", "", "position", "", "anchorBounds", "Landroidx/compose/ui/unit/IntRect;", "windowSize", "Landroidx/compose/ui/unit/IntSize;", "menuHeight", "position-JVtK1S4", "(Landroidx/compose/ui/unit/IntRect;JI)I", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface Vertical {
        /* JADX INFO: renamed from: position-JVtK1S4 */
        int mo1288positionJVtK1S4(androidx.compose.ui.unit.IntRect anchorBounds, long windowSize, int menuHeight);
    }

    private MenuPosition() {
    }

    public static /* synthetic */ androidx.compose.material3.MenuPosition.Horizontal startToAnchorStart$default(androidx.compose.material3.MenuPosition menuPosition, int i, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return menuPosition.startToAnchorStart(i);
    }

    public final androidx.compose.material3.MenuPosition.Horizontal startToAnchorStart(int offset) {
        return new androidx.compose.material3.AnchorAlignmentOffsetPosition.Horizontal(androidx.compose.ui.Alignment.INSTANCE.getStart(), androidx.compose.ui.Alignment.INSTANCE.getStart(), offset);
    }

    public static /* synthetic */ androidx.compose.material3.MenuPosition.Horizontal endToAnchorEnd$default(androidx.compose.material3.MenuPosition menuPosition, int i, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return menuPosition.endToAnchorEnd(i);
    }

    public final androidx.compose.material3.MenuPosition.Horizontal endToAnchorEnd(int offset) {
        return new androidx.compose.material3.AnchorAlignmentOffsetPosition.Horizontal(androidx.compose.ui.Alignment.INSTANCE.getEnd(), androidx.compose.ui.Alignment.INSTANCE.getEnd(), offset);
    }

    public static /* synthetic */ androidx.compose.material3.MenuPosition.Horizontal leftToWindowLeft$default(androidx.compose.material3.MenuPosition menuPosition, int i, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return menuPosition.leftToWindowLeft(i);
    }

    public final androidx.compose.material3.MenuPosition.Horizontal leftToWindowLeft(int margin) {
        return new androidx.compose.material3.WindowAlignmentMarginPosition.Horizontal(androidx.compose.ui.AbsoluteAlignment.INSTANCE.getLeft(), margin);
    }

    public static /* synthetic */ androidx.compose.material3.MenuPosition.Horizontal rightToWindowRight$default(androidx.compose.material3.MenuPosition menuPosition, int i, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return menuPosition.rightToWindowRight(i);
    }

    public final androidx.compose.material3.MenuPosition.Horizontal rightToWindowRight(int margin) {
        return new androidx.compose.material3.WindowAlignmentMarginPosition.Horizontal(androidx.compose.ui.AbsoluteAlignment.INSTANCE.getRight(), margin);
    }

    public static /* synthetic */ androidx.compose.material3.MenuPosition.Vertical topToAnchorBottom$default(androidx.compose.material3.MenuPosition menuPosition, int i, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return menuPosition.topToAnchorBottom(i);
    }

    public final androidx.compose.material3.MenuPosition.Vertical topToAnchorBottom(int offset) {
        return new androidx.compose.material3.AnchorAlignmentOffsetPosition.Vertical(androidx.compose.ui.Alignment.INSTANCE.getTop(), androidx.compose.ui.Alignment.INSTANCE.getBottom(), offset);
    }

    public static /* synthetic */ androidx.compose.material3.MenuPosition.Vertical bottomToAnchorTop$default(androidx.compose.material3.MenuPosition menuPosition, int i, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return menuPosition.bottomToAnchorTop(i);
    }

    public final androidx.compose.material3.MenuPosition.Vertical bottomToAnchorTop(int offset) {
        return new androidx.compose.material3.AnchorAlignmentOffsetPosition.Vertical(androidx.compose.ui.Alignment.INSTANCE.getBottom(), androidx.compose.ui.Alignment.INSTANCE.getTop(), offset);
    }

    public static /* synthetic */ androidx.compose.material3.MenuPosition.Vertical centerToAnchorTop$default(androidx.compose.material3.MenuPosition menuPosition, int i, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return menuPosition.centerToAnchorTop(i);
    }

    public final androidx.compose.material3.MenuPosition.Vertical centerToAnchorTop(int offset) {
        return new androidx.compose.material3.AnchorAlignmentOffsetPosition.Vertical(androidx.compose.ui.Alignment.INSTANCE.getCenterVertically(), androidx.compose.ui.Alignment.INSTANCE.getTop(), offset);
    }

    public static /* synthetic */ androidx.compose.material3.MenuPosition.Vertical topToWindowTop$default(androidx.compose.material3.MenuPosition menuPosition, int i, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return menuPosition.topToWindowTop(i);
    }

    public final androidx.compose.material3.MenuPosition.Vertical topToWindowTop(int margin) {
        return new androidx.compose.material3.WindowAlignmentMarginPosition.Vertical(androidx.compose.ui.Alignment.INSTANCE.getTop(), margin);
    }

    public static /* synthetic */ androidx.compose.material3.MenuPosition.Vertical bottomToWindowBottom$default(androidx.compose.material3.MenuPosition menuPosition, int i, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return menuPosition.bottomToWindowBottom(i);
    }

    public final androidx.compose.material3.MenuPosition.Vertical bottomToWindowBottom(int margin) {
        return new androidx.compose.material3.WindowAlignmentMarginPosition.Vertical(androidx.compose.ui.Alignment.INSTANCE.getBottom(), margin);
    }
}
