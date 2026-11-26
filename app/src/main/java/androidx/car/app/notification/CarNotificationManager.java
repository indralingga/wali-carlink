package androidx.car.app.notification;

/* JADX INFO: loaded from: classes.dex */
public final class CarNotificationManager {
    private final android.content.Context mContext;
    private final androidx.core.app.NotificationManagerCompat mNotificationManagerCompat;
    private final java.lang.Integer mPrimaryColor;
    private final java.lang.Integer mPrimaryColorDark;
    private final java.lang.Integer mSecondaryColor;
    private final java.lang.Integer mSecondaryColorDark;

    public static androidx.car.app.notification.CarNotificationManager from(android.content.Context context) {
        return new androidx.car.app.notification.CarNotificationManager((android.content.Context) java.util.Objects.requireNonNull(context));
    }

    public void cancel(int i) {
        this.mNotificationManagerCompat.cancel(i);
    }

    public void cancel(java.lang.String str, int i) {
        this.mNotificationManagerCompat.cancel(str, i);
    }

    public void cancelAll() {
        this.mNotificationManagerCompat.cancelAll();
    }

    public void notify(int i, androidx.core.app.NotificationCompat.Builder builder) {
        this.mNotificationManagerCompat.notify(i, updateForCar((androidx.core.app.NotificationCompat.Builder) java.util.Objects.requireNonNull(builder)));
    }

    public void notify(java.lang.String str, int i, androidx.core.app.NotificationCompat.Builder builder) {
        this.mNotificationManagerCompat.notify(str, i, updateForCar((androidx.core.app.NotificationCompat.Builder) java.util.Objects.requireNonNull(builder)));
    }

    public boolean areNotificationsEnabled() {
        return this.mNotificationManagerCompat.areNotificationsEnabled();
    }

    public int getImportance() {
        return this.mNotificationManagerCompat.getImportance();
    }

    public void createNotificationChannel(androidx.core.app.NotificationChannelCompat notificationChannelCompat) {
        this.mNotificationManagerCompat.createNotificationChannel((androidx.core.app.NotificationChannelCompat) java.util.Objects.requireNonNull(notificationChannelCompat));
    }

    public void createNotificationChannelGroup(androidx.core.app.NotificationChannelGroupCompat notificationChannelGroupCompat) {
        this.mNotificationManagerCompat.createNotificationChannelGroup((androidx.core.app.NotificationChannelGroupCompat) java.util.Objects.requireNonNull(notificationChannelGroupCompat));
    }

    public void createNotificationChannels(java.util.List<androidx.core.app.NotificationChannelCompat> list) {
        this.mNotificationManagerCompat.createNotificationChannelsCompat((java.util.List) java.util.Objects.requireNonNull(list));
    }

    public void createNotificationChannelGroups(java.util.List<androidx.core.app.NotificationChannelGroupCompat> list) {
        this.mNotificationManagerCompat.createNotificationChannelGroupsCompat((java.util.List) java.util.Objects.requireNonNull(list));
    }

    public void deleteNotificationChannel(java.lang.String str) {
        this.mNotificationManagerCompat.deleteNotificationChannel((java.lang.String) java.util.Objects.requireNonNull(str));
    }

    public void deleteNotificationChannelGroup(java.lang.String str) {
        this.mNotificationManagerCompat.deleteNotificationChannelGroup((java.lang.String) java.util.Objects.requireNonNull(str));
    }

    public void deleteUnlistedNotificationChannels(java.util.Collection<java.lang.String> collection) {
        this.mNotificationManagerCompat.deleteUnlistedNotificationChannels((java.util.Collection) java.util.Objects.requireNonNull(collection));
    }

    public androidx.core.app.NotificationChannelCompat getNotificationChannel(java.lang.String str) {
        return this.mNotificationManagerCompat.getNotificationChannelCompat((java.lang.String) java.util.Objects.requireNonNull(str));
    }

    public androidx.core.app.NotificationChannelCompat getNotificationChannel(java.lang.String str, java.lang.String str2) {
        return this.mNotificationManagerCompat.getNotificationChannelCompat((java.lang.String) java.util.Objects.requireNonNull(str), (java.lang.String) java.util.Objects.requireNonNull(str2));
    }

    public androidx.core.app.NotificationChannelGroupCompat getNotificationChannelGroup(java.lang.String str) {
        return this.mNotificationManagerCompat.getNotificationChannelGroupCompat((java.lang.String) java.util.Objects.requireNonNull(str));
    }

    public java.util.List<androidx.core.app.NotificationChannelCompat> getNotificationChannels() {
        return this.mNotificationManagerCompat.getNotificationChannelsCompat();
    }

    public java.util.List<androidx.core.app.NotificationChannelGroupCompat> getNotificationChannelGroups() {
        return this.mNotificationManagerCompat.getNotificationChannelGroupsCompat();
    }

    public static java.util.Set<java.lang.String> getEnabledListenerPackages(android.content.Context context) {
        return androidx.core.app.NotificationManagerCompat.getEnabledListenerPackages((android.content.Context) java.util.Objects.requireNonNull(context));
    }

    android.app.Notification updateForCar(androidx.core.app.NotificationCompat.Builder builder) {
        if (androidx.car.app.utils.CommonUtils.isAutomotiveOS(this.mContext)) {
            return updateForAutomotive(builder);
        }
        if (!androidx.car.app.notification.CarAppExtender.isExtended(builder.build())) {
            builder.extend(new androidx.car.app.notification.CarAppExtender.Builder().build());
        }
        return builder.build();
    }

