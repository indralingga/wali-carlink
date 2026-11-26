package androidx.car.app;

/* JADX INFO: loaded from: classes.dex */
public class ScreenManager implements androidx.car.app.managers.Manager {
    private final androidx.lifecycle.Lifecycle mAppLifecycle;
    private final androidx.car.app.CarContext mCarContext;
    private final java.util.Deque<androidx.car.app.Screen> mScreenStack = new java.util.ArrayDeque();

    protected java.util.Deque<androidx.car.app.Screen> getScreenStackInternal() {
        return this.mScreenStack;
    }

    public androidx.car.app.Screen getTop() {
        androidx.car.app.utils.ThreadUtils.checkMainThread();
        return (androidx.car.app.Screen) java.util.Objects.requireNonNull(this.mScreenStack.peek());
    }

    public void push(androidx.car.app.Screen screen) {
        androidx.car.app.utils.ThreadUtils.checkMainThread();
        if (this.mAppLifecycle.getState().equals(androidx.lifecycle.Lifecycle.State.DESTROYED)) {
            if (android.util.Log.isLoggable(androidx.car.app.utils.LogTags.TAG, 3)) {
                android.util.Log.d(androidx.car.app.utils.LogTags.TAG, "Pushing screens after the DESTROYED state is a no-op");
                return;
            }
            return;
        }
        pushInternal((androidx.car.app.Screen) java.util.Objects.requireNonNull(screen));
    }

    public void pushForResult(androidx.car.app.Screen screen, androidx.car.app.OnScreenResultListener onScreenResultListener) {
        androidx.car.app.utils.ThreadUtils.checkMainThread();
        if (this.mAppLifecycle.getState().equals(androidx.lifecycle.Lifecycle.State.DESTROYED)) {
            if (android.util.Log.isLoggable(androidx.car.app.utils.LogTags.TAG, 3)) {
                android.util.Log.d(androidx.car.app.utils.LogTags.TAG, "Pushing screens after the DESTROYED state is a no-op");
            }
        } else {
            ((androidx.car.app.Screen) java.util.Objects.requireNonNull(screen)).setOnScreenResultListener((androidx.car.app.OnScreenResultListener) java.util.Objects.requireNonNull(onScreenResultListener));
            pushInternal(screen);
        }
    }

    public void pop() {
        androidx.car.app.utils.ThreadUtils.checkMainThread();
        if (this.mAppLifecycle.getState().equals(androidx.lifecycle.Lifecycle.State.DESTROYED)) {
            if (android.util.Log.isLoggable(androidx.car.app.utils.LogTags.TAG, 3)) {
                android.util.Log.d(androidx.car.app.utils.LogTags.TAG, "Popping screens after the DESTROYED state is a no-op");
            }
        } else if (this.mScreenStack.size() > 1) {
            popInternal(java.util.Collections.singletonList(this.mScreenStack.pop()));
        }
    }

