package androidx.compose.ui.text.input;

/* JADX INFO: compiled from: EditProcessor.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010\f\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eJ \u0010\u0010\u001a\u00020\u00112\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000fH\u0002J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\u0006\u0010\u0018\u001a\u00020\bJ\f\u0010\u0019\u001a\u00020\u0011*\u00020\u000fH\u0002R\u001e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\b@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001a"}, d2 = {"Landroidx/compose/ui/text/input/EditProcessor;", "", "()V", "<set-?>", "Landroidx/compose/ui/text/input/EditingBuffer;", "mBuffer", "getMBuffer$ui_text_release", "()Landroidx/compose/ui/text/input/EditingBuffer;", "Landroidx/compose/ui/text/input/TextFieldValue;", "mBufferState", "getMBufferState$ui_text_release", "()Landroidx/compose/ui/text/input/TextFieldValue;", "apply", "editCommands", "", "Landroidx/compose/ui/text/input/EditCommand;", "generateBatchErrorMessage", "", "failedCommand", "reset", "", "value", "textInputSession", "Landroidx/compose/ui/text/input/TextInputSession;", "toTextFieldValue", "toStringForLog", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class EditProcessor {
    public static final int $stable = 8;
    private androidx.compose.ui.text.input.TextFieldValue mBufferState = new androidx.compose.ui.text.input.TextFieldValue(androidx.compose.ui.text.AnnotatedStringKt.emptyAnnotatedString(), androidx.compose.ui.text.TextRange.INSTANCE.m5300getZerod9O1mEE(), (androidx.compose.ui.text.TextRange) null, (kotlin.jvm.internal.DefaultConstructorMarker) null);
    private androidx.compose.ui.text.input.EditingBuffer mBuffer = new androidx.compose.ui.text.input.EditingBuffer(this.mBufferState.getAnnotatedString(), this.mBufferState.getSelection(), (kotlin.jvm.internal.DefaultConstructorMarker) null);

    /* JADX INFO: renamed from: getMBuffer$ui_text_release, reason: from getter */
    public final androidx.compose.ui.text.input.EditingBuffer getMBuffer() {
        return this.mBuffer;
    }

    /* JADX INFO: renamed from: getMBufferState$ui_text_release, reason: from getter */
    public final androidx.compose.ui.text.input.TextFieldValue getMBufferState() {
        return this.mBufferState;
    }

    public final androidx.compose.ui.text.input.TextFieldValue toTextFieldValue() {
        return this.mBufferState;
    }

    public final void reset(androidx.compose.ui.text.input.TextFieldValue value, androidx.compose.ui.text.input.TextInputSession textInputSession) {
        boolean z = true;
        boolean z2 = !kotlin.jvm.internal.Intrinsics.areEqual(value.getComposition(), this.mBuffer.m5454getCompositionMzsxiRA$ui_text_release());
        boolean z3 = false;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.mBufferState.getAnnotatedString(), value.getAnnotatedString())) {
            this.mBuffer = new androidx.compose.ui.text.input.EditingBuffer(value.getAnnotatedString(), value.getSelection(), (kotlin.jvm.internal.DefaultConstructorMarker) null);
        } else if (androidx.compose.ui.text.TextRange.m5288equalsimpl0(this.mBufferState.getSelection(), value.getSelection())) {
            z = false;
        } else {
            this.mBuffer.setSelection$ui_text_release(androidx.compose.ui.text.TextRange.m5293getMinimpl(value.getSelection()), androidx.compose.ui.text.TextRange.m5292getMaximpl(value.getSelection()));
            z3 = true;
            z = false;
        }
        if (value.getComposition() == null) {
            this.mBuffer.commitComposition$ui_text_release();
        } else if (!androidx.compose.ui.text.TextRange.m5289getCollapsedimpl(value.getComposition().getPackedValue())) {
            this.mBuffer.setComposition$ui_text_release(androidx.compose.ui.text.TextRange.m5293getMinimpl(value.getComposition().getPackedValue()), androidx.compose.ui.text.TextRange.m5292getMaximpl(value.getComposition().getPackedValue()));
        }
        if (z || (!z3 && z2)) {
            this.mBuffer.commitComposition$ui_text_release();
            value = androidx.compose.ui.text.input.TextFieldValue.m5529copy3r_uNRQ$default(value, (androidx.compose.ui.text.AnnotatedString) null, 0L, (androidx.compose.ui.text.TextRange) null, 3, (java.lang.Object) null);
        }
        androidx.compose.ui.text.input.TextFieldValue textFieldValue = this.mBufferState;
        this.mBufferState = value;
        if (textInputSession != null) {
            textInputSession.updateState(textFieldValue, value);
        }
    }

    private final java.lang.String generateBatchErrorMessage(java.util.List<? extends androidx.compose.ui.text.input.EditCommand> editCommands, final androidx.compose.ui.text.input.EditCommand failedCommand) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        java.lang.StringBuilder sbAppend = sb.append("Error while applying EditCommand batch to buffer (length=" + this.mBuffer.getLength$ui_text_release() + ", composition=" + this.mBuffer.m5454getCompositionMzsxiRA$ui_text_release() + ", selection=" + ((java.lang.Object) androidx.compose.ui.text.TextRange.m5298toStringimpl(this.mBuffer.m5455getSelectiond9O1mEE$ui_text_release())) + "):");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(sbAppend, "append(value)");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(sbAppend.append('\n'), "append('\\n')");
        kotlin.collections.CollectionsKt.joinTo(editCommands, sb, (124 & 2) != 0 ? ", " : "\n", (124 & 4) != 0 ? "" : null, (124 & 8) != 0 ? "" : null, (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : new kotlin.jvm.functions.Function1<androidx.compose.ui.text.input.EditCommand, java.lang.CharSequence>() { // from class: androidx.compose.ui.text.input.EditProcessor$generateBatchErrorMessage$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final java.lang.CharSequence invoke(androidx.compose.ui.text.input.EditCommand editCommand) {
                return (failedCommand == editCommand ? " > " : "   ") + this.toStringForLog(editCommand);
            }
        });
        java.lang.String string = sb.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final java.lang.String toStringForLog(androidx.compose.ui.text.input.EditCommand editCommand) {
        if (editCommand instanceof androidx.compose.ui.text.input.CommitTextCommand) {
            androidx.compose.ui.text.input.CommitTextCommand commitTextCommand = (androidx.compose.ui.text.input.CommitTextCommand) editCommand;
            return "CommitTextCommand(text.length=" + commitTextCommand.getText().length() + ", newCursorPosition=" + commitTextCommand.getNewCursorPosition() + ')';
        }
        if (editCommand instanceof androidx.compose.ui.text.input.SetComposingTextCommand) {
            androidx.compose.ui.text.input.SetComposingTextCommand setComposingTextCommand = (androidx.compose.ui.text.input.SetComposingTextCommand) editCommand;
            return "SetComposingTextCommand(text.length=" + setComposingTextCommand.getText().length() + ", newCursorPosition=" + setComposingTextCommand.getNewCursorPosition() + ')';
        }
        if (!(editCommand instanceof androidx.compose.ui.text.input.SetComposingRegionCommand) && !(editCommand instanceof androidx.compose.ui.text.input.DeleteSurroundingTextCommand) && !(editCommand instanceof androidx.compose.ui.text.input.DeleteSurroundingTextInCodePointsCommand) && !(editCommand instanceof androidx.compose.ui.text.input.SetSelectionCommand) && !(editCommand instanceof androidx.compose.ui.text.input.FinishComposingTextCommand) && !(editCommand instanceof androidx.compose.ui.text.input.BackspaceCommand) && !(editCommand instanceof androidx.compose.ui.text.input.MoveCursorCommand) && !(editCommand instanceof androidx.compose.ui.text.input.DeleteAllCommand)) {
            java.lang.StringBuilder sb = new java.lang.StringBuilder("Unknown EditCommand: ");
            java.lang.String simpleName = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(editCommand.getClass()).getSimpleName();
            if (simpleName == null) {
                simpleName = "{anonymous EditCommand}";
            }
            return sb.append(simpleName).toString();
        }
        return editCommand.toString();
    }

    public final androidx.compose.ui.text.input.TextFieldValue apply(java.util.List<? extends androidx.compose.ui.text.input.EditCommand> editCommands) {
        androidx.compose.ui.text.input.EditCommand editCommand;
        java.lang.Exception e;
        try {
            int size = editCommands.size();
            int i = 0;
            editCommand = null;
            while (i < size) {
                try {
                    androidx.compose.ui.text.input.EditCommand editCommand2 = editCommands.get(i);
                    try {
                        editCommand2.applyTo(this.mBuffer);
                        i++;
                        editCommand = editCommand2;
                    } catch (java.lang.Exception e2) {
                        e = e2;
                        editCommand = editCommand2;
                        throw new java.lang.RuntimeException(generateBatchErrorMessage(editCommands, editCommand), e);
                    }
                } catch (java.lang.Exception e3) {
                    e = e3;
                }
            }
            androidx.compose.ui.text.AnnotatedString annotatedString$ui_text_release = this.mBuffer.toAnnotatedString$ui_text_release();
            long jM5455getSelectiond9O1mEE$ui_text_release = this.mBuffer.m5455getSelectiond9O1mEE$ui_text_release();
            androidx.compose.ui.text.TextRange textRangeM5283boximpl = androidx.compose.ui.text.TextRange.m5283boximpl(jM5455getSelectiond9O1mEE$ui_text_release);
            textRangeM5283boximpl.getPackedValue();
            androidx.compose.ui.text.TextRange textRange = androidx.compose.ui.text.TextRange.m5294getReversedimpl(this.mBufferState.getSelection()) ? null : textRangeM5283boximpl;
            androidx.compose.ui.text.input.TextFieldValue textFieldValue = new androidx.compose.ui.text.input.TextFieldValue(annotatedString$ui_text_release, textRange != null ? textRange.getPackedValue() : androidx.compose.ui.text.TextRangeKt.TextRange(androidx.compose.ui.text.TextRange.m5292getMaximpl(jM5455getSelectiond9O1mEE$ui_text_release), androidx.compose.ui.text.TextRange.m5293getMinimpl(jM5455getSelectiond9O1mEE$ui_text_release)), this.mBuffer.m5454getCompositionMzsxiRA$ui_text_release(), (kotlin.jvm.internal.DefaultConstructorMarker) null);
            this.mBufferState = textFieldValue;
            return textFieldValue;
        } catch (java.lang.Exception e4) {
            editCommand = null;
            e = e4;
        }
    }
}
