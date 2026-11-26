package android.support.car;

/* JADX INFO: loaded from: classes.dex */
public class CarAppFocusManagerEmbedded extends android.support.car.CarAppFocusManager {
    private final android.car.CarAppFocusManager mManager;
    private final java.util.Map<android.support.car.CarAppFocusManager.OnAppFocusChangedListener, android.support.car.CarAppFocusManagerEmbedded.OnAppFocusChangedListenerProxy> mChangeListeners = new java.util.HashMap();
    private final java.util.Map<android.support.car.CarAppFocusManager.OnAppFocusOwnershipCallback, android.support.car.CarAppFocusManagerEmbedded.OnAppFocusOwnershipCallbackProxy> mOwnershipCallbacks = new java.util.HashMap();

    private static class OnAppFocusChangedListenerProxy implements android.car.CarAppFocusManager.OnAppFocusChangedListener {
        private final android.support.car.CarAppFocusManager.OnAppFocusChangedListener mListener;
        private final android.support.car.CarAppFocusManager mManager;

        OnAppFocusChangedListenerProxy(android.support.car.CarAppFocusManager carAppFocusManager, android.support.car.CarAppFocusManager.OnAppFocusChangedListener onAppFocusChangedListener) {
            this.mManager = carAppFocusManager;
            this.mListener = onAppFocusChangedListener;
        }

        @Override // android.car.CarAppFocusManager.OnAppFocusChangedListener
        public void onAppFocusChanged(int i, boolean z) {
            this.mListener.onAppFocusChanged(this.mManager, i, z);
        }
    }

    private static class OnAppFocusOwnershipCallbackProxy implements android.car.CarAppFocusManager.OnAppFocusOwnershipCallback {
        private final android.support.car.CarAppFocusManager.OnAppFocusOwnershipCallback mListener;
        private final android.support.car.CarAppFocusManager mManager;

        OnAppFocusOwnershipCallbackProxy(android.support.car.CarAppFocusManager carAppFocusManager, android.support.car.CarAppFocusManager.OnAppFocusOwnershipCallback onAppFocusOwnershipCallback) {
            this.mListener = onAppFocusOwnershipCallback;
            this.mManager = carAppFocusManager;
        }

        @Override // android.car.CarAppFocusManager.OnAppFocusOwnershipCallback
        public void onAppFocusOwnershipGranted(int i) {
            this.mListener.onAppFocusOwnershipGranted(this.mManager, i);
        }

        @Override // android.car.CarAppFocusManager.OnAppFocusOwnershipCallback
        public void onAppFocusOwnershipLost(int i) {
            this.mListener.onAppFocusOwnershipLost(this.mManager, i);
        }
    }

    CarAppFocusManagerEmbedded(java.lang.Object obj) {
        this.mManager = (android.car.CarAppFocusManager) obj;
    }

    @Override // android.support.car.CarAppFocusManager
    public void abandonAppFocus(android.support.car.CarAppFocusManager.OnAppFocusOwnershipCallback onAppFocusOwnershipCallback) {
        if (onAppFocusOwnershipCallback == null) {
            throw new java.lang.IllegalArgumentException("null listener");
        }
        synchronized (this) {
            android.support.car.CarAppFocusManagerEmbedded.OnAppFocusOwnershipCallbackProxy onAppFocusOwnershipCallbackProxy = this.mOwnershipCallbacks.get(onAppFocusOwnershipCallback);
            if (onAppFocusOwnershipCallbackProxy == null) {
                return;
            }
            this.mManager.abandonAppFocus(onAppFocusOwnershipCallbackProxy);
        }
    }

    @Override // android.support.car.CarAppFocusManager
    public void abandonAppFocus(android.support.car.CarAppFocusManager.OnAppFocusOwnershipCallback onAppFocusOwnershipCallback, int i) {
        if (onAppFocusOwnershipCallback == null) {
            throw new java.lang.IllegalArgumentException("null listener");
        }
        synchronized (this) {
            android.support.car.CarAppFocusManagerEmbedded.OnAppFocusOwnershipCallbackProxy onAppFocusOwnershipCallbackProxy = this.mOwnershipCallbacks.get(onAppFocusOwnershipCallback);
            if (onAppFocusOwnershipCallbackProxy == null) {
                return;
            }
            this.mManager.abandonAppFocus(onAppFocusOwnershipCallbackProxy, i);
        }
    }

