package com.google.android.gms.car;

/* JADX INFO: loaded from: classes2.dex */
public final class g {
    private static final java.util.List<java.lang.String> a = java.util.Collections.unmodifiableList(java.util.Arrays.asList("com.google.android.projection.bumblebee", "com.google.android.projection.gearhead"));

    public static java.lang.String a(android.content.Context context) {
        return a(context, !"user".equals(android.os.Build.TYPE));
    }

    private static java.lang.String a(android.content.Context context, boolean z) {
        java.lang.String packageName = context.getPackageName();
        java.util.List<java.lang.String> list = a;
        if (list.contains(packageName)) {
            return context.getPackageName();
        }
        android.content.ComponentName componentNameResolveActivity = new android.content.Intent("android.intent.action.MAIN").addCategory("android.intent.category.CAR_DOCK").resolveActivity(context.getPackageManager());
        if (componentNameResolveActivity != null && list.contains(componentNameResolveActivity.getPackageName())) {
            try {
                java.lang.String packageName2 = componentNameResolveActivity.getPackageName();
                com.google.android.gms.car.i.a(context, packageName2, z);
                return packageName2;
            } catch (android.content.pm.PackageManager.NameNotFoundException | java.lang.SecurityException unused) {
            }
        }
        java.util.ArrayList arrayList = null;
        for (java.lang.String str : a) {
            try {
                com.google.android.gms.car.i.a(context, str, z);
                return str;
            } catch (android.content.pm.PackageManager.NameNotFoundException e) {
                if (arrayList == null) {
                    arrayList = new java.util.ArrayList();
                }
                arrayList.add(e);
            }
        }
        java.lang.IllegalStateException illegalStateException = new java.lang.IllegalStateException("Android Auto is not installed!");
        if (arrayList == null || arrayList.isEmpty()) {
            throw illegalStateException;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            java.lang.Object obj = arrayList.get(i);
            i++;
            com.google.a.a.a.a.a.a.a(illegalStateException, (java.lang.Exception) obj);
        }
        throw illegalStateException;
    }

    public static android.content.Context b(android.content.Context context) {
        return b(context, !"user".equals(android.os.Build.TYPE));
    }

    private static android.content.Context b(android.content.Context context, boolean z) {
        java.lang.String strA = a(context, z);
        if (context.getPackageName().equals(strA)) {
            return context;
        }
        try {
            return context.createPackageContext(strA, 3);
        } catch (android.content.pm.PackageManager.NameNotFoundException e) {
            java.lang.String strValueOf = java.lang.String.valueOf(strA);
            throw new java.lang.IllegalStateException(strValueOf.length() != 0 ? "NameNotFoundException looking up ".concat(strValueOf) : new java.lang.String("NameNotFoundException looking up "), e);
        }
    }
}
