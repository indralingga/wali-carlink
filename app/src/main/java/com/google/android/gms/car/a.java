package com.google.android.gms.car;

/* JADX INFO: loaded from: classes2.dex */
public final class a {
    private static java.lang.Class<?> a;

    public a() {
        android.util.Log.i("ApiFactory", "Initialized ApiFactory to load from remote APK");
    }

    private static java.lang.Class<?> b(android.content.Context context) throws java.lang.Exception {
        if (a == null) {
            android.content.Context contextB = com.google.android.gms.car.g.b(context.getApplicationContext());
            java.lang.Class<?> clsLoadClass = contextB.getClassLoader().loadClass("com.google.android.gms.car.DynamicApiFactory");
            a = clsLoadClass;
            clsLoadClass.getMethod("initialize", android.content.Context.class).invoke(null, contextB);
        }
        return a;
    }

    public final com.google.android.gms.car.CarActivityServiceProxy a(android.content.Context context) throws com.google.android.gms.car.b {
        try {
            return (com.google.android.gms.car.CarActivityServiceProxy) b(context).getMethod("newCarActivityServiceProxy", android.content.Context.class).invoke(null, context);
        } catch (java.lang.Exception e) {
            throw new com.google.android.gms.car.b(e);
        }
    }

    public final com.google.android.gms.car.CarApiConnection a(android.content.Context context, com.google.android.gms.car.CarApiConnection.ApiConnectionCallback apiConnectionCallback, android.os.Looper looper) throws com.google.android.gms.car.b {
        try {
            return (com.google.android.gms.car.CarApiConnection) b(context).getMethod("newCarApiConnection", android.content.Context.class, java.lang.Object.class, android.os.Looper.class).invoke(null, context, apiConnectionCallback, looper);
        } catch (java.lang.Exception e) {
            throw new com.google.android.gms.car.b(e);
        }
    }
}