    @Override // android.support.car.CarAppFocusManager
    public void addFocusListener(android.support.car.CarAppFocusManager.OnAppFocusChangedListener onAppFocusChangedListener, int i) throws android.support.car.CarNotConnectedException {
        android.support.car.CarAppFocusManagerEmbedded.OnAppFocusChangedListenerProxy onAppFocusChangedListenerProxy;
        if (onAppFocusChangedListener == null) {
            throw new java.lang.IllegalArgumentException("null listener");
        }
        synchronized (this) {
            onAppFocusChangedListenerProxy = this.mChangeListeners.get(onAppFocusChangedListener);
            if (onAppFocusChangedListenerProxy == null) {
                onAppFocusChangedListenerProxy = new android.support.car.CarAppFocusManagerEmbedded.OnAppFocusChangedListenerProxy(this, onAppFocusChangedListener);
                this.mChangeListeners.put(onAppFocusChangedListener, onAppFocusChangedListenerProxy);
            }
        }
        try {
            this.mManager.addFocusListener(onAppFocusChangedListenerProxy, i);
        } catch (android.car.CarNotConnectedException e) {
            throw new android.support.car.CarNotConnectedException(e);
        }
    }

    @Override // android.support.car.CarAppFocusManager
    public boolean isOwningFocus(int i, android.support.car.CarAppFocusManager.OnAppFocusOwnershipCallback onAppFocusOwnershipCallback) throws android.support.car.CarNotConnectedException {
        synchronized (this) {
            android.support.car.CarAppFocusManagerEmbedded.OnAppFocusOwnershipCallbackProxy onAppFocusOwnershipCallbackProxy = this.mOwnershipCallbacks.get(onAppFocusOwnershipCallback);
            if (onAppFocusOwnershipCallbackProxy == null) {
                return false;
            }
            try {
                return this.mManager.isOwningFocus(onAppFocusOwnershipCallbackProxy, i);
            } catch (android.car.CarNotConnectedException e) {
                throw new android.support.car.CarNotConnectedException(e);
            }
        }
    }

    @Override // android.support.car.CarManagerBase
    public void onCarDisconnected() {
    }

    @Override // android.support.car.CarAppFocusManager
    public void removeFocusListener(android.support.car.CarAppFocusManager.OnAppFocusChangedListener onAppFocusChangedListener) {
        synchronized (this) {
            android.support.car.CarAppFocusManagerEmbedded.OnAppFocusChangedListenerProxy onAppFocusChangedListenerProxyRemove = this.mChangeListeners.remove(onAppFocusChangedListener);
            if (onAppFocusChangedListenerProxyRemove == null) {
                return;
            }
            this.mManager.removeFocusListener(onAppFocusChangedListenerProxyRemove);
        }
    }

    @Override // android.support.car.CarAppFocusManager
    public void removeFocusListener(android.support.car.CarAppFocusManager.OnAppFocusChangedListener onAppFocusChangedListener, int i) {
        synchronized (this) {
            android.support.car.CarAppFocusManagerEmbedded.OnAppFocusChangedListenerProxy onAppFocusChangedListenerProxy = this.mChangeListeners.get(onAppFocusChangedListener);
            if (onAppFocusChangedListenerProxy == null) {
                return;
            }
            this.mManager.removeFocusListener(onAppFocusChangedListenerProxy, i);
        }
    }

    @Override // android.support.car.CarAppFocusManager
    public int requestAppFocus(int i, android.support.car.CarAppFocusManager.OnAppFocusOwnershipCallback onAppFocusOwnershipCallback) throws java.lang.IllegalStateException, java.lang.SecurityException, android.support.car.CarNotConnectedException {
        android.support.car.CarAppFocusManagerEmbedded.OnAppFocusOwnershipCallbackProxy onAppFocusOwnershipCallbackProxy;
        if (onAppFocusOwnershipCallback == null) {
            throw new java.lang.IllegalArgumentException("null listener");
        }
        synchronized (this) {
            onAppFocusOwnershipCallbackProxy = this.mOwnershipCallbacks.get(onAppFocusOwnershipCallback);
            if (onAppFocusOwnershipCallbackProxy == null) {
                onAppFocusOwnershipCallbackProxy = new android.support.car.CarAppFocusManagerEmbedded.OnAppFocusOwnershipCallbackProxy(this, onAppFocusOwnershipCallback);
                this.mOwnershipCallbacks.put(onAppFocusOwnershipCallback, onAppFocusOwnershipCallbackProxy);
            }
        }
        try {
            return this.mManager.requestAppFocus(i, onAppFocusOwnershipCallbackProxy);
        } catch (android.car.CarNotConnectedException e) {
            throw new android.support.car.CarNotConnectedException(e);
        }
    }
}
