package androidx.compose.ui.node;

/* JADX INFO: compiled from: DrawModifierNode.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"invalidateDraw", "", "Landroidx/compose/ui/node/DrawModifierNode;", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class DrawModifierNodeKt {
    public static final void invalidateDraw(androidx.compose.ui.node.DrawModifierNode drawModifierNode) {
        if (drawModifierNode.getNode().getIsAttached()) {
            androidx.compose.ui.node.DelegatableNodeKt.m4847requireCoordinator64DMado(drawModifierNode, androidx.compose.ui.node.NodeKind.m4951constructorimpl(1)).invalidateLayer();
        }
    }
}
