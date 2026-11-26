package com.google.android.apps.auto.sdk.ui;

/* JADX INFO: loaded from: classes2.dex */
public class CarLayoutManager extends androidx.recyclerview.widget.RecyclerView.LayoutManager {
    public static final int ROW_OFFSET_MODE_INDIVIDUAL = 0;
    public static final int ROW_OFFSET_MODE_PAGE = 1;
    private final android.content.Context b;
    private com.google.android.apps.auto.sdk.ui.CarLayoutManager.a f;
    private com.google.android.apps.auto.sdk.ui.PagedListView.OnScrollListener g;
    private boolean i;
    private android.util.LruCache<android.view.View, com.google.android.apps.auto.sdk.ui.CarLayoutManager.b> q;
    private final android.view.animation.AccelerateInterpolator a = new android.view.animation.AccelerateInterpolator(2.0f);
    private boolean c = false;
    private int d = 1;
    private int e = 0;
    private int h = 0;
    private int j = 0;
    private int k = -1;
    private int l = -1;
    private int m = -1;
    private int n = -1;
    private int o = 1;
    private int p = 0;
    private int r = -1;

    final class a extends androidx.recyclerview.widget.LinearSmoothScroller {
        private final android.view.animation.Interpolator a;
        private final boolean b;
        private final int c;

