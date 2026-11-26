package androidx.compose.ui.focus;

/* JADX INFO: compiled from: BeyondBoundsLayout.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aA\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0019\u0010\u0005\u001a\u0015\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u0001H\u00010\u0006¢\u0006\u0002\b\bH\u0000ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000b"}, d2 = {"searchBeyondBounds", "T", "Landroidx/compose/ui/focus/FocusTargetNode;", "direction", "Landroidx/compose/ui/focus/FocusDirection;", "block", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/BeyondBoundsLayout$BeyondBoundsScope;", "Lkotlin/ExtensionFunctionType;", "searchBeyondBounds--OM-vw8", "(Landroidx/compose/ui/focus/FocusTargetNode;ILkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class BeyondBoundsLayoutKt {
    /* JADX INFO: renamed from: searchBeyondBounds--OM-vw8, reason: not valid java name */
    public static final <T> T m3149searchBeyondBoundsOMvw8(androidx.compose.ui.focus.FocusTargetNode focusTargetNode, int i, kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.BeyondBoundsLayout.BeyondBoundsScope, ? extends T> function1) {
        androidx.compose.ui.Modifier.Node nodePop;
        androidx.compose.ui.layout.BeyondBoundsLayout beyondBoundsLayoutParent;
        int iM4730getBeforehoxUOeE;
        androidx.compose.ui.node.NodeChain nodes;
        androidx.compose.ui.focus.FocusTargetNode focusTargetNode2 = focusTargetNode;
        int iM4951constructorimpl = androidx.compose.ui.node.NodeKind.m4951constructorimpl(1024);
        if (!focusTargetNode2.getNode().getIsAttached()) {
            throw new java.lang.IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        androidx.compose.ui.Modifier.Node parent = focusTargetNode2.getNode().getParent();
        androidx.compose.ui.node.LayoutNode layoutNodeRequireLayoutNode = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(focusTargetNode2);
        loop0: while (true) {
            if (layoutNodeRequireLayoutNode == null) {
                nodePop = null;
                break;
            }
            if ((layoutNodeRequireLayoutNode.getNodes().getHead().getAggregateChildKindSet() & iM4951constructorimpl) != 0) {
                while (parent != null) {
                    if ((parent.getKindSet() & iM4951constructorimpl) != 0) {
                        nodePop = parent;
                        androidx.compose.runtime.collection.MutableVector mutableVector = null;
                        while (nodePop != null) {
                            if (nodePop instanceof androidx.compose.ui.focus.FocusTargetNode) {
                                break loop0;
                            }
                            if ((nodePop.getKindSet() & iM4951constructorimpl) != 0 && (nodePop instanceof androidx.compose.ui.node.DelegatingNode)) {
                                int i2 = 0;
                                for (androidx.compose.ui.Modifier.Node delegate = ((androidx.compose.ui.node.DelegatingNode) nodePop).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                    if ((delegate.getKindSet() & iM4951constructorimpl) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            nodePop = delegate;
                                        } else {
                                            if (mutableVector == null) {
                                                mutableVector = new androidx.compose.runtime.collection.MutableVector(new androidx.compose.ui.Modifier.Node[16], 0);
                                            }
                                            if (nodePop != null) {
                                                if (mutableVector != null) {
                                                    mutableVector.add(nodePop);
                                                }
                                                nodePop = null;
                                            }
                                            if (mutableVector != null) {
                                                mutableVector.add(delegate);
                                            }
                                        }
                                    }
                                }
                                if (i2 == 1) {
                                }
                            }
                            nodePop = androidx.compose.ui.node.DelegatableNodeKt.pop(mutableVector);
                        }
                    }
                    parent = parent.getParent();
                }
            }
            layoutNodeRequireLayoutNode = layoutNodeRequireLayoutNode.getParent$ui_release();
            parent = (layoutNodeRequireLayoutNode == null || (nodes = layoutNodeRequireLayoutNode.getNodes()) == null) ? null : nodes.getTail();
        }
        androidx.compose.ui.focus.FocusTargetNode focusTargetNode3 = (androidx.compose.ui.focus.FocusTargetNode) nodePop;
        if ((focusTargetNode3 != null && kotlin.jvm.internal.Intrinsics.areEqual(focusTargetNode3.getBeyondBoundsLayoutParent(), focusTargetNode.getBeyondBoundsLayoutParent())) || (beyondBoundsLayoutParent = focusTargetNode.getBeyondBoundsLayoutParent()) == null) {
            return null;
        }
        if (androidx.compose.ui.focus.FocusDirection.m3153equalsimpl0(i, androidx.compose.ui.focus.FocusDirection.INSTANCE.m3166getUpdhqQ8s())) {
            iM4730getBeforehoxUOeE = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.INSTANCE.m4728getAbovehoxUOeE();
        } else if (androidx.compose.ui.focus.FocusDirection.m3153equalsimpl0(i, androidx.compose.ui.focus.FocusDirection.INSTANCE.m3159getDowndhqQ8s())) {
            iM4730getBeforehoxUOeE = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.INSTANCE.m4731getBelowhoxUOeE();
        } else if (androidx.compose.ui.focus.FocusDirection.m3153equalsimpl0(i, androidx.compose.ui.focus.FocusDirection.INSTANCE.m3162getLeftdhqQ8s())) {
            iM4730getBeforehoxUOeE = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.INSTANCE.m4732getLefthoxUOeE();
        } else if (androidx.compose.ui.focus.FocusDirection.m3153equalsimpl0(i, androidx.compose.ui.focus.FocusDirection.INSTANCE.m3165getRightdhqQ8s())) {
            iM4730getBeforehoxUOeE = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.INSTANCE.m4733getRighthoxUOeE();
        } else if (androidx.compose.ui.focus.FocusDirection.m3153equalsimpl0(i, androidx.compose.ui.focus.FocusDirection.INSTANCE.m3163getNextdhqQ8s())) {
            iM4730getBeforehoxUOeE = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.INSTANCE.m4729getAfterhoxUOeE();
        } else {
            if (!androidx.compose.ui.focus.FocusDirection.m3153equalsimpl0(i, androidx.compose.ui.focus.FocusDirection.INSTANCE.m3164getPreviousdhqQ8s())) {
                throw new java.lang.IllegalStateException("Unsupported direction for beyond bounds layout".toString());
            }
            iM4730getBeforehoxUOeE = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.INSTANCE.m4730getBeforehoxUOeE();
        }
        return (T) beyondBoundsLayoutParent.mo786layouto7g1Pn8(iM4730getBeforehoxUOeE, function1);
    }
}
