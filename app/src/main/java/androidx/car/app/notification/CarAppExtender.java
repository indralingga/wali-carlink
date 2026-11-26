package androidx.car.app.notification;

/* JADX INFO: loaded from: classes.dex */
public final class CarAppExtender implements androidx.core.app.NotificationCompat.Extender {
    private static final java.lang.String EXTRA_ACTIONS = "actions";
    private static final java.lang.String EXTRA_CAR_EXTENDER = "androidx.car.app.EXTENSIONS";
    private static final java.lang.String EXTRA_CHANNEL_ID = "channel_id";
    private static final java.lang.String EXTRA_COLOR = "color";
    private static final java.lang.String EXTRA_CONTENT_INTENT = "content_intent";
    private static final java.lang.String EXTRA_CONTENT_TEXT = "content_text";
    private static final java.lang.String EXTRA_CONTENT_TITLE = "content_title";
    private static final java.lang.String EXTRA_DELETE_INTENT = "delete_intent";
    private static final java.lang.String EXTRA_IMPORTANCE = "importance";
    private static final java.lang.String EXTRA_LARGE_BITMAP = "large_bitmap";
    private static final java.lang.String EXTRA_SMALL_RES_ID = "small_res_id";
    private static final java.lang.String TAG = "CarAppExtender";
    private java.util.ArrayList<android.app.Notification.Action> mActions;
    private java.lang.String mChannelId;
    private androidx.car.app.model.CarColor mColor;
    private android.app.PendingIntent mContentIntent;
    private java.lang.CharSequence mContentText;
    private java.lang.CharSequence mContentTitle;
    private android.app.PendingIntent mDeleteIntent;
    private int mImportance;
    private android.graphics.Bitmap mLargeIconBitmap;
    private int mSmallIconResId;

    public java.lang.String getChannelId() {
        return this.mChannelId;
    }

    public androidx.car.app.model.CarColor getColor() {
        return this.mColor;
    }

    public android.app.PendingIntent getContentIntent() {
        return this.mContentIntent;
    }

    public java.lang.CharSequence getContentText() {
        return this.mContentText;
    }

    public java.lang.CharSequence getContentTitle() {
        return this.mContentTitle;
    }

    public android.app.PendingIntent getDeleteIntent() {
        return this.mDeleteIntent;
    }

    public int getImportance() {
        return this.mImportance;
    }

    public android.graphics.Bitmap getLargeIcon() {
        return this.mLargeIconBitmap;
    }

    public int getSmallIcon() {
        return this.mSmallIconResId;
    }

    public CarAppExtender(android.app.Notification notification) {
        android.os.Bundle bundle;
        android.os.Bundle extras = androidx.core.app.NotificationCompat.getExtras(notification);
        if (extras == null || (bundle = extras.getBundle(EXTRA_CAR_EXTENDER)) == null) {
            return;
        }
        this.mContentTitle = bundle.getCharSequence(EXTRA_CONTENT_TITLE);
        this.mContentText = bundle.getCharSequence(EXTRA_CONTENT_TEXT);
        this.mSmallIconResId = bundle.getInt(EXTRA_SMALL_RES_ID);
        this.mLargeIconBitmap = (android.graphics.Bitmap) bundle.getParcelable(EXTRA_LARGE_BITMAP);
        this.mContentIntent = (android.app.PendingIntent) bundle.getParcelable(EXTRA_CONTENT_INTENT);
        this.mDeleteIntent = (android.app.PendingIntent) bundle.getParcelable(EXTRA_DELETE_INTENT);
        java.util.ArrayList<android.app.Notification.Action> parcelableArrayList = bundle.getParcelableArrayList(EXTRA_ACTIONS);
        this.mActions = parcelableArrayList == null ? new java.util.ArrayList<>() : parcelableArrayList;
        this.mImportance = bundle.getInt(EXTRA_IMPORTANCE, androidx.core.app.NotificationManagerCompat.IMPORTANCE_UNSPECIFIED);
        android.os.Bundle bundle2 = bundle.getBundle("color");
        if (bundle2 != null) {
            try {
                this.mColor = (androidx.car.app.model.CarColor) androidx.car.app.serialization.Bundler.fromBundle(bundle2);
            } catch (androidx.car.app.serialization.BundlerException e) {
                android.util.Log.e(TAG, "Failed to deserialize the notification color", e);
            }
        }
        this.mChannelId = bundle.getString(EXTRA_CHANNEL_ID);
    }

    CarAppExtender(androidx.car.app.notification.CarAppExtender.Builder builder) {
        this.mContentTitle = builder.mContentTitle;
        this.mContentText = builder.mContentText;
        this.mSmallIconResId = builder.mSmallIconResId;
        this.mLargeIconBitmap = builder.mLargeIconBitmap;
        this.mContentIntent = builder.mContentIntent;
        this.mDeleteIntent = builder.mDeleteIntent;
        this.mActions = builder.mActions;
        this.mImportance = builder.mImportance;
        this.mColor = builder.mColor;
        this.mChannelId = builder.mChannelId;
    }

