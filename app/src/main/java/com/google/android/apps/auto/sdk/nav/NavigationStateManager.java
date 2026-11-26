package com.google.android.apps.auto.sdk.nav;

/* JADX INFO: loaded from: classes2.dex */
public class NavigationStateManager extends com.google.android.apps.auto.sdk.nav.e<com.google.android.apps.auto.sdk.nav.state.c> {
    private com.google.android.apps.auto.sdk.nav.state.a a;
    private com.google.android.apps.auto.sdk.nav.state.CarInstrumentClusterConfig b = new com.google.android.apps.auto.sdk.nav.state.CarInstrumentClusterConfig();
    private final com.google.android.apps.auto.sdk.nav.NavigationStateManager.a c = new com.google.android.apps.auto.sdk.nav.NavigationStateManager.a();
    private final com.google.android.apps.auto.sdk.nav.state.c d = new com.google.android.apps.auto.sdk.nav.h(this);

    public static final class a {
        private long a = 0;

        /* JADX WARN: Code duplicated, block: B:20:0x0049  */
        /* JADX WARN: Code duplicated, block: B:22:0x005a  */
        /* JADX WARN: Code duplicated, block: B:23:0x005d  */
        public final boolean a(com.google.android.apps.auto.sdk.nav.state.TurnEvent turnEvent, com.google.android.apps.auto.sdk.nav.state.CarInstrumentClusterConfig carInstrumentClusterConfig) {
            long jElapsedRealtime;
            java.lang.String str;
            if (turnEvent == null) {
                return false;
            }
            if (turnEvent.getTurnImage() == null) {
                jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
                if (jElapsedRealtime - this.a < carInstrumentClusterConfig.getMinMessageIntervalMs()) {
                    this.a = jElapsedRealtime;
                    return true;
                }
                str = "Rate limiting turn event message";
            } else if (carInstrumentClusterConfig.supportsImages()) {
                new android.graphics.BitmapFactory.Options().inJustDecodeBounds = true;
                android.graphics.Bitmap bitmapDecodeByteArray = android.graphics.BitmapFactory.decodeByteArray(turnEvent.getTurnImage(), 0, turnEvent.getTurnImage().length);
                if (bitmapDecodeByteArray == null) {
                    str = "Dropping turn event since image cannot be decoded";
                } else if (bitmapDecodeByteArray.getWidth() == carInstrumentClusterConfig.getImageWidth() && bitmapDecodeByteArray.getHeight() == carInstrumentClusterConfig.getImageHeight()) {
                    jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
                    if (jElapsedRealtime - this.a < carInstrumentClusterConfig.getMinMessageIntervalMs()) {
                        this.a = jElapsedRealtime;
                        return true;
                    }
                    str = "Rate limiting turn event message";
                } else {
                    str = "Dropping turn event since it contains an image with dimensions that do not match the head unit's configuration";
                }
            } else {
                str = "Dropping turn event since it contains an image but the HU does not support images.";
            }
            android.util.Log.w("NavigationStateManager", str);
            return false;
        }
    }

    @Override // com.google.android.apps.auto.sdk.nav.e
    final /* synthetic */ com.google.android.apps.auto.sdk.nav.state.c a() {
        return this.d;
    }

    public com.google.android.apps.auto.sdk.nav.state.CarInstrumentClusterConfig getInstrumentClusterConfig() {
        com.google.android.apps.auto.sdk.nav.state.CarInstrumentClusterConfig carInstrumentClusterConfig;
        synchronized (this) {
            carInstrumentClusterConfig = this.b;
        }
        return carInstrumentClusterConfig;
    }

    public void sendNavigationSummary(com.google.android.apps.auto.sdk.nav.state.NavigationSummary navigationSummary) throws android.os.RemoteException {
        if (navigationSummary == null) {
            return;
        }
        synchronized (this) {
            if (b()) {
                com.google.android.apps.auto.sdk.nav.state.a aVar = this.a;
                if (aVar != null) {
                    aVar.a(navigationSummary);
                }
            }
        }
    }

    public void sendTurnEvent(com.google.android.apps.auto.sdk.nav.state.TurnEvent turnEvent) throws android.os.RemoteException {
        if (turnEvent == null) {
            return;
        }
        synchronized (this) {
            if (b()) {
                if (this.c.a(turnEvent, this.b)) {
                    com.google.android.apps.auto.sdk.nav.state.a aVar = this.a;
                    if (aVar != null) {
                        aVar.a(turnEvent);
                    }
                }
            }
        }
    }
}
