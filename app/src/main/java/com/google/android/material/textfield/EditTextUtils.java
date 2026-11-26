package com.google.android.material.textfield;

/* JADX INFO: loaded from: classes2.dex */
class EditTextUtils {
    private EditTextUtils() {
    }

    static boolean isEditable(android.widget.EditText editText) {
        return editText.getInputType() != 0;
    }
}
