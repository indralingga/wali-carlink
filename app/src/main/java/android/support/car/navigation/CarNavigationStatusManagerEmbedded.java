package android.support.car.navigation;

/* JADX INFO: loaded from: classes.dex */
public class CarNavigationStatusManagerEmbedded extends android.support.car.navigation.CarNavigationStatusManager {
    private final android.car.navigation.CarNavigationStatusManager mManager;

    public CarNavigationStatusManagerEmbedded(java.lang.Object obj) {
        this.mManager = (android.car.navigation.CarNavigationStatusManager) obj;
    }

    private static android.support.car.navigation.CarNavigationInstrumentCluster convert(android.car.navigation.CarNavigationInstrumentCluster carNavigationInstrumentCluster) {
        if (carNavigationInstrumentCluster == null) {
            return null;
        }
        return new android.support.car.navigation.CarNavigationInstrumentCluster(carNavigationInstrumentCluster.getMinIntervalMillis(), carNavigationInstrumentCluster.getType(), carNavigationInstrumentCluster.getImageWidth(), carNavigationInstrumentCluster.getImageHeight(), carNavigationInstrumentCluster.getImageColorDepthBits(), carNavigationInstrumentCluster.getExtra());
    }

    @Override // android.support.car.navigation.CarNavigationStatusManager
    public void addListener(android.support.car.navigation.CarNavigationStatusManager.CarNavigationCallback carNavigationCallback) throws android.support.car.CarNotConnectedException {
        try {
            carNavigationCallback.onInstrumentClusterStarted(this, convert(this.mManager.getInstrumentClusterInfo()));
        } catch (android.car.CarNotConnectedException e) {
            throw new android.support.car.CarNotConnectedException(e);
        }
    }

    @Override // android.support.car.CarManagerBase
    public void onCarDisconnected() {
    }

    @Override // android.support.car.navigation.CarNavigationStatusManager
    public void removeListener() {
    }

    @Override // android.support.car.navigation.CarNavigationStatusManager
    public void sendEvent(int i, android.os.Bundle bundle) throws android.support.car.CarNotConnectedException {
        try {
            this.mManager.sendEvent(i, bundle);
        } catch (android.car.CarNotConnectedException e) {
            throw new android.support.car.CarNotConnectedException(e);
        }
    }

    @Override // android.support.car.navigation.CarNavigationStatusManager
    public void sendNavigationStatus(int i) throws android.support.car.CarNotConnectedException {
        try {
            this.mManager.sendNavigationStatus(i);
        } catch (android.car.CarNotConnectedException e) {
            throw new android.support.car.CarNotConnectedException(e);
        }
    }

    @Override // android.support.car.navigation.CarNavigationStatusManager
    public void sendNavigationTurnDistanceEvent(int i, int i2, int i3, int i4) throws android.support.car.CarNotConnectedException {
        try {
            this.mManager.sendNavigationTurnDistanceEvent(i, i2, i3, i4);
        } catch (android.car.CarNotConnectedException e) {
            throw new android.support.car.CarNotConnectedException(e);
        }
    }

    @Override // android.support.car.navigation.CarNavigationStatusManager
    public void sendNavigationTurnEvent(int i, java.lang.CharSequence charSequence, int i2, int i3, int i4) throws android.support.car.CarNotConnectedException {
        sendNavigationTurnEvent(i, charSequence, i2, i3, null, i4);
    }

    @Override // android.support.car.navigation.CarNavigationStatusManager
    public void sendNavigationTurnEvent(int i, java.lang.CharSequence charSequence, int i2, int i3, android.graphics.Bitmap bitmap, int i4) throws android.support.car.CarNotConnectedException {
        try {
            this.mManager.sendNavigationTurnEvent(i, charSequence, i2, i3, bitmap, i4);
        } catch (android.car.CarNotConnectedException e) {
            throw new android.support.car.CarNotConnectedException(e);
        }
    }
}
