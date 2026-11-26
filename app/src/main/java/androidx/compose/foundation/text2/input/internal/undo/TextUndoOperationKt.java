package androidx.compose.foundation.text2.input.internal.undo;

/* JADX INFO: compiled from: TextUndoOperation.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000\u001a\u0014\u0010\u0005\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000¨\u0006\u0006"}, d2 = {"redo", "", "Landroidx/compose/foundation/text2/input/TextFieldState;", "op", "Landroidx/compose/foundation/text2/input/internal/undo/TextUndoOperation;", "undo", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TextUndoOperationKt {
    public static final void undo(androidx.compose.foundation.text2.input.TextFieldState textFieldState, androidx.compose.foundation.text2.input.internal.undo.TextUndoOperation textUndoOperation) {
        androidx.compose.foundation.text2.input.TextFieldCharSequence text = textFieldState.getText();
        textFieldState.getMainBuffer().getChangeTracker().clearChanges();
        androidx.compose.foundation.text2.input.internal.EditingBuffer mainBuffer = textFieldState.getMainBuffer();
        mainBuffer.replace(textUndoOperation.getIndex(), textUndoOperation.getIndex() + textUndoOperation.getPostText().length(), textUndoOperation.getPreText());
        mainBuffer.setSelection(androidx.compose.ui.text.TextRange.m5295getStartimpl(textUndoOperation.getPreSelection()), androidx.compose.ui.text.TextRange.m5290getEndimpl(textUndoOperation.getPreSelection()));
        androidx.compose.foundation.text2.input.TextFieldCharSequence textFieldCharSequenceM1152TextFieldCharSequence3r_uNRQ = androidx.compose.foundation.text2.input.TextFieldCharSequenceKt.m1152TextFieldCharSequence3r_uNRQ(textFieldState.getMainBuffer().toString(), textFieldState.getMainBuffer().m1170getSelectiond9O1mEE(), textFieldState.getMainBuffer().m1169getCompositionMzsxiRA());
        textFieldState.setText(textFieldCharSequenceM1152TextFieldCharSequence3r_uNRQ);
        textFieldState.notifyIme(text, textFieldCharSequenceM1152TextFieldCharSequence3r_uNRQ);
    }

    public static final void redo(androidx.compose.foundation.text2.input.TextFieldState textFieldState, androidx.compose.foundation.text2.input.internal.undo.TextUndoOperation textUndoOperation) {
        androidx.compose.foundation.text2.input.TextFieldCharSequence text = textFieldState.getText();
        textFieldState.getMainBuffer().getChangeTracker().clearChanges();
        androidx.compose.foundation.text2.input.internal.EditingBuffer mainBuffer = textFieldState.getMainBuffer();
        mainBuffer.replace(textUndoOperation.getIndex(), textUndoOperation.getIndex() + textUndoOperation.getPreText().length(), textUndoOperation.getPostText());
        mainBuffer.setSelection(androidx.compose.ui.text.TextRange.m5295getStartimpl(textUndoOperation.getPostSelection()), androidx.compose.ui.text.TextRange.m5290getEndimpl(textUndoOperation.getPostSelection()));
        androidx.compose.foundation.text2.input.TextFieldCharSequence textFieldCharSequenceM1152TextFieldCharSequence3r_uNRQ = androidx.compose.foundation.text2.input.TextFieldCharSequenceKt.m1152TextFieldCharSequence3r_uNRQ(textFieldState.getMainBuffer().toString(), textFieldState.getMainBuffer().m1170getSelectiond9O1mEE(), textFieldState.getMainBuffer().m1169getCompositionMzsxiRA());
        textFieldState.setText(textFieldCharSequenceM1152TextFieldCharSequence3r_uNRQ);
        textFieldState.notifyIme(text, textFieldCharSequenceM1152TextFieldCharSequence3r_uNRQ);
    }
}
