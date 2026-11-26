package com.j5evo.carlink.ui.view;

/* JADX INFO: compiled from: LiquidGlassCardView.kt */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0014J\u0010\u0010(\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020*H\u0016J(\u0010+\u001a\u00020%2\u0006\u0010,\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\u00072\u0006\u0010/\u001a\u00020\u0007H\u0014J\u0010\u00100\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020*H\u0016J\b\u00101\u001a\u00020%H\u0002J\b\u00102\u001a\u00020%H\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000e@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001b\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u000e\u0010 \u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/j5evo/carlink/ui/view/LiquidGlassCardView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "cardRect", "Landroid/graphics/RectF;", "clipPath", "Landroid/graphics/Path;", "value", "", "cornerRadiusDp", "getCornerRadiusDp", "()F", "setCornerRadiusDp", "(F)V", "dX", "dY", "dp", "glassBodyPaint", "Landroid/graphics/Paint;", "glassBorderPaint", "innerBevelPaint", "isDraggable", "", "()Z", "setDraggable", "(Z)V", "isDragging", "startRawX", "startRawY", "strokeRect", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "onInterceptTouchEvent", androidx.core.app.NotificationCompat.CATEGORY_EVENT, "Landroid/view/MotionEvent;", "onSizeChanged", "w", "h", "oldw", "oldh", "onTouchEvent", "setupBounds", "setupShaders", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class LiquidGlassCardView extends android.widget.FrameLayout {
    public static final int $stable = 8;
    private final android.graphics.RectF cardRect;
    private final android.graphics.Path clipPath;
    private float cornerRadiusDp;
    private float dX;
    private float dY;
    private final float dp;
    private final android.graphics.Paint glassBodyPaint;
    private final android.graphics.Paint glassBorderPaint;
    private final android.graphics.Paint innerBevelPaint;
    private boolean isDraggable;
    private boolean isDragging;
    private float startRawX;
    private float startRawY;
    private final android.graphics.RectF strokeRect;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LiquidGlassCardView(android.content.Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LiquidGlassCardView(android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
    }

    public final float getCornerRadiusDp() {
        return this.cornerRadiusDp;
    }

    /* JADX INFO: renamed from: isDraggable, reason: from getter */
    public final boolean getIsDraggable() {
        return this.isDraggable;
    }

    public final void setDraggable(boolean z) {
        this.isDraggable = z;
    }

    public /* synthetic */ LiquidGlassCardView(android.content.Context context, android.util.AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiquidGlassCardView(android.content.Context context, android.util.AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        float f = context.getResources().getDisplayMetrics().density;
        this.dp = f;
        this.cornerRadiusDp = 24.0f;
        this.isDraggable = true;
        this.cardRect = new android.graphics.RectF();
        this.strokeRect = new android.graphics.RectF();
        this.clipPath = new android.graphics.Path();
        android.graphics.Paint paint = new android.graphics.Paint(1);
        paint.setStyle(android.graphics.Paint.Style.FILL);
        this.glassBodyPaint = paint;
        android.graphics.Paint paint2 = new android.graphics.Paint(1);
        paint2.setStyle(android.graphics.Paint.Style.STROKE);
        paint2.setStrokeWidth(1.2f * f);
        this.glassBorderPaint = paint2;
        android.graphics.Paint paint3 = new android.graphics.Paint(1);
        paint3.setStyle(android.graphics.Paint.Style.STROKE);
        paint3.setStrokeWidth(f * 0.8f);
        this.innerBevelPaint = paint3;
        setWillNotDraw(false);
    }

    public final void setCornerRadiusDp(float f) {
        this.cornerRadiusDp = f;
        setupBounds();
        invalidate();
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        setupBounds();
        setupShaders();
    }

    private final void setupBounds() {
        float width = getWidth();
        float height = getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        this.cardRect.set(0.0f, 0.0f, width, height);
        float strokeWidth = this.glassBorderPaint.getStrokeWidth() / 2.0f;
        this.strokeRect.set(strokeWidth, strokeWidth, width - strokeWidth, height - strokeWidth);
        float f = this.cornerRadiusDp * this.dp;
        this.clipPath.reset();
        this.clipPath.addRoundRect(this.cardRect, f, f, android.graphics.Path.Direction.CW);
    }

    private final void setupShaders() {
        float width = getWidth();
        float height = getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        this.glassBodyPaint.setShader(new android.graphics.LinearGradient(0.0f, 0.0f, 0.0f, height, new int[]{android.graphics.Color.argb(42, 255, 255, 255), android.graphics.Color.argb(24, 230, 240, 255), android.graphics.Color.argb(14, 200, 220, androidx.recyclerview.widget.ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION)}, new float[]{0.0f, 0.45f, 1.0f}, android.graphics.Shader.TileMode.CLAMP));
        this.glassBorderPaint.setShader(new android.graphics.LinearGradient(0.0f, 0.0f, 0.0f, height, new int[]{android.graphics.Color.argb(140, 255, 255, 255), android.graphics.Color.argb(70, 255, 255, 255), android.graphics.Color.argb(20, 255, 255, 255)}, new float[]{0.0f, 0.4f, 1.0f}, android.graphics.Shader.TileMode.CLAMP));
        this.innerBevelPaint.setShader(new android.graphics.LinearGradient(0.0f, 0.0f, width, 0.0f, new int[]{android.graphics.Color.argb(10, 255, 255, 255), android.graphics.Color.argb(65, 255, 255, 255), android.graphics.Color.argb(85, 255, 255, 255), android.graphics.Color.argb(30, 255, 255, 255), android.graphics.Color.argb(0, 255, 255, 255)}, new float[]{0.0f, 0.25f, 0.5f, 0.75f, 1.0f}, android.graphics.Shader.TileMode.CLAMP));
    }

    @Override // android.view.View
    protected void onDraw(android.graphics.Canvas canvas) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(canvas, "canvas");
        float f = this.cornerRadiusDp * this.dp;
        float width = getWidth();
        float height = getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        int iSave = canvas.save();
        canvas.clipPath(this.clipPath);
        canvas.drawRoundRect(this.cardRect, f, f, this.glassBodyPaint);
        float f2 = this.strokeRect.left;
        float f3 = f * 1.0f;
        float f4 = this.dp;
        canvas.drawLine(f3, (f4 * 0.8f) + f2, width - f3, f2 + (f4 * 0.8f), this.innerBevelPaint);
        canvas.restoreToCount(iSave);
        canvas.drawRoundRect(this.strokeRect, f, f, this.glassBorderPaint);
        super.onDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(android.view.MotionEvent event) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(event, "event");
        if (!this.isDraggable) {
            return super.onInterceptTouchEvent(event);
        }
        int actionMasked = event.getActionMasked();
        if (actionMasked == 0) {
            this.dX = getX() - event.getRawX();
            this.dY = getY() - event.getRawY();
            this.startRawX = event.getRawX();
            this.startRawY = event.getRawY();
            this.isDragging = false;
            android.view.ViewParent parent = getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        } else if (actionMasked == 2 && java.lang.Math.hypot(event.getRawX() - this.startRawX, event.getRawY() - this.startRawY) > this.dp * 8.0f) {
            this.isDragging = true;
            return true;
        }
        return super.onInterceptTouchEvent(event);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001b, code lost:
    
        if (r0 != 3) goto L31;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(android.view.MotionEvent event) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(event, "event");
        if (!this.isDraggable) {
            return super.onTouchEvent(event);
        }
        int actionMasked = event.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (java.lang.Math.hypot(event.getRawX() - this.startRawX, event.getRawY() - this.startRawY) > this.dp * 8.0f) {
                        this.isDragging = true;
                    }
                    if (this.isDragging) {
                        float rawX = event.getRawX() + this.dX;
                        float rawY = event.getRawY() + this.dY;
                        android.view.ViewParent parent = getParent();
                        android.view.ViewGroup viewGroup = parent instanceof android.view.ViewGroup ? (android.view.ViewGroup) parent : null;
                        if (viewGroup != null && viewGroup.getWidth() > 0 && viewGroup.getHeight() > 0) {
                            float fCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast(viewGroup.getWidth() - getWidth(), 0.0f);
                            float fCoerceAtLeast2 = kotlin.ranges.RangesKt.coerceAtLeast(viewGroup.getHeight() - getHeight(), 0.0f);
                            setX(kotlin.ranges.RangesKt.coerceIn(rawX, 0.0f, fCoerceAtLeast));
                            setY(kotlin.ranges.RangesKt.coerceIn(rawY, 0.0f, fCoerceAtLeast2));
                        } else {
                            setX(rawX);
                            setY(rawY);
                        }
                        return true;
                    }
                }
                return super.onTouchEvent(event);
            }
            this.isDragging = false;
        }
        return true;
    }
}
