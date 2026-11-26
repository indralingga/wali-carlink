package com.google.android.apps.auto.sdk;

/* JADX INFO: loaded from: classes2.dex */
public class SearchItem extends com.google.android.apps.auto.sdk.a {
    public static final android.os.Parcelable.Creator<com.google.android.apps.auto.sdk.SearchItem> CREATOR = new com.google.android.apps.auto.sdk.b(com.google.android.apps.auto.sdk.SearchItem.class);
    private int a;
    private android.os.Bundle b;
    private java.lang.CharSequence c;
    private java.lang.CharSequence d;
    private java.lang.CharSequence e;
    private java.lang.CharSequence f;
    private int g;
    private android.graphics.Bitmap h;

    public static class Builder {
        private com.google.android.apps.auto.sdk.SearchItem a = new com.google.android.apps.auto.sdk.SearchItem();

        public com.google.android.apps.auto.sdk.SearchItem build() {
            if (android.text.TextUtils.isEmpty(this.a.c)) {
                throw new java.lang.IllegalArgumentException("SearchItem title must be non-empty");
            }
            boolean z = (android.text.TextUtils.isEmpty(this.a.d) && android.text.TextUtils.isEmpty(this.a.e) && android.text.TextUtils.isEmpty(this.a.f) && this.a.g == 0) ? false : true;
            if (this.a.a == 1 && z) {
                throw new java.lang.IllegalArgumentException("Search suggestion can only contain title");
            }
            if (this.a.getIconBitmap() == null || this.a.getIconResId() == 0) {
                return this.a;
            }
            throw new java.lang.IllegalArgumentException("Cannot set both icon resId and bitmap");
        }

        public com.google.android.apps.auto.sdk.SearchItem.Builder setDescription(java.lang.CharSequence charSequence) {
            this.a.e = charSequence;
            return this;
        }

        public com.google.android.apps.auto.sdk.SearchItem.Builder setExtras(android.os.Bundle bundle) {
            this.a.b = bundle;
            return this;
        }

        public com.google.android.apps.auto.sdk.SearchItem.Builder setIconBitmap(android.graphics.Bitmap bitmap) {
            this.a.h = bitmap;
            return this;
        }

        public com.google.android.apps.auto.sdk.SearchItem.Builder setIconResId(int i) {
            this.a.g = i;
            return this;
        }

        public com.google.android.apps.auto.sdk.SearchItem.Builder setSubDescription(java.lang.CharSequence charSequence) {
            this.a.f = charSequence;
            return this;
        }

        public com.google.android.apps.auto.sdk.SearchItem.Builder setSubtitle(java.lang.CharSequence charSequence) {
            this.a.d = charSequence;
            return this;
        }

        public com.google.android.apps.auto.sdk.SearchItem.Builder setTitle(java.lang.CharSequence charSequence) {
            this.a.c = charSequence;
            return this;
        }

        public com.google.android.apps.auto.sdk.SearchItem.Builder setType(int i) {
            this.a.a = i;
            return this;
        }
    }

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface Type {
        public static final int SEARCH_RESULT = 0;
        public static final int SUGGESTION = 1;
    }

    SearchItem() {
    }

    public java.lang.CharSequence getDescription() {
        return this.e;
    }

    public android.os.Bundle getExtras() {
        return this.b;
    }

    public android.graphics.Bitmap getIconBitmap() {
        return this.h;
    }

    public int getIconResId() {
        return this.g;
    }

    public java.lang.CharSequence getSubDescription() {
        return this.f;
    }

    public java.lang.CharSequence getSubtitle() {
        return this.d;
    }

    public java.lang.CharSequence getTitle() {
        return this.c;
    }

    public int getType() {
        return this.a;
    }

    @Override // com.google.android.apps.auto.sdk.a
    protected void readFromBundle(android.os.Bundle bundle) {
        this.a = bundle.getInt("type");
        this.b = bundle.getBundle("extras");
        java.lang.CharSequence charSequence = bundle.getCharSequence("title");
        this.c = charSequence;
        if (charSequence != null) {
            this.c = charSequence.toString();
        }
        java.lang.CharSequence charSequence2 = bundle.getCharSequence("subtitle");
        this.d = charSequence2;
        if (charSequence2 != null) {
            this.d = charSequence2.toString();
        }
        this.e = bundle.getCharSequence("description");
        this.f = bundle.getCharSequence("sub_description");
        this.g = bundle.getInt("icon_res_id");
        this.h = (android.graphics.Bitmap) bundle.getParcelable("icon_bitmap_id");
    }

    @Override // com.google.android.apps.auto.sdk.a
    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder("[SearchItem type ");
        sb.append(this.a).append(", extras ").append(this.b).append(", title ").append(this.c).append(", subtitle ").append(this.d).append(", description ").append(this.e).append(", sub-description ").append(this.f).append(", iconResId ").append(this.g).append(", iconBitmap ").append(this.h).append("]");
        return sb.toString();
    }

    @Override // com.google.android.apps.auto.sdk.a
    protected void writeToBundle(android.os.Bundle bundle) {
        bundle.putInt("type", this.a);
        bundle.putBundle("extras", this.b);
        bundle.putCharSequence("title", this.c);
        bundle.putCharSequence("subtitle", this.d);
        bundle.putCharSequence("description", this.e);
        bundle.putCharSequence("sub_description", this.f);
        bundle.putInt("icon_res_id", this.g);
        bundle.putParcelable("icon_bitmap_id", this.h);
    }
}