    private android.app.Notification updateForAutomotive(androidx.core.app.NotificationCompat.Builder builder) {
        java.lang.Integer colorInt;
        if (android.os.Build.VERSION.SDK_INT < 29) {
            throw new java.lang.UnsupportedOperationException("Not supported for Automotive OS before API 29.");
        }
        androidx.car.app.notification.CarAppExtender carAppExtender = new androidx.car.app.notification.CarAppExtender(builder.build());
        androidx.car.app.notification.CarNotificationManager.Api29Impl.convertActionsToCompatActions(builder, carAppExtender.getActions());
        androidx.car.app.model.CarColor color = carAppExtender.getColor();
        if (color != null && (colorInt = getColorInt(color)) != null) {
            builder.setColorized(true);
            builder.setColor(colorInt.intValue());
        }
        android.app.PendingIntent contentIntent = carAppExtender.getContentIntent();
        if (contentIntent != null) {
            builder.setContentIntent(contentIntent);
        }
        java.lang.CharSequence contentTitle = carAppExtender.getContentTitle();
        if (contentTitle != null) {
            builder.setContentTitle(contentTitle);
        }
        java.lang.CharSequence contentText = carAppExtender.getContentText();
        if (contentText != null) {
            builder.setContentText(contentText);
        }
        android.app.PendingIntent deleteIntent = carAppExtender.getDeleteIntent();
        if (deleteIntent != null) {
            builder.setDeleteIntent(deleteIntent);
        }
        java.lang.String channelId = carAppExtender.getChannelId();
        if (channelId != null) {
            builder.setChannelId(channelId);
        }
        android.graphics.Bitmap largeIcon = carAppExtender.getLargeIcon();
        if (largeIcon != null) {
            builder.setLargeIcon(largeIcon);
        }
        int smallIcon = carAppExtender.getSmallIcon();
        if (smallIcon != 0) {
            builder.setSmallIcon(smallIcon);
        }
        return builder.build();
    }

    java.lang.Integer getColorInt(androidx.car.app.model.CarColor carColor) {
        boolean z = (this.mContext.getResources().getConfiguration().uiMode & 48) == 32;
        int type = carColor.getType();
        if (type == 0) {
            return java.lang.Integer.valueOf(z ? carColor.getColorDark() : carColor.getColor());
        }
        switch (type) {
            case 2:
                return z ? this.mPrimaryColorDark : this.mPrimaryColor;
            case 3:
                return z ? this.mSecondaryColorDark : this.mSecondaryColor;
            case 4:
                return java.lang.Integer.valueOf(this.mContext.getResources().getColor(androidx.car.app.R.color.carColorRed));
            case 5:
                return java.lang.Integer.valueOf(this.mContext.getResources().getColor(androidx.car.app.R.color.carColorGreen));
            case 6:
                return java.lang.Integer.valueOf(this.mContext.getResources().getColor(androidx.car.app.R.color.carColorBlue));
            case 7:
                return java.lang.Integer.valueOf(this.mContext.getResources().getColor(androidx.car.app.R.color.carColorYellow));
            default:
                return null;
        }
    }

    private static int loadThemeId(android.content.Context context) {
        try {
            android.content.pm.ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo.metaData != null) {
                return applicationInfo.metaData.getInt("androidx.car.app.theme");
            }
            return 0;
        } catch (android.content.pm.PackageManager.NameNotFoundException unused) {
            return 0;
        }
    }

    private static java.lang.Integer getColor(int i, android.content.res.Resources.Theme theme) {
        if (i == 0) {
            return null;
        }
        android.content.res.TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(new int[]{i});
        java.lang.Integer numValueOf = java.lang.Integer.valueOf(typedArrayObtainStyledAttributes.getColor(0, 0));
        typedArrayObtainStyledAttributes.recycle();
        return numValueOf;
    }

    private CarNotificationManager(android.content.Context context) {
        android.content.Context context2 = (android.content.Context) java.util.Objects.requireNonNull(context);
        this.mContext = context2;
        this.mNotificationManagerCompat = androidx.core.app.NotificationManagerCompat.from(context);
        android.content.Context contextCreateConfigurationContext = context2.createConfigurationContext(context.getResources().getConfiguration());
        int iLoadThemeId = loadThemeId(context);
        if (iLoadThemeId != 0) {
            contextCreateConfigurationContext.setTheme(iLoadThemeId);
        }
        android.content.res.Resources.Theme theme = contextCreateConfigurationContext.getTheme();
        android.content.res.Resources resources = theme.getResources();
        this.mPrimaryColor = getColor(resources.getIdentifier("carColorPrimary", "attr", context.getPackageName()), theme);
        this.mPrimaryColorDark = getColor(resources.getIdentifier("carColorPrimaryDark", "attr", context.getPackageName()), theme);
        this.mSecondaryColor = getColor(resources.getIdentifier("carColorSecondary", "attr", context.getPackageName()), theme);
        this.mSecondaryColorDark = getColor(resources.getIdentifier("carColorSecondaryDark", "attr", context.getPackageName()), theme);
    }

    private static final class Api29Impl {
        static void convertActionsToCompatActions(androidx.core.app.NotificationCompat.Builder builder, java.util.List<android.app.Notification.Action> list) {
            if (list.isEmpty()) {
                return;
            }
            builder.clearActions();
            java.util.Iterator<android.app.Notification.Action> it = list.iterator();
            while (it.hasNext()) {
                builder.addAction(fromAndroidAction(it.next()));
            }
        }

        private static androidx.core.app.NotificationCompat.Action fromAndroidAction(android.app.Notification.Action action) {
            return new androidx.core.app.NotificationCompat.Action(action.getIcon() == null ? 0 : action.getIcon().getResId(), action.title, action.actionIntent);
        }

        private Api29Impl() {
        }
    }
}
