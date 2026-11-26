package androidx.compose.runtime.changelist;

/* JADX INFO: compiled from: FixupList.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\n\u001a\u00020\u000bJ&\u0010\f\u001a\u00020\u000b2\u000e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u000bJ\"\u0010\u0014\u001a\u00020\u000b2\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\u0006\u0010\u001b\u001a\u00020\u001cJ\u0006\u0010\u001d\u001a\u00020\u001cJ\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fH\u0016J>\u0010!\u001a\u00020\u000b\"\u0004\b\u0000\u0010\"\"\u0004\b\u0001\u0010#2\u0006\u0010$\u001a\u0002H\"2\u001d\u0010%\u001a\u0019\u0012\u0004\u0012\u0002H#\u0012\u0004\u0012\u0002H\"\u0012\u0004\u0012\u00020\u000b0&¢\u0006\u0002\b'¢\u0006\u0002\u0010(R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006)"}, d2 = {"Landroidx/compose/runtime/changelist/FixupList;", "Landroidx/compose/runtime/changelist/OperationsDebugStringFormattable;", "()V", "operations", "Landroidx/compose/runtime/changelist/Operations;", "pendingOperations", "size", "", "getSize", "()I", "clear", "", "createAndInsertNode", "factory", "Lkotlin/Function0;", "", "insertIndex", "groupAnchor", "Landroidx/compose/runtime/Anchor;", "endNodeInsert", "executeAndFlushAllPendingFixups", "applier", "Landroidx/compose/runtime/Applier;", "slots", "Landroidx/compose/runtime/SlotWriter;", "rememberManager", "Landroidx/compose/runtime/RememberManager;", "isEmpty", "", "isNotEmpty", "toDebugString", "", "linePrefix", "updateNode", "V", "T", "value", "block", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FixupList implements androidx.compose.runtime.changelist.OperationsDebugStringFormattable {
    public static final int $stable = 8;
    private final androidx.compose.runtime.changelist.Operations operations = new androidx.compose.runtime.changelist.Operations();
    private final androidx.compose.runtime.changelist.Operations pendingOperations = new androidx.compose.runtime.changelist.Operations();

    public final int getSize() {
        return this.operations.getOpCodesSize();
    }

    public final boolean isEmpty() {
        return this.operations.isEmpty();
    }

    public final boolean isNotEmpty() {
        return this.operations.isNotEmpty();
    }

    public final void clear() {
        this.pendingOperations.clear();
        this.operations.clear();
    }

    public final void executeAndFlushAllPendingFixups(androidx.compose.runtime.Applier<?> applier, androidx.compose.runtime.SlotWriter slots, androidx.compose.runtime.RememberManager rememberManager) {
        if (this.pendingOperations.isEmpty()) {
            this.operations.executeAndFlushAllPendingOperations(applier, slots, rememberManager);
        } else {
            androidx.compose.runtime.ComposerKt.composeRuntimeError("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?".toString());
            throw new kotlin.KotlinNothingValueException();
        }
    }

    public final void createAndInsertNode(kotlin.jvm.functions.Function0<? extends java.lang.Object> factory, int insertIndex, androidx.compose.runtime.Anchor groupAnchor) {
        androidx.compose.runtime.changelist.Operations operations = this.operations;
        androidx.compose.runtime.changelist.Operation.InsertNodeFixup insertNodeFixup = androidx.compose.runtime.changelist.Operation.InsertNodeFixup.INSTANCE;
        operations.pushOp(insertNodeFixup);
        androidx.compose.runtime.changelist.Operations operationsM3081constructorimpl = androidx.compose.runtime.changelist.Operations.WriteScope.m3081constructorimpl(operations);
        androidx.compose.runtime.changelist.Operation.InsertNodeFixup insertNodeFixup2 = androidx.compose.runtime.changelist.Operation.InsertNodeFixup.INSTANCE;
        androidx.compose.runtime.changelist.Operations.WriteScope.m3087setObjectDKhxnng(operationsM3081constructorimpl, androidx.compose.runtime.changelist.Operation.ObjectParameter.m3053constructorimpl(0), factory);
        androidx.compose.runtime.changelist.Operation.InsertNodeFixup insertNodeFixup3 = androidx.compose.runtime.changelist.Operation.InsertNodeFixup.INSTANCE;
        androidx.compose.runtime.changelist.Operations.WriteScope.m3086setIntA6tL2VI(operationsM3081constructorimpl, androidx.compose.runtime.changelist.Operation.IntParameter.m3042constructorimpl(0), insertIndex);
        androidx.compose.runtime.changelist.Operation.InsertNodeFixup insertNodeFixup4 = androidx.compose.runtime.changelist.Operation.InsertNodeFixup.INSTANCE;
        androidx.compose.runtime.changelist.Operations.WriteScope.m3087setObjectDKhxnng(operationsM3081constructorimpl, androidx.compose.runtime.changelist.Operation.ObjectParameter.m3053constructorimpl(1), groupAnchor);
        if (operations.pushedIntMask == operations.createExpectedArgMask(insertNodeFixup.getInts()) && operations.pushedObjectMask == operations.createExpectedArgMask(insertNodeFixup.getObjects())) {
            androidx.compose.runtime.changelist.Operations operations2 = this.pendingOperations;
            androidx.compose.runtime.changelist.Operation.PostInsertNodeFixup postInsertNodeFixup = androidx.compose.runtime.changelist.Operation.PostInsertNodeFixup.INSTANCE;
            operations2.pushOp(postInsertNodeFixup);
            androidx.compose.runtime.changelist.Operations operationsM3081constructorimpl2 = androidx.compose.runtime.changelist.Operations.WriteScope.m3081constructorimpl(operations2);
            androidx.compose.runtime.changelist.Operation.PostInsertNodeFixup postInsertNodeFixup2 = androidx.compose.runtime.changelist.Operation.PostInsertNodeFixup.INSTANCE;
            androidx.compose.runtime.changelist.Operations.WriteScope.m3086setIntA6tL2VI(operationsM3081constructorimpl2, androidx.compose.runtime.changelist.Operation.IntParameter.m3042constructorimpl(0), insertIndex);
            androidx.compose.runtime.changelist.Operation.PostInsertNodeFixup postInsertNodeFixup3 = androidx.compose.runtime.changelist.Operation.PostInsertNodeFixup.INSTANCE;
            androidx.compose.runtime.changelist.Operations.WriteScope.m3087setObjectDKhxnng(operationsM3081constructorimpl2, androidx.compose.runtime.changelist.Operation.ObjectParameter.m3053constructorimpl(0), groupAnchor);
            if (operations2.pushedIntMask == operations2.createExpectedArgMask(postInsertNodeFixup.getInts()) && operations2.pushedObjectMask == operations2.createExpectedArgMask(postInsertNodeFixup.getObjects())) {
                return;
            }
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            int ints = postInsertNodeFixup.getInts();
            int i = 0;
            for (int i2 = 0; i2 < ints; i2++) {
                if (((1 << i2) & operations2.pushedIntMask) != 0) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    sb.append(postInsertNodeFixup.mo3016intParamNamew8GmfQM(androidx.compose.runtime.changelist.Operation.IntParameter.m3042constructorimpl(i2)));
                    i++;
                }
            }
            java.lang.String string = sb.toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
            java.lang.StringBuilder sb2 = new java.lang.StringBuilder();
            int objects = postInsertNodeFixup.getObjects();
            int i3 = 0;
            int i4 = 0;
            while (i4 < objects) {
                if (((1 << i4) & operations2.pushedObjectMask) != 0) {
                    if (i > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(postInsertNodeFixup.mo3017objectParamName31yXWZQ(androidx.compose.runtime.changelist.Operation.ObjectParameter.m3053constructorimpl(i4)));
                    i3++;
                }
                i4++;
                operations2 = operations2;
            }
            java.lang.String string2 = sb2.toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
            throw new java.lang.IllegalStateException(("Error while pushing " + postInsertNodeFixup + ". Not all arguments were provided. Missing " + i + " int arguments (" + string + ") and " + i3 + " object arguments (" + string2 + ").").toString());
        }
        java.lang.StringBuilder sb3 = new java.lang.StringBuilder();
        int ints2 = insertNodeFixup.getInts();
        int i5 = 0;
        for (int i6 = 0; i6 < ints2; i6++) {
            if ((operations.pushedIntMask & (1 << i6)) != 0) {
                if (i5 > 0) {
                    sb3.append(", ");
                }
                sb3.append(insertNodeFixup.mo3016intParamNamew8GmfQM(androidx.compose.runtime.changelist.Operation.IntParameter.m3042constructorimpl(i6)));
                i5++;
            }
        }
        java.lang.String string3 = sb3.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string3, "StringBuilder().apply(builderAction).toString()");
        java.lang.StringBuilder sb4 = new java.lang.StringBuilder();
        int i7 = 0;
        int i8 = 0;
        for (int objects2 = insertNodeFixup.getObjects(); i7 < objects2; objects2 = objects2) {
            if (((1 << i7) & operations.pushedObjectMask) != 0) {
                if (i5 > 0) {
                    sb4.append(", ");
                }
                sb4.append(insertNodeFixup.mo3017objectParamName31yXWZQ(androidx.compose.runtime.changelist.Operation.ObjectParameter.m3053constructorimpl(i7)));
                i8++;
            }
            i7++;
        }
        java.lang.String string4 = sb4.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string4, "StringBuilder().apply(builderAction).toString()");
        throw new java.lang.IllegalStateException(("Error while pushing " + insertNodeFixup + ". Not all arguments were provided. Missing " + i5 + " int arguments (" + string3 + ") and " + i8 + " object arguments (" + string4 + ").").toString());
    }

    public final void endNodeInsert() {
        if (this.pendingOperations.isNotEmpty()) {
            this.pendingOperations.popInto(this.operations);
        } else {
            androidx.compose.runtime.ComposerKt.composeRuntimeError("Cannot end node insertion, there are no pending operations that can be realized.".toString());
            throw new kotlin.KotlinNothingValueException();
        }
    }

    public final <V, T> void updateNode(V value, kotlin.jvm.functions.Function2<? super T, ? super V, kotlin.Unit> block) {
        androidx.compose.runtime.changelist.Operations operations = this.operations;
        androidx.compose.runtime.changelist.Operation.UpdateNode updateNode = androidx.compose.runtime.changelist.Operation.UpdateNode.INSTANCE;
        operations.pushOp(updateNode);
        androidx.compose.runtime.changelist.Operations operationsM3081constructorimpl = androidx.compose.runtime.changelist.Operations.WriteScope.m3081constructorimpl(operations);
        androidx.compose.runtime.changelist.Operation.UpdateNode updateNode2 = androidx.compose.runtime.changelist.Operation.UpdateNode.INSTANCE;
        androidx.compose.runtime.changelist.Operations.WriteScope.m3087setObjectDKhxnng(operationsM3081constructorimpl, androidx.compose.runtime.changelist.Operation.ObjectParameter.m3053constructorimpl(0), value);
        androidx.compose.runtime.changelist.Operation.UpdateNode updateNode3 = androidx.compose.runtime.changelist.Operation.UpdateNode.INSTANCE;
        int iM3053constructorimpl = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3053constructorimpl(1);
        kotlin.jvm.internal.Intrinsics.checkNotNull(block, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
        androidx.compose.runtime.changelist.Operations.WriteScope.m3087setObjectDKhxnng(operationsM3081constructorimpl, iM3053constructorimpl, (kotlin.jvm.functions.Function2) kotlin.jvm.internal.TypeIntrinsics.beforeCheckcastToFunctionOfArity(block, 2));
        if (operations.pushedIntMask == operations.createExpectedArgMask(updateNode.getInts()) && operations.pushedObjectMask == operations.createExpectedArgMask(updateNode.getObjects())) {
            return;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        int ints = updateNode.getInts();
        int i = 0;
        for (int i2 = 0; i2 < ints; i2++) {
            if (((1 << i2) & operations.pushedIntMask) != 0) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(updateNode.mo3016intParamNamew8GmfQM(androidx.compose.runtime.changelist.Operation.IntParameter.m3042constructorimpl(i2)));
                i++;
            }
        }
        java.lang.String string = sb.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        java.lang.StringBuilder sb2 = new java.lang.StringBuilder();
        int objects = updateNode.getObjects();
        int i3 = 0;
        for (int i4 = 0; i4 < objects; i4++) {
            if (((1 << i4) & operations.pushedObjectMask) != 0) {
                if (i > 0) {
                    sb2.append(", ");
                }
                sb2.append(updateNode.mo3017objectParamName31yXWZQ(androidx.compose.runtime.changelist.Operation.ObjectParameter.m3053constructorimpl(i4)));
                i3++;
            }
        }
        java.lang.String string2 = sb2.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        throw new java.lang.IllegalStateException(("Error while pushing " + updateNode + ". Not all arguments were provided. Missing " + i + " int arguments (" + string + ") and " + i3 + " object arguments (" + string2 + ").").toString());
    }

    @Override // androidx.compose.runtime.changelist.OperationsDebugStringFormattable
    public java.lang.String toDebugString(java.lang.String linePrefix) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("FixupList instance containing " + getSize() + " operations");
        if (sb.length() > 0) {
            sb.append(":\n" + this.operations.toDebugString(linePrefix));
        }
        java.lang.String string = sb.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
