package com.google.android.apps.auto.sdk.service;

/* JADX INFO: loaded from: classes2.dex */
public class CarServiceLoaderGms extends android.support.car.CarServiceLoader {
    private static final java.lang.String TAG = "CAR.SVC.LOADER.GMS";
    final com.google.android.apps.auto.sdk.service.CarServiceLoaderGms.a mApiConnectionCallback;
    private final com.google.android.gms.car.a mApiFactory;
    private com.google.android.gms.car.CarApi mCarApi;
    final com.google.android.apps.auto.sdk.service.CarServiceLoaderGms.b mCarApiCallback;
    private com.google.android.gms.car.CarApiConnection mCarApiConnection;
    private final com.google.android.apps.auto.sdk.service.a mUtil;

    final class a implements com.google.android.gms.car.CarApiConnection.ApiConnectionCallback {
        private a() {
        }

        /* synthetic */ a(com.google.android.apps.auto.sdk.service.CarServiceLoaderGms carServiceLoaderGms, byte b) {
            this();
        }

        private final void a() {
            synchronized (com.google.android.apps.auto.sdk.service.CarServiceLoaderGms.this) {
                com.google.android.apps.auto.sdk.service.CarServiceLoaderGms.this.tearDownCarApi();
            }
            com.google.android.apps.auto.sdk.service.CarServiceLoaderGms.this.getConnectionCallback().onDisconnected();
        }

        @Override // com.google.android.gms.car.CarApiConnection.ApiConnectionCallback
        public final void onConnected() {
            synchronized (com.google.android.apps.auto.sdk.service.CarServiceLoaderGms.this) {
                if (com.google.android.apps.auto.sdk.service.CarServiceLoaderGms.this.mCarApiConnection == null) {
                    return;
                }
                com.google.android.apps.auto.sdk.service.CarServiceLoaderGms.this.tearDownCarApi();
                com.google.android.apps.auto.sdk.service.CarServiceLoaderGms carServiceLoaderGms = com.google.android.apps.auto.sdk.service.CarServiceLoaderGms.this;
                carServiceLoaderGms.mCarApi = carServiceLoaderGms.mCarApiConnection.getCarApi();
                if (!com.google.android.apps.auto.sdk.service.CarServiceLoaderGms.this.mCarApi.isConnectedToCar()) {
                    com.google.android.apps.auto.sdk.service.CarServiceLoaderGms.this.getConnectionCallback().onDisconnected();
                }
                com.google.android.apps.auto.sdk.service.CarServiceLoaderGms.this.mCarApi.registerCarConnectionListener(com.google.android.apps.auto.sdk.service.CarServiceLoaderGms.this.mCarApiCallback);
            }
        }

        @Override // com.google.android.gms.car.CarApiConnection.ApiConnectionCallback
        public final void onConnectionFailed() {
            a();
        }

        @Override // com.google.android.gms.car.CarApiConnection.ApiConnectionCallback
        public final void onConnectionSuspended() {
            a();
        }
    }

    final class b implements com.google.android.gms.car.CarApi.CarConnectionCallback {
        private b() {
        }

        /* synthetic */ b(com.google.android.apps.auto.sdk.service.CarServiceLoaderGms carServiceLoaderGms, byte b) {
            this();
        }

        @Override // com.google.android.gms.car.CarApi.CarConnectionCallback
        public final void onConnected(int i) {
            com.google.android.apps.auto.sdk.service.CarServiceLoaderGms.this.getConnectionCallback().onConnected();
        }

        @Override // com.google.android.gms.car.CarApi.CarConnectionCallback
        public final void onDisconnected() {
            com.google.android.apps.auto.sdk.service.CarServiceLoaderGms.this.getConnectionCallback().onDisconnected();
        }
    }

    public CarServiceLoaderGms(android.content.Context context, android.support.car.CarServiceLoader.CarConnectionCallbackProxy carConnectionCallbackProxy, android.os.Handler handler) {
        super(context, carConnectionCallbackProxy, handler);
        byte b2 = 0;
        this.mApiConnectionCallback = new com.google.android.apps.auto.sdk.service.CarServiceLoaderGms.a(this, b2);
        this.mApiFactory = new com.google.android.gms.car.a();
        this.mCarApiCallback = new com.google.android.apps.auto.sdk.service.CarServiceLoaderGms.b(this, b2);
        this.mUtil = new com.google.android.apps.auto.sdk.service.a();
        try {
            com.google.android.gms.car.g.a(context);
        } catch (java.lang.Exception e) {
            throw new java.lang.IllegalArgumentException("A valid Android Auto package must be installed", e);
        }
    }

