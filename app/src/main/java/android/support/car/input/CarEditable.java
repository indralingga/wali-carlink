package android.support.car.input;

/* JADX INFO: loaded from: classes.dex */
public interface CarEditable {
    android.view.inputmethod.InputConnection onCreateInputConnection(android.view.inputmethod.EditorInfo editorInfo);

    void setCarEditableListener(android.support.car.input.CarEditableListener carEditableListener);

    void setInputEnabled(boolean z);
}
