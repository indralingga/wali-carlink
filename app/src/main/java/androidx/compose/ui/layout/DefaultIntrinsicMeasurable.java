package androidx.compose.ui.layout;

/* JADX INFO: compiled from: Layout.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\u0010\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0010H\u0016J\u001a\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\u0010\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0010H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001c"}, d2 = {"Landroidx/compose/ui/layout/DefaultIntrinsicMeasurable;", "Landroidx/compose/ui/layout/Measurable;", "measurable", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "minMax", "Landroidx/compose/ui/layout/IntrinsicMinMax;", "widthHeight", "Landroidx/compose/ui/layout/IntrinsicWidthHeight;", "(Landroidx/compose/ui/layout/IntrinsicMeasurable;Landroidx/compose/ui/layout/IntrinsicMinMax;Landroidx/compose/ui/layout/IntrinsicWidthHeight;)V", "getMeasurable", "()Landroidx/compose/ui/layout/IntrinsicMeasurable;", "parentData", "", "getParentData", "()Ljava/lang/Object;", "maxIntrinsicHeight", "", "width", "maxIntrinsicWidth", "height", "measure", "Landroidx/compose/ui/layout/Placeable;", androidx.car.app.CarContext.CONSTRAINT_SERVICE, "Landroidx/compose/ui/unit/Constraints;", "measure-BRTryo0", "(J)Landroidx/compose/ui/layout/Placeable;", "minIntrinsicHeight", "minIntrinsicWidth", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DefaultIntrinsicMeasurable implements androidx.compose.ui.layout.Measurable {
    public static final int $stable = 8;
    private final androidx.compose.ui.layout.IntrinsicMeasurable measurable;
    private final androidx.compose.ui.layout.IntrinsicMinMax minMax;
    private final androidx.compose.ui.layout.IntrinsicWidthHeight widthHeight;

    public final androidx.compose.ui.layout.IntrinsicMeasurable getMeasurable() {
        return this.measurable;
    }

    public DefaultIntrinsicMeasurable(androidx.compose.ui.layout.IntrinsicMeasurable intrinsicMeasurable, androidx.compose.ui.layout.IntrinsicMinMax intrinsicMinMax, androidx.compose.ui.layout.IntrinsicWidthHeight intrinsicWidthHeight) {
        this.measurable = intrinsicMeasurable;
        this.minMax = intrinsicMinMax;
        this.widthHeight = intrinsicWidthHeight;
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public java.lang.Object getParentData() {
        return this.measurable.getParentData();
    }

    @Override // androidx.compose.ui.layout.Measurable
    /* JADX INFO: renamed from: measure-BRTryo0, reason: not valid java name */
    public androidx.compose.ui.layout.Placeable mo4744measureBRTryo0(long constraints) {
        int iMinIntrinsicHeight;
        int iMinIntrinsicWidth;
        androidx.compose.ui.layout.IntrinsicWidthHeight intrinsicWidthHeight = this.widthHeight;
        androidx.compose.ui.layout.IntrinsicWidthHeight intrinsicWidthHeight2 = androidx.compose.ui.layout.IntrinsicWidthHeight.Width;
        int iM5751getMaxWidthimpl = androidx.compose.ui.layout.LayoutKt.LargeDimension;
        if (intrinsicWidthHeight == intrinsicWidthHeight2) {
            if (this.minMax == androidx.compose.ui.layout.IntrinsicMinMax.Max) {
                iMinIntrinsicWidth = this.measurable.maxIntrinsicWidth(androidx.compose.ui.unit.Constraints.m5750getMaxHeightimpl(constraints));
            } else {
                iMinIntrinsicWidth = this.measurable.minIntrinsicWidth(androidx.compose.ui.unit.Constraints.m5750getMaxHeightimpl(constraints));
            }
            if (androidx.compose.ui.unit.Constraints.m5746getHasBoundedHeightimpl(constraints)) {
                iM5751getMaxWidthimpl = androidx.compose.ui.unit.Constraints.m5750getMaxHeightimpl(constraints);
            }
            return new androidx.compose.ui.layout.FixedSizeIntrinsicsPlaceable(iMinIntrinsicWidth, iM5751getMaxWidthimpl);
        }
        if (this.minMax == androidx.compose.ui.layout.IntrinsicMinMax.Max) {
            iMinIntrinsicHeight = this.measurable.maxIntrinsicHeight(androidx.compose.ui.unit.Constraints.m5751getMaxWidthimpl(constraints));
        } else {
            iMinIntrinsicHeight = this.measurable.minIntrinsicHeight(androidx.compose.ui.unit.Constraints.m5751getMaxWidthimpl(constraints));
        }
        if (androidx.compose.ui.unit.Constraints.m5747getHasBoundedWidthimpl(constraints)) {
            iM5751getMaxWidthimpl = androidx.compose.ui.unit.Constraints.m5751getMaxWidthimpl(constraints);
        }
        return new androidx.compose.ui.layout.FixedSizeIntrinsicsPlaceable(iM5751getMaxWidthimpl, iMinIntrinsicHeight);
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public int minIntrinsicWidth(int height) {
        return this.measurable.minIntrinsicWidth(height);
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public int maxIntrinsicWidth(int height) {
        return this.measurable.maxIntrinsicWidth(height);
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public int minIntrinsicHeight(int width) {
        return this.measurable.minIntrinsicHeight(width);
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public int maxIntrinsicHeight(int width) {
        return this.measurable.maxIntrinsicHeight(width);
    }
}
