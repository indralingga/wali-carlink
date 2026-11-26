package com.google.android.apps.auto.sdk.ui;

/* JADX INFO: loaded from: classes2.dex */
public class PagedListView extends android.widget.FrameLayout {
    public static final int DEFAULT_MAX_CLICKS = 6;
    protected static final int PAGINATION_HOLD_DELAY_MS = 400;
    private final boolean a;
    private final boolean b;
    private final com.google.android.apps.auto.sdk.ui.PagedScrollBarView c;
    private int d;
    private int e;
    private com.google.android.apps.auto.sdk.ui.PagedListView.Decoration f;
    private int g;
    private int h;
    private boolean i;
    private float j;
    private float k;
    private boolean l;
    private boolean m;
    protected androidx.recyclerview.widget.RecyclerView.Adapter<? extends androidx.recyclerview.widget.RecyclerView.ViewHolder> mAdapter;
    protected final android.os.Handler mHandler;
    protected final com.google.android.apps.auto.sdk.ui.CarLayoutManager mLayoutManager;
    protected com.google.android.apps.auto.sdk.ui.PagedListView.OnScrollListener mOnScrollListener;
    protected final java.lang.Runnable mPaginationRunnable;
    protected final com.google.android.apps.auto.sdk.ui.CarRecyclerView mRecyclerView;
    private final androidx.recyclerview.widget.RecyclerView.OnScrollListener n;
    private final java.lang.Runnable o;

    public static class Decoration extends androidx.recyclerview.widget.RecyclerView.ItemDecoration {
        private final boolean a;
        protected final android.content.Context mContext;
        protected final int mDividerHeight;
        protected final android.graphics.Paint mPaint;

        public Decoration(android.content.Context context) {
            this(context, true);
        }

        public Decoration(android.content.Context context, boolean z) {
            this.mContext = context;
            this.a = z;
            this.mPaint = new android.graphics.Paint();
            updateDividerColor();
            this.mDividerHeight = context.getResources().getDimensionPixelSize(com.google.android.apps.auto.sdk.ui.R.dimen.car_divider_height);
        }

        private final android.widget.TextView a(android.view.View view) {
            if (view == null) {
                return null;
            }
            if (view instanceof android.widget.TextView) {
                return (android.widget.TextView) view;
            }
            if (view instanceof android.view.ViewGroup) {
                android.view.ViewGroup viewGroup = (android.view.ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    android.widget.TextView textViewA = a(viewGroup.getChildAt(i));
                    if (textViewA != null) {
                        return textViewA;
                    }
                }
            }
            return null;
        }

        protected int getLeft(android.view.View view) {
            int i = 0;
            if (view != null) {
                android.view.View viewA = a(view);
                if (viewA == null) {
                    viewA = view;
                }
                while (viewA != null && viewA != view) {
                    int left = viewA.getLeft();
                    viewA = (android.view.View) viewA.getParent();
                    i += left;
                }
            }
            return i;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void onDrawOver(android.graphics.Canvas canvas, androidx.recyclerview.widget.RecyclerView recyclerView, androidx.recyclerview.widget.RecyclerView.State state) {
            int left = getLeft(recyclerView.getChildAt(0));
            int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
            if (this.a) {
                canvas.drawRect(left, 0.0f, width, this.mDividerHeight, this.mPaint);
            }
            int childCount = recyclerView.getChildCount();
            for (int i = 0; i < childCount; i++) {
                android.view.View childAt = recyclerView.getChildAt(i);
                int bottom = childAt.getBottom() - ((androidx.recyclerview.widget.RecyclerView.LayoutParams) childAt.getLayoutParams()).bottomMargin;
                int i2 = bottom - this.mDividerHeight;
                if (i2 > 0) {
                    canvas.drawRect(left, i2, width, bottom, this.mPaint);
                }
            }
        }

        public void updateDividerColor() {
            this.mPaint.setColor(this.mContext.getResources().getColor(com.google.android.apps.auto.sdk.ui.R.color.car_list_divider));
        }
    }

    public interface ItemCap {
        void setMaxItems(int i);
    }

    public interface ItemPositionOffset {
        void setPositionOffset(int i);
    }

    public static class OnScrollListener {
        public void onGestureDown() {
        }

        public void onGestureUp() {
        }

        public void onLeaveBottom() {
        }

        public void onPageDown() {
        }

        public void onPageUp() {
        }

        public void onReachBottom() {
        }

