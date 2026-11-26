package androidx.compose.runtime.changelist;

/* JADX INFO: compiled from: Operation.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a(\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bH\u0002\u001a(\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0006\u0010\f\u001a\u00020\u0001H\u0002\u001a(\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0002\u001a\u00020\u0003H\u0002¨\u0006\u0014"}, d2 = {"currentNodeIndex", "", "slots", "Landroidx/compose/runtime/SlotWriter;", "positionToInsert", "anchor", "Landroidx/compose/runtime/Anchor;", "applier", "Landroidx/compose/runtime/Applier;", "", "positionToParentOf", "", "index", "releaseMovableGroupAtCurrent", "composition", "Landroidx/compose/runtime/ControlledComposition;", "parentContext", "Landroidx/compose/runtime/CompositionContext;", "reference", "Landroidx/compose/runtime/MovableContentStateReference;", "runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class OperationKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void positionToParentOf(androidx.compose.runtime.SlotWriter slotWriter, androidx.compose.runtime.Applier<java.lang.Object> applier, int i) {
        while (!slotWriter.indexInParent(i)) {
            slotWriter.skipToGroupEnd();
            if (slotWriter.isNode(slotWriter.getParent())) {
                applier.up();
            }
            slotWriter.endGroup();
        }
    }

    private static final int currentNodeIndex(androidx.compose.runtime.SlotWriter slotWriter) {
        int currentGroup = slotWriter.getCurrentGroup();
        int parent = slotWriter.getParent();
        while (parent >= 0 && !slotWriter.isNode(parent)) {
            parent = slotWriter.parent(parent);
        }
        int iGroupSize = parent + 1;
        int iNodeCount = 0;
        while (iGroupSize < currentGroup) {
            if (slotWriter.indexInGroup(currentGroup, iGroupSize)) {
                if (slotWriter.isNode(iGroupSize)) {
                    iNodeCount = 0;
                }
                iGroupSize++;
            } else {
                iNodeCount += slotWriter.isNode(iGroupSize) ? 1 : slotWriter.nodeCount(iGroupSize);
                iGroupSize += slotWriter.groupSize(iGroupSize);
            }
        }
        return iNodeCount;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int positionToInsert(androidx.compose.runtime.SlotWriter slotWriter, androidx.compose.runtime.Anchor anchor, androidx.compose.runtime.Applier<java.lang.Object> applier) {
        int iAnchorIndex = slotWriter.anchorIndex(anchor);
        androidx.compose.runtime.ComposerKt.runtimeCheck(slotWriter.getCurrentGroup() < iAnchorIndex);
        positionToParentOf(slotWriter, applier, iAnchorIndex);
        int iCurrentNodeIndex = currentNodeIndex(slotWriter);
        while (slotWriter.getCurrentGroup() < iAnchorIndex) {
            if (slotWriter.indexInCurrentGroup(iAnchorIndex)) {
                if (slotWriter.isNode()) {
                    applier.down(slotWriter.node(slotWriter.getCurrentGroup()));
                    iCurrentNodeIndex = 0;
                }
                slotWriter.startGroup();
            } else {
                iCurrentNodeIndex += slotWriter.skipGroup();
            }
        }
        androidx.compose.runtime.ComposerKt.runtimeCheck(slotWriter.getCurrentGroup() == iAnchorIndex);
        return iCurrentNodeIndex;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void releaseMovableGroupAtCurrent(final androidx.compose.runtime.ControlledComposition controlledComposition, androidx.compose.runtime.CompositionContext compositionContext, final androidx.compose.runtime.MovableContentStateReference movableContentStateReference, androidx.compose.runtime.SlotWriter slotWriter) {
        androidx.compose.runtime.SlotTable slotTable = new androidx.compose.runtime.SlotTable();
        androidx.compose.runtime.SlotWriter slotWriterOpenWriter = slotTable.openWriter();
        try {
            slotWriterOpenWriter.beginInsert();
            slotWriterOpenWriter.startGroup(androidx.compose.runtime.MovableContentKt.movableContentKey, movableContentStateReference.getContent$runtime_release());
            androidx.compose.runtime.SlotWriter.markGroup$default(slotWriterOpenWriter, 0, 1, null);
            slotWriterOpenWriter.update(movableContentStateReference.getParameter());
            java.util.List<androidx.compose.runtime.Anchor> listMoveTo = slotWriter.moveTo(movableContentStateReference.getAnchor(), 1, slotWriterOpenWriter);
            slotWriterOpenWriter.skipGroup();
            slotWriterOpenWriter.endGroup();
            slotWriterOpenWriter.endInsert();
            slotWriterOpenWriter.close();
            androidx.compose.runtime.MovableContentState movableContentState = new androidx.compose.runtime.MovableContentState(slotTable);
            if (androidx.compose.runtime.RecomposeScopeImpl.INSTANCE.hasAnchoredRecomposeScopes$runtime_release(slotTable, listMoveTo)) {
                androidx.compose.runtime.RecomposeScopeOwner recomposeScopeOwner = new androidx.compose.runtime.RecomposeScopeOwner() { // from class: androidx.compose.runtime.changelist.OperationKt$releaseMovableGroupAtCurrent$movableContentRecomposeScopeOwner$1
                    @Override // androidx.compose.runtime.RecomposeScopeOwner
                    public void recomposeScopeReleased(androidx.compose.runtime.RecomposeScopeImpl scope) {
                    }

                    @Override // androidx.compose.runtime.RecomposeScopeOwner
                    public void recordReadOf(java.lang.Object value) {
                    }

                    @Override // androidx.compose.runtime.RecomposeScopeOwner
                    public androidx.compose.runtime.InvalidationResult invalidate(androidx.compose.runtime.RecomposeScopeImpl scope, java.lang.Object instance) {
                        androidx.compose.runtime.InvalidationResult invalidationResultInvalidate;
                        androidx.compose.runtime.ControlledComposition controlledComposition2 = controlledComposition;
                        androidx.compose.runtime.collection.IdentityArraySet identityArraySet = null;
                        androidx.compose.runtime.RecomposeScopeOwner recomposeScopeOwner2 = controlledComposition2 instanceof androidx.compose.runtime.RecomposeScopeOwner ? (androidx.compose.runtime.RecomposeScopeOwner) controlledComposition2 : null;
                        if (recomposeScopeOwner2 == null || (invalidationResultInvalidate = recomposeScopeOwner2.invalidate(scope, instance)) == null) {
                            invalidationResultInvalidate = androidx.compose.runtime.InvalidationResult.IGNORED;
                        }
                        if (invalidationResultInvalidate != androidx.compose.runtime.InvalidationResult.IGNORED) {
                            return invalidationResultInvalidate;
                        }
                        androidx.compose.runtime.MovableContentStateReference movableContentStateReference2 = movableContentStateReference;
                        java.util.List<kotlin.Pair<androidx.compose.runtime.RecomposeScopeImpl, androidx.compose.runtime.collection.IdentityArraySet<java.lang.Object>>> invalidations$runtime_release = movableContentStateReference2.getInvalidations$runtime_release();
                        if (instance != null) {
                            identityArraySet = new androidx.compose.runtime.collection.IdentityArraySet();
                            identityArraySet.add(identityArraySet);
                        }
                        movableContentStateReference2.setInvalidations$runtime_release(kotlin.collections.CollectionsKt.plus((java.util.Collection<? extends kotlin.Pair>) invalidations$runtime_release, kotlin.TuplesKt.to(scope, identityArraySet)));
                        return androidx.compose.runtime.InvalidationResult.SCHEDULED;
                    }
                };
                androidx.compose.runtime.SlotWriter slotWriterOpenWriter2 = slotTable.openWriter();
                try {
                    androidx.compose.runtime.RecomposeScopeImpl.INSTANCE.adoptAnchoredScopes$runtime_release(slotWriterOpenWriter2, listMoveTo, recomposeScopeOwner);
                    kotlin.Unit unit = kotlin.Unit.INSTANCE;
                    slotWriterOpenWriter2.close();
                } catch (java.lang.Throwable th) {
                    slotWriterOpenWriter2.close();
                    throw th;
                }
            }
            compositionContext.movableContentStateReleased$runtime_release(movableContentStateReference, movableContentState);
        } catch (java.lang.Throwable th2) {
            slotWriterOpenWriter.close();
            throw th2;
        }
    }
}
