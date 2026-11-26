package androidx.car.app.notification;

/* JADX INFO: loaded from: classes.dex */
public class CarAppNotificationBroadcastReceiver extends android.content.BroadcastReceiver {
    private static final java.lang.String TAG = "CarApp.NBR";

    @Override // android.content.BroadcastReceiver
    public void onReceive(android.content.Context context, final android.content.Intent intent) {
        android.os.IBinder binder;
        android.content.ComponentName componentName = (android.content.ComponentName) intent.getParcelableExtra("androidx.car.app.notification.COMPONENT_EXTRA_KEY");
        intent.removeExtra("androidx.car.app.notification.COMPONENT_EXTRA_KEY");
        intent.setComponent(componentName);
        android.os.Bundle extras = intent.getExtras();
        if (extras != null) {
            binder = extras.getBinder(androidx.car.app.CarContext.EXTRA_START_CAR_APP_BINDER_KEY);
            extras.remove(androidx.car.app.CarContext.EXTRA_START_CAR_APP_BINDER_KEY);
        } else {
            binder = null;
        }
        if (binder == null) {
            android.util.Log.e(TAG, "Notification intent missing expected extra: " + intent);
        } else {
            final androidx.car.app.IStartCarApp iStartCarApp = (androidx.car.app.IStartCarApp) java.util.Objects.requireNonNull(androidx.car.app.IStartCarApp.Stub.asInterface(binder));
            androidx.car.app.utils.RemoteUtils.dispatchCallToHost("startCarApp from notification", new androidx.car.app.utils.RemoteUtils.RemoteCall() { // from class: androidx.car.app.notification.CarAppNotificationBroadcastReceiver$$ExternalSyntheticLambda0
                @Override // androidx.car.app.utils.RemoteUtils.RemoteCall
                public final java.lang.Object call() {
                    return androidx.car.app.notification.CarAppNotificationBroadcastReceiver.lambda$onReceive$0(iStartCarApp, intent);
                }
            });
        }
    }

    static /* synthetic */ java.lang.Object lambda$onReceive$0(androidx.car.app.IStartCarApp iStartCarApp, android.content.Intent intent) throws android.os.RemoteException {
        iStartCarApp.startCarApp(intent);
        return null;
    }
}