    @Override // androidx.core.app.NotificationCompat.Extender
    public androidx.core.app.NotificationCompat.Builder extend(androidx.core.app.NotificationCompat.Builder builder) {
        java.util.Objects.requireNonNull(builder);
        android.os.Bundle bundle = new android.os.Bundle();
        java.lang.CharSequence charSequence = this.mContentTitle;
        if (charSequence != null) {
            bundle.putCharSequence(EXTRA_CONTENT_TITLE, charSequence);
        }
        java.lang.CharSequence charSequence2 = this.mContentText;
        if (charSequence2 != null) {
            bundle.putCharSequence(EXTRA_CONTENT_TEXT, charSequence2);
        }
        int i = this.mSmallIconResId;
        if (i != 0) {
            bundle.putInt(EXTRA_SMALL_RES_ID, i);
        }
        android.graphics.Bitmap bitmap = this.mLargeIconBitmap;
        if (bitmap != null) {
            bundle.putParcelable(EXTRA_LARGE_BITMAP, bitmap);
        }
        android.app.PendingIntent pendingIntent = this.mContentIntent;
        if (pendingIntent != null) {
            bundle.putParcelable(EXTRA_CONTENT_INTENT, pendingIntent);
        }
        android.app.PendingIntent pendingIntent2 = this.mDeleteIntent;
        if (pendingIntent2 != null) {
            bundle.putParcelable(EXTRA_DELETE_INTENT, pendingIntent2);
        }
        java.util.ArrayList<android.app.Notification.Action> arrayList = this.mActions;
        if (arrayList != null && !arrayList.isEmpty()) {
            bundle.putParcelableArrayList(EXTRA_ACTIONS, this.mActions);
        }
        bundle.putInt(EXTRA_IMPORTANCE, this.mImportance);
        androidx.car.app.model.CarColor carColor = this.mColor;
        if (carColor != null) {
            try {
                bundle.putBundle("color", androidx.car.app.serialization.Bundler.toBundle(carColor));
            } catch (androidx.car.app.serialization.BundlerException e) {
                android.util.Log.e(TAG, "Failed to serialize the notification color", e);
            }
        }
        java.lang.String str = this.mChannelId;
        if (str != null) {
            bundle.putString(EXTRA_CHANNEL_ID, str);
        }
        builder.getExtras().putBundle(EXTRA_CAR_EXTENDER, bundle);
        return builder;
    }

    public static boolean isExtended(android.app.Notification notification) {
        android.os.Bundle extras = androidx.core.app.NotificationCompat.getExtras((android.app.Notification) java.util.Objects.requireNonNull(notification));
        return (extras == null || extras.getBundle(EXTRA_CAR_EXTENDER) == null) ? false : true;
    }

    public java.util.List<android.app.Notification.Action> getActions() {
        return androidx.car.app.utils.CollectionUtils.emptyIfNull(this.mActions);
    }

    public static final class Builder {
        java.lang.String mChannelId;
        androidx.car.app.model.CarColor mColor;
        android.app.PendingIntent mContentIntent;
        java.lang.CharSequence mContentText;
        java.lang.CharSequence mContentTitle;
        android.app.PendingIntent mDeleteIntent;
        android.graphics.Bitmap mLargeIconBitmap;
        int mSmallIconResId;
        final java.util.ArrayList<android.app.Notification.Action> mActions = new java.util.ArrayList<>();
        int mImportance = androidx.core.app.NotificationManagerCompat.IMPORTANCE_UNSPECIFIED;

        public androidx.car.app.notification.CarAppExtender.Builder setChannelId(java.lang.String str) {
            this.mChannelId = str;
            return this;
        }

        public androidx.car.app.notification.CarAppExtender.Builder setImportance(int i) {
            this.mImportance = i;
            return this;
        }

        public androidx.car.app.notification.CarAppExtender.Builder setSmallIcon(int i) {
            this.mSmallIconResId = i;
            return this;
        }

        public androidx.car.app.notification.CarAppExtender.Builder setContentTitle(java.lang.CharSequence charSequence) {
            this.mContentTitle = (java.lang.CharSequence) java.util.Objects.requireNonNull(charSequence);
            return this;
        }

        public androidx.car.app.notification.CarAppExtender.Builder setContentText(java.lang.CharSequence charSequence) {
            this.mContentText = (java.lang.CharSequence) java.util.Objects.requireNonNull(charSequence);
            return this;
        }

        public androidx.car.app.notification.CarAppExtender.Builder setLargeIcon(android.graphics.Bitmap bitmap) {
            this.mLargeIconBitmap = (android.graphics.Bitmap) java.util.Objects.requireNonNull(bitmap);
            return this;
        }

        public androidx.car.app.notification.CarAppExtender.Builder setContentIntent(android.app.PendingIntent pendingIntent) {
            this.mContentIntent = (android.app.PendingIntent) java.util.Objects.requireNonNull(pendingIntent);
            return this;
        }

        public androidx.car.app.notification.CarAppExtender.Builder setDeleteIntent(android.app.PendingIntent pendingIntent) {
            this.mDeleteIntent = (android.app.PendingIntent) java.util.Objects.requireNonNull(pendingIntent);
            return this;
        }

        public androidx.car.app.notification.CarAppExtender.Builder addAction(int i, java.lang.CharSequence charSequence, android.app.PendingIntent pendingIntent) {
            this.mActions.add(new android.app.Notification.Action(i, (java.lang.CharSequence) java.util.Objects.requireNonNull(charSequence), (android.app.PendingIntent) java.util.Objects.requireNonNull(pendingIntent)));
            return this;
        }

        public androidx.car.app.notification.CarAppExtender.Builder setColor(androidx.car.app.model.CarColor carColor) {
            this.mColor = (androidx.car.app.model.CarColor) java.util.Objects.requireNonNull(carColor);
            return this;
        }

        public androidx.car.app.notification.CarAppExtender build() {
            return new androidx.car.app.notification.CarAppExtender(this);
        }
    }
}
