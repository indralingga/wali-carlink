package com.google.android.apps.auto.sdk;

/* JADX INFO: loaded from: classes2.dex */
final class x implements com.google.android.gms.car.input.CarEditable {
    private final com.google.android.apps.auto.sdk.CarUiController a;

    public x(com.google.android.apps.auto.sdk.CarUiController carUiController) {
        this.a = carUiController;
    }

    @Override // com.google.android.gms.car.input.CarEditable
    public final android.view.inputmethod.InputConnection onCreateInputConnection(android.view.inputmethod.EditorInfo editorInfo) {
        return this.a.a(editorInfo);
    }

    @Override // com.google.android.gms.car.input.CarEditable
    public final void setCarEditableListener(com.google.android.gms.car.input.CarEditableListener carEditableListener) {
    }

    @Override // com.google.android.gms.car.input.CarEditable
    public final void setInputEnabled(boolean z) {
    }
}
