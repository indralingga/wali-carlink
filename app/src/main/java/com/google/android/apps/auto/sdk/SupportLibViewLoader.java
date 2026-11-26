package com.google.android.apps.auto.sdk;

/* JADX INFO: loaded from: classes2.dex */
public class SupportLibViewLoader implements android.view.LayoutInflater.Factory {
    private static final java.util.HashMap<java.lang.String, java.lang.reflect.Constructor<? extends android.view.View>> a = new java.util.HashMap<>();
    private static final java.lang.ClassLoader b = android.view.LayoutInflater.class.getClassLoader();
    private static final java.lang.Class<?>[] c = {android.content.Context.class, android.util.AttributeSet.class};

    @Override // android.view.LayoutInflater.Factory
    public android.view.View onCreateView(java.lang.String str, android.content.Context context, android.util.AttributeSet attributeSet) {
        java.lang.ClassLoader classLoader;
        if (!str.startsWith("com.google.android.gms.car.support") && !str.startsWith("android.support") && !str.startsWith("com.google.android.apps.auto.sdk.ui")) {
            return null;
        }
        if (android.util.Log.isLoggable("CSL.SupportLibViewLoade", 2)) {
            android.util.Log.v("CSL.SupportLibViewLoade", java.lang.String.format("createView %s with context %s", str, context));
        }
        java.lang.reflect.Constructor<? extends android.view.View> constructor = a.get(str);
        if (constructor != null && (classLoader = constructor.getDeclaringClass().getClassLoader()) != b) {
            java.lang.ClassLoader classLoader2 = context.getClassLoader();
            while (classLoader != classLoader2) {
                classLoader2 = classLoader2.getParent();
                if (classLoader2 == null) {
                    a.remove(str);
                    constructor = null;
                    break;
                }
            }
        }
        if (constructor == null) {
            if (android.util.Log.isLoggable("CSL.SupportLibViewLoade", 2)) {
                android.util.Log.v("CSL.SupportLibViewLoade", "No cached constructor");
            }
            try {
                constructor = context.getClassLoader().loadClass(str).asSubclass(android.view.View.class).getConstructor(c);
                constructor.setAccessible(true);
                a.put(str, constructor);
            } catch (java.lang.ClassNotFoundException | java.lang.NoSuchMethodException e) {
                android.util.Log.w("CSL.SupportLibViewLoade", "Error creating view", e);
                return null;
            }
        }
        try {
            return constructor.newInstance(context, attributeSet);
        } catch (java.lang.IllegalAccessException | java.lang.InstantiationException | java.lang.reflect.InvocationTargetException e2) {
            java.lang.String strValueOf = java.lang.String.valueOf(e2);
            android.util.Log.w("CSL.SupportLibViewLoade", new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 21).append("Error creating view: ").append(strValueOf).toString());
            return null;
        }
    }
}