    public void popTo(java.lang.String str) {
        androidx.car.app.utils.ThreadUtils.checkMainThread();
        java.util.Objects.requireNonNull(str);
        if (this.mAppLifecycle.getState().equals(androidx.lifecycle.Lifecycle.State.DESTROYED)) {
            if (android.util.Log.isLoggable(androidx.car.app.utils.LogTags.TAG, 3)) {
                android.util.Log.d(androidx.car.app.utils.LogTags.TAG, "Popping screens after the DESTROYED state is a no-op");
                return;
            }
            return;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        while (this.mScreenStack.size() > 1 && !foundMarker(str)) {
            arrayList.add(this.mScreenStack.pop());
        }
        if (arrayList.isEmpty()) {
            return;
        }
        popInternal(arrayList);
    }

    public void popToRoot() {
        androidx.car.app.utils.ThreadUtils.checkMainThread();
        if (this.mAppLifecycle.getState().equals(androidx.lifecycle.Lifecycle.State.DESTROYED)) {
            if (android.util.Log.isLoggable(androidx.car.app.utils.LogTags.TAG, 3)) {
                android.util.Log.d(androidx.car.app.utils.LogTags.TAG, "Popping screens after the DESTROYED state is a no-op");
            }
        } else {
            if (this.mScreenStack.size() <= 1) {
                return;
            }
            java.util.ArrayList arrayList = new java.util.ArrayList();
            while (this.mScreenStack.size() > 1) {
                arrayList.add(this.mScreenStack.pop());
            }
            popInternal(arrayList);
        }
    }

    public void remove(androidx.car.app.Screen screen) {
        androidx.car.app.utils.ThreadUtils.checkMainThread();
        java.util.Objects.requireNonNull(screen);
        if (this.mAppLifecycle.getState().equals(androidx.lifecycle.Lifecycle.State.DESTROYED)) {
            if (android.util.Log.isLoggable(androidx.car.app.utils.LogTags.TAG, 3)) {
                android.util.Log.d(androidx.car.app.utils.LogTags.TAG, "Popping screens after the DESTROYED state is a no-op");
            }
        } else {
            if (this.mScreenStack.size() <= 1) {
                return;
            }
            if (screen.equals(getTop())) {
                this.mScreenStack.pop();
                popInternal(java.util.Collections.singletonList(screen));
            } else if (this.mScreenStack.remove(screen)) {
                screen.dispatchLifecycleEvent(androidx.lifecycle.Lifecycle.Event.ON_DESTROY);
            }
        }
    }

    public int getStackSize() {
        return this.mScreenStack.size();
    }

    static androidx.car.app.ScreenManager create(androidx.car.app.CarContext carContext, androidx.lifecycle.Lifecycle lifecycle) {
        return new androidx.car.app.ScreenManager(carContext, lifecycle);
    }

    androidx.car.app.model.TemplateWrapper getTopTemplate() {
        androidx.car.app.utils.ThreadUtils.checkMainThread();
        androidx.car.app.Screen top = getTop();
        if (android.util.Log.isLoggable(androidx.car.app.utils.LogTags.TAG, 3)) {
            android.util.Log.d(androidx.car.app.utils.LogTags.TAG, "Requesting template from Screen " + top);
        }
        androidx.car.app.model.TemplateWrapper templateWrapper = top.getTemplateWrapper();
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.Iterator<androidx.car.app.Screen> it = this.mScreenStack.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getLastTemplateInfo());
        }
        templateWrapper.setTemplateInfosForScreenStack(arrayList);
        return templateWrapper;
    }

    void destroyAndClearScreenStack() {
        java.util.Iterator it = new java.util.ArrayDeque(this.mScreenStack).iterator();
        while (it.hasNext()) {
            stop((androidx.car.app.Screen) it.next(), true);
        }
        this.mScreenStack.clear();
    }

    public java.util.Collection<androidx.car.app.Screen> getScreenStack() {
        return new java.util.ArrayList(this.mScreenStack);
    }

    private boolean foundMarker(java.lang.String str) {
        return str.equals(getTop().getMarker());
    }

    private void pushInternal(androidx.car.app.Screen screen) {
        if (android.util.Log.isLoggable(androidx.car.app.utils.LogTags.TAG, 3)) {
            android.util.Log.d(androidx.car.app.utils.LogTags.TAG, "Pushing screen " + screen + " to the top of the screen stack");
        }
        if (this.mScreenStack.contains(screen)) {
            moveToTop(screen);
            return;
        }
        androidx.car.app.Screen screenPeek = this.mScreenStack.peek();
        pushAndStart(screen, true);
        if (this.mScreenStack.contains(screen)) {
            if (screenPeek != null) {
                stop(screenPeek, false);
            }
            if (this.mAppLifecycle.getState().isAtLeast(androidx.lifecycle.Lifecycle.State.RESUMED)) {
                screen.dispatchLifecycleEvent(androidx.lifecycle.Lifecycle.Event.ON_RESUME);
            }
        }
    }

    private void popInternal(java.util.List<androidx.car.app.Screen> list) {
        androidx.car.app.Screen top = getTop();
        top.setUseLastTemplateId(true);
        ((androidx.car.app.AppManager) this.mCarContext.getCarService(androidx.car.app.AppManager.class)).invalidate();
        if (this.mAppLifecycle.getState().isAtLeast(androidx.lifecycle.Lifecycle.State.STARTED)) {
            top.dispatchLifecycleEvent(androidx.lifecycle.Lifecycle.Event.ON_START);
        }
        for (androidx.car.app.Screen screen : list) {
            if (android.util.Log.isLoggable(androidx.car.app.utils.LogTags.TAG, 3)) {
                android.util.Log.d(androidx.car.app.utils.LogTags.TAG, "Popping screen " + screen + " off the screen stack");
            }
            stop(screen, true);
        }
        if (android.util.Log.isLoggable(androidx.car.app.utils.LogTags.TAG, 3)) {
            android.util.Log.d(androidx.car.app.utils.LogTags.TAG, "Screen " + top + " is at the top of the screen stack");
        }
        if (this.mAppLifecycle.getState().isAtLeast(androidx.lifecycle.Lifecycle.State.RESUMED) && this.mScreenStack.contains(top)) {
            top.dispatchLifecycleEvent(androidx.lifecycle.Lifecycle.Event.ON_RESUME);
        }
    }

    private void pushAndStart(androidx.car.app.Screen screen, boolean z) {
        this.mScreenStack.push(screen);
        if (z && this.mAppLifecycle.getState().isAtLeast(androidx.lifecycle.Lifecycle.State.CREATED)) {
            screen.dispatchLifecycleEvent(androidx.lifecycle.Lifecycle.Event.ON_CREATE);
        }
        if (screen.getLifecycle().getState().isAtLeast(androidx.lifecycle.Lifecycle.State.CREATED) && this.mAppLifecycle.getState().isAtLeast(androidx.lifecycle.Lifecycle.State.STARTED)) {
            ((androidx.car.app.AppManager) this.mCarContext.getCarService(androidx.car.app.AppManager.class)).invalidate();
            screen.dispatchLifecycleEvent(androidx.lifecycle.Lifecycle.Event.ON_START);
        }
    }

    private void stop(androidx.car.app.Screen screen, boolean z) {
        androidx.lifecycle.Lifecycle.State state = screen.getLifecycle().getState();
        if (state.isAtLeast(androidx.lifecycle.Lifecycle.State.RESUMED)) {
            screen.dispatchLifecycleEvent(androidx.lifecycle.Lifecycle.Event.ON_PAUSE);
        }
        if (state.isAtLeast(androidx.lifecycle.Lifecycle.State.STARTED)) {
            screen.dispatchLifecycleEvent(androidx.lifecycle.Lifecycle.Event.ON_STOP);
        }
        if (z) {
            screen.dispatchLifecycleEvent(androidx.lifecycle.Lifecycle.Event.ON_DESTROY);
        }
    }

    private void moveToTop(androidx.car.app.Screen screen) {
        androidx.car.app.Screen screenPeek = this.mScreenStack.peek();
        if (screenPeek == null || screenPeek == screen) {
            return;
        }
        this.mScreenStack.remove(screen);
        pushAndStart(screen, false);
        stop(screenPeek, false);
        if (this.mAppLifecycle.getState().isAtLeast(androidx.lifecycle.Lifecycle.State.RESUMED)) {
            screen.dispatchLifecycleEvent(androidx.lifecycle.Lifecycle.Event.ON_RESUME);
        }
    }

    protected ScreenManager(androidx.car.app.CarContext carContext, androidx.lifecycle.Lifecycle lifecycle) {
        this.mCarContext = carContext;
        this.mAppLifecycle = lifecycle;
        lifecycle.addObserver(new androidx.car.app.ScreenManager.LifecycleObserverImpl());
    }

    class LifecycleObserverImpl implements androidx.lifecycle.DefaultLifecycleObserver {
        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public void onCreate(androidx.lifecycle.LifecycleOwner lifecycleOwner) {
        }

        LifecycleObserverImpl() {
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public void onStart(androidx.lifecycle.LifecycleOwner lifecycleOwner) {
            androidx.car.app.Screen screenPeek = androidx.car.app.ScreenManager.this.getScreenStackInternal().peek();
            if (screenPeek == null) {
                android.util.Log.e(androidx.car.app.utils.LogTags.TAG, "Screen stack was empty during lifecycle onStart");
            } else {
                screenPeek.dispatchLifecycleEvent(androidx.lifecycle.Lifecycle.Event.ON_START);
            }
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public void onResume(androidx.lifecycle.LifecycleOwner lifecycleOwner) {
            androidx.car.app.Screen screenPeek = androidx.car.app.ScreenManager.this.getScreenStackInternal().peek();
            if (screenPeek == null) {
                android.util.Log.e(androidx.car.app.utils.LogTags.TAG, "Screen stack was empty during lifecycle onResume");
            } else {
                screenPeek.dispatchLifecycleEvent(androidx.lifecycle.Lifecycle.Event.ON_RESUME);
            }
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public void onPause(androidx.lifecycle.LifecycleOwner lifecycleOwner) {
            androidx.car.app.Screen screenPeek = androidx.car.app.ScreenManager.this.getScreenStackInternal().peek();
            if (screenPeek == null) {
                android.util.Log.e(androidx.car.app.utils.LogTags.TAG, "Screen stack was empty during lifecycle onPause");
            } else {
                screenPeek.dispatchLifecycleEvent(androidx.lifecycle.Lifecycle.Event.ON_PAUSE);
            }
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public void onStop(androidx.lifecycle.LifecycleOwner lifecycleOwner) {
            androidx.car.app.Screen screenPeek = androidx.car.app.ScreenManager.this.getScreenStackInternal().peek();
            if (screenPeek == null) {
                android.util.Log.e(androidx.car.app.utils.LogTags.TAG, "Screen stack was empty during lifecycle onStop");
            } else {
                screenPeek.dispatchLifecycleEvent(androidx.lifecycle.Lifecycle.Event.ON_STOP);
            }
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public void onDestroy(androidx.lifecycle.LifecycleOwner lifecycleOwner) {
            androidx.car.app.ScreenManager.this.destroyAndClearScreenStack();
            lifecycleOwner.getLifecycle().removeObserver(this);
        }
    }
}
