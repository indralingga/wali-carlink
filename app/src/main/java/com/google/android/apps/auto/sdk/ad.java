package com.google.android.apps.auto.sdk;

/* JADX INFO: loaded from: classes2.dex */
public final class ad {
    private android.content.Context a;
    private android.content.Context b;

    public ad(android.content.Context context) {
        this.a = context;
        this.b = com.google.android.gms.car.g.b(context);
    }

    public static int a(android.content.Context context) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.ClassNotFoundException, java.lang.reflect.InvocationTargetException {
        return ((java.lang.Integer) context.getClassLoader().loadClass("com.google.android.apps.auto.sdk.SdkVersion").getDeclaredMethod("getVersion", new java.lang.Class[0]).invoke(null, new java.lang.Object[0])).intValue();
    }

    public final android.content.Context a() {
        return this.b;
    }

    public final java.lang.Class<?> a(java.lang.String str) {
        try {
            return this.b.getClassLoader().loadClass(str);
        } catch (java.lang.ClassNotFoundException e) {
            java.lang.String strValueOf = java.lang.String.valueOf(str);
            throw new java.lang.IllegalStateException(strValueOf.length() != 0 ? "Unable to load SDK class ".concat(strValueOf) : new java.lang.String("Unable to load SDK class "), e);
        }
    }

    public final android.content.Context b() {
        return this.a;
    }
}
