package androidx.car.app;

/* JADX INFO: loaded from: classes.dex */
public final class CarAppPermission {
    public static final java.lang.String ACCESS_SURFACE = "androidx.car.app.ACCESS_SURFACE";
    public static final java.lang.String MAP_TEMPLATES = "androidx.car.app.MAP_TEMPLATES";
    public static final java.lang.String NAVIGATION_TEMPLATES = "androidx.car.app.NAVIGATION_TEMPLATES";

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface LibraryPermission {
    }

    public static void checkHasPermission(android.content.Context context, java.lang.String str) {
        if (context.getPackageManager().checkPermission(str, context.getPackageName()) != 0) {
            throw new java.lang.SecurityException("The car app does not have the required permission: " + str);
        }
    }

    public static void checkHasLibraryPermission(android.content.Context context, java.lang.String str) {
        if (android.util.Log.isLoggable(androidx.car.app.utils.LogTags.TAG, 3)) {
            android.util.Log.d(androidx.car.app.utils.LogTags.TAG, "Checking to see if the car app requested the required library permission: " + str);
        }
        try {
            try {
                checkHasPermission(context, str);
            } catch (android.content.pm.PackageManager.NameNotFoundException e) {
                android.util.Log.e(androidx.car.app.utils.LogTags.TAG, "Package name not found on the system: " + context.getPackageName(), e);
                throw new java.lang.SecurityException("The car app does not have a required permission: " + str);
            }
        } catch (java.lang.SecurityException unused) {
            android.content.pm.PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096);
            if (packageInfo.requestedPermissions != null) {
                for (java.lang.String str2 : packageInfo.requestedPermissions) {
                    if (str2.equals(str)) {
                        return;
                    }
                }
            }
            throw new java.lang.SecurityException("The car app does not have a required permission: " + str);
        }
    }

    private CarAppPermission() {
    }
}
