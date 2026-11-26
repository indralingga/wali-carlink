package androidx.compose.foundation.text2.input.internal.undo;

/* JADX INFO: compiled from: UndoManager.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u001d*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u001dB/\u0012\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0006\u0010\u0015\u001a\u00020\u0016J\u0013\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00028\u0000¢\u0006\u0002\u0010\u0019J\u000b\u0010\u001a\u001a\u00028\u0000¢\u0006\u0002\u0010\u001bJ\u000b\u0010\u001c\u001a\u00028\u0000¢\u0006\u0002\u0010\u001bR\u0014\u0010\t\u001a\u00020\n8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0011\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/undo/UndoManager;", "T", "", "initialUndoStack", "", "initialRedoStack", "capacity", "", "(Ljava/util/List;Ljava/util/List;I)V", "canRedo", "", "getCanRedo$foundation_release", "()Z", "canUndo", "getCanUndo$foundation_release", "redoStack", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "size", "getSize", "()I", "undoStack", "clearHistory", "", "record", "undoableAction", "(Ljava/lang/Object;)V", "redo", "()Ljava/lang/Object;", "undo", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class UndoManager<T> {
    private final int capacity;
    private androidx.compose.runtime.snapshots.SnapshotStateList<T> redoStack;
    private androidx.compose.runtime.snapshots.SnapshotStateList<T> undoStack;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final androidx.compose.foundation.text2.input.internal.undo.UndoManager.Companion INSTANCE = new androidx.compose.foundation.text2.input.internal.undo.UndoManager.Companion(null);
    public static final int $stable = 8;

    public UndoManager() {
        this(null, null, 0, 7, null);
    }

    public UndoManager(java.util.List<? extends T> list, java.util.List<? extends T> list2, int i) {
        this.capacity = i;
        androidx.compose.runtime.snapshots.SnapshotStateList<T> snapshotStateList = new androidx.compose.runtime.snapshots.SnapshotStateList<>();
        snapshotStateList.addAll(list);
        this.undoStack = snapshotStateList;
        androidx.compose.runtime.snapshots.SnapshotStateList<T> snapshotStateList2 = new androidx.compose.runtime.snapshots.SnapshotStateList<>();
        snapshotStateList2.addAll(list2);
        this.redoStack = snapshotStateList2;
        if (i < 0) {
            throw new java.lang.IllegalArgumentException("Capacity must be a positive integer".toString());
        }
        if (getSize() > i) {
            throw new java.lang.IllegalArgumentException(("Initial list of undo and redo operations have a size=(" + getSize() + ") greater than the given capacity=(" + i + ").").toString());
        }
    }

    public /* synthetic */ UndoManager(java.util.List list, java.util.List list2, int i, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? kotlin.collections.CollectionsKt.emptyList() : list, (i2 & 2) != 0 ? kotlin.collections.CollectionsKt.emptyList() : list2, (i2 & 4) != 0 ? 100 : i);
    }

    public final boolean getCanUndo$foundation_release() {
        return !this.undoStack.isEmpty();
    }

    public final boolean getCanRedo$foundation_release() {
        return !this.redoStack.isEmpty();
    }

    public final int getSize() {
        return this.undoStack.size() + this.redoStack.size();
    }

    public final void record(T undoableAction) {
        this.redoStack.clear();
        while (getSize() > this.capacity - 1) {
            kotlin.collections.CollectionsKt.removeFirst(this.undoStack);
        }
        this.undoStack.add(undoableAction);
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
    public final T undo() {
        if (!getCanUndo$foundation_release()) {
            throw new java.lang.IllegalStateException("It's an error to call undo while there is nothing to undo. Please first check `canUndo` value before calling the `undo` function.".toString());
        }
        T t = (T) kotlin.collections.CollectionsKt.removeLast(this.undoStack);
        this.redoStack.add(t);
        return t;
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
    public final T redo() {
        if (!getCanRedo$foundation_release()) {
            throw new java.lang.IllegalStateException("It's an error to call redo while there is nothing to redo. Please first check `canRedo` value before calling the `redo` function.".toString());
        }
        T t = (T) kotlin.collections.CollectionsKt.removeLast(this.redoStack);
        this.undoStack.add(t);
        return t;
    }

    public final void clearHistory() {
        this.undoStack.clear();
        this.redoStack.clear();
    }

    /* JADX INFO: compiled from: UndoManager.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J7\u0010\u0003\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00060\u0005\u0012\u0004\u0012\u00020\u00010\u0004\"\u0006\b\u0001\u0010\u0006\u0018\u00012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u0002H\u0006\u0012\u0004\u0012\u00020\u00010\u0004H\u0086\b¨\u0006\b"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/undo/UndoManager$Companion;", "", "()V", "createSaver", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/foundation/text2/input/internal/undo/UndoManager;", "T", "itemSaver", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final /* synthetic */ <T> androidx.compose.runtime.saveable.Saver<androidx.compose.foundation.text2.input.internal.undo.UndoManager<T>, java.lang.Object> createSaver(final androidx.compose.runtime.saveable.Saver<T, java.lang.Object> itemSaver) {
            kotlin.jvm.internal.Intrinsics.needClassReification();
            return new androidx.compose.runtime.saveable.Saver<androidx.compose.foundation.text2.input.internal.undo.UndoManager<T>, java.lang.Object>() { // from class: androidx.compose.foundation.text2.input.internal.undo.UndoManager$Companion$createSaver$1
                @Override // androidx.compose.runtime.saveable.Saver
                public java.lang.Object save(androidx.compose.runtime.saveable.SaverScope saverScope, androidx.compose.foundation.text2.input.internal.undo.UndoManager<T> undoManager) {
                    androidx.compose.runtime.saveable.Saver<T, java.lang.Object> saver = itemSaver;
                    java.util.List listCreateListBuilder = kotlin.collections.CollectionsKt.createListBuilder();
                    listCreateListBuilder.add(java.lang.Integer.valueOf(((androidx.compose.foundation.text2.input.internal.undo.UndoManager) undoManager).capacity));
                    listCreateListBuilder.add(java.lang.Integer.valueOf(((androidx.compose.foundation.text2.input.internal.undo.UndoManager) undoManager).undoStack.size()));
                    listCreateListBuilder.add(java.lang.Integer.valueOf(((androidx.compose.foundation.text2.input.internal.undo.UndoManager) undoManager).redoStack.size()));
                    androidx.compose.runtime.snapshots.SnapshotStateList snapshotStateList = ((androidx.compose.foundation.text2.input.internal.undo.UndoManager) undoManager).undoStack;
                    int size = snapshotStateList.size();
                    for (int i = 0; i < size; i++) {
                        listCreateListBuilder.add(saver.save(saverScope, snapshotStateList.get(i)));
                    }
                    androidx.compose.runtime.snapshots.SnapshotStateList snapshotStateList2 = ((androidx.compose.foundation.text2.input.internal.undo.UndoManager) undoManager).redoStack;
                    int size2 = snapshotStateList2.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        listCreateListBuilder.add(saver.save(saverScope, snapshotStateList2.get(i2)));
                    }
                    return kotlin.collections.CollectionsKt.build(listCreateListBuilder);
                }

                @Override // androidx.compose.runtime.saveable.Saver
                public androidx.compose.foundation.text2.input.internal.undo.UndoManager<T> restore(java.lang.Object value) {
                    kotlin.jvm.internal.Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                    java.util.List list = (java.util.List) value;
                    int iIntValue = ((java.lang.Number) list.get(0)).intValue();
                    int iIntValue2 = ((java.lang.Number) list.get(1)).intValue();
                    int iIntValue3 = ((java.lang.Number) list.get(2)).intValue();
                    androidx.compose.runtime.saveable.Saver<T, java.lang.Object> saver = itemSaver;
                    java.util.List listCreateListBuilder = kotlin.collections.CollectionsKt.createListBuilder();
                    int i = 3;
                    while (i < iIntValue2 + 3) {
                        T tRestore = saver.restore(list.get(i));
                        kotlin.jvm.internal.Intrinsics.checkNotNull(tRestore);
                        listCreateListBuilder.add(tRestore);
                        i++;
                    }
                    java.util.List listBuild = kotlin.collections.CollectionsKt.build(listCreateListBuilder);
                    androidx.compose.runtime.saveable.Saver<T, java.lang.Object> saver2 = itemSaver;
                    java.util.List listCreateListBuilder2 = kotlin.collections.CollectionsKt.createListBuilder();
                    while (i < iIntValue2 + iIntValue3 + 3) {
                        T tRestore2 = saver2.restore(list.get(i));
                        kotlin.jvm.internal.Intrinsics.checkNotNull(tRestore2);
                        listCreateListBuilder2.add(tRestore2);
                        i++;
                    }
                    return new androidx.compose.foundation.text2.input.internal.undo.UndoManager<>(listBuild, kotlin.collections.CollectionsKt.build(listCreateListBuilder2), iIntValue);
                }
            };
        }
    }
}