        public a(android.content.Context context, int i) {
            super(context);
            this.a = new android.view.animation.DecelerateInterpolator(1.8f);
            this.c = i;
            this.b = com.google.android.apps.auto.sdk.ui.CarLayoutManager.this.b.getResources().getBoolean(com.google.android.apps.auto.sdk.ui.R.bool.car_true_for_touch);
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        protected final float calculateSpeedPerPixel(android.util.DisplayMetrics displayMetrics) {
            return 150.0f / displayMetrics.densityDpi;
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        protected final int calculateTimeForDeceleration(int i) {
            int iCeil = (int) java.lang.Math.ceil(calculateTimeForScrolling(i) / 0.45f);
            return this.b ? iCeil : java.lang.Math.min(iCeil, 1000);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
        public final android.graphics.PointF computeScrollVectorForPosition(int i) {
            if (getChildCount() == 0) {
                return null;
            }
            com.google.android.apps.auto.sdk.ui.CarLayoutManager carLayoutManager = com.google.android.apps.auto.sdk.ui.CarLayoutManager.this;
            return new android.graphics.PointF(0.0f, this.c < carLayoutManager.getPosition(carLayoutManager.getChildAt(carLayoutManager.getFirstFullyVisibleChildIndex())) ? -1 : 1);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
        public final int getTargetPosition() {
            return this.c;
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        protected final int getVerticalSnapPreference() {
            return -1;
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
        protected final void onTargetFound(android.view.View view, androidx.recyclerview.widget.RecyclerView.State state, androidx.recyclerview.widget.RecyclerView.SmoothScroller.Action action) {
            int iCalculateDyToMakeVisible = calculateDyToMakeVisible(view, -1);
            if (iCalculateDyToMakeVisible == 0) {
                if (android.util.Log.isLoggable("CarLayoutManager", 3)) {
                    android.util.Log.d("CarLayoutManager", "Scroll distance is 0");
                }
            } else {
                int iCalculateTimeForDeceleration = calculateTimeForDeceleration(iCalculateDyToMakeVisible);
                if (iCalculateTimeForDeceleration > 0) {
                    action.update(0, -iCalculateDyToMakeVisible, iCalculateTimeForDeceleration, this.a);
                }
            }
        }
    }

    static final class b extends android.view.animation.Animation {
        public float a;

        private b() {
        }

        /* synthetic */ b(byte b) {
            this();
        }

        @Override // android.view.animation.Animation
        protected final void applyTransformation(float f, android.view.animation.Transformation transformation) {
            super.applyTransformation(f, transformation);
            transformation.getMatrix().setTranslate(0.0f, this.a);
        }
    }

    public CarLayoutManager(android.content.Context context) {
        this.b = context;
    }

    private int a(int i) {
        if (i == -1) {
            return -1;
        }
        android.view.View viewFindViewByPosition = findViewByPosition(i);
        int decoratedTop = getDecoratedTop(viewFindViewByPosition);
        int i2 = ((androidx.recyclerview.widget.RecyclerView.LayoutParams) viewFindViewByPosition.getLayoutParams()).topMargin;
        while (i > 0) {
            int i3 = i - 1;
            android.view.View viewFindViewByPosition2 = findViewByPosition(i3);
            if (viewFindViewByPosition2 == null || getDecoratedTop(viewFindViewByPosition2) - ((androidx.recyclerview.widget.RecyclerView.LayoutParams) viewFindViewByPosition2.getLayoutParams()).topMargin < (decoratedTop - i2) - getHeight()) {
                return i;
            }
            i = i3;
        }
        return 0;
    }

    private final android.view.View a(androidx.recyclerview.widget.RecyclerView.Recycler recycler, android.view.View view, int i) {
        int decoratedMeasuredHeight;
        int decoratedMeasuredHeight2;
        int position = getPosition(view);
        if (i == 0) {
            position--;
        } else if (i == 1) {
            position++;
        }
        android.view.View viewForPosition = recycler.getViewForPosition(position);
        measureChildWithMargins(viewForPosition, 0, 0);
        androidx.recyclerview.widget.RecyclerView.LayoutParams layoutParams = (androidx.recyclerview.widget.RecyclerView.LayoutParams) viewForPosition.getLayoutParams();
        androidx.recyclerview.widget.RecyclerView.LayoutParams layoutParams2 = (androidx.recyclerview.widget.RecyclerView.LayoutParams) view.getLayoutParams();
        int paddingLeft = getPaddingLeft() + layoutParams.leftMargin;
        int decoratedMeasuredWidth = getDecoratedMeasuredWidth(viewForPosition);
        if (i == 0) {
            int top = (view.getTop() - layoutParams2.topMargin) - layoutParams.bottomMargin;
            decoratedMeasuredHeight = top;
            decoratedMeasuredHeight2 = top - getDecoratedMeasuredHeight(viewForPosition);
        } else {
            int decoratedBottom = layoutParams2.bottomMargin + getDecoratedBottom(view) + layoutParams.topMargin;
            decoratedMeasuredHeight = getDecoratedMeasuredHeight(viewForPosition) + decoratedBottom;
            decoratedMeasuredHeight2 = decoratedBottom;
        }
        layoutDecorated(viewForPosition, paddingLeft, decoratedMeasuredHeight2, decoratedMeasuredWidth + paddingLeft, decoratedMeasuredHeight);
        if (i == 0) {
            addView(viewForPosition, 0);
            return viewForPosition;
        }
        addView(viewForPosition);
        return viewForPosition;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:40:? A[RETURN, SYNTHETIC] */
    private final void a() {
        int i;
        if (getChildCount() == 0) {
            if (android.util.Log.isLoggable("CarLayoutManager", 3)) {
                android.util.Log.d("CarLayoutManager", ":: updatePageBreakPosition getChildCount: 0");
                return;
            }
            return;
        }
        if (android.util.Log.isLoggable("CarLayoutManager", 2)) {
            android.util.Log.v("CarLayoutManager", java.lang.String.format(":: #BEFORE updatePageBreakPositions mAnchorPageBreakPosition:%s, mUpperPageBreakPosition:%s, mLowerPageBreakPosition:%s", java.lang.Integer.valueOf(this.j), java.lang.Integer.valueOf(this.k), java.lang.Integer.valueOf(this.l)));
        }
        int position = getPosition(getFirstFullyVisibleChild());
        this.j = position;
        if (position == -1) {
            android.util.Log.w("CarLayoutManager", "Unable to update anchor positions. There is no anchor position.");
            return;
        }
        android.view.View viewFindViewByPosition = findViewByPosition(position);
        if (viewFindViewByPosition != null) {
            int i2 = ((androidx.recyclerview.widget.RecyclerView.LayoutParams) viewFindViewByPosition.getLayoutParams()).topMargin;
            int decoratedTop = getDecoratedTop(viewFindViewByPosition) - i2;
            android.view.View viewFindViewByPosition2 = findViewByPosition(this.k);
            int decoratedTop2 = viewFindViewByPosition2 == null ? Integer.MIN_VALUE : getDecoratedTop(viewFindViewByPosition2) - ((androidx.recyclerview.widget.RecyclerView.LayoutParams) viewFindViewByPosition2.getLayoutParams()).topMargin;
            if (android.util.Log.isLoggable("CarLayoutManager", 2)) {
                android.util.Log.v("CarLayoutManager", java.lang.String.format(":: #MID updatePageBreakPositions topMargin:%s, anchorTop:%s mAnchorPageBreakPosition:%s, mUpperPageBreakPosition:%s, mLowerPageBreakPosition:%s", java.lang.Integer.valueOf(i2), java.lang.Integer.valueOf(decoratedTop), java.lang.Integer.valueOf(this.j), java.lang.Integer.valueOf(this.k), java.lang.Integer.valueOf(this.l)));
            }
            if (decoratedTop >= getPaddingTop()) {
                if (this.j <= 0 || decoratedTop2 < getPaddingTop()) {
                    this.k = a(this.j);
                    i = this.j;
                } else {
                    this.l = this.j;
                    int i3 = this.k;
                    this.j = i3;
                    this.k = a(i3);
                }
                if (android.util.Log.isLoggable("CarLayoutManager", 2)) {
                    android.util.Log.v("CarLayoutManager", java.lang.String.format(":: #AFTER updatePageBreakPositions mAnchorPageBreakPosition:%s, mUpperPageBreakPosition:%s, mLowerPageBreakPosition:%s", java.lang.Integer.valueOf(this.j), java.lang.Integer.valueOf(this.k), java.lang.Integer.valueOf(this.l)));
                }
            }
            this.k = this.j;
            i = this.l;
            this.j = i;
            this.l = b(i);
            if (android.util.Log.isLoggable("CarLayoutManager", 2)) {
                android.util.Log.v("CarLayoutManager", java.lang.String.format(":: #AFTER updatePageBreakPositions mAnchorPageBreakPosition:%s, mUpperPageBreakPosition:%s, mLowerPageBreakPosition:%s", java.lang.Integer.valueOf(this.j), java.lang.Integer.valueOf(this.k), java.lang.Integer.valueOf(this.l)));
            }
        }
    }

    private final void a(android.view.View view, float f) {
        com.google.android.apps.auto.sdk.ui.CarLayoutManager.b bVar = this.q.get(view);
        if (bVar == null) {
            bVar = new com.google.android.apps.auto.sdk.ui.CarLayoutManager.b((byte) 0);
            bVar.setFillEnabled(true);
            bVar.setFillAfter(true);
            bVar.setDuration(0L);
            this.q.put(view, bVar);
        } else if (bVar.a == f) {
            return;
        }
        bVar.reset();
        bVar.a = f;
        bVar.setStartTime(-1L);
        view.setAnimation(bVar);
        bVar.startNow();
    }

    private final boolean a(androidx.recyclerview.widget.RecyclerView.State state, android.view.View view, int i) {
        int position = getPosition(view);
        if (i == 0) {
            if (position == 0) {
                return false;
            }
        } else if (i == 1 && position >= state.getItemCount() - 1) {
            return false;
        }
        com.google.android.apps.auto.sdk.ui.CarLayoutManager.a aVar = this.f;
        if (aVar != null) {
            if (i == 0 && position >= aVar.getTargetPosition()) {
                return true;
            }
            if (i == 1 && position <= this.f.getTargetPosition()) {
                return true;
            }
        }
        android.view.View focusedChild = getFocusedChild();
        if (focusedChild != null) {
            int position2 = getPosition(focusedChild);
            if (i == 0 && position >= position2 - 2) {
                return true;
            }
            if (i == 1 && position <= position2 + 2) {
                return true;
            }
        }
        androidx.recyclerview.widget.RecyclerView.LayoutParams layoutParams = (androidx.recyclerview.widget.RecyclerView.LayoutParams) view.getLayoutParams();
        int decoratedTop = getDecoratedTop(view);
        int i2 = layoutParams.topMargin;
        int decoratedBottom = getDecoratedBottom(view);
        int i3 = layoutParams.bottomMargin;
        if (i != 0 || decoratedTop - i2 >= getPaddingTop() - getHeight()) {
            return i != 1 || decoratedBottom - i3 <= getHeight() - getPaddingBottom();
        }
        return false;
    }

    private final int b() {
        int i = this.n;
        if (i != -1) {
            return i;
        }
        int firstFullyVisibleChildIndex = getFirstFullyVisibleChildIndex();
        android.view.View childAt = getChildAt(firstFullyVisibleChildIndex);
        if (getPosition(childAt) == 0 && firstFullyVisibleChildIndex < getChildCount() - 1) {
            childAt = getChildAt(firstFullyVisibleChildIndex + 1);
        }
        androidx.recyclerview.widget.RecyclerView.LayoutParams layoutParams = (androidx.recyclerview.widget.RecyclerView.LayoutParams) childAt.getLayoutParams();
        int decoratedMeasuredHeight = layoutParams.bottomMargin + getDecoratedMeasuredHeight(childAt) + layoutParams.topMargin;
        if (decoratedMeasuredHeight == 0) {
            android.util.Log.w("CarLayoutManager", "The sample view has a height of 0. Returning a dummy value for now that won't be cached.");
            return this.b.getResources().getDimensionPixelSize(com.google.android.apps.auto.sdk.ui.R.dimen.car_sample_row_height);
        }
        this.n = decoratedMeasuredHeight;
        return decoratedMeasuredHeight;
    }

    private int b(int i) {
        int i2;
        android.view.View viewFindViewByPosition;
        if (i == -1) {
            return -1;
        }
        android.view.View viewFindViewByPosition2 = findViewByPosition(i);
        if (viewFindViewByPosition2 == null) {
            return i;
        }
        int decoratedTop = getDecoratedTop(viewFindViewByPosition2);
        int i3 = ((androidx.recyclerview.widget.RecyclerView.LayoutParams) viewFindViewByPosition2.getLayoutParams()).topMargin;
        int i4 = i;
        while (i4 < getItemCount() - 1 && (viewFindViewByPosition = findViewByPosition((i2 = i4 + 1))) != null) {
            if (getDecoratedTop(viewFindViewByPosition) - ((androidx.recyclerview.widget.RecyclerView.LayoutParams) viewFindViewByPosition.getLayoutParams()).topMargin > getHeight() + (decoratedTop - i3)) {
                return i4 == i ? i2 : i4;
            }
            i4 = i2;
        }
        return i4;
    }

    private final int c() {
        return (getHeight() - getPaddingTop()) - getPaddingBottom();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollExtent(androidx.recyclerview.widget.RecyclerView.State state) {
        if (getChildCount() <= 1) {
            return 0;
        }
        int iC = c() / b();
        if (state.getItemCount() <= iC) {
            return 1000;
        }
        return (iC * 1000) / state.getItemCount();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollOffset(androidx.recyclerview.widget.RecyclerView.State state) {
        android.view.View firstFullyVisibleChild = getFirstFullyVisibleChild();
        if (firstFullyVisibleChild == null) {
            return 0;
        }
        androidx.recyclerview.widget.RecyclerView.LayoutParams layoutParams = (androidx.recyclerview.widget.RecyclerView.LayoutParams) firstFullyVisibleChild.getLayoutParams();
        float position = getPosition(firstFullyVisibleChild) - java.lang.Math.min((getDecoratedTop(firstFullyVisibleChild) - layoutParams.topMargin) / (layoutParams.bottomMargin + (getDecoratedMeasuredHeight(firstFullyVisibleChild) + layoutParams.topMargin)), 1.0f);
        int itemCount = state.getItemCount() - (c() / b());
        if (itemCount <= 0) {
            return 0;
        }
        float f = itemCount;
        if (position >= f) {
            return 1000;
        }
        return (int) ((position * 1000.0f) / f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollRange(androidx.recyclerview.widget.RecyclerView.State state) {
        return 1000;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public androidx.recyclerview.widget.RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new androidx.recyclerview.widget.RecyclerView.LayoutParams(-1, -2);
    }

    public android.view.View getFirstFullyVisibleChild() {
        int firstFullyVisibleChildIndex = getFirstFullyVisibleChildIndex();
        if (firstFullyVisibleChildIndex != -1) {
            return getChildAt(firstFullyVisibleChildIndex);
        }
        return null;
    }

    public int getFirstFullyVisibleChildIndex() {
        for (int i = 0; i < getChildCount(); i++) {
            android.view.View childAt = getChildAt(i);
            if (getDecoratedTop(childAt) - ((androidx.recyclerview.widget.RecyclerView.LayoutParams) childAt.getLayoutParams()).topMargin >= getPaddingTop()) {
                return i;
            }
        }
        return -1;
    }

    public int getFirstFullyVisibleChildPosition() {
        android.view.View firstFullyVisibleChild = getFirstFullyVisibleChild();
        if (firstFullyVisibleChild == null) {
            return -1;
        }
        return getPosition(firstFullyVisibleChild);
    }

    public int getLastFocusedChildIndexIfVisible() {
        if (this.m == -1) {
            return -1;
        }
        for (int i = 0; i < getChildCount(); i++) {
            android.view.View childAt = getChildAt(i);
            if (getPosition(childAt) == this.m) {
                androidx.recyclerview.widget.RecyclerView.LayoutParams layoutParams = (androidx.recyclerview.widget.RecyclerView.LayoutParams) childAt.getLayoutParams();
                if (layoutParams.bottomMargin + getDecoratedBottom(childAt) > getHeight() - getPaddingBottom()) {
                    break;
                }
                return i;
            }
        }
        return -1;
    }

    public android.view.View getLastFullyVisibleChild() {
        int lastFullyVisibleChildIndex = getLastFullyVisibleChildIndex();
        if (lastFullyVisibleChildIndex != -1) {
            return getChildAt(lastFullyVisibleChildIndex);
        }
        return null;
    }

    public int getLastFullyVisibleChildIndex() {
        android.view.View childAt;
        int childCount = getChildCount();
        do {
            childCount--;
            if (childCount < 0) {
                return -1;
            }
            childAt = getChildAt(childCount);
        } while (((androidx.recyclerview.widget.RecyclerView.LayoutParams) childAt.getLayoutParams()).bottomMargin + getDecoratedBottom(childAt) > getHeight() - getPaddingBottom());
        return childCount;
    }

    public int getLastFullyVisibleChildPosition() {
        android.view.View lastFullyVisibleChild = getLastFullyVisibleChild();
        if (lastFullyVisibleChild == null) {
            return -1;
        }
        return getPosition(lastFullyVisibleChild);
    }

    public int getPageDownPosition() {
        return this.l;
    }

    public int getPageUpPosition() {
        return this.k;
    }

    public boolean isAtBottom() {
        int lastFullyVisibleChildIndex = getLastFullyVisibleChildIndex();
        return lastFullyVisibleChildIndex == -1 || getPosition(getChildAt(lastFullyVisibleChildIndex)) == getItemCount() - 1;
    }

    public boolean isAtTop() {
        return getFirstFullyVisibleChildIndex() <= 0;
    }

    public void offsetRows() {
        java.lang.String str;
        int i;
        if (this.c) {
            int i2 = this.d;
            if (i2 == 1) {
                android.view.View viewFindViewByPosition = findViewByPosition(this.j);
                if (viewFindViewByPosition != null) {
                    int decoratedTop = getDecoratedTop(viewFindViewByPosition) - ((androidx.recyclerview.widget.RecyclerView.LayoutParams) viewFindViewByPosition.getLayoutParams()).topMargin;
                    android.view.View viewFindViewByPosition2 = findViewByPosition(this.k);
                    int decoratedTop2 = (getDecoratedTop(viewFindViewByPosition2) - ((androidx.recyclerview.widget.RecyclerView.LayoutParams) viewFindViewByPosition2.getLayoutParams()).topMargin) - decoratedTop;
                    int paddingTop = decoratedTop - getPaddingTop();
                    float fAbs = (java.lang.Math.abs(decoratedTop2) - paddingTop) / java.lang.Math.abs(decoratedTop2);
                    if (android.util.Log.isLoggable("CarLayoutManager", 2)) {
                        android.util.Log.v("CarLayoutManager", java.lang.String.format(":: offsetRowsByPage scrollDistance:%s, distanceLeft:%s, scrollPercentage:%s", java.lang.Integer.valueOf(decoratedTop2), java.lang.Integer.valueOf(paddingTop), java.lang.Float.valueOf(fAbs)));
                    }
                    androidx.recyclerview.widget.RecyclerView recyclerView = (androidx.recyclerview.widget.RecyclerView) getChildAt(0).getParent();
                    int[] iArr = new int[2];
                    recyclerView.getLocationInWindow(iArr);
                    int paddingTop2 = iArr[1] + recyclerView.getPaddingTop();
                    int childCount = getChildCount();
                    for (int i3 = 0; i3 < childCount; i3++) {
                        android.view.View childAt = getChildAt(i3);
                        int position = getPosition(childAt);
                        if (position < this.k) {
                            childAt.setAlpha(0.0f);
                            i = -paddingTop2;
                        } else {
                            if (position < this.j) {
                                androidx.recyclerview.widget.RecyclerView.LayoutParams layoutParams = (androidx.recyclerview.widget.RecyclerView.LayoutParams) childAt.getLayoutParams();
                                int i4 = layoutParams.topMargin < 0 ? 0 - layoutParams.topMargin : 0;
                                if (layoutParams.bottomMargin < 0) {
                                    i4 -= layoutParams.bottomMargin;
                                }
                                int interpolation = (int) ((i4 + paddingTop2) * this.a.getInterpolation(fAbs));
                                childAt.setAlpha(1.0f);
                                i = -interpolation;
                            } else {
                                childAt.setAlpha(1.0f);
                                a(childAt, 0.0f);
                            }
                        }
                        a(childAt, i);
                    }
                    return;
                }
                if (!android.util.Log.isLoggable("CarLayoutManager", 3)) {
                    return;
                } else {
                    str = ":: offsetRowsByPage anchorView null";
                }
            } else {
                if (i2 != 0) {
                    return;
                }
                if (getChildCount() != 0) {
                    int childCount2 = getChildCount() - 1;
                    while (true) {
                        if (childCount2 < 0) {
                            childCount2 = -1;
                            break;
                        }
                        android.view.View childAt2 = getChildAt(childCount2);
                        if (getDecoratedTop(childAt2) - ((androidx.recyclerview.widget.RecyclerView.LayoutParams) childAt2.getLayoutParams()).topMargin <= getPaddingTop()) {
                            break;
                        } else {
                            childCount2--;
                        }
                    }
                    this.j = childCount2;
                    if (android.util.Log.isLoggable("CarLayoutManager", 2)) {
                        android.util.Log.v("CarLayoutManager", new java.lang.StringBuilder(57).append(":: offsetRowsIndividually danglingChildIndex: ").append(childCount2).toString());
                    }
                    androidx.recyclerview.widget.RecyclerView recyclerView2 = (androidx.recyclerview.widget.RecyclerView) getChildAt(0).getParent();
                    int[] iArr2 = new int[2];
                    recyclerView2.getLocationInWindow(iArr2);
                    int paddingTop3 = iArr2[1] + recyclerView2.getPaddingTop();
                    int childCount3 = getChildCount();
                    for (int i5 = 0; i5 < childCount3; i5++) {
                        android.view.View childAt3 = getChildAt(i5);
                        androidx.recyclerview.widget.RecyclerView.LayoutParams layoutParams2 = (androidx.recyclerview.widget.RecyclerView.LayoutParams) childAt3.getLayoutParams();
                        int i6 = layoutParams2.topMargin < 0 ? paddingTop3 - layoutParams2.topMargin : paddingTop3;
                        if (layoutParams2.bottomMargin < 0) {
                            i6 -= layoutParams2.bottomMargin;
                        }
                        if (i5 < childCount2) {
                            childAt3.setAlpha(0.0f);
                        } else if (i5 > childCount2) {
                            childAt3.setAlpha(1.0f);
                            a(childAt3, 0.0f);
                        } else {
                            float interpolation2 = this.a.getInterpolation(1.0f - (((layoutParams2.bottomMargin + getDecoratedBottom(childAt3)) - getPaddingTop()) / ((getDecoratedMeasuredHeight(childAt3) + layoutParams2.topMargin) + layoutParams2.bottomMargin)));
                            childAt3.setAlpha(1.0f);
                            a(childAt3, -(interpolation2 * i6));
                        }
                    }
                    return;
                }
                if (!android.util.Log.isLoggable("CarLayoutManager", 3)) {
                    return;
                } else {
                    str = ":: offsetRowsIndividually getChildCount=0";
                }
            }
            android.util.Log.d("CarLayoutManager", str);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean onAddFocusables(androidx.recyclerview.widget.RecyclerView recyclerView, java.util.ArrayList<android.view.View> arrayList, int i, int i2) {
        int lastFocusedChildIndexIfVisible;
        int i3;
        if (getFocusedChild() != null) {
            return false;
        }
        int firstFullyVisibleChildIndex = getFirstFullyVisibleChildIndex();
        if (firstFullyVisibleChildIndex == -1) {
            android.util.Log.w("CarLayoutManager", "There is a focused child but no first fully visible child.");
            return false;
        }
        if (getPosition(getChildAt(firstFullyVisibleChildIndex)) > 0 && (i3 = firstFullyVisibleChildIndex + 1) < getItemCount()) {
            firstFullyVisibleChildIndex = i3;
        }
        if (i == 2) {
            while (firstFullyVisibleChildIndex < getChildCount()) {
                arrayList.add(getChildAt(firstFullyVisibleChildIndex));
                firstFullyVisibleChildIndex++;
            }
            return true;
        }
        if (i == 1) {
            while (firstFullyVisibleChildIndex >= 0) {
                arrayList.add(getChildAt(firstFullyVisibleChildIndex));
                firstFullyVisibleChildIndex--;
            }
            return true;
        }
        if (i != 130 || (lastFocusedChildIndexIfVisible = getLastFocusedChildIndexIfVisible()) == -1) {
            return false;
        }
        arrayList.add(getChildAt(lastFocusedChildIndexIfVisible));
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAttachedToWindow(androidx.recyclerview.widget.RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        a();
        offsetRows();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onDetachedFromWindow(androidx.recyclerview.widget.RecyclerView recyclerView, androidx.recyclerview.widget.RecyclerView.Recycler recycler) {
        super.onDetachedFromWindow(recyclerView, recycler);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public android.view.View onFocusSearchFailed(android.view.View view, int i, androidx.recyclerview.widget.RecyclerView.Recycler recycler, androidx.recyclerview.widget.RecyclerView.State state) {
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsChanged(androidx.recyclerview.widget.RecyclerView recyclerView) {
        super.onItemsChanged(recyclerView);
        this.n = -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(androidx.recyclerview.widget.RecyclerView.Recycler recycler, androidx.recyclerview.widget.RecyclerView.State state) {
        int decoratedTop;
        int i = this.r;
        if (i == -1) {
            android.view.View firstFullyVisibleChild = getFirstFullyVisibleChild();
            if (firstFullyVisibleChild != null) {
                int position = getPosition(firstFullyVisibleChild);
                decoratedTop = getDecoratedTop(firstFullyVisibleChild);
                i = position;
            } else {
                decoratedTop = -1;
                i = 0;
            }
        } else {
            this.r = -1;
            this.j = i;
            this.k = -1;
            this.l = -1;
            decoratedTop = -1;
        }
        if (android.util.Log.isLoggable("CarLayoutManager", 2)) {
            android.util.Log.v("CarLayoutManager", java.lang.String.format(":: onLayoutChildren anchorPosition:%s, anchorTop:%s, mPendingScrollPosition: %s, mAnchorPageBreakPosition:%s, mUpperPageBreakPosition:%s, mLowerPageBreakPosition:%s", java.lang.Integer.valueOf(i), java.lang.Integer.valueOf(decoratedTop), java.lang.Integer.valueOf(this.r), java.lang.Integer.valueOf(this.j), java.lang.Integer.valueOf(this.k), java.lang.Integer.valueOf(this.l)));
        }
        detachAndScrapAttachedViews(recycler);
        int iMin = java.lang.Math.min(i, getItemCount() - 1);
        if (iMin >= 0) {
            android.view.View viewForPosition = recycler.getViewForPosition(iMin);
            androidx.recyclerview.widget.RecyclerView.LayoutParams layoutParams = (androidx.recyclerview.widget.RecyclerView.LayoutParams) viewForPosition.getLayoutParams();
            measureChildWithMargins(viewForPosition, 0, 0);
            int paddingLeft = getPaddingLeft() + layoutParams.leftMargin;
            int i2 = decoratedTop == -1 ? layoutParams.topMargin : decoratedTop;
            layoutDecorated(viewForPosition, paddingLeft, i2, paddingLeft + getDecoratedMeasuredWidth(viewForPosition), i2 + getDecoratedMeasuredHeight(viewForPosition));
            addView(viewForPosition);
            android.view.View viewA = viewForPosition;
            while (a(state, viewA, 0)) {
                viewA = a(recycler, viewA, 0);
            }
            while (a(state, viewForPosition, 1)) {
                viewForPosition = a(recycler, viewForPosition, 1);
            }
        }
        a();
        offsetRows();
        if (android.util.Log.isLoggable("CarLayoutManager", 2) && getChildCount() > 1) {
            android.util.Log.v("CarLayoutManager", new java.lang.StringBuilder(81).append("Currently showing ").append(getChildCount()).append(" views ").append(getPosition(getChildAt(0))).append(" to ").append(getPosition(getChildAt(getChildCount() - 1))).append(" anchor ").append(iMin).toString());
        }
        this.o = java.lang.Math.max((getLastFullyVisibleChildIndex() + 1) - getFirstFullyVisibleChildIndex(), 1);
        int firstFullyVisibleChildPosition = getFirstFullyVisibleChildPosition();
        int i3 = this.o;
        this.p = firstFullyVisibleChildPosition / i3;
        android.util.Log.v("CarLayoutManager", new java.lang.StringBuilder(24).append("viewsPerPage ").append(i3).toString());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean onRequestChildFocus(androidx.recyclerview.widget.RecyclerView recyclerView, androidx.recyclerview.widget.RecyclerView.State state, android.view.View view, android.view.View view2) {
        if (view == null) {
            android.util.Log.w("CarLayoutManager", "onRequestChildFocus with a null child!");
        } else {
            if (android.util.Log.isLoggable("CarLayoutManager", 2)) {
                android.util.Log.v("CarLayoutManager", java.lang.String.format(":: onRequestChildFocus child: %s, focused: %s", view, view2));
            }
            int position = getPosition(view);
            if (position != this.m) {
                this.m = position;
                int iC = c();
                int decoratedTop = getDecoratedTop(view);
                int decoratedBottom = getDecoratedBottom(view);
                for (int iIndexOfChild = recyclerView.indexOfChild(view); iIndexOfChild >= 0; iIndexOfChild--) {
                    android.view.View childAt = getChildAt(iIndexOfChild);
                    if (childAt != null) {
                        if (iIndexOfChild != 0) {
                            android.view.View childAt2 = getChildAt(iIndexOfChild - 1);
                            if (childAt2 != null) {
                                int decoratedTop2 = getDecoratedTop(childAt2);
                                int decoratedTop3 = getDecoratedTop(childAt2);
                                if (decoratedTop - decoratedTop2 > iC / 2 || decoratedBottom - decoratedTop3 > iC) {
                                }
                            } else {
                                continue;
                            }
                        }
                        recyclerView.smoothScrollToPosition(getPosition(childAt));
                        return true;
                    }
                    android.util.Log.e("CarLayoutManager", new java.lang.StringBuilder(34).append("Child is null at index ").append(iIndexOfChild).toString());
                }
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onScrollStateChanged(int i) {
        if (android.util.Log.isLoggable("CarLayoutManager", 2)) {
            android.util.Log.v("CarLayoutManager", new java.lang.StringBuilder(35).append(":: onScrollStateChanged ").append(i).toString());
        }
        if (i == 0) {
            android.view.View focusedChild = getFocusedChild();
            if (focusedChild != null && (getDecoratedTop(focusedChild) >= getHeight() - getPaddingBottom() || getDecoratedBottom(focusedChild) <= getPaddingTop())) {
                focusedChild.clearFocus();
                requestLayout();
            }
        } else if (i == 1) {
            this.h = 0;
        }
        if (i != 2) {
            this.f = null;
        }
        this.e = i;
        a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i) {
        this.r = i;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i, androidx.recyclerview.widget.RecyclerView.Recycler recycler, androidx.recyclerview.widget.RecyclerView.State state) {
        if (getItemCount() == 0) {
            return i;
        }
        if (getChildCount() <= 1 || i == 0) {
            this.i = true;
            return 0;
        }
        android.view.View childAt = getChildAt(0);
        if (childAt == null) {
            this.i = true;
            return 0;
        }
        int position = getPosition(childAt);
        int decoratedTop = getDecoratedTop(childAt) - ((androidx.recyclerview.widget.RecyclerView.LayoutParams) childAt.getLayoutParams()).topMargin;
        android.view.View childAt2 = getChildAt(getLastFullyVisibleChildIndex());
        if (childAt2 == null) {
            this.i = true;
            return 0;
        }
        boolean z = getPosition(childAt2) == getItemCount() - 1;
        android.view.View firstFullyVisibleChild = getFirstFullyVisibleChild();
        if (firstFullyVisibleChild == null) {
            this.i = true;
            return 0;
        }
        int position2 = getPosition(firstFullyVisibleChild);
        int decoratedTop2 = (getDecoratedTop(firstFullyVisibleChild) - ((androidx.recyclerview.widget.RecyclerView.LayoutParams) firstFullyVisibleChild.getLayoutParams()).topMargin) - getPaddingTop();
        if (z && position2 == this.j && i > decoratedTop2 && i > 0) {
            this.i = true;
            i = decoratedTop2;
        } else if (i >= 0 || position != 0 || java.lang.Math.abs(i) + decoratedTop <= getPaddingTop()) {
            this.i = false;
        } else {
            i = decoratedTop - getPaddingTop();
            this.i = true;
        }
        if (this.e == 1) {
            this.h += i;
        }
        offsetChildrenVertical(-i);
        android.view.View childAt3 = getChildAt(getChildCount() - 1);
        if (childAt3.getTop() < 0) {
            childAt3.setTop(0);
        }
        if (i > 0) {
            int paddingTop = getPaddingTop();
            int height = getHeight();
            android.view.View focusedChild = getFocusedChild();
            int position3 = focusedChild != null ? getPosition(focusedChild) : Integer.MAX_VALUE;
            int childCount = getChildCount();
            int i2 = 0;
            int i3 = 0;
            while (i2 < childCount) {
                android.view.View childAt4 = getChildAt(i2);
                int decoratedBottom = getDecoratedBottom(childAt4);
                int position4 = getPosition(childAt4);
                if (decoratedBottom >= paddingTop - height || position4 >= position3 - 1) {
                    break;
                }
                i2++;
                i3++;
            }
            while (true) {
                i3--;
                if (i3 < 0) {
                    break;
                }
                removeAndRecycleView(getChildAt(0), recycler);
            }
            android.view.View childAt5 = getChildAt(getChildCount() - 1);
            while (a(state, childAt5, 1)) {
                childAt5 = a(recycler, childAt5, 1);
            }
        } else {
            int height2 = getHeight();
            android.view.View focusedChild2 = getFocusedChild();
            int position5 = focusedChild2 != null ? getPosition(focusedChild2) : -2147483647;
            int i4 = 0;
            int i5 = 0;
            for (int childCount2 = getChildCount() - 1; childCount2 >= 0; childCount2--) {
                android.view.View childAt6 = getChildAt(childCount2);
                int decoratedTop3 = getDecoratedTop(childAt6);
                int position6 = getPosition(childAt6);
                if (decoratedTop3 <= height2 || position6 <= position5 - 1) {
                    break;
                }
                i4++;
                i5 = childCount2;
            }
            while (true) {
                i4--;
                if (i4 < 0) {
                    break;
                }
                removeAndRecycleView(getChildAt(i5), recycler);
            }
            android.view.View childAt7 = getChildAt(0);
            while (a(state, childAt7, 0)) {
                childAt7 = a(recycler, childAt7, 0);
            }
        }
        a();
        offsetRows();
        if (getChildCount() > 1 && android.util.Log.isLoggable("CarLayoutManager", 2)) {
            android.util.Log.v("CarLayoutManager", java.lang.String.format("Currently showing  %d views (%d to %d)", java.lang.Integer.valueOf(getChildCount()), java.lang.Integer.valueOf(getPosition(getChildAt(0))), java.lang.Integer.valueOf(getPosition(getChildAt(getChildCount() - 1)))));
        }
        int firstFullyVisibleChildPosition = getFirstFullyVisibleChildPosition() / this.o;
        com.google.android.apps.auto.sdk.ui.PagedListView.OnScrollListener onScrollListener = this.g;
        if (onScrollListener != null) {
            int i6 = this.p;
            if (firstFullyVisibleChildPosition > i6) {
                onScrollListener.onPageDown();
            } else if (firstFullyVisibleChildPosition < i6) {
                onScrollListener.onPageUp();
            }
        }
        this.p = firstFullyVisibleChildPosition;
        return i;
    }

    public void setOffsetRows(boolean z) {
        this.c = z;
        if (z) {
            if (this.q == null) {
                this.q = new android.util.LruCache<>(30);
            }
            offsetRows();
        } else {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                a(getChildAt(i), 0.0f);
            }
            this.q = null;
        }
    }

    public void setOnScrollListener(com.google.android.apps.auto.sdk.ui.PagedListView.OnScrollListener onScrollListener) {
        this.g = onScrollListener;
    }

    public void setRowOffsetMode(int i) {
        if (i == this.d) {
            return;
        }
        this.d = i;
        offsetRows();
    }

    public boolean settleScrollForFling(androidx.recyclerview.widget.RecyclerView recyclerView, int i) {
        int position;
        int i2;
        if (getChildCount() != 0 && !this.i) {
            if (java.lang.Math.abs(i) < 0 || java.lang.Math.abs(this.h) < 0) {
                int firstFullyVisibleChildIndex = getFirstFullyVisibleChildIndex();
                if (firstFullyVisibleChildIndex != -1) {
                    position = getPosition(getChildAt(firstFullyVisibleChildIndex));
                    recyclerView.smoothScrollToPosition(position);
                    return true;
                }
            } else {
                boolean z = i > 0 || (i == 0 && this.h >= 0);
                boolean z2 = i < 0 || (i == 0 && this.h < 0);
                if (z && this.l != -1) {
                    recyclerView.smoothScrollToPosition(this.j);
                    com.google.android.apps.auto.sdk.ui.PagedListView.OnScrollListener onScrollListener = this.g;
                    if (onScrollListener != null) {
                        onScrollListener.onGestureDown();
                    }
                    return true;
                }
                if (z2 && (i2 = this.k) != -1) {
                    recyclerView.smoothScrollToPosition(i2);
                    com.google.android.apps.auto.sdk.ui.PagedListView.OnScrollListener onScrollListener2 = this.g;
                    if (onScrollListener2 != null) {
                        onScrollListener2.onGestureUp();
                    }
                    return true;
                }
                android.util.Log.e("CarLayoutManager", new java.lang.StringBuilder(157).append("Error setting scroll for fling! flingVelocity: \t").append(i).append("\tlastDragDistance: ").append(this.h).append("\tpageUpAtStartOfDrag: ").append(this.k).append("\tpageDownAtStartOfDrag: ").append(this.l).toString());
                com.google.android.apps.auto.sdk.ui.CarLayoutManager.a aVar = this.f;
                if (aVar != null) {
                    position = aVar.getTargetPosition();
                    recyclerView.smoothScrollToPosition(position);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(androidx.recyclerview.widget.RecyclerView recyclerView, androidx.recyclerview.widget.RecyclerView.State state, int i) {
        com.google.android.apps.auto.sdk.ui.CarLayoutManager.a aVar = new com.google.android.apps.auto.sdk.ui.CarLayoutManager.a(this.b, i);
        this.f = aVar;
        aVar.setTargetPosition(i);
        startSmoothScroll(this.f);
    }
}
