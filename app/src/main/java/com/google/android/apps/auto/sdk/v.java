package com.google.android.apps.auto.sdk;

/* JADX INFO: loaded from: classes2.dex */
final class v {
    private final com.google.android.gms.car.input.InputManager a;
    private final com.google.android.apps.auto.sdk.CarUiController b;
    private final com.google.android.apps.auto.sdk.i c;

    v(com.google.android.apps.auto.sdk.i iVar, com.google.android.gms.car.input.InputManager inputManager, com.google.android.apps.auto.sdk.CarUiController carUiController) {
        this.c = iVar;
        this.a = inputManager;
        this.b = carUiController;
        try {
            iVar.a(new com.google.android.apps.auto.sdk.w(this));
        } catch (android.os.RemoteException e) {
            android.util.Log.e("CSL.ImeController", "Error setting ImeCallbacks", e);
        }
    }

    public final boolean a() {
        return this.a.isInputActive();
    }

    public final void b() {
        this.a.startInput(new com.google.android.apps.auto.sdk.x(this.b));
    }

    public final void c() {
        this.a.stopInput();
    }
}
