package com.google.android.apps.auto.sdk.ui;

/* JADX INFO: loaded from: classes2.dex */
public class PagedScrollBarView extends android.widget.FrameLayout implements android.view.View.OnClickListener, android.view.View.OnLongClickListener {
    private int a;
    private final android.widget.ImageView b;
    private final android.widget.ImageView c;
    private final android.widget.ImageView d;
    private final android.view.View e;
    private final android.view.animation.Interpolator f;
    private final int g;
    private final int h;
    private com.google.android.apps.auto.sdk.ui.PagedScrollBarView.PaginationListener i;

    public interface PaginationListener {
        public static final int PAGE_DOWN = 1;
        public static final int PAGE_UP = 0;

        void onPaginate(int i);
    }

    public PagedScrollBarView(android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0);
    }

    public PagedScrollBarView(android.content.Context context, android.util.AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public PagedScrollBarView(android.content.Context context, android.util.AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f = new android.view.animation.AccelerateDecelerateInterpolator();
        ((android.view.LayoutInflater) context.getSystemService("layout_inflater")).inflate(com.google.android.apps.auto.sdk.ui.R.layout.car_paged_scrollbar_buttons, (android.view.ViewGroup) this, true);
        android.widget.ImageView imageView = (android.widget.ImageView) findViewById(com.google.android.apps.auto.sdk.ui.R.id.page_up);
        this.b = imageView;
        imageView.setOnClickListener(this);
        imageView.setOnLongClickListener(this);
        android.widget.ImageView imageView2 = (android.widget.ImageView) findViewById(com.google.android.apps.auto.sdk.ui.R.id.page_down);
        this.c = imageView2;
        imageView2.setOnClickListener(this);
        imageView2.setOnLongClickListener(this);
        this.d = (android.widget.ImageView) findViewById(com.google.android.apps.auto.sdk.ui.R.id.scrollbar_thumb);
        this.e = findViewById(com.google.android.apps.auto.sdk.ui.R.id.filler);
        this.g = getResources().getDimensionPixelSize(com.google.android.apps.auto.sdk.ui.R.dimen.min_thumb_height);
        this.h = getResources().getDimensionPixelSize(com.google.android.apps.auto.sdk.ui.R.dimen.max_thumb_height);
        if (context.getResources().getBoolean(com.google.android.apps.auto.sdk.ui.R.bool.car_true_for_touch)) {
            return;
        }
        imageView.setVisibility(8);
        imageView2.setVisibility(8);
    }

    private final void a(android.view.View view) {
        com.google.android.apps.auto.sdk.ui.PagedScrollBarView.PaginationListener paginationListener = this.i;
        if (paginationListener == null) {
            return;
        }
        paginationListener.onPaginate(view.getId() == com.google.android.apps.auto.sdk.ui.R.id.page_up ? 0 : 1);
    }

    public boolean isDownEnabled() {
        return this.c.isEnabled();
    }

    public boolean isDownPressed() {
        return this.c.isPressed();
    }

    public boolean isUpPressed() {
        return this.b.isPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(android.view.View view) {
        a(view);
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(android.view.View view) {
        a(view);
        return true;
    }

    @java.lang.Deprecated
    public void setAutoDayNightMode() {
        setDayNightStyle(0);
    }

    @java.lang.Deprecated
    public void setDarkMode() {
        setDayNightStyle(3);
    }

    public void setDayNightStyle(int i) {
        int color;
        int color2;
        int i2;
        this.a = i;
        if (i == 0) {
            color = androidx.core.content.ContextCompat.getColor(getContext(), com.google.android.apps.auto.sdk.ui.R.color.car_tint);
            color2 = androidx.core.content.ContextCompat.getColor(getContext(), com.google.android.apps.auto.sdk.ui.R.color.car_scrollbar_thumb);
            i2 = com.google.android.apps.auto.sdk.ui.R.drawable.car_pagination_background;
        } else if (i == 1) {
            color = androidx.core.content.ContextCompat.getColor(getContext(), com.google.android.apps.auto.sdk.ui.R.color.car_tint_inverse);
            color2 = androidx.core.content.ContextCompat.getColor(getContext(), com.google.android.apps.auto.sdk.ui.R.color.car_scrollbar_thumb_inverse);
            i2 = com.google.android.apps.auto.sdk.ui.R.drawable.car_pagination_background_inverse;
        } else if (i == 2) {
            color = androidx.core.content.ContextCompat.getColor(getContext(), com.google.android.apps.auto.sdk.ui.R.color.car_tint_night);
            color2 = androidx.core.content.ContextCompat.getColor(getContext(), com.google.android.apps.auto.sdk.ui.R.color.car_scrollbar_thumb_night);
            i2 = com.google.android.apps.auto.sdk.ui.R.drawable.car_pagination_background_night;
        } else {
            if (i != 3) {
                throw new java.lang.IllegalArgumentException(new java.lang.StringBuilder(34).append("Unknown DayNightStyle: ").append(i).toString());
            }
            color = androidx.core.content.ContextCompat.getColor(getContext(), com.google.android.apps.auto.sdk.ui.R.color.car_tint_day);
            color2 = androidx.core.content.ContextCompat.getColor(getContext(), com.google.android.apps.auto.sdk.ui.R.color.car_scrollbar_thumb_day);
            i2 = com.google.android.apps.auto.sdk.ui.R.drawable.car_pagination_background_day;
        }
        this.d.setBackgroundColor(color2);
        this.b.setColorFilter(color, android.graphics.PorterDuff.Mode.SRC_IN);
        this.b.setBackgroundResource(i2);
        this.c.setColorFilter(color, android.graphics.PorterDuff.Mode.SRC_IN);
        this.c.setBackgroundResource(i2);
    }

    public void setDownEnabled(boolean z) {
        this.c.setEnabled(z);
        this.c.setAlpha(z ? 1.0f : 0.2f);
    }

    @java.lang.Deprecated
    public void setLightMode() {
        setDayNightStyle(2);
    }

    public void setPaginationListener(com.google.android.apps.auto.sdk.ui.PagedScrollBarView.PaginationListener paginationListener) {
        this.i = paginationListener;
    }

    public void setParameters(int i, int i2, int i3, boolean z) {
        int height = (this.e.getHeight() - this.e.getPaddingTop()) - this.e.getPaddingBottom();
        int iMax = java.lang.Math.max(java.lang.Math.min((i3 * height) / i, this.h), this.g);
        int i4 = height - iMax;
        if (isDownEnabled()) {
            i4 = (i4 * i2) / i;
        }
        android.view.ViewGroup.LayoutParams layoutParams = this.d.getLayoutParams();
        if (layoutParams.height != iMax) {
            layoutParams.height = iMax;
            this.d.requestLayout();
        }
        this.d.animate().y(i4).setDuration(z ? 200 : 0).setInterpolator(this.f).start();
    }

    public void setUpEnabled(boolean z) {
        this.b.setEnabled(z);
        this.b.setAlpha(z ? 1.0f : 0.2f);
    }
}
