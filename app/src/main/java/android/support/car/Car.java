package android.support.car;

/* JADX INFO: loaded from: classes.dex */
public class Car {
    public static final java.lang.String APP_FOCUS_SERVICE = "app_focus";
    public static final java.lang.String AUDIO_SERVICE = "audio";
    public static final java.lang.String CAR_NAVIGATION_SERVICE = "car_navigation_service";
    private static final java.util.Map<java.lang.Class, java.lang.String> CLASS_TO_SERVICE_NAME;
    private static final java.util.Set<java.lang.Integer> CONNECTION_TYPES;
    public static final int CONNECTION_TYPE_ADB_EMULATOR = 4;
    public static final int CONNECTION_TYPE_EMBEDDED = 5;
    public static final int CONNECTION_TYPE_EMULATOR = 0;
    public static final int CONNECTION_TYPE_ON_DEVICE_EMULATOR = 3;
    public static final int CONNECTION_TYPE_UNKNOWN = -1;
    public static final int CONNECTION_TYPE_USB = 1;
    public static final int CONNECTION_TYPE_WIFI = 2;
    private static final java.lang.String FEATURE_AUTOMOTIVE = "android.hardware.type.automotive";
    public static final java.lang.String INFO_SERVICE = "info";
    public static final java.lang.String NAVIGATION_STATUS_SERVICE = "car_navigation_service";
    public static final java.lang.String PACKAGE_SERVICE = "package";
    public static final java.lang.String PERMISSION_CAR_CONTROL_AUDIO_VOLUME = "android.car.permission.CAR_CONTROL_AUDIO_VOLUME";
    public static final java.lang.String PERMISSION_CAR_NAVIGATION_MANAGER = "android.car.permission.PERMISSION_CAR_NAVIGATION_MANAGER";
    public static final java.lang.String PERMISSION_FUEL = "android.car.permission.CAR_FUEL";
    public static final java.lang.String PERMISSION_MILEAGE = "android.car.permission.CAR_MILEAGE";
    public static final java.lang.String PERMISSION_SPEED = "android.car.permission.CAR_SPEED";
    public static final java.lang.String PERMISSION_VEHICLE_DYNAMICS_STATE = "android.car.permission.VEHICLE_DYNAMICS_STATE";
    public static final java.lang.String PERMISSION_VENDOR_EXTENSION = "android.car.permission.CAR_VENDOR_EXTENSION";
    private static final java.lang.String PROJECTED_CAR_SERVICE_LOADER = "com.google.android.apps.auto.sdk.service.CarServiceLoaderGms";
    public static final java.lang.String SENSOR_SERVICE = "sensor";
    private static final int STATE_CONNECTED = 2;
    private static final int STATE_CONNECTING = 1;
    private static final int STATE_DISCONNECTED = 0;
    private static final java.lang.String TAG = "CAR.SUPPORT.LIB.CAR";
    private final android.support.car.CarConnectionCallback mCarConnectionCallback;
    private final android.support.car.CarServiceLoader.CarConnectionCallbackProxy mCarConnectionCallbackProxy;
    private final java.lang.Object mCarManagerLock;
    private final android.support.car.CarServiceLoader mCarServiceLoader;
    private int mConnectionState;
    private final android.content.Context mContext;
    private final android.os.Handler mEventHandler;
    private final java.util.HashMap<java.lang.String, android.support.car.CarManagerBase> mServiceMap;

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface ConnectionType {
    }

    static {
        java.util.HashMap map = new java.util.HashMap();
        map.put(android.support.car.hardware.CarSensorManager.class, SENSOR_SERVICE);
        map.put(android.support.car.CarInfoManager.class, INFO_SERVICE);
        map.put(android.support.car.CarAppFocusManager.class, APP_FOCUS_SERVICE);
        map.put(android.support.car.content.pm.CarPackageManager.class, PACKAGE_SERVICE);
        map.put(android.support.car.media.CarAudioManager.class, AUDIO_SERVICE);
        map.put(android.support.car.navigation.CarNavigationStatusManager.class, "car_navigation_service");
        CLASS_TO_SERVICE_NAME = java.util.Collections.unmodifiableMap(map);
        java.util.HashSet hashSet = new java.util.HashSet();
        CONNECTION_TYPES = hashSet;
        hashSet.add(4);
        hashSet.add(1);
        hashSet.add(2);
        hashSet.add(3);
        hashSet.add(4);
        hashSet.add(5);
    }

