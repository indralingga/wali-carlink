package android.support.car.hardware;

/* JADX INFO: loaded from: classes.dex */
public class CarSensorManagerEmbedded extends android.support.car.hardware.CarSensorManager {
    private static final java.lang.String TAG = "CarSensorsProxy";
    private final android.support.car.hardware.CarSensorsProxy mCarSensorsProxy;
    private final java.util.LinkedList<android.support.car.hardware.CarSensorManagerEmbedded.OnSensorChangedListenerProxy> mListeners = new java.util.LinkedList<>();
    private final android.car.hardware.CarSensorManager mManager;

    private static class OnSensorChangedListenerProxy implements android.car.hardware.CarSensorManager.OnSensorChangedListener {
        public final android.support.car.hardware.CarSensorManager.OnSensorChangedListener listener;
        public final android.support.car.hardware.CarSensorManager manager;
        public final java.util.Set<java.lang.Integer> sensors;

        OnSensorChangedListenerProxy(android.support.car.hardware.CarSensorManager.OnSensorChangedListener onSensorChangedListener, int i, android.support.car.hardware.CarSensorManager carSensorManager) {
            java.util.HashSet hashSet = new java.util.HashSet();
            this.sensors = hashSet;
            this.listener = onSensorChangedListener;
            hashSet.add(java.lang.Integer.valueOf(i));
            this.manager = carSensorManager;
        }

        @Override // android.car.hardware.CarSensorManager.OnSensorChangedListener
        public void onSensorChanged(android.car.hardware.CarSensorEvent carSensorEvent) {
            this.listener.onSensorChanged(this.manager, android.support.car.hardware.CarSensorManagerEmbedded.convert(carSensorEvent));
        }
    }

    public CarSensorManagerEmbedded(java.lang.Object obj, android.content.Context context) {
        this.mManager = (android.car.hardware.CarSensorManager) obj;
        this.mCarSensorsProxy = new android.support.car.hardware.CarSensorsProxy(this, context);
    }

    private static android.support.car.hardware.CarSensorConfig convert(android.car.hardware.CarSensorConfig carSensorConfig) {
        if (carSensorConfig == null) {
            return null;
        }
        return new android.support.car.hardware.CarSensorConfig(carSensorConfig.getType(), carSensorConfig.getBundle());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static android.support.car.hardware.CarSensorEvent convert(android.car.hardware.CarSensorEvent carSensorEvent) {
        if (carSensorEvent == null) {
            return null;
        }
        return new android.support.car.hardware.CarSensorEvent(carSensorEvent.sensorType, carSensorEvent.timestamp, carSensorEvent.floatValues, carSensorEvent.intValues, carSensorEvent.longValues);
    }

    private android.support.car.hardware.CarSensorManagerEmbedded.OnSensorChangedListenerProxy findListenerLocked(android.support.car.hardware.CarSensorManager.OnSensorChangedListener onSensorChangedListener) {
        for (android.support.car.hardware.CarSensorManagerEmbedded.OnSensorChangedListenerProxy onSensorChangedListenerProxy : this.mListeners) {
            if (onSensorChangedListenerProxy.listener == onSensorChangedListener) {
                return onSensorChangedListenerProxy;
            }
        }
        return null;
    }

    private boolean isSensorProxied(int i) throws android.support.car.CarNotConnectedException {
        try {
            return !this.mManager.isSensorSupported(i) && this.mCarSensorsProxy.isSensorSupported(i);
        } catch (android.car.CarNotConnectedException e) {
            throw new android.support.car.CarNotConnectedException(e);
        }
    }

    private static int[] toIntArray(java.util.Collection<java.lang.Integer> collection) {
        int[] iArr = new int[collection.size()];
        java.util.Iterator<java.lang.Integer> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            iArr[i] = it.next().intValue();
            i++;
        }
        return iArr;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x003d */
    @Override // android.support.car.hardware.CarSensorManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean addListener(android.support.car.hardware.CarSensorManager.OnSensorChangedListener onSensorChangedListener, int i, int i2) throws java.lang.Throwable {
        android.support.car.hardware.CarSensorManagerEmbedded.OnSensorChangedListenerProxy onSensorChangedListenerProxyFindListenerLocked;
        if (isSensorProxied(i)) {
            return this.mCarSensorsProxy.registerSensorListener(onSensorChangedListener, i, i2);
        }
        synchronized (this) {
            try {
                onSensorChangedListenerProxyFindListenerLocked = findListenerLocked(onSensorChangedListener);
                if (onSensorChangedListenerProxyFindListenerLocked == null) {
                    onSensorChangedListenerProxyFindListenerLocked = new android.support.car.hardware.CarSensorManagerEmbedded.OnSensorChangedListenerProxy(onSensorChangedListener, i, this);
                    this.mListeners.add(onSensorChangedListenerProxyFindListenerLocked);
                } else {
                    onSensorChangedListenerProxyFindListenerLocked.sensors.add(java.lang.Integer.valueOf(i));
                }
            } catch (java.lang.Throwable th) {
                th = th;
                while (true) {
                    throw th;
                }
            }
        }
        try {
            return this.mManager.registerListener(onSensorChangedListenerProxyFindListenerLocked, i, i2);
        } catch (android.car.CarNotConnectedException e) {
            throw new android.support.car.CarNotConnectedException(e);
        }
    }

