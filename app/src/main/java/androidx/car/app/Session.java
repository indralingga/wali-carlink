package androidx.car.app;

/* JADX INFO: loaded from: classes.dex */
public abstract class Session implements androidx.lifecycle.LifecycleOwner {
    private androidx.car.app.CarContext mCarContext;
    private final androidx.lifecycle.LifecycleObserver mLifecycleObserver;
    private androidx.lifecycle.LifecycleRegistry mRegistry;
    final androidx.lifecycle.LifecycleRegistry mRegistryPublic;

    @Override // androidx.lifecycle.LifecycleOwner
    public androidx.lifecycle.Lifecycle getLifecycle() {
        return this.mRegistryPublic;
    }

    androidx.lifecycle.Lifecycle getLifecycleInternal() {
        return this.mRegistry;
    }

    public void onCarConfigurationChanged(android.content.res.Configuration configuration) {
    }

    public abstract androidx.car.app.Screen onCreateScreen(android.content.Intent intent);

    public void onNewIntent(android.content.Intent intent) {
    }

    public void setCarContextInternal(androidx.car.app.CarContext carContext) {
        this.mCarContext = carContext;
    }

    public Session() {
        androidx.car.app.Session.LifecycleObserverImpl lifecycleObserverImpl = new androidx.car.app.Session.LifecycleObserverImpl();
        this.mLifecycleObserver = lifecycleObserverImpl;
        this.mRegistry = new androidx.lifecycle.LifecycleRegistry(this);
        this.mRegistryPublic = new androidx.lifecycle.LifecycleRegistry(this);
        this.mRegistry.addObserver(lifecycleObserverImpl);
        this.mCarContext = androidx.car.app.CarContext.create(this.mRegistry);
    }

    void handleLifecycleEvent(androidx.lifecycle.Lifecycle.Event event) {
        this.mRegistry.handleLifecycleEvent(event);
    }

    public void setLifecycleRegistryInternal(androidx.lifecycle.LifecycleRegistry lifecycleRegistry) {
        this.mRegistry = lifecycleRegistry;
        lifecycleRegistry.addObserver(this.mLifecycleObserver);
    }

    public final androidx.car.app.CarContext getCarContext() {
        return (androidx.car.app.CarContext) java.util.Objects.requireNonNull(this.mCarContext);
    }

    void configure(android.content.Context context, androidx.car.app.HandshakeInfo handshakeInfo, androidx.car.app.HostInfo hostInfo, androidx.car.app.ICarHost iCarHost, android.content.res.Configuration configuration) {
        this.mCarContext.updateHandshakeInfo(handshakeInfo);
        this.mCarContext.updateHostInfo(hostInfo);
        this.mCarContext.attachBaseContext(context, configuration);
        this.mCarContext.setCarHost(iCarHost);
    }

    void onCarConfigurationChangedInternal(android.content.res.Configuration configuration) {
        this.mCarContext.onCarConfigurationChanged(configuration);
        onCarConfigurationChanged(this.mCarContext.getResources().getConfiguration());
    }

    class LifecycleObserverImpl implements androidx.lifecycle.DefaultLifecycleObserver {
        LifecycleObserverImpl() {
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public void onCreate(androidx.lifecycle.LifecycleOwner lifecycleOwner) {
            androidx.car.app.Session.this.mRegistryPublic.handleLifecycleEvent(androidx.lifecycle.Lifecycle.Event.ON_CREATE);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public void onStart(androidx.lifecycle.LifecycleOwner lifecycleOwner) {
            androidx.car.app.Session.this.mRegistryPublic.handleLifecycleEvent(androidx.lifecycle.Lifecycle.Event.ON_START);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public void onResume(androidx.lifecycle.LifecycleOwner lifecycleOwner) {
            androidx.car.app.Session.this.mRegistryPublic.handleLifecycleEvent(androidx.lifecycle.Lifecycle.Event.ON_RESUME);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public void onPause(androidx.lifecycle.LifecycleOwner lifecycleOwner) {
            androidx.car.app.Session.this.mRegistryPublic.handleLifecycleEvent(androidx.lifecycle.Lifecycle.Event.ON_PAUSE);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public void onStop(androidx.lifecycle.LifecycleOwner lifecycleOwner) {
            androidx.car.app.Session.this.mRegistryPublic.handleLifecycleEvent(androidx.lifecycle.Lifecycle.Event.ON_STOP);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public void onDestroy(androidx.lifecycle.LifecycleOwner lifecycleOwner) {
            androidx.car.app.Session.this.mRegistryPublic.handleLifecycleEvent(androidx.lifecycle.Lifecycle.Event.ON_DESTROY);
            lifecycleOwner.getLifecycle().removeObserver(this);
        }
    }
}
