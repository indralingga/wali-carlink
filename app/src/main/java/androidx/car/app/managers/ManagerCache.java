package androidx.car.app.managers;

/* JADX INFO: loaded from: classes.dex */
public class ManagerCache {
    private final java.util.Map<java.lang.Class<?>, androidx.car.app.managers.Manager> mValues = new java.util.HashMap();
    private final java.util.Map<java.lang.Class<?>, java.lang.RuntimeException> mExceptions = new java.util.HashMap();
    private final java.util.Map<java.lang.Class<?>, androidx.car.app.managers.ManagerFactory<? extends androidx.car.app.managers.Manager>> mFactories = new java.util.HashMap();
    private final java.util.Map<java.lang.String, java.lang.Class<?>> mClassByName = new java.util.HashMap();
    private final java.util.Map<java.lang.Class<?>, java.lang.String> mNameByClass = new java.util.HashMap();

    public <T extends androidx.car.app.managers.Manager> void addFactory(java.lang.Class<T> cls, java.lang.String str, androidx.car.app.managers.ManagerFactory<T> managerFactory) {
        this.mFactories.put(cls, managerFactory);
        if (str != null) {
            this.mClassByName.put(str, cls);
            this.mNameByClass.put(cls, str);
        }
    }

    public java.lang.String getName(java.lang.Class<?> cls) {
        java.lang.String str = this.mNameByClass.get(cls);
        if (str != null) {
            return str;
        }
        throw new java.lang.IllegalArgumentException("The class does not correspond to a car service");
    }

    public java.lang.Object getOrCreate(java.lang.String str) throws java.lang.IllegalArgumentException {
        java.lang.Class<?> cls = this.mClassByName.get(str);
        if (cls == null) {
            throw new java.lang.IllegalArgumentException("The name '" + str + "' does not correspond to a car service");
        }
        return getOrCreate(cls);
    }

    public <T> T getOrCreate(java.lang.Class<T> cls) {
        java.lang.RuntimeException runtimeException = this.mExceptions.get(cls);
        if (runtimeException != null) {
            throw runtimeException;
        }
        T t = (T) this.mValues.get(cls);
        if (t != null) {
            return t;
        }
        androidx.car.app.managers.ManagerFactory<? extends androidx.car.app.managers.Manager> managerFactory = this.mFactories.get(cls);
        if (managerFactory == null) {
            throw new java.lang.IllegalArgumentException("The class '" + cls + "' does not correspond to a car service");
        }
        try {
            T t2 = (T) managerFactory.create();
            this.mValues.put((java.lang.Class<?>) cls, (androidx.car.app.managers.Manager) t2);
            return t2;
        } catch (java.lang.RuntimeException e) {
            this.mExceptions.put(cls, e);
            throw e;
        }
    }
}
