package android.support.car.input;

/* JADX INFO: loaded from: classes.dex */
public class CarRestrictedEditText extends android.widget.EditText implements android.support.car.input.CarEditable {
    private static final boolean SELECTION_CLAMPING_ENABLED = false;
    private android.support.car.input.CarEditableListener mCarEditableListener;
    private boolean mCursorClamped;
    private int mLastSelEnd;
    private int mLastSelStart;
    private android.support.car.input.CarRestrictedEditText.KeyListener mListener;

    public interface KeyListener {
        void onCloseKeyboard();

        void onCommitText(java.lang.String str);

        void onDelete();

        void onKeyDown(int i);

        void onKeyUp(int i);
    }

    public CarRestrictedEditText(android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mLastSelEnd = 0;
        this.mLastSelStart = 0;
        setInputType(getInputType() | 524288);
        setTextIsSelectable(false);
        setSelection(getText().length());
        this.mCursorClamped = true;
        setOnEditorActionListener(new android.widget.TextView.OnEditorActionListener() { // from class: android.support.car.input.CarRestrictedEditText.1
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(android.widget.TextView textView, int i, android.view.KeyEvent keyEvent) {
                if (android.support.car.input.CarRestrictedEditText.this.mListener == null || i != 6) {
                    return false;
                }
                android.support.car.input.CarRestrictedEditText.this.mListener.onCloseKeyboard();
                return false;
            }
        });
    }

    @Override // android.widget.TextView, android.view.View, android.support.car.input.CarEditable
    public android.view.inputmethod.InputConnection onCreateInputConnection(android.view.inputmethod.EditorInfo editorInfo) {
        return new android.view.inputmethod.InputConnectionWrapper(super.onCreateInputConnection(editorInfo), false) { // from class: android.support.car.input.CarRestrictedEditText.2
            @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
            public boolean commitText(java.lang.CharSequence charSequence, int i) {
                if (android.support.car.input.CarRestrictedEditText.this.mListener == null) {
                    return super.commitText(charSequence, i);
                }
                android.support.car.input.CarRestrictedEditText.this.mListener.onCommitText(charSequence.toString());
                return true;
            }

            @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
            public boolean deleteSurroundingText(int i, int i2) {
                if (android.support.car.input.CarRestrictedEditText.this.mListener == null) {
                    return super.deleteSurroundingText(i, i2);
                }
                android.support.car.input.CarRestrictedEditText.this.mListener.onDelete();
                return true;
            }

            @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
            public boolean sendKeyEvent(android.view.KeyEvent keyEvent) {
                if (android.support.car.input.CarRestrictedEditText.this.mListener == null) {
                    return super.sendKeyEvent(keyEvent);
                }
                if (keyEvent.getAction() == 0) {
                    android.support.car.input.CarRestrictedEditText.this.mListener.onKeyDown(keyEvent.getKeyCode());
                } else if (keyEvent.getAction() == 1) {
                    android.support.car.input.CarRestrictedEditText.this.mListener.onKeyUp(keyEvent.getKeyCode());
                    char unicodeChar = (char) keyEvent.getUnicodeChar();
                    if (java.lang.Character.isDigit(unicodeChar)) {
                        commitText(java.lang.String.valueOf(unicodeChar), 1);
                    }
                }
                return true;
            }
        };
    }

    @Override // android.widget.TextView
    protected void onSelectionChanged(int i, int i2) {
        android.support.car.input.CarEditableListener carEditableListener = this.mCarEditableListener;
        if (carEditableListener != null) {
            carEditableListener.onUpdateSelection(this.mLastSelStart, this.mLastSelEnd, i, i2);
        }
        this.mLastSelStart = i;
        this.mLastSelEnd = i2;
    }

    @Override // android.support.car.input.CarEditable
    public void setCarEditableListener(android.support.car.input.CarEditableListener carEditableListener) {
        this.mCarEditableListener = carEditableListener;
    }

    @Override // android.support.car.input.CarEditable
    public void setInputEnabled(boolean z) {
        this.mCursorClamped = !z;
    }

    public void setKeyListener(android.support.car.input.CarRestrictedEditText.KeyListener keyListener) {
        this.mListener = keyListener;
    }

    @Override // android.view.View
    public android.view.ActionMode startActionMode(android.view.ActionMode.Callback callback) {
        return null;
    }
}