        public void onScrollDownButtonClicked() {
        }

        public void onScrollStateChanged(androidx.recyclerview.widget.RecyclerView recyclerView, int i) {
        }

        public void onScrollUpButtonClicked() {
        }

        public void onScrolled(androidx.recyclerview.widget.RecyclerView recyclerView, int i, int i2) {
        }
    }

    public PagedListView(android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0);
    }

    public PagedListView(android.content.Context context, android.util.AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public PagedListView(android.content.Context context, android.util.AttributeSet attributeSet, int i, int i2) {
        this(context, attributeSet, i, i2, 0);
    }

    public PagedListView(android.content.Context context, android.util.AttributeSet attributeSet, int i, int i2, int i3) {
        super(context, attributeSet, i, i2);
        this.mHandler = new android.os.Handler();
        this.d = -1;
        this.e = -1;
        this.f = new com.google.android.apps.auto.sdk.ui.PagedListView.Decoration(getContext());
        this.g = 6;
        this.h = 0;
        com.google.android.apps.auto.sdk.ui.f fVar = new com.google.android.apps.auto.sdk.ui.f(this);
        this.n = fVar;
        this.mPaginationRunnable = new com.google.android.apps.auto.sdk.ui.g(this);
        this.o = new com.google.android.apps.auto.sdk.ui.h(this);
        android.view.LayoutInflater.from(context).inflate(i3 == 0 ? com.google.android.apps.auto.sdk.ui.R.layout.car_paged_recycler_view : i3, (android.view.ViewGroup) this, true);
        android.widget.FrameLayout frameLayout = (android.widget.FrameLayout) findViewById(com.google.android.apps.auto.sdk.ui.R.id.max_width_layout);
        android.content.res.TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.google.android.apps.auto.sdk.ui.R.styleable.PagedListView, i, i2);
        com.google.android.apps.auto.sdk.ui.CarRecyclerView carRecyclerView = (com.google.android.apps.auto.sdk.ui.CarRecyclerView) findViewById(com.google.android.apps.auto.sdk.ui.R.id.recycler_view);
        this.mRecyclerView = carRecyclerView;
        carRecyclerView.setFadeLastItem(typedArrayObtainStyledAttributes.getBoolean(com.google.android.apps.auto.sdk.ui.R.styleable.PagedListView_fadeLastItem, false));
        boolean z = typedArrayObtainStyledAttributes.getBoolean(com.google.android.apps.auto.sdk.ui.R.styleable.PagedListView_offsetRows, false);
        this.e = getDefaultMaxPages();
        com.google.android.apps.auto.sdk.ui.CarLayoutManager carLayoutManager = new com.google.android.apps.auto.sdk.ui.CarLayoutManager(context);
        this.mLayoutManager = carLayoutManager;
        carLayoutManager.setOffsetRows(z);
        carRecyclerView.setLayoutManager(carLayoutManager);
        carRecyclerView.addItemDecoration(this.f);
        carRecyclerView.setOnScrollListener(fVar);
        carRecyclerView.getRecycledViewPool().setMaxRecycledViews(0, 12);
        carRecyclerView.setItemAnimator(new com.google.android.apps.auto.sdk.ui.a(carLayoutManager));
        setClickable(true);
        setFocusable(false);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(com.google.android.apps.auto.sdk.ui.R.styleable.PagedListView_scrollBarEnabled, true);
        this.a = z2;
        com.google.android.apps.auto.sdk.ui.PagedScrollBarView pagedScrollBarView = (com.google.android.apps.auto.sdk.ui.PagedScrollBarView) findViewById(com.google.android.apps.auto.sdk.ui.R.id.paged_scroll_view);
        this.c = pagedScrollBarView;
        pagedScrollBarView.setPaginationListener(new com.google.android.apps.auto.sdk.ui.e(this));
        pagedScrollBarView.setVisibility(z2 ? 0 : 8);
        boolean z3 = typedArrayObtainStyledAttributes.getBoolean(com.google.android.apps.auto.sdk.ui.R.styleable.PagedListView_rightGutterEnabled, false);
        this.b = z3;
        if (z3 || !z2) {
            android.widget.FrameLayout.LayoutParams layoutParams = (android.widget.FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            if (z3) {
                layoutParams.rightMargin = getResources().getDimensionPixelSize(com.google.android.apps.auto.sdk.ui.R.dimen.car_card_margin);
            }
            if (!z2) {
                layoutParams.setMarginStart(0);
            }
            frameLayout.setLayoutParams(layoutParams);
        }
        setDayNightStyle(0);
        typedArrayObtainStyledAttributes.recycle();
    }

    public void addItemDecoration(androidx.recyclerview.widget.RecyclerView.ItemDecoration itemDecoration) {
        this.mRecyclerView.addItemDecoration(itemDecoration);
    }

    public void addOnItemTouchListener(androidx.recyclerview.widget.RecyclerView.OnItemTouchListener onItemTouchListener) {
        this.mRecyclerView.addOnItemTouchListener(onItemTouchListener);
    }

    protected int calculateMaxItemCount() {
        int i;
        android.view.View childAt = this.mLayoutManager.getChildAt(0);
        if (childAt == null || childAt.getHeight() == 0 || (i = this.e) < 0) {
            return -1;
        }
        return this.d * i;
    }

    public android.view.View findViewByPosition(int i) {
        return this.mLayoutManager.findViewByPosition(i);
    }

    public androidx.recyclerview.widget.RecyclerView.Adapter<? extends androidx.recyclerview.widget.RecyclerView.ViewHolder> getAdapter() {
        return this.mRecyclerView.getAdapter();
    }

    protected int getDefaultMaxPages() {
        return this.g - 1;
    }

    public int getFirstFullyVisibleChildPosition() {
        return this.mLayoutManager.getFirstFullyVisibleChildPosition();
    }

    public int getLastFullyVisibleChildPosition() {
        return this.mLayoutManager.getLastFullyVisibleChildPosition();
    }

    public androidx.recyclerview.widget.RecyclerView.ViewHolder getLastViewHolder() {
        android.view.View lastFullyVisibleChild = this.mLayoutManager.getLastFullyVisibleChild();
        if (lastFullyVisibleChild == null) {
            return null;
        }
        int position = this.mLayoutManager.getPosition(lastFullyVisibleChild);
        androidx.recyclerview.widget.RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = getRecyclerView().findViewHolderForAdapterPosition(position + 1);
        return viewHolderFindViewHolderForAdapterPosition == null ? getRecyclerView().findViewHolderForAdapterPosition(position) : viewHolderFindViewHolderForAdapterPosition;
    }

    public int getMaxPages() {
        return this.e;
    }

    public int getPage(int i) {
        int i2 = this.d;
        if (i2 == -1) {
            return -1;
        }
        if (i2 == 0) {
            return 0;
        }
        return i / i2;
    }

    public com.google.android.apps.auto.sdk.ui.CarRecyclerView getRecyclerView() {
        return this.mRecyclerView;
    }

    public int getRowsPerPage() {
        return this.d;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mHandler.removeCallbacks(this.o);
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(android.view.MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        android.util.Log.v("PagedListView", "onGenericMotionEvent");
        if (getResources().getBoolean(com.google.android.apps.auto.sdk.ui.R.bool.car_true_for_touch) || getResources().getBoolean(com.google.android.apps.auto.sdk.ui.R.bool.has_wheel)) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 2) {
            float y = motionEvent.getY() - this.j;
            float y2 = motionEvent.getY() - this.k;
            if (this.l && y != 0.0d) {
                int iSignum = (int) java.lang.Math.signum(y);
                android.view.View focusedChild = this.mRecyclerView.getFocusedChild();
                if (focusedChild != null) {
                    int position = this.mLayoutManager.getPosition(focusedChild);
                    if (java.lang.Math.max(java.lang.Math.min(iSignum + position, this.mLayoutManager.getItemCount() - 1), 0) != position) {
                        this.m = true;
                    }
                }
                this.l = false;
            }
            z2 = this.m && java.lang.Math.abs(y) >= 15.0f;
            if ((y < 0.0f || y2 < 0.0f) && (y > 0.0f || y2 > 0.0f)) {
                z = true;
            } else {
                if (((int) (y / 50.0f)) != ((int) ((this.k - this.j) / 50.0f))) {
                    int iSignum2 = (int) java.lang.Math.signum(y);
                    android.view.View focusedChild2 = this.mRecyclerView.getFocusedChild();
                    if (focusedChild2 != null) {
                        int position2 = this.mLayoutManager.getPosition(focusedChild2);
                        int iMax = java.lang.Math.max(java.lang.Math.min(iSignum2 + position2, this.mLayoutManager.getItemCount() - 1), 0);
                        if (iMax != position2) {
                            com.google.android.apps.auto.sdk.ui.CarRecyclerView carRecyclerView = this.mRecyclerView;
                            com.google.android.apps.auto.sdk.ui.CarLayoutManager carLayoutManager = this.mLayoutManager;
                            android.view.View childAt = carRecyclerView.getChildAt(iMax - carLayoutManager.getPosition(carLayoutManager.getChildAt(0)));
                            if (childAt != null) {
                                childAt.requestFocus();
                            }
                        }
                    }
                }
                z = false;
            }
            this.k = motionEvent.getY();
        } else {
            z = false;
            z2 = false;
        }
        if (z || action == 0) {
            this.j = motionEvent.getY();
            this.k = motionEvent.getY();
            this.l = true;
            this.m = false;
            if (action == 0) {
                return false;
            }
        }
        return z2;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(android.view.MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.mLayoutManager.setRowOffsetMode(1);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        android.view.View focusedChild = this.mLayoutManager.getFocusedChild();
        android.view.View childAt = this.mLayoutManager.getChildAt(0);
        super.onLayout(z, i, i2, i3, i4);
        androidx.recyclerview.widget.RecyclerView.Adapter<? extends androidx.recyclerview.widget.RecyclerView.ViewHolder> adapter = this.mAdapter;
        if (adapter != null) {
            int itemCount = adapter.getItemCount();
            if (android.util.Log.isLoggable("PagedListView", 3)) {
                android.util.Log.d("PagedListView", java.lang.String.format("onLayout hasFocus: %s, mLastItemCount: %s, itemCount: %s, focusedChild: %s, firstBorn: %s, isInTouchMode: %s, mNeedsFocus: %s", java.lang.Boolean.valueOf(hasFocus()), java.lang.Integer.valueOf(this.h), java.lang.Integer.valueOf(itemCount), focusedChild, childAt, java.lang.Boolean.valueOf(isInTouchMode()), java.lang.Boolean.valueOf(this.i)));
            }
            updateMaxItems();
            if (this.i && itemCount > 0) {
                if (focusedChild == null) {
                    requestFocus();
                }
                this.i = false;
            }
            if (itemCount > this.h && focusedChild == childAt && getContext().getResources().getBoolean(com.google.android.apps.auto.sdk.ui.R.bool.has_wheel)) {
                requestFocus();
            }
            this.h = itemCount;
        }
        updatePaginationButtons(false);
    }

    public int positionOf(android.view.View view) {
        if (view == null || view.getParent() != this.mRecyclerView) {
            return -1;
        }
        return this.mLayoutManager.getPosition(view);
    }

    public void removeDefaultItemDecoration() {
        this.mRecyclerView.removeItemDecoration(this.f);
    }

    public void removeItemDecoration(androidx.recyclerview.widget.RecyclerView.ItemDecoration itemDecoration) {
        this.mRecyclerView.removeItemDecoration(itemDecoration);
    }

    public void removeOnItemTouchListener(androidx.recyclerview.widget.RecyclerView.OnItemTouchListener onItemTouchListener) {
        this.mRecyclerView.removeOnItemTouchListener(onItemTouchListener);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(android.view.View view, android.view.View view2) {
        super.requestChildFocus(view, view2);
        this.mLayoutManager.setRowOffsetMode(0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i, android.graphics.Rect rect) {
        if (getContext().getResources().getBoolean(com.google.android.apps.auto.sdk.ui.R.bool.has_wheel)) {
            this.i = true;
        }
        return super.requestFocus(i, rect);
    }

    public void resetMaxPages() {
        this.e = getDefaultMaxPages();
        updateMaxItems();
    }

    public void scrollToPosition(int i) {
        this.mLayoutManager.scrollToPosition(i);
        this.mHandler.post(this.o);
    }

    public void setAdapter(androidx.recyclerview.widget.RecyclerView.Adapter<? extends androidx.recyclerview.widget.RecyclerView.ViewHolder> adapter) {
        if (!(adapter instanceof com.google.android.apps.auto.sdk.ui.PagedListView.ItemCap)) {
            java.lang.String canonicalName = adapter.getClass().getCanonicalName();
            throw new java.lang.IllegalArgumentException(new java.lang.StringBuilder(java.lang.String.valueOf(canonicalName).length() + 40).append("ERROR: adapter [").append(canonicalName).append("] MUST implement ItemCap").toString());
        }
        this.mAdapter = adapter;
        this.mRecyclerView.setAdapter(adapter);
        updateMaxItems();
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
        this.c.setDayNightStyle(i);
        this.f.updateDividerColor();
    }

    public void setDefaultItemDecoration(com.google.android.apps.auto.sdk.ui.PagedListView.Decoration decoration) {
        removeDefaultItemDecoration();
        this.f = decoration;
        addItemDecoration(decoration);
    }

    public void setDefaultMaxPages(int i) {
        this.g = i;
    }

    @java.lang.Deprecated
    public void setLightMode() {
        setDayNightStyle(2);
    }

    public void setListViewStartEndPadding(int i, int i2) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(com.google.android.apps.auto.sdk.ui.R.dimen.car_card_margin);
        int iMax = java.lang.Math.max(i - (this.a ? dimensionPixelSize : 0), 0);
        if (!this.b) {
            dimensionPixelSize = 0;
        }
        int iMax2 = java.lang.Math.max(i2 - dimensionPixelSize, 0);
        com.google.android.apps.auto.sdk.ui.CarRecyclerView carRecyclerView = this.mRecyclerView;
        carRecyclerView.setPaddingRelative(iMax, carRecyclerView.getPaddingTop(), iMax2, this.mRecyclerView.getPaddingBottom());
        com.google.android.apps.auto.sdk.ui.CarRecyclerView carRecyclerView2 = this.mRecyclerView;
        carRecyclerView2.setClipToPadding(carRecyclerView2.getClipChildren());
    }

    public void setMaxPages(int i) {
        this.e = i;
        updateMaxItems();
    }

    public void setOnScrollListener(com.google.android.apps.auto.sdk.ui.PagedListView.OnScrollListener onScrollListener) {
        this.mOnScrollListener = onScrollListener;
        this.mLayoutManager.setOnScrollListener(onScrollListener);
    }

    protected boolean shouldEnablePageDownButton() {
        return !this.mLayoutManager.isAtBottom();
    }

    protected boolean shouldEnablePageUpButton() {
        return !this.mLayoutManager.isAtTop();
    }

    protected void updateMaxItems() {
        androidx.recyclerview.widget.RecyclerView.Adapter<? extends androidx.recyclerview.widget.RecyclerView.ViewHolder> adapter = this.mAdapter;
        if (adapter == null) {
            return;
        }
        int itemCount = adapter.getItemCount();
        updateRowsPerPage();
        ((com.google.android.apps.auto.sdk.ui.PagedListView.ItemCap) this.mAdapter).setMaxItems(calculateMaxItemCount());
        int itemCount2 = this.mAdapter.getItemCount();
        if (itemCount2 != itemCount) {
            androidx.recyclerview.widget.RecyclerView.Adapter<? extends androidx.recyclerview.widget.RecyclerView.ViewHolder> adapter2 = this.mAdapter;
            if (itemCount2 < itemCount) {
                adapter2.notifyItemRangeRemoved(itemCount2, itemCount - itemCount2);
            } else {
                adapter2.notifyItemRangeInserted(itemCount, itemCount2 - itemCount);
            }
        }
    }

    protected void updatePaginationButtons(boolean z) {
        com.google.android.apps.auto.sdk.ui.PagedScrollBarView pagedScrollBarView;
        int i;
        if (this.a) {
            if ((this.mLayoutManager.isAtTop() && this.mLayoutManager.isAtBottom()) || this.mLayoutManager.getItemCount() == 0) {
                pagedScrollBarView = this.c;
                i = 4;
            } else {
                pagedScrollBarView = this.c;
                i = 0;
            }
            pagedScrollBarView.setVisibility(i);
            this.c.setUpEnabled(shouldEnablePageUpButton());
            this.c.setDownEnabled(shouldEnablePageDownButton());
            this.c.setParameters(this.mRecyclerView.computeVerticalScrollRange(), this.mRecyclerView.computeVerticalScrollOffset(), this.mRecyclerView.computeVerticalScrollExtent(), z);
            invalidate();
        }
    }

    protected void updateRowsPerPage() {
        android.view.View childAt = this.mLayoutManager.getChildAt(0);
        if (childAt == null || childAt.getHeight() == 0) {
            this.d = 1;
        } else {
            this.d = java.lang.Math.max(1, (getHeight() - getPaddingTop()) / childAt.getHeight());
        }
    }
}