    private Car(android.content.Context context, android.support.car.CarConnectionCallback carConnectionCallback, android.os.Handler handler) {
        android.support.car.CarServiceLoader.CarConnectionCallbackProxy carConnectionCallbackProxy = new android.support.car.CarServiceLoader.CarConnectionCallbackProxy() { // from class: android.support.car.Car.1
            @Override // android.support.car.CarServiceLoader.CarConnectionCallbackProxy
            public void onConnected() {
                synchronized (android.support.car.Car.this) {
                    android.support.car.Car.this.mConnectionState = 2;
                }
                android.support.car.Car.this.mCarConnectionCallback.onConnected(android.support.car.Car.this);
            }

            @Override // android.support.car.CarServiceLoader.CarConnectionCallbackProxy
            public void onDisconnected() {
                synchronized (android.support.car.Car.this) {
                    if (android.support.car.Car.this.mConnectionState == 0) {
                        return;
                    }
                    android.support.car.Car.this.tearDownCarManagers();
                    android.support.car.Car.this.mConnectionState = 0;
                    android.support.car.Car.this.mCarConnectionCallback.onDisconnected(android.support.car.Car.this);
                }
            }
        };
        this.mCarConnectionCallbackProxy = carConnectionCallbackProxy;
        this.mCarManagerLock = new java.lang.Object();
        this.mServiceMap = new java.util.HashMap<>();
        this.mContext = context;
        this.mCarConnectionCallback = carConnectionCallback;
        handler = handler == null ? new android.os.Handler(android.os.Looper.getMainLooper()) : handler;
        this.mEventHandler = handler;
        if (context.getPackageManager().hasSystemFeature(FEATURE_AUTOMOTIVE)) {
            this.mCarServiceLoader = new android.support.car.CarServiceLoaderEmbedded(context, carConnectionCallbackProxy, handler);
        } else {
            this.mCarServiceLoader = loadCarServiceLoader(PROJECTED_CAR_SERVICE_LOADER, context, carConnectionCallbackProxy, handler);
        }
    }

    public Car(android.support.car.CarServiceLoader carServiceLoader) throws android.support.car.CarNotConnectedException {
        this.mCarConnectionCallbackProxy = new android.support.car.CarServiceLoader.CarConnectionCallbackProxy() { // from class: android.support.car.Car.1
            @Override // android.support.car.CarServiceLoader.CarConnectionCallbackProxy
            public void onConnected() {
                synchronized (android.support.car.Car.this) {
                    android.support.car.Car.this.mConnectionState = 2;
                }
                android.support.car.Car.this.mCarConnectionCallback.onConnected(android.support.car.Car.this);
            }

            @Override // android.support.car.CarServiceLoader.CarConnectionCallbackProxy
            public void onDisconnected() {
                synchronized (android.support.car.Car.this) {
                    if (android.support.car.Car.this.mConnectionState == 0) {
                        return;
                    }
                    android.support.car.Car.this.tearDownCarManagers();
                    android.support.car.Car.this.mConnectionState = 0;
                    android.support.car.Car.this.mCarConnectionCallback.onDisconnected(android.support.car.Car.this);
                }
            }
        };
        this.mCarManagerLock = new java.lang.Object();
        this.mServiceMap = new java.util.HashMap<>();
        if (!carServiceLoader.isConnected()) {
            throw new android.support.car.CarNotConnectedException();
        }
        this.mCarServiceLoader = carServiceLoader;
        this.mEventHandler = carServiceLoader.getEventHandler();
        this.mContext = carServiceLoader.getContext();
        this.mConnectionState = 2;
        this.mCarConnectionCallback = null;
    }

    public static android.support.car.Car createCar(android.content.Context context, android.support.car.CarConnectionCallback carConnectionCallback) {
        return createCar(context, carConnectionCallback, null);
    }

