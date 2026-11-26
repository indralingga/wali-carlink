package com.google.android.gms.car;

/* JADX INFO: loaded from: classes2.dex */
final class h extends android.os.Handler {
    private /* synthetic */ com.google.android.gms.car.e a;

    h(com.google.android.gms.car.e eVar) {
        this.a = eVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(android.os.Message message) {
        int i = message.what;
        if (i == 1) {
            if (this.a.c) {
                this.a.a(false);
            }
        } else if (i != 2) {
            super.handleMessage(message);
        } else {
            this.a.b.dispatchResume();
            this.a.b.execPendingActions();
        }
    }
}
