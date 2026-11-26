package androidx.compose.foundation.relocation;

/* JADX INFO: compiled from: BringIntoViewResponder.android.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0004*\u00020\u0005H\u0002¨\u0006\u0006"}, d2 = {"defaultBringIntoViewParent", "Landroidx/compose/foundation/relocation/BringIntoViewParent;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "toRect", "Landroid/graphics/Rect;", "Landroidx/compose/ui/geometry/Rect;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class BringIntoViewResponder_androidKt {
    public static final androidx.compose.foundation.relocation.BringIntoViewParent defaultBringIntoViewParent(final androidx.compose.ui.node.CompositionLocalConsumerModifierNode compositionLocalConsumerModifierNode) {
        return new androidx.compose.foundation.relocation.BringIntoViewParent() { // from class: androidx.compose.foundation.relocation.BringIntoViewResponder_androidKt.defaultBringIntoViewParent.1
            @Override // androidx.compose.foundation.relocation.BringIntoViewParent
            public final java.lang.Object bringChildIntoView(androidx.compose.ui.layout.LayoutCoordinates layoutCoordinates, kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Rect> function0, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
                android.view.View view = (android.view.View) androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt.currentValueOf(compositionLocalConsumerModifierNode, androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalView());
                long jPositionInRoot = androidx.compose.ui.layout.LayoutCoordinatesKt.positionInRoot(layoutCoordinates);
                androidx.compose.ui.geometry.Rect rectInvoke = function0.invoke();
                androidx.compose.ui.geometry.Rect rectM3270translatek4lQ0M = rectInvoke != null ? rectInvoke.m3270translatek4lQ0M(jPositionInRoot) : null;
                if (rectM3270translatek4lQ0M != null) {
                    view.requestRectangleOnScreen(androidx.compose.foundation.relocation.BringIntoViewResponder_androidKt.toRect(rectM3270translatek4lQ0M), false);
                }
                return kotlin.Unit.INSTANCE;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final android.graphics.Rect toRect(androidx.compose.ui.geometry.Rect rect) {
        return new android.graphics.Rect((int) rect.getLeft(), (int) rect.getTop(), (int) rect.getRight(), (int) rect.getBottom());
    }
}
