package android.support.car;

/* JADX INFO: loaded from: classes.dex */
public abstract class CarServiceLoader {
    private final android.support.car.CarServiceLoader.CarConnectionCallbackProxy mCallback;
    private final android.content.Context mContext;
    private final android.os.Handler mEventHandler;

    public static abstract class CarConnectionCallbackProxy {
        public abstract void onConnected();

        public abstract void onDisconnected();
    }

    public CarServiceLoader(android.content.Context context, android.support.car.CarServiceLoader.CarConnectionCallbackProxy carConnectionCallbackProxy, android.os.Handler handler) {
        this.mContext = context;
        this.mCallback = carConnectionCallbackProxy;
        this.mEventHandler = handler;
    }

    public abstract void connect() throws java.lang.IllegalStateException;

    public abstract void disconnect();

    public abstract int getCarConnectionType() throws android.support.car.CarNotConnectedException;

    public abstract java.lang.Object getCarManager(java.lang.String str) throws android.support.car.CarNotConnectedException;

    protected android.support.car.CarServiceLoader.CarConnectionCallbackProxy getConnectionCallback() {
        return this.mCallback;
    }

    protected android.content.Context getContext() {
        return this.mContext;
    }

    protected android.os.Handler getEventHandler() {
        return this.mEventHandler;
    }

    public abstract boolean isConnected();
}
