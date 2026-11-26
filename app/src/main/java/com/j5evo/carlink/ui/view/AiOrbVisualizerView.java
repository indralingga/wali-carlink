package com.j5evo.carlink.ui.view;

/* JADX INFO: compiled from: AiOrbVisualizerView.kt */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001aB%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0014J\u000e\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u000eJ\u000e\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\nR\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/j5evo/carlink/ui/view/AiOrbVisualizerView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "currentState", "Lcom/j5evo/carlink/ui/view/AiOrbVisualizerView$State;", "haloPaint", "Landroid/graphics/Paint;", "micLevel", "", "orbPaint", "pulsePhase", "targetMicLevel", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "setMicLevel", "rmsDb", "setState", "state", "State", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AiOrbVisualizerView extends android.view.View {
    public static final int $stable = 8;
    private com.j5evo.carlink.ui.view.AiOrbVisualizerView.State currentState;
    private final android.graphics.Paint haloPaint;
    private float micLevel;
    private final android.graphics.Paint orbPaint;
    private float pulsePhase;
    private float targetMicLevel;

    /* JADX INFO: compiled from: AiOrbVisualizerView.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/j5evo/carlink/ui/view/AiOrbVisualizerView$State;", "", "(Ljava/lang/String;I)V", "IDLE", "LISTENING", "THINKING", "SPEAKING", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public enum State {
        IDLE,
        LISTENING,
        THINKING,
        SPEAKING;

        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

        public static kotlin.enums.EnumEntries<com.j5evo.carlink.ui.view.AiOrbVisualizerView.State> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: AiOrbVisualizerView.kt */
    @kotlin.Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.j5evo.carlink.ui.view.AiOrbVisualizerView.State.values().length];
            try {
                iArr[com.j5evo.carlink.ui.view.AiOrbVisualizerView.State.LISTENING.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.j5evo.carlink.ui.view.AiOrbVisualizerView.State.THINKING.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[com.j5evo.carlink.ui.view.AiOrbVisualizerView.State.SPEAKING.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                iArr[com.j5evo.carlink.ui.view.AiOrbVisualizerView.State.IDLE.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AiOrbVisualizerView(android.content.Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AiOrbVisualizerView(android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ AiOrbVisualizerView(android.content.Context context, android.util.AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiOrbVisualizerView(android.content.Context context, android.util.AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        this.currentState = com.j5evo.carlink.ui.view.AiOrbVisualizerView.State.IDLE;
        this.orbPaint = new android.graphics.Paint(1);
        android.graphics.Paint paint = new android.graphics.Paint(1);
        paint.setStyle(android.graphics.Paint.Style.STROKE);
        this.haloPaint = paint;
    }

    public final void setState(com.j5evo.carlink.ui.view.AiOrbVisualizerView.State state) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(state, "state");
        if (this.currentState != state) {
            this.currentState = state;
            postInvalidateOnAnimation();
        }
    }

    public final void setMicLevel(float rmsDb) {
        this.targetMicLevel = kotlin.ranges.RangesKt.coerceIn((rmsDb + 2.0f) / 12.0f, 0.0f, 1.0f);
        postInvalidateOnAnimation();
    }

    @Override // android.view.View
    protected void onDraw(android.graphics.Canvas canvas) {
        float f;
        kotlin.Triple triple;
        float f2;
        float f3;
        char c;
        int iCoerceIn;
        float f4;
        int i;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float width = getWidth();
        float height = getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        float f5 = width / 2.0f;
        float f6 = height / 2.0f;
        float fMin = (java.lang.Math.min(width, height) / 2.0f) * 0.45f;
        float f7 = this.micLevel;
        float f8 = this.targetMicLevel;
        this.micLevel = f7 + ((f8 - f7) * 0.35f);
        this.targetMicLevel = kotlin.ranges.RangesKt.coerceAtLeast(f8 * 0.9f, 0.0f);
        int i2 = com.j5evo.carlink.ui.view.AiOrbVisualizerView.WhenMappings.$EnumSwitchMapping$0[this.currentState.ordinal()];
        int i3 = 1;
        if (i2 == 1) {
            f = (this.micLevel * 0.15f) + 0.08f;
        } else if (i2 == 2) {
            f = 0.14f;
        } else if (i2 == 3) {
            f = 0.1f;
        } else {
            if (i2 != 4) {
                throw new kotlin.NoWhenBranchMatchedException();
            }
            f = 0.04f;
        }
        float f9 = (this.pulsePhase + f) % 6.2831855f;
        this.pulsePhase = f9;
        float fSin = (((float) java.lang.Math.sin(f9)) * 0.5f) + 0.5f;
        int i4 = com.j5evo.carlink.ui.view.AiOrbVisualizerView.WhenMappings.$EnumSwitchMapping$0[this.currentState.ordinal()];
        if (i4 == 1) {
            triple = new kotlin.Triple(java.lang.Integer.valueOf(android.graphics.Color.parseColor("#00E5FF")), java.lang.Integer.valueOf(android.graphics.Color.parseColor("#0052CC")), java.lang.Integer.valueOf(android.graphics.Color.parseColor("#8000E5FF")));
        } else if (i4 == 2) {
            triple = new kotlin.Triple(java.lang.Integer.valueOf(android.graphics.Color.parseColor("#FF007F")), java.lang.Integer.valueOf(android.graphics.Color.parseColor("#7928CA")), java.lang.Integer.valueOf(android.graphics.Color.parseColor("#80FF007F")));
        } else if (i4 == 3) {
            triple = new kotlin.Triple(java.lang.Integer.valueOf(android.graphics.Color.parseColor("#02C39A")), java.lang.Integer.valueOf(android.graphics.Color.parseColor("#00A896")), java.lang.Integer.valueOf(android.graphics.Color.parseColor("#8002C39A")));
        } else {
            if (i4 != 4) {
                throw new kotlin.NoWhenBranchMatchedException();
            }
            triple = new kotlin.Triple(java.lang.Integer.valueOf(android.graphics.Color.parseColor("#4D00E5FF")), java.lang.Integer.valueOf(android.graphics.Color.parseColor("#1A00E5FF")), java.lang.Integer.valueOf(android.graphics.Color.parseColor("#2600E5FF")));
        }
        int iIntValue = ((java.lang.Number) triple.component1()).intValue();
        int iIntValue2 = ((java.lang.Number) triple.component2()).intValue();
        int iIntValue3 = ((java.lang.Number) triple.component3()).intValue();
        int i5 = this.currentState == com.j5evo.carlink.ui.view.AiOrbVisualizerView.State.IDLE ? 2 : 3;
        int i6 = com.j5evo.carlink.ui.view.AiOrbVisualizerView.WhenMappings.$EnumSwitchMapping$0[this.currentState.ordinal()];
        if (i6 == 1) {
            f2 = this.micLevel * 0.8f;
            f3 = 1.2f;
        } else if (i6 == 2) {
            f2 = 0.3f * fSin;
            f3 = 1.4f;
        } else if (i6 == 3) {
            f2 = 0.4f * fSin;
            f3 = 1.3f;
        } else {
            if (i6 != 4) {
                throw new kotlin.NoWhenBranchMatchedException();
            }
            f3 = 1.1f;
            f2 = 0.15f * fSin;
        }
        float f10 = (f2 + f3) * fMin;
        float f11 = 1.0f;
        if (1 <= i5) {
            while (true) {
                float f12 = i3;
                float f13 = i5;
                float f14 = fMin + ((f10 - fMin) * (f12 / f13));
                float f15 = f10;
                int i7 = (int) (70 * (f11 - (f12 / (f13 + f11))) * (this.currentState == com.j5evo.carlink.ui.view.AiOrbVisualizerView.State.IDLE ? 0.5f : 1.0f));
                this.haloPaint.setColor(iIntValue3);
                int i8 = iIntValue3;
                c = 255;
                this.haloPaint.setAlpha(kotlin.ranges.RangesKt.coerceIn(i7, 0, 255));
                this.haloPaint.setStrokeWidth((f12 * 1.5f) + 2.5f);
                canvas.drawCircle(f5, f6, f14, this.haloPaint);
                if (i3 == i5) {
                    break;
                }
                i3++;
                f10 = f15;
                iIntValue3 = i8;
                f11 = 1.0f;
            }
        } else {
            c = 255;
        }
        float f16 = fMin * ((this.currentState == com.j5evo.carlink.ui.view.AiOrbVisualizerView.State.LISTENING ? this.micLevel * 0.25f : 0.12f * fSin) + 1.0f);
        android.graphics.RadialGradient radialGradient = new android.graphics.RadialGradient(f5, f6, kotlin.ranges.RangesKt.coerceAtLeast(f16, 1.0f), new int[]{iIntValue, iIntValue2, 0}, new float[]{0.0f, 0.7f, 1.0f}, android.graphics.Shader.TileMode.CLAMP);
        this.orbPaint.setStyle(android.graphics.Paint.Style.FILL);
        this.orbPaint.setShader(radialGradient);
        canvas.drawCircle(f5, f6, f16, this.orbPaint);
        this.orbPaint.setShader(null);
        this.orbPaint.setColor(-1);
        android.graphics.Paint paint = this.orbPaint;
        int i9 = com.j5evo.carlink.ui.view.AiOrbVisualizerView.WhenMappings.$EnumSwitchMapping$0[this.currentState.ordinal()];
        if (i9 != 1) {
            if (i9 == 2) {
                f4 = 150;
                i = 105;
            } else if (i9 == 3) {
                f4 = 140;
                i = 115;
            } else {
                if (i9 != 4) {
                    throw new kotlin.NoWhenBranchMatchedException();
                }
                iCoerceIn = 90;
            }
            iCoerceIn = (int) (f4 + (fSin * i));
        } else {
            iCoerceIn = kotlin.ranges.RangesKt.coerceIn((int) (androidx.compose.material3.MenuKt.InTransitionDuration + (this.micLevel * 135)), 100, 255);
        }
        paint.setAlpha(iCoerceIn);
        canvas.drawCircle(f5, f6, f16 * 0.32f, this.orbPaint);
        postInvalidateOnAnimation();
    }
}
