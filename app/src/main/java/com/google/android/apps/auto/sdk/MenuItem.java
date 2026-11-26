package com.google.android.apps.auto.sdk;

/* JADX INFO: loaded from: classes2.dex */
public class MenuItem extends com.google.android.apps.auto.sdk.a {
    public static final android.os.Parcelable.Creator<com.google.android.apps.auto.sdk.MenuItem> CREATOR = new com.google.android.apps.auto.sdk.b(com.google.android.apps.auto.sdk.MenuItem.class);
    private int a = -1;
    private int b;
    private android.os.Bundle c;
    private java.lang.CharSequence d;
    private java.lang.CharSequence e;
    private int f;
    private int g;
    private android.graphics.Bitmap h;
    private android.net.Uri i;
    private int j;
    private int k;
    private boolean l;
    private boolean m;
    private boolean n;
    private android.widget.RemoteViews o;
    private char p;

    public static class Builder {
        private com.google.android.apps.auto.sdk.MenuItem a;

        public Builder() {
            this.a = new com.google.android.apps.auto.sdk.MenuItem();
        }

        public Builder(com.google.android.apps.auto.sdk.MenuItem menuItem) {
            android.os.Bundle bundle = new android.os.Bundle();
            menuItem.writeToBundle(bundle);
            com.google.android.apps.auto.sdk.MenuItem menuItem2 = new com.google.android.apps.auto.sdk.MenuItem();
            this.a = menuItem2;
            menuItem2.readFromBundle(bundle);
        }

        public com.google.android.apps.auto.sdk.MenuItem build() {
            if (android.text.TextUtils.isEmpty(this.a.d)) {
                android.util.Log.w("CSL.MenuItem", "MenuItem title should be non-empty");
            }
            if (this.a.b != 1 && this.a.n) {
                throw new java.lang.IllegalArgumentException("MenuItem is not a checkbox type but is checked");
            }
            if (this.a.b != 3 && this.a.o != null) {
                throw new java.lang.IllegalArgumentException("The menu is not a special view, but has remote views");
            }
            int i = this.a.getIconBitmap() != null ? 1 : 0;
            if ((this.a.getIconResId() != 0 ? 1 : 0) + i + (this.a.b() != null ? 1 : 0) > 1) {
                throw new java.lang.IllegalArgumentException("Cannot set multiple icon types.");
            }
            if (this.a.j == 0 || this.a.b == 0) {
                return this.a;
            }
            throw new java.lang.IllegalArgumentException("Cannot set right icon on non ITEM types.");
        }

        public com.google.android.apps.auto.sdk.MenuItem.Builder setChecked(boolean z) {
            this.a.n = z;
            return this;
        }

        public com.google.android.apps.auto.sdk.MenuItem.Builder setExtras(android.os.Bundle bundle) {
            this.a.c = bundle;
            return this;
        }

        public com.google.android.apps.auto.sdk.MenuItem.Builder setIconBitmap(android.graphics.Bitmap bitmap) {
            this.a.h = bitmap;
            return this;
        }

        public com.google.android.apps.auto.sdk.MenuItem.Builder setIconResId(int i) {
            this.a.f = i;
            return this;
        }

        public com.google.android.apps.auto.sdk.MenuItem.Builder setSubtitle(java.lang.CharSequence charSequence) {
            this.a.e = charSequence;
            return this;
        }

        public com.google.android.apps.auto.sdk.MenuItem.Builder setTitle(java.lang.CharSequence charSequence) {
            this.a.d = charSequence;
            return this;
        }

        public com.google.android.apps.auto.sdk.MenuItem.Builder setType(int i) {
            this.a.b = i;
            return this;
        }
    }

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface Type {
        public static final int CHECKBOX = 1;
        public static final int ITEM = 0;
        public static final int SUBMENU = 2;
    }

    MenuItem() {
    }

    public final int a() {
        return this.a;
    }

    final void a(int i) {
        this.a = i;
    }

