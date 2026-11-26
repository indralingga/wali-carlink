package com.google.android.gms.car.input;

/* JADX INFO: loaded from: classes2.dex */
public interface InputManager {
    boolean isCurrentCarEditable(com.google.android.gms.car.input.CarEditable carEditable);

    boolean isInputActive();

    boolean isValid();

    void startInput(com.google.android.gms.car.input.CarEditable carEditable);

    void stopInput();
}
