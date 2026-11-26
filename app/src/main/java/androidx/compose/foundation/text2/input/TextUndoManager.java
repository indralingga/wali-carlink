package androidx.compose.foundation.text2.input;

/* JADX INFO: compiled from: TextUndoManager.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB!\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u0015\u001a\u00020\u0016J\b\u0010\u0017\u001a\u00020\u0016H\u0002J\u000e\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0003J\u000e\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001cJ\u000e\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001cR\u0011\u0010\u0007\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\nR/\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u00038B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Landroidx/compose/foundation/text2/input/TextUndoManager;", "", "initialStagingUndo", "Landroidx/compose/foundation/text2/input/internal/undo/TextUndoOperation;", "undoManager", "Landroidx/compose/foundation/text2/input/internal/undo/UndoManager;", "(Landroidx/compose/foundation/text2/input/internal/undo/TextUndoOperation;Landroidx/compose/foundation/text2/input/internal/undo/UndoManager;)V", "canRedo", "", "getCanRedo", "()Z", "canUndo", "getCanUndo", "<set-?>", "stagingUndo", "getStagingUndo", "()Landroidx/compose/foundation/text2/input/internal/undo/TextUndoOperation;", "setStagingUndo", "(Landroidx/compose/foundation/text2/input/internal/undo/TextUndoOperation;)V", "stagingUndo$delegate", "Landroidx/compose/runtime/MutableState;", "clearHistory", "", "flush", "record", "op", "redo", "state", "Landroidx/compose/foundation/text2/input/TextFieldState;", "undo", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TextUndoManager {

    /* JADX INFO: renamed from: stagingUndo$delegate, reason: from kotlin metadata */
    private final androidx.compose.runtime.MutableState stagingUndo;
    private final androidx.compose.foundation.text2.input.internal.undo.UndoManager<androidx.compose.foundation.text2.input.internal.undo.TextUndoOperation> undoManager;
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public TextUndoManager() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public TextUndoManager(androidx.compose.foundation.text2.input.internal.undo.TextUndoOperation textUndoOperation, androidx.compose.foundation.text2.input.internal.undo.UndoManager<androidx.compose.foundation.text2.input.internal.undo.TextUndoOperation> undoManager) {
        this.undoManager = undoManager;
        this.stagingUndo = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(textUndoOperation, null, 2, null);
    }

    public /* synthetic */ TextUndoManager(androidx.compose.foundation.text2.input.internal.undo.TextUndoOperation textUndoOperation, androidx.compose.foundation.text2.input.internal.undo.UndoManager undoManager, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : textUndoOperation, (i & 2) != 0 ? new androidx.compose.foundation.text2.input.internal.undo.UndoManager(null, null, 100, 3, null) : undoManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final androidx.compose.foundation.text2.input.internal.undo.TextUndoOperation getStagingUndo() {
        return (androidx.compose.foundation.text2.input.internal.undo.TextUndoOperation) this.stagingUndo.getValue();
    }

    public final boolean getCanUndo() {
        return this.undoManager.getCanUndo$foundation_release() || getStagingUndo() != null;
    }

    public final boolean getCanRedo() {
        return this.undoManager.getCanRedo$foundation_release() && getStagingUndo() == null;
    }

    public final void undo(androidx.compose.foundation.text2.input.TextFieldState state) {
        if (getCanUndo()) {
            flush();
            androidx.compose.foundation.text2.input.internal.undo.TextUndoOperationKt.undo(state, this.undoManager.undo());
        }
    }

    public final void redo(androidx.compose.foundation.text2.input.TextFieldState state) {
        if (getCanRedo()) {
            androidx.compose.foundation.text2.input.internal.undo.TextUndoOperationKt.redo(state, this.undoManager.redo());
        }
    }

    public final void record(androidx.compose.foundation.text2.input.internal.undo.TextUndoOperation op) {
        androidx.compose.runtime.snapshots.Snapshot snapshotCreateNonObservableSnapshot = androidx.compose.runtime.snapshots.Snapshot.INSTANCE.createNonObservableSnapshot();
        try {
            androidx.compose.runtime.snapshots.Snapshot snapshotMakeCurrent = snapshotCreateNonObservableSnapshot.makeCurrent();
            try {
                androidx.compose.foundation.text2.input.internal.undo.TextUndoOperation stagingUndo = getStagingUndo();
                snapshotCreateNonObservableSnapshot.restoreCurrent(snapshotMakeCurrent);
                snapshotCreateNonObservableSnapshot.dispose();
                if (stagingUndo == null) {
                    setStagingUndo(op);
                    return;
                }
                androidx.compose.foundation.text2.input.internal.undo.TextUndoOperation textUndoOperationMerge = androidx.compose.foundation.text2.input.TextUndoManagerKt.merge(stagingUndo, op);
                if (textUndoOperationMerge != null) {
                    setStagingUndo(textUndoOperationMerge);
                } else {
                    flush();
                    setStagingUndo(op);
                }
            } catch (java.lang.Throwable th) {
                snapshotCreateNonObservableSnapshot.restoreCurrent(snapshotMakeCurrent);
                throw th;
            }
        } catch (java.lang.Throwable th2) {
            snapshotCreateNonObservableSnapshot.dispose();
            throw th2;
        }
    }

    public final void clearHistory() {
        setStagingUndo(null);
        this.undoManager.clearHistory();
    }

    private final void flush() {
        androidx.compose.runtime.snapshots.Snapshot snapshotCreateNonObservableSnapshot = androidx.compose.runtime.snapshots.Snapshot.INSTANCE.createNonObservableSnapshot();
        try {
            androidx.compose.runtime.snapshots.Snapshot snapshotMakeCurrent = snapshotCreateNonObservableSnapshot.makeCurrent();
            try {
                androidx.compose.foundation.text2.input.internal.undo.TextUndoOperation stagingUndo = getStagingUndo();
                snapshotCreateNonObservableSnapshot.restoreCurrent(snapshotMakeCurrent);
                snapshotCreateNonObservableSnapshot.dispose();
                if (stagingUndo != null) {
                    this.undoManager.record(stagingUndo);
                }
                setStagingUndo(null);
            } catch (java.lang.Throwable th) {
                snapshotCreateNonObservableSnapshot.restoreCurrent(snapshotMakeCurrent);
                throw th;
            }
        } catch (java.lang.Throwable th2) {
            snapshotCreateNonObservableSnapshot.dispose();
            throw th2;
        }
    }

    private final void setStagingUndo(androidx.compose.foundation.text2.input.internal.undo.TextUndoOperation textUndoOperation) {
        this.stagingUndo.setValue(textUndoOperation);
    }
}