    private void createApiConnectionInstance() {
        synchronized (this) {
            tearDownCarApiConnection();
            try {
                this.mCarApiConnection = this.mApiFactory.a(getContext(), this.mApiConnectionCallback, getEventHandler().getLooper());
            } catch (java.lang.Exception e) {
                throw new java.lang.RuntimeException(e);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004a  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private java.lang.Object getCarManagerInternal(java.lang.String str) throws android.support.car.CarNotConnectedException {
        java.lang.Object objA;
        byte b2;
        java.lang.Object eVar;
        synchronized (this) {
            try {
                switch (str.hashCode()) {
                    case -1853877803:
                        if (!str.equals("car_navigation_service")) {
                            b2 = -1;
                        } else {
                            b2 = 4;
                        }
                        break;
                    case -1527548130:
                        if (!str.equals(com.google.android.apps.auto.sdk.service.CarVendorExtensionManagerLoader.VENDOR_EXTENSION_LOADER_SERVICE)) {
                            b2 = -1;
                        } else {
                            b2 = 5;
                        }
                        break;
                    case -905948230:
                        if (!str.equals(android.support.car.Car.SENSOR_SERVICE)) {
                            b2 = -1;
                        } else {
                            b2 = 2;
                        }
                        break;
                    case 3237038:
                        if (!str.equals(android.support.car.Car.INFO_SERVICE)) {
                            b2 = -1;
                        } else {
                            b2 = 0;
                        }
                        break;
                    case 93166550:
                        if (!str.equals(android.support.car.Car.AUDIO_SERVICE)) {
                            b2 = -1;
                        } else {
                            b2 = 1;
                        }
                        break;
                    case 1830376762:
                        if (!str.equals(android.support.car.Car.APP_FOCUS_SERVICE)) {
                            b2 = -1;
                        } else {
                            b2 = 3;
                        }
                        break;
                    default:
                        b2 = -1;
                        break;
                }
                if (b2 == 0) {
                    eVar = new com.google.android.apps.auto.sdk.service.a.e((com.google.android.gms.car.CarInfoManager) this.mCarApi.getCarManager(str));
                } else if (b2 == 1) {
                    eVar = new com.google.android.apps.auto.sdk.service.a.a.a((android.media.AudioManager) getContext().getSystemService(android.support.car.Car.AUDIO_SERVICE), (com.google.android.gms.car.CarAudioManager) this.mCarApi.getCarManager(str));
                } else if (b2 == 2) {
                    eVar = new com.google.android.apps.auto.sdk.service.a.f((com.google.android.gms.car.CarSensorManager) this.mCarApi.getCarManager(str));
                } else if (b2 == 3) {
                    eVar = new com.google.android.apps.auto.sdk.service.a.a((com.google.android.gms.car.CarMessageManager) this.mCarApi.getCarManager(str));
                } else if (b2 != 4) {
                    objA = b2 != 5 ? this.mUtil.a(this.mCarApi, str) : new com.google.android.apps.auto.sdk.service.CarVendorExtensionManagerLoader(this.mCarApi);
                } else {
                    eVar = new com.google.android.apps.auto.sdk.service.a.b.a((com.google.android.gms.car.CarNavigationStatusManager) this.mCarApi.getCarManager(str));
                }
                objA = eVar;
            } catch (com.google.android.gms.car.CarNotConnectedException e) {
                throw new android.support.car.CarNotConnectedException(e);
            } catch (com.google.android.gms.car.CarNotSupportedException unused) {
                objA = null;
            }
        }
        return objA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tearDownCarApi() {
        com.google.android.apps.auto.sdk.service.CarServiceLoaderGms.b bVar;
        synchronized (this) {
            com.google.android.gms.car.CarApi carApi = this.mCarApi;
            if (carApi != null && (bVar = this.mCarApiCallback) != null) {
                try {
                    carApi.unregisterCarConnectionListener(bVar);
                } catch (java.lang.IllegalArgumentException | java.lang.IllegalStateException e) {
                    android.util.Log.e(TAG, "Error unregistering a listener", e);
                }
            }
            this.mCarApi = null;
        }
    }

    private void tearDownCarApiConnection() {
        synchronized (this) {
            com.google.android.gms.car.CarApiConnection carApiConnection = this.mCarApiConnection;
            if (carApiConnection != null) {
                carApiConnection.disconnect();
            }
            this.mCarApiConnection = null;
        }
    }

    @Override // android.support.car.CarServiceLoader
    public void connect() {
        synchronized (this) {
            if (!isConnected()) {
                createApiConnectionInstance();
                this.mCarApiConnection.connect();
            }
        }
    }

    @Override // android.support.car.CarServiceLoader
    public void disconnect() {
        synchronized (this) {
            tearDownCarApi();
            tearDownCarApiConnection();
        }
    }

    @Override // android.support.car.CarServiceLoader
    public int getCarConnectionType() throws android.support.car.CarNotConnectedException {
        int i;
        synchronized (this) {
            if (!isConnected()) {
                throw new android.support.car.CarNotConnectedException();
            }
            try {
                int carConnectionType = this.mCarApi.getCarConnectionType();
                if (carConnectionType != 0) {
                    i = 1;
                    if (carConnectionType != 1) {
                        i = 2;
                        if (carConnectionType != 2) {
                            i = 3;
                            if (carConnectionType != 3) {
                                i = 4;
                                if (carConnectionType != 4) {
                                    i = -1;
                                }
                            }
                        }
                    }
                } else {
                    i = 0;
                }
            } catch (com.google.android.gms.car.CarNotConnectedException e) {
                throw new android.support.car.CarNotConnectedException(e);
            }
        }
        return i;
    }

    @Override // android.support.car.CarServiceLoader
    public java.lang.Object getCarManager(java.lang.String str) throws android.support.car.CarNotConnectedException {
        java.lang.Object carManagerInternal;
        synchronized (this) {
            if (!isConnected()) {
                throw new android.support.car.CarNotConnectedException();
            }
            try {
                carManagerInternal = getCarManagerInternal(str);
            } catch (android.support.car.CarNotConnectedException e) {
                throw new android.support.car.CarNotConnectedException(e);
            }
        }
        return carManagerInternal;
    }

    boolean isApiNull() {
        boolean z;
        synchronized (this) {
            z = this.mCarApi == null;
        }
        return z;
    }

    @Override // android.support.car.CarServiceLoader
    public boolean isConnected() {
        boolean z;
        synchronized (this) {
            com.google.android.gms.car.CarApi carApi = this.mCarApi;
            z = carApi != null && carApi.isConnectedToCar();
        }
        return z;
    }
}