    public static android.support.car.Car createCar(android.content.Context context, android.support.car.CarConnectionCallback carConnectionCallback, android.os.Handler handler) {
        try {
            return new android.support.car.Car(context, carConnectionCallback, handler);
        } catch (java.lang.IllegalArgumentException e) {
            android.util.Log.w(TAG, "Car failed to be created", e);
            return null;
        }
    }

    private android.support.car.CarServiceLoader loadCarServiceLoader(java.lang.String str, android.content.Context context, android.support.car.CarServiceLoader.CarConnectionCallbackProxy carConnectionCallbackProxy, android.os.Handler handler) throws java.lang.IllegalArgumentException {
        try {
            java.lang.Class<? extends U> clsAsSubclass = java.lang.Class.forName(str).asSubclass(android.support.car.CarServiceLoader.class);
            try {
                try {
                    return (android.support.car.CarServiceLoader) clsAsSubclass.getDeclaredConstructor(android.content.Context.class, android.support.car.CarServiceLoader.CarConnectionCallbackProxy.class, android.os.Handler.class).newInstance(context, carConnectionCallbackProxy, handler);
                } catch (java.lang.IllegalAccessException | java.lang.IllegalArgumentException | java.lang.InstantiationException | java.lang.reflect.InvocationTargetException e) {
                    throw new java.lang.IllegalArgumentException("Cannot construct CarServiceLoader, constructor failed for " + clsAsSubclass.getName(), e);
                }
            } catch (java.lang.NoSuchMethodException e2) {
                throw new java.lang.IllegalArgumentException("Cannot construct CarServiceLoader, no constructor: " + str, e2);
            }
        } catch (java.lang.ClassNotFoundException e3) {
            throw new java.lang.IllegalArgumentException("Cannot find CarServiceLoader implementation:" + str, e3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tearDownCarManagers() {
        synchronized (this.mCarManagerLock) {
            java.util.Iterator<android.support.car.CarManagerBase> it = this.mServiceMap.values().iterator();
            while (it.hasNext()) {
                it.next().onCarDisconnected();
            }
            this.mServiceMap.clear();
        }
    }

    public void connect() throws java.lang.IllegalStateException {
        synchronized (this) {
            if (this.mConnectionState != 0) {
                throw new java.lang.IllegalStateException("already connected or connecting");
            }
            this.mConnectionState = 1;
            this.mCarServiceLoader.connect();
        }
    }

    public void disconnect() {
        synchronized (this) {
            tearDownCarManagers();
            this.mConnectionState = 0;
            this.mCarServiceLoader.disconnect();
        }
    }

    public int getCarConnectionType() throws android.support.car.CarNotConnectedException {
        int carConnectionType = this.mCarServiceLoader.getCarConnectionType();
        if (CONNECTION_TYPES.contains(java.lang.Integer.valueOf(carConnectionType))) {
            return carConnectionType;
        }
        return -1;
    }

    public <T> T getCarManager(java.lang.Class<T> cls) throws android.support.car.CarNotConnectedException {
        java.lang.String str = CLASS_TO_SERVICE_NAME.get(cls);
        if (str == null) {
            return null;
        }
        return (T) getCarManager(str);
    }

    public java.lang.Object getCarManager(java.lang.String str) throws android.support.car.CarNotConnectedException {
        java.lang.Object carManager;
        synchronized (this.mCarManagerLock) {
            carManager = this.mServiceMap.get(str);
            if (carManager == null) {
                carManager = this.mCarServiceLoader.getCarManager(str);
            }
            if (carManager != null && (carManager instanceof android.support.car.CarManagerBase)) {
                this.mServiceMap.put(str, (android.support.car.CarManagerBase) carManager);
            }
        }
        return carManager;
    }

    public boolean isConnected() {
        boolean z;
        synchronized (this) {
            z = this.mConnectionState == 2;
        }
        return z;
    }

    public boolean isConnecting() {
        boolean z;
        synchronized (this) {
            z = true;
            if (this.mConnectionState != 1) {
                z = false;
            }
        }
        return z;
    }
}
