package com.google.android.apps.auto.sdk.nav;

/* JADX INFO: loaded from: classes2.dex */
public class CarNavExtender implements androidx.core.app.NotificationCompat.Extender {
    public static final int TYPE_HERO = 0;
    public static final int TYPE_NORMAL = 1;
    private boolean a;
    private java.lang.Long b;
    private int c;
    private java.lang.CharSequence d;
    private java.lang.CharSequence e;
    private java.lang.CharSequence f;
    private java.lang.CharSequence g;
    private java.lang.CharSequence h;
    private java.lang.CharSequence i;
    private android.graphics.Bitmap j;
    private int k;
    private int l;
    private android.content.Intent m;
    private android.app.PendingIntent n;
    private int o;
    private int p;
    private boolean q;
    private boolean r;
    private boolean s;

    public CarNavExtender() {
        this.c = 1;
        this.o = 0;
        this.p = 0;
        this.q = true;
    }

    public CarNavExtender(android.app.Notification notification) {
        android.os.Bundle bundle;
        this.c = 1;
        this.o = 0;
        this.p = 0;
        this.q = true;
        android.os.Bundle extras = androidx.core.app.NotificationCompat.getExtras(notification);
        if (extras == null || (bundle = extras.getBundle("android.car.EXTENSIONS")) == null) {
            return;
        }
        this.a = bundle.getBoolean("com.google.android.gms.car.support.CarNavExtender.EXTENDED");
        this.b = (java.lang.Long) bundle.getSerializable("content_id");
        this.c = bundle.getInt("type", 1) == 0 ? 0 : 1;
        this.d = bundle.getCharSequence(androidx.core.app.NotificationCompat.EXTRA_TITLE);
        this.e = bundle.getCharSequence("android.title.night");
        this.f = bundle.getCharSequence(androidx.core.app.NotificationCompat.EXTRA_TEXT);
        this.g = bundle.getCharSequence("android.text.night");
        this.h = bundle.getCharSequence("sub_text");
        this.i = bundle.getCharSequence("sub_text.night");
        this.j = (android.graphics.Bitmap) bundle.getParcelable(androidx.core.app.NotificationCompat.EXTRA_LARGE_ICON);
        this.k = bundle.getInt("action_icon");
        this.l = bundle.getInt("action_icon.night");
        this.m = (android.content.Intent) bundle.getParcelable("content_intent");
        this.n = (android.app.PendingIntent) bundle.getParcelable("content_pending_intent");
        this.o = bundle.getInt("app_color", 0);
        this.p = bundle.getInt("app_night_color", 0);
        this.q = bundle.getBoolean("stream_visibility", true);
        this.r = bundle.getBoolean("heads_up_visibility");
        this.s = bundle.getBoolean("ignore_in_stream");
    }

    public static int getType(android.app.Notification notification) {
        android.os.Bundle bundle;
        android.os.Bundle extras = androidx.core.app.NotificationCompat.getExtras(notification);
        return (extras == null || (bundle = extras.getBundle("android.car.EXTENSIONS")) == null || bundle.getInt("type", 1) != 0) ? 1 : 0;
    }

    public static boolean isExtended(android.app.Notification notification) {
        android.os.Bundle bundle;
        android.os.Bundle extras = androidx.core.app.NotificationCompat.getExtras(notification);
        return (extras == null || (bundle = extras.getBundle("android.car.EXTENSIONS")) == null || !bundle.getBoolean("com.google.android.gms.car.support.CarNavExtender.EXTENDED")) ? false : true;
    }

    @Override // androidx.core.app.NotificationCompat.Extender
    public androidx.core.app.NotificationCompat.Builder extend(androidx.core.app.NotificationCompat.Builder builder) {
        android.os.Bundle bundle = new android.os.Bundle();
        bundle.putBoolean("com.google.android.gms.car.support.CarNavExtender.EXTENDED", true);
        bundle.putSerializable("content_id", this.b);
        bundle.putInt("type", this.c);
        bundle.putCharSequence(androidx.core.app.NotificationCompat.EXTRA_TITLE, this.d);
        bundle.putCharSequence("android.title.night", this.e);
        bundle.putCharSequence(androidx.core.app.NotificationCompat.EXTRA_TEXT, this.f);
        bundle.putCharSequence("android.text.night", this.g);
        bundle.putCharSequence("sub_text", this.h);
        bundle.putCharSequence("sub_text.night", this.i);
        bundle.putParcelable(androidx.core.app.NotificationCompat.EXTRA_LARGE_ICON, this.j);
        bundle.putInt("action_icon", this.k);
        bundle.putInt("action_icon.night", this.l);
        bundle.putParcelable("content_intent", this.m);
        bundle.putParcelable("content_pending_intent", this.n);
        bundle.putInt("app_color", this.o);
        bundle.putInt("app_night_color", this.p);
        bundle.putBoolean("stream_visibility", this.q);
        bundle.putBoolean("heads_up_visibility", this.r);
        bundle.putBoolean("ignore_in_stream", this.s);
        builder.getExtras().putBundle("android.car.EXTENSIONS", bundle);
        return builder;
    }

    @java.lang.Deprecated
    public int getActionIcon() {
        return getActionIconDay();
    }

    public int getActionIconDay() {
        return this.k;
    }

    public int getActionIconNight() {
        return this.l;
    }

    @java.lang.Deprecated
    public int getColor() {
        return getColorDay();
    }

    public int getColorDay() {
        return this.o;
    }

    public int getColorNight() {
        return this.p;
    }

    public java.lang.Long getContentId() {
        return this.b;
    }

