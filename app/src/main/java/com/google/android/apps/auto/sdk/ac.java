package com.google.android.apps.auto.sdk;

/* JADX INFO: loaded from: classes2.dex */
abstract class ac {
    protected java.lang.String a;
    private java.lang.Object b;

    public ac(com.google.android.apps.auto.sdk.ad adVar, java.lang.String str, java.lang.Object... objArr) {
        java.lang.reflect.Constructor<?>[] constructors;
        int length;
        java.lang.reflect.Constructor<?> constructor;
        int i = 0;
        try {
            int iA = com.google.android.apps.auto.sdk.ad.a(adVar.b());
            int iA2 = com.google.android.apps.auto.sdk.ad.a(adVar.a());
            if (iA > iA2) {
                java.lang.String packageName = adVar.a().getPackageName();
                java.lang.String packageName2 = adVar.b().getPackageName();
                java.lang.String str2 = adVar.a().getPackageManager().getPackageInfo(packageName, 0).versionName;
                android.util.Log.w("CSL.RemoteClass", new java.lang.StringBuilder(java.lang.String.valueOf(packageName).length() + 78 + java.lang.String.valueOf(str2).length() + java.lang.String.valueOf(packageName2).length()).append("Older version of Android Auto detected.").append(packageName).append("(").append(str2).append(", api=").append(iA2).append(")\n").append(packageName2).append("(api=  ").append(iA).append(")").toString());
            }
            while (true) {
                if (i >= length) {
                    constructor = null;
                    break;
                }
                constructor = constructors[i];
                if (objArr.length == constructor.getParameterTypes().length) {
                    break;
                } else {
                    i++;
                }
            }
        } catch (java.lang.Exception e) {
            android.util.Log.e("CSL.RemoteClass", "Error extracting SDK version, you may face runtime errors", e);
        }
        this.a = str;
        java.lang.Class<?> clsA = adVar.a(str);
        constructors = clsA.getConstructors();
        length = constructors.length;
        if (constructor == null) {
            throw new java.lang.IllegalStateException("Cannot find SDK entry constructor.");
        }
        try {
            this.b = constructor.newInstance(objArr);
            a(clsA.getDeclaredMethods());
        } catch (java.lang.IllegalAccessException | java.lang.InstantiationException | java.lang.reflect.InvocationTargetException e2) {
            android.util.Log.wtf("CSL.RemoteClass", "Unable to load SDK entry class.", e2);
            throw new java.lang.IllegalStateException("Unable to load SDK entry class.", e2);
        }
    }

    protected final java.lang.Object a(java.lang.reflect.Method method, java.lang.Object... objArr) {
        if (method == null) {
            android.util.Log.e("CSL.RemoteClass", "Error invoking a null method.  Ignored.", new java.lang.Exception());
            return null;
        }
        try {
            return method.invoke(this.b, objArr);
        } catch (java.lang.IllegalAccessException | java.lang.IllegalArgumentException | java.lang.reflect.InvocationTargetException e) {
            java.lang.String strValueOf = java.lang.String.valueOf(method.getName());
            android.util.Log.e("CSL.RemoteClass", strValueOf.length() != 0 ? "Error invoking: ".concat(strValueOf) : new java.lang.String("Error invoking: "), e);
            return null;
        }
    }

    protected abstract void a(java.lang.reflect.Method[] methodArr);
}
