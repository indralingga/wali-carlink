package androidx.car.app.notification;

/* JADX INFO: loaded from: classes.dex */
public final class CarPendingIntent {
    static final java.lang.String CAR_APP_ACTIVITY_CLASSNAME = "androidx.car.app.activity.CarAppActivity";
    static final java.lang.String COMPONENT_EXTRA_KEY = "androidx.car.app.notification.COMPONENT_EXTRA_KEY";
    private static final int FLAG_MUTABLE = 33554432;
    private static final java.lang.String NAVIGATION_URI_PREFIX = "geo:";
    private static final java.lang.String PHONE_URI_PREFIX = "tel:";
    private static final java.lang.String SEARCH_QUERY_PARAMETER = "q";
    private static final java.lang.String SEARCH_QUERY_PARAMETER_SPLITTER = "q=";

    public static android.app.PendingIntent getCarApp(android.content.Context context, int i, android.content.Intent intent, int i2) {
        java.util.Objects.requireNonNull(context);
        java.util.Objects.requireNonNull(intent);
        validateIntent(context, intent);
        int i3 = (i2 & (-67108865)) | FLAG_MUTABLE;
        if (androidx.car.app.utils.CommonUtils.isAutomotiveOS(context)) {
            return createForAutomotive(context, i, intent, i3);
        }
        return createForProjected(context, i, intent, i3);
    }

    static void validateIntent(android.content.Context context, android.content.Intent intent) {
        java.lang.String packageName = context.getPackageName();
        java.lang.String action = intent.getAction();
        android.content.ComponentName component = intent.getComponent();
        if (component != null && java.util.Objects.equals(component.getPackageName(), packageName)) {
            try {
                context.getPackageManager().getServiceInfo(component, 128);
            } catch (android.content.pm.PackageManager.NameNotFoundException unused) {
                throw new java.security.InvalidParameterException("Intent does not have the CarAppService's ComponentName as its target" + intent);
            }
        } else if (java.util.Objects.equals(action, androidx.car.app.CarContext.ACTION_NAVIGATE)) {
            validateNavigationIntentIsValid(intent);
        } else if ("android.intent.action.DIAL".equals(action) || "android.intent.action.CALL".equals(action)) {
            validatePhoneIntentIsValid(intent);
        } else {
            if (component == null) {
                throw new java.security.InvalidParameterException("The intent is not for a supported action");
            }
            throw new java.lang.SecurityException("Explicitly starting a separate app is not supported");
        }
    }

    private static android.app.PendingIntent createForProjected(android.content.Context context, int i, android.content.Intent intent, int i2) {
        intent.putExtra(COMPONENT_EXTRA_KEY, intent.getComponent());
        intent.setClass(context, androidx.car.app.notification.CarAppNotificationBroadcastReceiver.class);
        return android.app.PendingIntent.getBroadcast(context, i, intent, i2);
    }

    private static android.app.PendingIntent createForAutomotive(android.content.Context context, int i, android.content.Intent intent, int i2) {
        java.lang.String packageName = context.getPackageName();
        android.content.ComponentName component = intent.getComponent();
        if (component != null && java.util.Objects.equals(component.getPackageName(), packageName)) {
            intent.setClassName(packageName, CAR_APP_ACTIVITY_CLASSNAME);
        }
        return android.app.PendingIntent.getActivity(context, i, intent, i2);
    }

    private static void validatePhoneIntentIsValid(android.content.Intent intent) {
        if (!(intent.getDataString() == null ? "" : intent.getDataString()).startsWith(PHONE_URI_PREFIX)) {
            throw new java.security.InvalidParameterException("Phone intent data is not properly formatted");
        }
        if (intent.getComponent() != null) {
            throw new java.lang.SecurityException("Phone intent cannot have a component");
        }
    }

    private static void validateNavigationIntentIsValid(android.content.Intent intent) {
        if (!(intent.getDataString() == null ? "" : intent.getDataString()).startsWith(NAVIGATION_URI_PREFIX)) {
            throw new java.security.InvalidParameterException("Navigation intent has a malformed uri");
        }
        android.net.Uri data = intent.getData();
        if (getQueryString(data) == null && !isLatitudeLongitude(data.getEncodedSchemeSpecificPart())) {
            throw new java.security.InvalidParameterException("Navigation intent has neither a location nor a query string");
        }
    }

    private static boolean isLatitudeLongitude(java.lang.String str) {
        java.lang.String[] strArrSplit = str.split(",");
        if (strArrSplit.length == 2) {
            try {
                java.lang.Double.parseDouble(strArrSplit[0]);
                java.lang.Double.parseDouble(strArrSplit[1]);
                return true;
            } catch (java.lang.NumberFormatException unused) {
            }
        }
        return false;
    }

    private static java.lang.String getQueryString(android.net.Uri uri) {
        if (uri.isHierarchical()) {
            java.util.List<java.lang.String> queryParameters = uri.getQueryParameters(SEARCH_QUERY_PARAMETER);
            if (queryParameters.isEmpty()) {
                return null;
            }
            return queryParameters.get(0);
        }
        java.lang.String[] strArrSplit = uri.getEncodedSchemeSpecificPart().split(SEARCH_QUERY_PARAMETER_SPLITTER);
        if (strArrSplit.length < 2) {
            return null;
        }
        return strArrSplit[1].split("&")[0];
    }

    private CarPendingIntent() {
    }
}
