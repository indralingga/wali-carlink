package com.google.android.apps.auto.sdk.notification;

/* JADX INFO: loaded from: classes2.dex */
public class CarNotificationExtender implements androidx.core.app.NotificationCompat.Extender {
    private boolean a;
    private java.lang.Long b;
    private java.lang.CharSequence c;
    private java.lang.CharSequence d;
    private android.graphics.Bitmap e;
    private int f;
    private android.content.Intent g;
    private int h;
    private int i;
    private boolean j;

    public static class Builder {
        private final com.google.android.apps.auto.sdk.notification.CarNotificationExtender a = new com.google.android.apps.auto.sdk.notification.CarNotificationExtender((byte) 0);

        public com.google.android.apps.auto.sdk.notification.CarNotificationExtender build() {
            if (android.text.TextUtils.isEmpty(this.a.c)) {
                throw new java.lang.IllegalArgumentException("A title is required.");
            }
            if (this.a.f == 0) {
                throw new java.lang.IllegalArgumentException("An action icon is required");
            }
            if (this.a.j && this.a.e == null) {
                throw new java.lang.IllegalArgumentException("A thumbnail icon is required for heads up notification.");
            }
            return this.a;
        }

        public com.google.android.apps.auto.sdk.notification.CarNotificationExtender.Builder setActionIconResId(int i) {
            this.a.f = i;
            return this;
        }

        public com.google.android.apps.auto.sdk.notification.CarNotificationExtender.Builder setActionIntent(android.content.Intent intent) {
            this.a.g = intent;
            return this;
        }

        public com.google.android.apps.auto.sdk.notification.CarNotificationExtender.Builder setBackgroundColor(int i) {
            this.a.h = i;
            return this;
        }

        public com.google.android.apps.auto.sdk.notification.CarNotificationExtender.Builder setContentId(long j) {
            this.a.b = java.lang.Long.valueOf(j);
            return this;
        }

        public com.google.android.apps.auto.sdk.notification.CarNotificationExtender.Builder setNightBackgroundColor(int i) {
            this.a.i = i;
            return this;
        }

        public com.google.android.apps.auto.sdk.notification.CarNotificationExtender.Builder setShouldShowAsHeadsUp(boolean z) {
            this.a.j = z;
            return this;
        }

        public com.google.android.apps.auto.sdk.notification.CarNotificationExtender.Builder setSubtitle(java.lang.CharSequence charSequence) {
            this.a.d = charSequence;
            return this;
        }

        public com.google.android.apps.auto.sdk.notification.CarNotificationExtender.Builder setThumbnail(android.graphics.Bitmap bitmap) {
            this.a.e = bitmap;
            return this;
        }

        public com.google.android.apps.auto.sdk.notification.CarNotificationExtender.Builder setTitle(java.lang.CharSequence charSequence) {
            this.a.c = charSequence;
            return this;
        }
    }

    private CarNotificationExtender() {
        this.h = 0;
        this.i = 0;
    }

    /* synthetic */ CarNotificationExtender(byte b) {
        this();
    }

    public CarNotificationExtender(android.app.Notification notification) {
        this.h = 0;
        this.i = 0;
        android.os.Bundle bundle = androidx.core.app.NotificationCompat.getExtras(notification) == null ? null : androidx.core.app.NotificationCompat.getExtras(notification).getBundle("android.car.EXTENSIONS");
        if (bundle != null) {
            this.a = bundle.getBoolean("com.google.android.gms.car.support.CarNotificationExtender.EXTENDED");
            this.b = (java.lang.Long) bundle.getSerializable("content_id");
            this.c = bundle.getCharSequence(androidx.core.app.NotificationCompat.EXTRA_TITLE);
            this.d = bundle.getCharSequence("subtitle");
            this.e = (android.graphics.Bitmap) bundle.getParcelable("thumbnail");
            this.f = bundle.getInt("action_icon");
            this.g = (android.content.Intent) bundle.getParcelable("content_intent");
            this.h = bundle.getInt("app_color", 0);
            this.i = bundle.getInt("app_night_color", 0);
            this.j = bundle.getBoolean("heads_up_visibility");
        }
    }

    @Override // androidx.core.app.NotificationCompat.Extender
    public androidx.core.app.NotificationCompat.Builder extend(androidx.core.app.NotificationCompat.Builder builder) {
        android.os.Bundle bundle = new android.os.Bundle();
        bundle.putBoolean("com.google.android.gms.car.support.CarNotificationExtender.EXTENDED", true);
        bundle.putSerializable("content_id", this.b);
        bundle.putCharSequence(androidx.core.app.NotificationCompat.EXTRA_TITLE, this.c);
        bundle.putCharSequence("subtitle", this.d);
        bundle.putParcelable("thumbnail", this.e);
        bundle.putInt("action_icon", this.f);
        bundle.putParcelable("content_intent", this.g);
        bundle.putInt("app_color", this.h);
        bundle.putInt("app_night_color", this.i);
        bundle.putBoolean("heads_up_visibility", this.j);
        builder.getExtras().putBundle("android.car.EXTENSIONS", bundle);
        return builder;
    }

    public int getActionIconResId() {
        return this.f;
    }

    public android.content.Intent getActionIntent() {
        return this.g;
    }

    public int getBackgroundColor() {
        return this.h;
    }

    public java.lang.Long getContentId() {
        return this.b;
    }

    public int getNightBackgroundColor() {
        return this.i;
    }

    public boolean getShouldShowAsHeadsUp() {
        return this.j;
    }

    public java.lang.CharSequence getSubtitle() {
        return this.d;
    }

    public android.graphics.Bitmap getThumbnail() {
        return this.e;
    }

    public java.lang.CharSequence getTitle() {
        return this.c;
    }

    public boolean isExtended() {
        return this.a;
    }
}
