package com.google.android.apps.auto.sdk.service.a.b;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends android.support.car.navigation.CarNavigationStatusManager {
    private final com.google.android.gms.car.CarNavigationStatusManager a;
    private com.google.android.apps.auto.sdk.service.a.b.b b;

    public a(com.google.android.gms.car.CarNavigationStatusManager carNavigationStatusManager) throws android.support.car.CarNotConnectedException {
        this.a = carNavigationStatusManager;
        com.google.android.apps.auto.sdk.service.a.b.b bVar = new com.google.android.apps.auto.sdk.service.a.b.b(this);
        this.b = bVar;
        try {
            carNavigationStatusManager.registerListener(bVar);
        } catch (com.google.android.gms.car.CarNotConnectedException e) {
            throw new android.support.car.CarNotConnectedException(e);
        }
    }

    @Override // android.support.car.navigation.CarNavigationStatusManager
    public final void addListener(android.support.car.navigation.CarNavigationStatusManager.CarNavigationCallback carNavigationCallback) throws android.support.car.CarNotConnectedException {
        com.google.android.apps.auto.sdk.service.a.b.b bVar = this.b;
        bVar.a = carNavigationCallback;
        if (bVar.b != null) {
            bVar.a.onInstrumentClusterStarted(bVar.c, bVar.b);
        }
    }

    @Override // android.support.car.CarManagerBase
    public final void onCarDisconnected() {
    }

    @Override // android.support.car.navigation.CarNavigationStatusManager
    public final void removeListener() {
        this.a.unregisterListener();
    }

    @Override // android.support.car.navigation.CarNavigationStatusManager
    public final void sendEvent(int i, android.os.Bundle bundle) throws android.support.car.CarNotConnectedException {
        throw new java.lang.UnsupportedOperationException("use deprecated sendNavigationTurn*Event methods");
    }

    @Override // android.support.car.navigation.CarNavigationStatusManager
    public final void sendNavigationStatus(int i) throws android.support.car.CarNotConnectedException {
        try {
            this.a.sendNavigationStatus(i);
        } catch (com.google.android.gms.car.CarNotConnectedException e) {
            throw new android.support.car.CarNotConnectedException(e);
        }
    }

    @Override // android.support.car.navigation.CarNavigationStatusManager
    public final void sendNavigationTurnDistanceEvent(int i, int i2, int i3, int i4) throws android.support.car.CarNotConnectedException {
        int i5 = 1;
        if (i4 != 1) {
            i5 = 2;
            if (i4 != 2) {
                i5 = 4;
                if (i4 != 4) {
                    i5 = 6;
                    if (i4 != 6) {
                        i5 = 7;
                        if (i4 != 7) {
                            throw new java.lang.IllegalArgumentException("The units provided are not supported.");
                        }
                    }
                }
            }
        }
        try {
            this.a.sendNavigationTurnDistanceEvent(i, i2, i3, i5);
        } catch (com.google.android.gms.car.CarNotConnectedException e) {
            throw new android.support.car.CarNotConnectedException(e);
        }
    }

    @Override // android.support.car.navigation.CarNavigationStatusManager
    public final void sendNavigationTurnEvent(int i, java.lang.CharSequence charSequence, int i2, int i3, int i4) throws android.support.car.CarNotConnectedException {
        sendNavigationTurnEvent(i, charSequence == null ? null : charSequence.toString(), i2, i3, null, i4);
    }

    @Override // android.support.car.navigation.CarNavigationStatusManager
    public final void sendNavigationTurnEvent(int i, java.lang.CharSequence charSequence, int i2, int i3, android.graphics.Bitmap bitmap, int i4) throws android.support.car.CarNotConnectedException {
        byte[] byteArray;
        java.lang.String string = null;
        if (bitmap != null) {
            java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
            bitmap.compress(android.graphics.Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            byteArray = byteArrayOutputStream.toByteArray();
        } else {
            byteArray = null;
        }
        if (charSequence != null) {
            try {
                string = charSequence.toString();
            } catch (com.google.android.gms.car.CarNotConnectedException e) {
                throw new android.support.car.CarNotConnectedException(e);
            }
        }
        this.a.sendNavigationTurnEvent(i, string, i2, i3, byteArray, i4);
    }
}
