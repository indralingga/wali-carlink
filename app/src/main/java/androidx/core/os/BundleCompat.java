package androidx.core.os;

/* JADX INFO: loaded from: classes2.dex */
public final class BundleCompat {
    private BundleCompat() {
    }

    public static <T> T getParcelable(android.os.Bundle bundle, java.lang.String str, java.lang.Class<T> cls) {
        if (android.os.Build.VERSION.SDK_INT >= 34) {
            return (T) androidx.core.os.BundleCompat.Api33Impl.getParcelable(bundle, str, cls);
        }
        T t = (T) bundle.getParcelable(str);
        if (cls.isInstance(t)) {
            return t;
        }
        return null;
    }

    public static android.os.Parcelable[] getParcelableArray(android.os.Bundle bundle, java.lang.String str, java.lang.Class<? extends android.os.Parcelable> cls) {
        if (android.os.Build.VERSION.SDK_INT >= 34) {
            return (android.os.Parcelable[]) androidx.core.os.BundleCompat.Api33Impl.getParcelableArray(bundle, str, cls);
        }
        return bundle.getParcelableArray(str);
    }

    public static <T> java.util.ArrayList<T> getParcelableArrayList(android.os.Bundle bundle, java.lang.String str, java.lang.Class<? extends T> cls) {
        if (android.os.Build.VERSION.SDK_INT >= 34) {
            return androidx.core.os.BundleCompat.Api33Impl.getParcelableArrayList(bundle, str, cls);
        }
        return bundle.getParcelableArrayList(str);
    }

    public static <T> android.util.SparseArray<T> getSparseParcelableArray(android.os.Bundle bundle, java.lang.String str, java.lang.Class<? extends T> cls) {
        if (android.os.Build.VERSION.SDK_INT >= 34) {
            return androidx.core.os.BundleCompat.Api33Impl.getSparseParcelableArray(bundle, str, cls);
        }
        return bundle.getSparseParcelableArray(str);
    }

    public static android.os.IBinder getBinder(android.os.Bundle bundle, java.lang.String str) {
        return androidx.core.os.BundleCompat.Api18Impl.getBinder(bundle, str);
    }

    public static void putBinder(android.os.Bundle bundle, java.lang.String str, android.os.IBinder iBinder) {
        androidx.core.os.BundleCompat.Api18Impl.putBinder(bundle, str, iBinder);
    }

    static class Api33Impl {
        private Api33Impl() {
        }

        static <T> T getParcelable(android.os.Bundle bundle, java.lang.String str, java.lang.Class<T> cls) {
            return (T) bundle.getParcelable(str, cls);
        }

        static <T> T[] getParcelableArray(android.os.Bundle bundle, java.lang.String str, java.lang.Class<T> cls) {
            return (T[]) bundle.getParcelableArray(str, cls);
        }

        static <T> java.util.ArrayList<T> getParcelableArrayList(android.os.Bundle bundle, java.lang.String str, java.lang.Class<? extends T> cls) {
            return bundle.getParcelableArrayList(str, cls);
        }

        static <T> android.util.SparseArray<T> getSparseParcelableArray(android.os.Bundle bundle, java.lang.String str, java.lang.Class<? extends T> cls) {
            return bundle.getSparseParcelableArray(str, cls);
        }
    }

    static class Api18Impl {
        private Api18Impl() {
        }

        static android.os.IBinder getBinder(android.os.Bundle bundle, java.lang.String str) {
            return bundle.getBinder(str);
        }

        static void putBinder(android.os.Bundle bundle, java.lang.String str, android.os.IBinder iBinder) {
            bundle.putBinder(str, iBinder);
        }
    }

    static class BeforeApi18Impl {
        private static final java.lang.String TAG = "BundleCompat";
        private static java.lang.reflect.Method sGetIBinderMethod;
        private static boolean sGetIBinderMethodFetched;
        private static java.lang.reflect.Method sPutIBinderMethod;
        private static boolean sPutIBinderMethodFetched;

        private BeforeApi18Impl() {
        }

        public static android.os.IBinder getBinder(android.os.Bundle bundle, java.lang.String str) {
            if (!sGetIBinderMethodFetched) {
                try {
                    java.lang.reflect.Method method = android.os.Bundle.class.getMethod("getIBinder", java.lang.String.class);
                    sGetIBinderMethod = method;
                    method.setAccessible(true);
                } catch (java.lang.NoSuchMethodException e) {
                    android.util.Log.i(TAG, "Failed to retrieve getIBinder method", e);
                }
                sGetIBinderMethodFetched = true;
            }
            java.lang.reflect.Method method2 = sGetIBinderMethod;
            if (method2 != null) {
                try {
                    return (android.os.IBinder) method2.invoke(bundle, str);
                } catch (java.lang.IllegalAccessException | java.lang.IllegalArgumentException | java.lang.reflect.InvocationTargetException e2) {
                    android.util.Log.i(TAG, "Failed to invoke getIBinder via reflection", e2);
                    sGetIBinderMethod = null;
                }
            }
            return null;
        }

        public static void putBinder(android.os.Bundle bundle, java.lang.String str, android.os.IBinder iBinder) {
            if (!sPutIBinderMethodFetched) {
                try {
                    java.lang.reflect.Method method = android.os.Bundle.class.getMethod("putIBinder", java.lang.String.class, android.os.IBinder.class);
                    sPutIBinderMethod = method;
                    method.setAccessible(true);
                } catch (java.lang.NoSuchMethodException e) {
                    android.util.Log.i(TAG, "Failed to retrieve putIBinder method", e);
                }
                sPutIBinderMethodFetched = true;
            }
            java.lang.reflect.Method method2 = sPutIBinderMethod;
            if (method2 != null) {
                try {
                    method2.invoke(bundle, str, iBinder);
                } catch (java.lang.IllegalAccessException | java.lang.IllegalArgumentException | java.lang.reflect.InvocationTargetException e2) {
                    android.util.Log.i(TAG, "Failed to invoke putIBinder via reflection", e2);
                    sPutIBinderMethod = null;
                }
            }
        }
    }
}
