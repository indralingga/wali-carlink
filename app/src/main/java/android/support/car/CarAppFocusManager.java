package android.support.car;

/* JADX INFO: loaded from: classes.dex */
public abstract class CarAppFocusManager implements android.support.car.CarManagerBase {
    public static final int APP_FOCUS_REQUEST_FAILED = 0;
    public static final int APP_FOCUS_REQUEST_SUCCEEDED = 1;
    public static final int APP_FOCUS_TYPE_MAX = 2;
    public static final int APP_FOCUS_TYPE_NAVIGATION = 1;
    public static final int APP_FOCUS_TYPE_VOICE_COMMAND = 2;

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface AppFocusRequestResult {
    }

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface AppFocusType {
    }

    public interface OnAppFocusChangedListener {
        void onAppFocusChanged(android.support.car.CarAppFocusManager carAppFocusManager, int i, boolean z);
    }

    public interface OnAppFocusOwnershipCallback {
        void onAppFocusOwnershipGranted(android.support.car.CarAppFocusManager carAppFocusManager, int i);

        void onAppFocusOwnershipLost(android.support.car.CarAppFocusManager carAppFocusManager, int i);
    }

    public abstract void abandonAppFocus(android.support.car.CarAppFocusManager.OnAppFocusOwnershipCallback onAppFocusOwnershipCallback);

    public abstract void abandonAppFocus(android.support.car.CarAppFocusManager.OnAppFocusOwnershipCallback onAppFocusOwnershipCallback, int i);

    public abstract void addFocusListener(android.support.car.CarAppFocusManager.OnAppFocusChangedListener onAppFocusChangedListener, int i) throws android.support.car.CarNotConnectedException;

    public abstract boolean isOwningFocus(int i, android.support.car.CarAppFocusManager.OnAppFocusOwnershipCallback onAppFocusOwnershipCallback) throws android.support.car.CarNotConnectedException;

    public abstract void removeFocusListener(android.support.car.CarAppFocusManager.OnAppFocusChangedListener onAppFocusChangedListener);

    public abstract void removeFocusListener(android.support.car.CarAppFocusManager.OnAppFocusChangedListener onAppFocusChangedListener, int i);

    public abstract int requestAppFocus(int i, android.support.car.CarAppFocusManager.OnAppFocusOwnershipCallback onAppFocusOwnershipCallback) throws java.lang.SecurityException, android.support.car.CarNotConnectedException;
}
