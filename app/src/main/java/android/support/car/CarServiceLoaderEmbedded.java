package android.support.car;

/* JADX INFO: loaded from: classes.dex */
public class CarServiceLoaderEmbedded extends android.support.car.CarServiceLoader {
    private final android.car.Car mEmbeddedCar;
    private final android.content.ServiceConnection mServiceConnection;

    CarServiceLoaderEmbedded(android.content.Context context, android.support.car.CarServiceLoader.CarConnectionCallbackProxy carConnectionCallbackProxy, android.os.Handler handler) {
        super(context, carConnectionCallbackProxy, handler);
        android.content.ServiceConnection serviceConnection = new android.content.ServiceConnection() { // from class: android.support.car.CarServiceLoaderEmbedded.1
            @Override // android.content.ServiceConnection
            public void onServiceConnected(android.content.ComponentName componentName, android.os.IBinder iBinder) {
                android.support.car.CarServiceLoaderEmbedded.this.getConnectionCallback().onConnected();
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(android.content.ComponentName componentName) {
                android.support.car.CarServiceLoaderEmbedded.this.getConnectionCallback().onDisconnected();
            }
        };
        this.mServiceConnection = serviceConnection;
        this.mEmbeddedCar = android.car.Car.createCar(context, serviceConnection, handler);
    }

    @Override // android.support.car.CarServiceLoader
    public void connect() throws java.lang.IllegalStateException {
        this.mEmbeddedCar.connect();
    }

    @Override // android.support.car.CarServiceLoader
    public void disconnect() {
        this.mEmbeddedCar.disconnect();
    }

    @Override // android.support.car.CarServiceLoader
    public int getCarConnectionType() throws android.support.car.CarNotConnectedException {
        return this.mEmbeddedCar.getCarConnectionType();
    }

    @Override // android.support.car.CarServiceLoader
    public java.lang.Object getCarManager(java.lang.String str) throws android.support.car.CarNotConnectedException {
        try {
            java.lang.Object carManager = this.mEmbeddedCar.getCarManager(str);
            if (carManager == null) {
                return null;
            }
            str.hashCode();
            switch (str) {
                case "car_navigation_service":
                    return new android.support.car.navigation.CarNavigationStatusManagerEmbedded(carManager);
                case "sensor":
                    return new android.support.car.hardware.CarSensorManagerEmbedded(carManager, getContext());
                case "package":
                    return new android.support.car.content.pm.CarPackageManagerEmbedded(carManager);
                case "info":
                    return new android.support.car.CarInfoManagerEmbedded(carManager);
                case "audio":
                    return new android.support.car.media.CarAudioManagerEmbedded(carManager);
                case "app_focus":
                    return new android.support.car.CarAppFocusManagerEmbedded(carManager);
                default:
                    return carManager;
            }
        } catch (android.car.CarNotConnectedException e) {
            throw new android.support.car.CarNotConnectedException(e);
        }
    }

    @Override // android.support.car.CarServiceLoader
    public boolean isConnected() {
        return this.mEmbeddedCar.isConnected();
    }
}
