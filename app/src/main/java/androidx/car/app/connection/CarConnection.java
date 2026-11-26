package androidx.car.app.connection;

/* JADX INFO: loaded from: classes.dex */
public final class CarConnection {
    public static final java.lang.String ACTION_CAR_CONNECTION_UPDATED = "androidx.car.app.connection.action.CAR_CONNECTION_UPDATED";
    public static final java.lang.String CAR_CONNECTION_STATE = "CarConnectionState";
    public static final int CONNECTION_TYPE_NATIVE = 1;
    public static final int CONNECTION_TYPE_NOT_CONNECTED = 0;
    public static final int CONNECTION_TYPE_PROJECTION = 2;
    private final androidx.lifecycle.LiveData<java.lang.Integer> mConnectionTypeLiveData;

    @java.lang.annotation.Target({java.lang.annotation.ElementType.TYPE_USE})
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface ConnectionType {
    }

    public androidx.lifecycle.LiveData<java.lang.Integer> getType() {
        return this.mConnectionTypeLiveData;
    }

    public CarConnection(android.content.Context context) {
        androidx.lifecycle.LiveData<java.lang.Integer> carConnectionTypeLiveData;
        java.util.Objects.requireNonNull(context);
        if (androidx.car.app.utils.CommonUtils.isAutomotiveOS(context)) {
            carConnectionTypeLiveData = new androidx.car.app.connection.AutomotiveCarConnectionTypeLiveData();
        } else {
            carConnectionTypeLiveData = new androidx.car.app.connection.CarConnectionTypeLiveData(context);
        }
        this.mConnectionTypeLiveData = carConnectionTypeLiveData;
    }
}
