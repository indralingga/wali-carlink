package com.google.android.gms.car.input;

/* JADX INFO: loaded from: classes2.dex */
public interface CarEditable {
    android.view.inputmethod.InputConnection onCreateInputConnection(android.view.inputmethod.EditorInfo editorInfo);

    void setCarEditableListener(com.google.android.gms.car.input.CarEditableListener carEditableListener);

    void setInputEnabled(boolean z);
}