    final void a(boolean z) {
        if (this.b != 1) {
            throw new java.lang.IllegalArgumentException("MenuItem is not a checkbox type");
        }
        this.n = z;
    }

    public final android.net.Uri b() {
        return this.i;
    }

    public android.os.Bundle getExtras() {
        return this.c;
    }

    public android.graphics.Bitmap getIconBitmap() {
        return this.h;
    }

    public int getIconResId() {
        return this.f;
    }

    public java.lang.CharSequence getSubtitle() {
        return this.e;
    }

    public java.lang.CharSequence getTitle() {
        return this.d;
    }

    public int getType() {
        return this.b;
    }

    public boolean isChecked() {
        return this.n;
    }

    @Override // com.google.android.apps.auto.sdk.a
    protected void readFromBundle(android.os.Bundle bundle) {
        this.a = bundle.getInt("position", -2);
        this.b = bundle.getInt("type");
        this.c = bundle.getBundle("extras");
        java.lang.CharSequence charSequence = bundle.getCharSequence("title");
        this.d = charSequence;
        if (charSequence != null) {
            this.d = charSequence.toString();
        }
        java.lang.CharSequence charSequence2 = bundle.getCharSequence("subtitle");
        this.e = charSequence2;
        if (charSequence2 != null) {
            this.e = charSequence2.toString();
        }
        this.f = bundle.getInt("icon_res_id");
        this.l = bundle.containsKey("has_icon_tint_color") ? bundle.getBoolean("has_icon_tint_color") : bundle.containsKey("icon_tint_color");
        this.g = bundle.getInt("icon_tint_color");
        this.h = (android.graphics.Bitmap) bundle.getParcelable("icon_bitmap_id");
        this.i = (android.net.Uri) bundle.getParcelable("icon_uri");
        this.j = bundle.getInt("right_icon_uri_res_id");
        this.m = bundle.containsKey("has_right_icon_tint_color") ? bundle.getBoolean("has_right_icon_tint_color") : bundle.containsKey("right_icon_tint_color");
        this.k = bundle.getInt("right_icon_tint_color");
        this.n = bundle.getBoolean("is_checked");
        this.o = (android.widget.RemoteViews) bundle.getParcelable("remote_views");
        this.p = bundle.getChar("normalized_title_initial");
    }

    @Override // com.google.android.apps.auto.sdk.a
    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder("[MenuItem ");
        sb.append(this.a).append(", type ").append(this.b).append(", extras ").append(this.c).append(", title ").append(this.d).append(", subtitle ").append(this.e).append(", iconResId ").append(this.f).append(", hasIconTintColor").append(this.l).append(", iconTintColor ").append(this.g).append(", iconBitmap ").append(this.h).append(", iconUri ").append(this.i).append(", rightIconResId ").append(this.j).append(", hasRightIconTintColor").append(this.m).append(", rightIconTintColor ").append(this.k).append(", isChecked ").append(this.n).append(", remoteViews ").append(this.o).append(", normalizedTitleInitial ").append(this.p).append("]");
        return sb.toString();
    }

    @Override // com.google.android.apps.auto.sdk.a
    protected void writeToBundle(android.os.Bundle bundle) {
        bundle.putInt("position", this.a);
        bundle.putInt("type", this.b);
        bundle.putBundle("extras", this.c);
        bundle.putCharSequence("title", this.d);
        bundle.putCharSequence("subtitle", this.e);
        bundle.putInt("icon_res_id", this.f);
        bundle.putBoolean("has_icon_tint_color", this.l);
        bundle.putInt("icon_tint_color", this.g);
        bundle.putParcelable("icon_bitmap_id", this.h);
        bundle.putParcelable("icon_uri", this.i);
        bundle.putInt("right_icon_uri_res_id", this.j);
        bundle.putBoolean("has_right_icon_tint_color", this.m);
        bundle.putInt("right_icon_tint_color", this.k);
        bundle.putBoolean("is_checked", this.n);
        bundle.putParcelable("remote_views", this.o);
        bundle.putChar("normalized_title_initial", this.p);
    }
}