    public android.content.Intent getContentIntent() {
        return this.m;
    }

    public android.app.PendingIntent getContentPendingIntent() {
        return this.n;
    }

    @java.lang.Deprecated
    public java.lang.CharSequence getContentText() {
        return getContentTextDay();
    }

    public java.lang.CharSequence getContentTextDay() {
        return this.f;
    }

    public java.lang.CharSequence getContentTextNight() {
        return this.g;
    }

    @java.lang.Deprecated
    public java.lang.CharSequence getContentTitle() {
        return getContentTitleDay();
    }

    public java.lang.CharSequence getContentTitleDay() {
        return this.d;
    }

    public java.lang.CharSequence getContentTitleNight() {
        return this.e;
    }

    public boolean getIgnoreInStream() {
        return this.s;
    }

    public android.graphics.Bitmap getLargeIcon() {
        return this.j;
    }

    @java.lang.Deprecated
    public int getNightColor() {
        return getColorNight();
    }

    public boolean getShowAsHeadsUp() {
        return this.r;
    }

    public boolean getShowInStream() {
        return this.q;
    }

    @java.lang.Deprecated
    public java.lang.CharSequence getSubText() {
        return getSubTextDay();
    }

    public java.lang.CharSequence getSubTextDay() {
        return this.h;
    }

    public java.lang.CharSequence getSubTextNight() {
        return this.i;
    }

    public int getType() {
        return this.c;
    }

    public boolean isExtended() {
        return this.a;
    }

    @java.lang.Deprecated
    public com.google.android.apps.auto.sdk.nav.CarNavExtender setActionIcon(int i) {
        return setActionIconDay(i);
    }

    public com.google.android.apps.auto.sdk.nav.CarNavExtender setActionIconDay(int i) {
        this.k = i;
        return this;
    }

    public com.google.android.apps.auto.sdk.nav.CarNavExtender setActionIconNight(int i) {
        this.l = i;
        return this;
    }

    @java.lang.Deprecated
    public com.google.android.apps.auto.sdk.nav.CarNavExtender setColor(int i) {
        return setColorDay(i);
    }

    public com.google.android.apps.auto.sdk.nav.CarNavExtender setColorDay(int i) {
        this.o = i;
        return this;
    }

    public com.google.android.apps.auto.sdk.nav.CarNavExtender setColorNight(int i) {
        this.p = i;
        return this;
    }

    public com.google.android.apps.auto.sdk.nav.CarNavExtender setContentId(long j) {
        this.b = java.lang.Long.valueOf(j);
        return this;
    }

    public com.google.android.apps.auto.sdk.nav.CarNavExtender setContentIntent(android.content.Intent intent) {
        this.m = intent;
        return this;
    }

    public com.google.android.apps.auto.sdk.nav.CarNavExtender setContentPendingIntent(android.app.PendingIntent pendingIntent) {
        this.n = pendingIntent;
        return this;
    }

    @java.lang.Deprecated
    public com.google.android.apps.auto.sdk.nav.CarNavExtender setContentText(java.lang.CharSequence charSequence) {
        return setContentTextDay(charSequence);
    }

    public com.google.android.apps.auto.sdk.nav.CarNavExtender setContentTextDay(java.lang.CharSequence charSequence) {
        this.f = charSequence;
        return this;
    }

    public com.google.android.apps.auto.sdk.nav.CarNavExtender setContentTextNight(java.lang.CharSequence charSequence) {
        this.g = charSequence;
        return this;
    }

    @java.lang.Deprecated
    public com.google.android.apps.auto.sdk.nav.CarNavExtender setContentTitle(java.lang.CharSequence charSequence) {
        return setContentTitleDay(charSequence);
    }

    public com.google.android.apps.auto.sdk.nav.CarNavExtender setContentTitleDay(java.lang.CharSequence charSequence) {
        this.d = charSequence;
        return this;
    }

    public com.google.android.apps.auto.sdk.nav.CarNavExtender setContentTitleNight(java.lang.CharSequence charSequence) {
        this.e = charSequence;
        return this;
    }

    public com.google.android.apps.auto.sdk.nav.CarNavExtender setIgnoreInStream(boolean z) {
        this.s = z;
        return this;
    }

    public com.google.android.apps.auto.sdk.nav.CarNavExtender setLargeIcon(android.graphics.Bitmap bitmap) {
        this.j = bitmap;
        return this;
    }

    @java.lang.Deprecated
    public com.google.android.apps.auto.sdk.nav.CarNavExtender setNightColor(int i) {
        return setColorNight(i);
    }

    public com.google.android.apps.auto.sdk.nav.CarNavExtender setShowAsHeadsUp(boolean z) {
        this.r = z;
        return this;
    }

    public com.google.android.apps.auto.sdk.nav.CarNavExtender setShowInStream(boolean z) {
        this.q = z;
        return this;
    }

    @java.lang.Deprecated
    public com.google.android.apps.auto.sdk.nav.CarNavExtender setSubText(java.lang.CharSequence charSequence) {
        return setSubTextDay(charSequence);
    }

    public com.google.android.apps.auto.sdk.nav.CarNavExtender setSubTextDay(java.lang.CharSequence charSequence) {
        this.h = charSequence;
        return this;
    }

    public com.google.android.apps.auto.sdk.nav.CarNavExtender setSubTextNight(java.lang.CharSequence charSequence) {
        this.i = charSequence;
        return this;
    }

    public com.google.android.apps.auto.sdk.nav.CarNavExtender setType(int i) {
        this.c = i;
        return this;
    }
}
