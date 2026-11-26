package androidx.compose.ui.layout;

/* JADX INFO: compiled from: LayoutCoordinates.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0004\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0005\u001a\u00020\u0002*\u00020\u0002\u001a\u000f\u0010\u0006\u001a\u00020\u0007*\u00020\u0002¢\u0006\u0002\u0010\b\u001a\u000f\u0010\t\u001a\u00020\u0007*\u00020\u0002¢\u0006\u0002\u0010\b\u001a\u000f\u0010\n\u001a\u00020\u0007*\u00020\u0002¢\u0006\u0002\u0010\b¨\u0006\u000b"}, d2 = {"boundsInParent", "Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "boundsInRoot", "boundsInWindow", "findRootCoordinates", "positionInParent", "Landroidx/compose/ui/geometry/Offset;", "(Landroidx/compose/ui/layout/LayoutCoordinates;)J", "positionInRoot", "positionInWindow", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LayoutCoordinatesKt {
    public static final long positionInRoot(androidx.compose.ui.layout.LayoutCoordinates layoutCoordinates) {
        return layoutCoordinates.mo4753localToRootMKHz9U(androidx.compose.ui.geometry.Offset.INSTANCE.m3249getZeroF1C5BW0());
    }

    public static final long positionInWindow(androidx.compose.ui.layout.LayoutCoordinates layoutCoordinates) {
        return layoutCoordinates.mo4754localToWindowMKHz9U(androidx.compose.ui.geometry.Offset.INSTANCE.m3249getZeroF1C5BW0());
    }

    public static final androidx.compose.ui.geometry.Rect boundsInRoot(androidx.compose.ui.layout.LayoutCoordinates layoutCoordinates) {
        return androidx.compose.ui.layout.LayoutCoordinates.localBoundingBoxOf$default(findRootCoordinates(layoutCoordinates), layoutCoordinates, false, 2, null);
    }

    public static final androidx.compose.ui.geometry.Rect boundsInWindow(androidx.compose.ui.layout.LayoutCoordinates layoutCoordinates) {
        androidx.compose.ui.layout.LayoutCoordinates layoutCoordinatesFindRootCoordinates = findRootCoordinates(layoutCoordinates);
        androidx.compose.ui.geometry.Rect rectBoundsInRoot = boundsInRoot(layoutCoordinates);
        float fM5965getWidthimpl = androidx.compose.ui.unit.IntSize.m5965getWidthimpl(layoutCoordinatesFindRootCoordinates.mo4751getSizeYbymL2g());
        float fM5964getHeightimpl = androidx.compose.ui.unit.IntSize.m5964getHeightimpl(layoutCoordinatesFindRootCoordinates.mo4751getSizeYbymL2g());
        float fCoerceIn = kotlin.ranges.RangesKt.coerceIn(rectBoundsInRoot.getLeft(), 0.0f, fM5965getWidthimpl);
        float fCoerceIn2 = kotlin.ranges.RangesKt.coerceIn(rectBoundsInRoot.getTop(), 0.0f, fM5964getHeightimpl);
        float fCoerceIn3 = kotlin.ranges.RangesKt.coerceIn(rectBoundsInRoot.getRight(), 0.0f, fM5965getWidthimpl);
        float fCoerceIn4 = kotlin.ranges.RangesKt.coerceIn(rectBoundsInRoot.getBottom(), 0.0f, fM5964getHeightimpl);
        if (fCoerceIn == fCoerceIn3 || fCoerceIn2 == fCoerceIn4) {
            return androidx.compose.ui.geometry.Rect.INSTANCE.getZero();
        }
        long jMo4754localToWindowMKHz9U = layoutCoordinatesFindRootCoordinates.mo4754localToWindowMKHz9U(androidx.compose.ui.geometry.OffsetKt.Offset(fCoerceIn, fCoerceIn2));
        long jMo4754localToWindowMKHz9U2 = layoutCoordinatesFindRootCoordinates.mo4754localToWindowMKHz9U(androidx.compose.ui.geometry.OffsetKt.Offset(fCoerceIn3, fCoerceIn2));
        long jMo4754localToWindowMKHz9U3 = layoutCoordinatesFindRootCoordinates.mo4754localToWindowMKHz9U(androidx.compose.ui.geometry.OffsetKt.Offset(fCoerceIn3, fCoerceIn4));
        long jMo4754localToWindowMKHz9U4 = layoutCoordinatesFindRootCoordinates.mo4754localToWindowMKHz9U(androidx.compose.ui.geometry.OffsetKt.Offset(fCoerceIn, fCoerceIn4));
        return new androidx.compose.ui.geometry.Rect(kotlin.comparisons.ComparisonsKt.minOf(androidx.compose.ui.geometry.Offset.m3233getXimpl(jMo4754localToWindowMKHz9U), androidx.compose.ui.geometry.Offset.m3233getXimpl(jMo4754localToWindowMKHz9U2), androidx.compose.ui.geometry.Offset.m3233getXimpl(jMo4754localToWindowMKHz9U4), androidx.compose.ui.geometry.Offset.m3233getXimpl(jMo4754localToWindowMKHz9U3)), kotlin.comparisons.ComparisonsKt.minOf(androidx.compose.ui.geometry.Offset.m3234getYimpl(jMo4754localToWindowMKHz9U), androidx.compose.ui.geometry.Offset.m3234getYimpl(jMo4754localToWindowMKHz9U2), androidx.compose.ui.geometry.Offset.m3234getYimpl(jMo4754localToWindowMKHz9U4), androidx.compose.ui.geometry.Offset.m3234getYimpl(jMo4754localToWindowMKHz9U3)), kotlin.comparisons.ComparisonsKt.maxOf(androidx.compose.ui.geometry.Offset.m3233getXimpl(jMo4754localToWindowMKHz9U), androidx.compose.ui.geometry.Offset.m3233getXimpl(jMo4754localToWindowMKHz9U2), androidx.compose.ui.geometry.Offset.m3233getXimpl(jMo4754localToWindowMKHz9U4), androidx.compose.ui.geometry.Offset.m3233getXimpl(jMo4754localToWindowMKHz9U3)), kotlin.comparisons.ComparisonsKt.maxOf(androidx.compose.ui.geometry.Offset.m3234getYimpl(jMo4754localToWindowMKHz9U), androidx.compose.ui.geometry.Offset.m3234getYimpl(jMo4754localToWindowMKHz9U2), androidx.compose.ui.geometry.Offset.m3234getYimpl(jMo4754localToWindowMKHz9U4), androidx.compose.ui.geometry.Offset.m3234getYimpl(jMo4754localToWindowMKHz9U3)));
    }

    public static final long positionInParent(androidx.compose.ui.layout.LayoutCoordinates layoutCoordinates) {
        androidx.compose.ui.layout.LayoutCoordinates parentLayoutCoordinates = layoutCoordinates.getParentLayoutCoordinates();
        return parentLayoutCoordinates != null ? parentLayoutCoordinates.mo4752localPositionOfR5De75A(layoutCoordinates, androidx.compose.ui.geometry.Offset.INSTANCE.m3249getZeroF1C5BW0()) : androidx.compose.ui.geometry.Offset.INSTANCE.m3249getZeroF1C5BW0();
    }

    public static final androidx.compose.ui.geometry.Rect boundsInParent(androidx.compose.ui.layout.LayoutCoordinates layoutCoordinates) {
        androidx.compose.ui.geometry.Rect rectLocalBoundingBoxOf$default;
        androidx.compose.ui.layout.LayoutCoordinates parentLayoutCoordinates = layoutCoordinates.getParentLayoutCoordinates();
        return (parentLayoutCoordinates == null || (rectLocalBoundingBoxOf$default = androidx.compose.ui.layout.LayoutCoordinates.localBoundingBoxOf$default(parentLayoutCoordinates, layoutCoordinates, false, 2, null)) == null) ? new androidx.compose.ui.geometry.Rect(0.0f, 0.0f, androidx.compose.ui.unit.IntSize.m5965getWidthimpl(layoutCoordinates.mo4751getSizeYbymL2g()), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(layoutCoordinates.mo4751getSizeYbymL2g())) : rectLocalBoundingBoxOf$default;
    }

    public static final androidx.compose.ui.layout.LayoutCoordinates findRootCoordinates(androidx.compose.ui.layout.LayoutCoordinates layoutCoordinates) {
        androidx.compose.ui.layout.LayoutCoordinates layoutCoordinates2;
        androidx.compose.ui.layout.LayoutCoordinates parentLayoutCoordinates = layoutCoordinates.getParentLayoutCoordinates();
        while (true) {
            androidx.compose.ui.layout.LayoutCoordinates layoutCoordinates3 = parentLayoutCoordinates;
            layoutCoordinates2 = layoutCoordinates;
            layoutCoordinates = layoutCoordinates3;
            if (layoutCoordinates == null) {
                break;
            }
            parentLayoutCoordinates = layoutCoordinates.getParentLayoutCoordinates();
        }
        androidx.compose.ui.node.NodeCoordinator nodeCoordinator = layoutCoordinates2 instanceof androidx.compose.ui.node.NodeCoordinator ? (androidx.compose.ui.node.NodeCoordinator) layoutCoordinates2 : null;
        if (nodeCoordinator == null) {
            return layoutCoordinates2;
        }
        androidx.compose.ui.node.NodeCoordinator wrappedBy = nodeCoordinator.getWrappedBy();
        while (true) {
            androidx.compose.ui.node.NodeCoordinator nodeCoordinator2 = wrappedBy;
            androidx.compose.ui.node.NodeCoordinator nodeCoordinator3 = nodeCoordinator;
            nodeCoordinator = nodeCoordinator2;
            if (nodeCoordinator != null) {
                wrappedBy = nodeCoordinator.getWrappedBy();
            } else {
                return nodeCoordinator3;
            }
        }
    }
}