    @Override // android.support.car.hardware.CarSensorManager
    public android.support.car.hardware.CarSensorEvent getLatestSensorEvent(int i) throws android.support.car.CarNotConnectedException {
        if (isSensorProxied(i)) {
            return this.mCarSensorsProxy.getLatestSensorEvent(i);
        }
        try {
            return convert(this.mManager.getLatestSensorEvent(i));
        } catch (android.car.CarNotConnectedException e) {
            throw new android.support.car.CarNotConnectedException(e);
        }
    }

    @Override // android.support.car.hardware.CarSensorManager
    public android.support.car.hardware.CarSensorConfig getSensorConfig(int i) throws android.support.car.CarNotConnectedException {
        try {
            return convert(this.mManager.getSensorConfig(i));
        } catch (android.car.CarNotConnectedException e) {
            throw new android.support.car.CarNotConnectedException(e);
        }
    }

    @Override // android.support.car.hardware.CarSensorManager
    public int[] getSupportedSensors() throws android.support.car.CarNotConnectedException {
        try {
            java.util.HashSet hashSet = new java.util.HashSet();
            for (int i : this.mManager.getSupportedSensors()) {
                hashSet.add(java.lang.Integer.valueOf(i));
            }
            for (int i2 : this.mCarSensorsProxy.getSupportedSensors()) {
                hashSet.add(java.lang.Integer.valueOf(i2));
            }
            return toIntArray(hashSet);
        } catch (android.car.CarNotConnectedException e) {
            throw new android.support.car.CarNotConnectedException(e);
        }
    }

    @Override // android.support.car.hardware.CarSensorManager
    public boolean isSensorSupported(int i) throws android.support.car.CarNotConnectedException {
        try {
            return this.mManager.isSensorSupported(i) || this.mCarSensorsProxy.isSensorSupported(i);
        } catch (android.car.CarNotConnectedException e) {
            throw new android.support.car.CarNotConnectedException(e);
        }
    }

    @Override // android.support.car.CarManagerBase
    public void onCarDisconnected() {
    }

    @Override // android.support.car.hardware.CarSensorManager
    public void removeListener(android.support.car.hardware.CarSensorManager.OnSensorChangedListener onSensorChangedListener) {
        this.mCarSensorsProxy.unregisterSensorListener(onSensorChangedListener);
        synchronized (this) {
            android.support.car.hardware.CarSensorManagerEmbedded.OnSensorChangedListenerProxy onSensorChangedListenerProxyFindListenerLocked = findListenerLocked(onSensorChangedListener);
            if (onSensorChangedListenerProxyFindListenerLocked == null) {
                return;
            }
            this.mListeners.remove(onSensorChangedListenerProxyFindListenerLocked);
            this.mManager.unregisterListener(onSensorChangedListenerProxyFindListenerLocked);
        }
    }

    @Override // android.support.car.hardware.CarSensorManager
    public void removeListener(android.support.car.hardware.CarSensorManager.OnSensorChangedListener onSensorChangedListener, int i) {
        this.mCarSensorsProxy.unregisterSensorListener(onSensorChangedListener, i);
        synchronized (this) {
            android.support.car.hardware.CarSensorManagerEmbedded.OnSensorChangedListenerProxy onSensorChangedListenerProxyFindListenerLocked = findListenerLocked(onSensorChangedListener);
            if (onSensorChangedListenerProxyFindListenerLocked == null) {
                return;
            }
            onSensorChangedListenerProxyFindListenerLocked.sensors.remove(java.lang.Integer.valueOf(i));
            if (onSensorChangedListenerProxyFindListenerLocked.sensors.isEmpty()) {
                this.mListeners.remove(onSensorChangedListenerProxyFindListenerLocked);
            }
            this.mManager.unregisterListener(onSensorChangedListenerProxyFindListenerLocked, i);
        }
    }
}
