package com.j5evo.carlink.ui.view;

/* JADX INFO: compiled from: CircularRadialVisualizerView.kt */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u0001+B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001cH\u0002J\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0014J\u000e\u0010$\u001a\u00020!2\u0006\u0010%\u001a\u00020\u0011J\u0016\u0010&\u001a\u00020!2\u0006\u0010'\u001a\u00020\u001c2\u0006\u0010(\u001a\u00020\u0011J\u000e\u0010)\u001a\u00020!2\u0006\u0010*\u001a\u00020\u000fR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/j5evo/carlink/ui/view/CircularRadialVisualizerView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "barPaint", "Landroid/graphics/Paint;", "colorPoints", "", "corePaint", "currentMagnitudes", "", "isPlaying", "", "numBars", "particlePaint", "particles", "", "Lcom/j5evo/carlink/ui/view/CircularRadialVisualizerView$Particle;", "[Lcom/j5evo/carlink/ui/view/CircularRadialVisualizerView$Particle;", "random", "Ljava/util/Random;", "ringPaint", "rotationAngle", "", "targetMagnitudes", "getInterpolatedColor", "fraction", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "setPlaying", "playing", "triggerRhythmPulse", "baseEnergy", "bassHit", "updateFft", "data", "Particle", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CircularRadialVisualizerView extends android.view.View {
    public static final int $stable = 8;
    private final android.graphics.Paint barPaint;
    private final int[] colorPoints;
    private final android.graphics.Paint corePaint;
    private final float[] currentMagnitudes;
    private boolean isPlaying;
    private final int numBars;
    private final android.graphics.Paint particlePaint;
    private final com.j5evo.carlink.ui.view.CircularRadialVisualizerView.Particle[] particles;
    private final java.util.Random random;
    private final android.graphics.Paint ringPaint;
    private float rotationAngle;
    private final float[] targetMagnitudes;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CircularRadialVisualizerView(android.content.Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CircularRadialVisualizerView(android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ CircularRadialVisualizerView(android.content.Context context, android.util.AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CircularRadialVisualizerView(android.content.Context context, android.util.AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        this.numBars = 56;
        float[] fArr = new float[56];
        for (int i2 = 0; i2 < 56; i2++) {
            fArr[i2] = 0.1f;
        }
        this.currentMagnitudes = fArr;
        int i3 = this.numBars;
        float[] fArr2 = new float[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            fArr2[i4] = 0.1f;
        }
        this.targetMagnitudes = fArr2;
        this.random = new java.util.Random();
        com.j5evo.carlink.ui.view.CircularRadialVisualizerView.Particle[] particleArr = new com.j5evo.carlink.ui.view.CircularRadialVisualizerView.Particle[18];
        for (int i5 = 0; i5 < 18; i5++) {
            particleArr[i5] = new com.j5evo.carlink.ui.view.CircularRadialVisualizerView.Particle(360.0f * this.random.nextFloat(), 0.6f + (this.random.nextFloat() * 0.4f), 0.004f + (this.random.nextFloat() * 0.008f), 2.0f + (this.random.nextFloat() * 3.0f), this.random.nextInt(150) + 80);
        }
        this.particles = particleArr;
        android.graphics.Paint paint = new android.graphics.Paint(1);
        paint.setStyle(android.graphics.Paint.Style.STROKE);
        paint.setStrokeCap(android.graphics.Paint.Cap.ROUND);
        this.barPaint = paint;
        android.graphics.Paint paint2 = new android.graphics.Paint(1);
        paint2.setStyle(android.graphics.Paint.Style.STROKE);
        paint2.setStrokeWidth(2.5f);
        this.ringPaint = paint2;
        android.graphics.Paint paint3 = new android.graphics.Paint(1);
        paint3.setStyle(android.graphics.Paint.Style.FILL);
        this.corePaint = paint3;
        android.graphics.Paint paint4 = new android.graphics.Paint(1);
        paint4.setStyle(android.graphics.Paint.Style.FILL);
        this.particlePaint = paint4;
        this.colorPoints = new int[]{android.graphics.Color.parseColor("#FF2A85"), android.graphics.Color.parseColor("#FF007F"), android.graphics.Color.parseColor("#A855F7"), android.graphics.Color.parseColor("#7B2CBF"), android.graphics.Color.parseColor("#00E5FF"), android.graphics.Color.parseColor("#FF2A85")};
    }

    /* JADX INFO: compiled from: CircularRadialVisualizerView.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J;\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\bHÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011¨\u0006$"}, d2 = {"Lcom/j5evo/carlink/ui/view/CircularRadialVisualizerView$Particle;", "", "angle", "", "distRatio", "speed", "size", "alpha", "", "(FFFFI)V", "getAlpha", "()I", "setAlpha", "(I)V", "getAngle", "()F", "setAngle", "(F)V", "getDistRatio", "setDistRatio", "getSize", "setSize", "getSpeed", "setSpeed", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    private static final /* data */ class Particle {
        private int alpha;
        private float angle;
        private float distRatio;
        private float size;
        private float speed;

        public static /* synthetic */ com.j5evo.carlink.ui.view.CircularRadialVisualizerView.Particle copy$default(com.j5evo.carlink.ui.view.CircularRadialVisualizerView.Particle particle, float f, float f2, float f3, float f4, int i, int i2, java.lang.Object obj) {
            if ((i2 & 1) != 0) {
                f = particle.angle;
            }
            if ((i2 & 2) != 0) {
                f2 = particle.distRatio;
            }
            float f5 = f2;
            if ((i2 & 4) != 0) {
                f3 = particle.speed;
            }
            float f6 = f3;
            if ((i2 & 8) != 0) {
                f4 = particle.size;
            }
            float f7 = f4;
            if ((i2 & 16) != 0) {
                i = particle.alpha;
            }
            return particle.copy(f, f5, f6, f7, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final float component1() {
            return this.angle;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final float component2() {
            return this.distRatio;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final float component3() {
            return this.speed;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final float component4() {
            return this.size;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int component5() {
            return this.alpha;
        }

        public final com.j5evo.carlink.ui.view.CircularRadialVisualizerView.Particle copy(float angle, float distRatio, float speed, float size, int alpha) {
            return new com.j5evo.carlink.ui.view.CircularRadialVisualizerView.Particle(angle, distRatio, speed, size, alpha);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.j5evo.carlink.ui.view.CircularRadialVisualizerView.Particle)) {
                return false;
            }
            com.j5evo.carlink.ui.view.CircularRadialVisualizerView.Particle particle = (com.j5evo.carlink.ui.view.CircularRadialVisualizerView.Particle) other;
            return java.lang.Float.compare(this.angle, particle.angle) == 0 && java.lang.Float.compare(this.distRatio, particle.distRatio) == 0 && java.lang.Float.compare(this.speed, particle.speed) == 0 && java.lang.Float.compare(this.size, particle.size) == 0 && this.alpha == particle.alpha;
        }

        public final int getAlpha() {
            return this.alpha;
        }

        public final float getAngle() {
            return this.angle;
        }

        public final float getDistRatio() {
            return this.distRatio;
        }

        public final float getSize() {
            return this.size;
        }

        public final float getSpeed() {
            return this.speed;
        }

        public int hashCode() {
            return (((((((java.lang.Float.hashCode(this.angle) * 31) + java.lang.Float.hashCode(this.distRatio)) * 31) + java.lang.Float.hashCode(this.speed)) * 31) + java.lang.Float.hashCode(this.size)) * 31) + java.lang.Integer.hashCode(this.alpha);
        }

        public final void setAlpha(int i) {
            this.alpha = i;
        }

        public final void setAngle(float f) {
            this.angle = f;
        }

        public final void setDistRatio(float f) {
            this.distRatio = f;
        }

        public final void setSize(float f) {
            this.size = f;
        }

        public final void setSpeed(float f) {
            this.speed = f;
        }

        public java.lang.String toString() {
            return "Particle(angle=" + this.angle + ", distRatio=" + this.distRatio + ", speed=" + this.speed + ", size=" + this.size + ", alpha=" + this.alpha + ")";
        }

        public Particle(float f, float f2, float f3, float f4, int i) {
            this.angle = f;
            this.distRatio = f2;
            this.speed = f3;
            this.size = f4;
            this.alpha = i;
        }
    }

    public final void setPlaying(boolean playing) {
        if (this.isPlaying != playing) {
            this.isPlaying = playing;
            postInvalidateOnAnimation();
        }
    }

    public final void updateFft(float[] data) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(data, "data");
        int iMin = java.lang.Math.min(data.length, this.numBars);
        for (int i = 0; i < iMin; i++) {
            this.targetMagnitudes[i] = kotlin.ranges.RangesKt.coerceIn(data[i], 0.08f, 1.0f);
        }
        postInvalidateOnAnimation();
    }

    public final void triggerRhythmPulse(float baseEnergy, boolean bassHit) {
        float f;
        float f2;
        float fNextFloat;
        if (this.isPlaying) {
            if (bassHit) {
                baseEnergy = 0.85f;
            }
            int i = this.numBars;
            for (int i2 = 0; i2 < i; i2++) {
                int i3 = this.numBars;
                if (i2 < i3 / 4 || i2 > (i3 * 3) / 4) {
                    f = (bassHit ? 0.6f : 0.1f) + 1.0f;
                } else {
                    int i4 = i3 / 3;
                    if (i2 > (i3 * 2) / 3 || i4 > i2) {
                        f2 = 0.5f;
                        fNextFloat = this.random.nextFloat() * 0.5f;
                    } else {
                        fNextFloat = this.random.nextFloat() * 0.4f;
                        f2 = 0.75f;
                    }
                    f = fNextFloat + f2;
                }
                this.targetMagnitudes[i2] = kotlin.ranges.RangesKt.coerceIn((f * baseEnergy) + (this.random.nextFloat() * 0.35f), 0.1f, 1.0f);
            }
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.View
    protected void onDraw(android.graphics.Canvas canvas) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float width = getWidth();
        float height = getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        float f = width / 2.0f;
        float f2 = height / 2.0f;
        float fMin = java.lang.Math.min(f, f2) * 0.95f;
        float f3 = fMin * 0.56f;
        float f4 = fMin * 0.42f;
        int i = this.numBars;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.isPlaying) {
                float f5 = this.targetMagnitudes[i2];
                float[] fArr = this.currentMagnitudes;
                float f6 = fArr[i2];
                if (f5 > f6) {
                    fArr[i2] = f6 + ((f5 - f6) * 0.55f);
                } else {
                    float f7 = f6 - 0.05f;
                    fArr[i2] = f7;
                    if (f7 < 0.08f) {
                        fArr[i2] = 0.08f;
                    }
                }
            } else {
                float[] fArr2 = this.currentMagnitudes;
                fArr2[i2] = kotlin.ranges.RangesKt.coerceAtLeast(fArr2[i2] - 0.08f, 0.05f);
            }
        }
        if (this.isPlaying) {
            this.rotationAngle = (this.rotationAngle + 0.35f) % 360.0f;
        }
        float f8 = 0.85f * f3;
        this.corePaint.setShader(new android.graphics.RadialGradient(f, f2, f8, new int[]{android.graphics.Color.parseColor("#4D8338EC"), android.graphics.Color.parseColor("#B30A0514")}, new float[]{0.0f, 1.0f}, android.graphics.Shader.TileMode.CLAMP));
        canvas.drawCircle(f, f2, f8, this.corePaint);
        float f9 = f8 * 0.45f;
        this.corePaint.setShader(null);
        this.corePaint.setColor(android.graphics.Color.parseColor(this.isPlaying ? "#D9FF007F" : "#663A0CA3"));
        canvas.drawCircle(f, f2, f9, this.corePaint);
        this.ringPaint.setColor(android.graphics.Color.parseColor(this.isPlaying ? "#FF007F" : "#4D00E5FF"));
        canvas.drawCircle(f, f2, f3, this.ringPaint);
        float f10 = getResources().getDisplayMetrics().density;
        this.barPaint.setStrokeWidth(kotlin.ranges.RangesKt.coerceAtLeast(2.4f * f10, 1.8f));
        int i3 = this.numBars;
        float f11 = (float) (6.283185307179586d / ((double) i3));
        double d = 180.0f;
        float f12 = (float) ((((double) this.rotationAngle) * 3.141592653589793d) / d);
        int i4 = 0;
        while (i4 < i3) {
            float f13 = i4;
            float fCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast(this.currentMagnitudes[i4] * f4, 3.0f * f10);
            int i5 = i4;
            double d2 = (f13 * f11) + f12;
            int i6 = i3;
            float f14 = f11;
            float fCos = (((float) java.lang.Math.cos(d2)) * f3) + f;
            float fSin = (((float) java.lang.Math.sin(d2)) * f3) + f2;
            float f15 = fCoerceAtLeast + f3;
            float f16 = f10;
            float fCos2 = (((float) java.lang.Math.cos(d2)) * f15) + f;
            float fSin2 = f2 + (f15 * ((float) java.lang.Math.sin(d2)));
            this.barPaint.setColor(getInterpolatedColor(f13 / this.numBars));
            canvas.drawLine(fCos, fSin, fCos2, fSin2, this.barPaint);
            i4 = i5 + 1;
            f3 = f3;
            f2 = f2;
            f10 = f16;
            f12 = f12;
            i3 = i6;
            f11 = f14;
        }
        float f17 = f10;
        float f18 = f2;
        if (this.isPlaying) {
            com.j5evo.carlink.ui.view.CircularRadialVisualizerView.Particle[] particleArr = this.particles;
            int length = particleArr.length;
            int i7 = 0;
            while (i7 < length) {
                com.j5evo.carlink.ui.view.CircularRadialVisualizerView.Particle particle = particleArr[i7];
                particle.setDistRatio(particle.getDistRatio() + particle.getSpeed());
                if (particle.getDistRatio() > 1.05f) {
                    particle.setDistRatio(0.58f);
                    particle.setAngle(this.random.nextFloat() * 360.0f);
                    particle.setAlpha(this.random.nextInt(155) + 100);
                }
                double angle = (float) ((((double) particle.getAngle()) * 3.141592653589793d) / d);
                float f19 = f17;
                float distRatio = (particle.getDistRatio() * fMin * ((float) java.lang.Math.cos(angle))) + f;
                float distRatio2 = (particle.getDistRatio() * fMin * ((float) java.lang.Math.sin(angle))) + f18;
                this.particlePaint.setColor(android.graphics.Color.parseColor("#FF2A85"));
                this.particlePaint.setAlpha(kotlin.ranges.RangesKt.coerceIn((int) (particle.getAlpha() * (1.0f - ((particle.getDistRatio() - 0.58f) / 0.47f))), 0, 255));
                canvas.drawCircle(distRatio, distRatio2, particle.getSize() * f19 * 0.5f, this.particlePaint);
                i7++;
                f17 = f19;
            }
        }
        if (this.isPlaying) {
            postInvalidateOnAnimation();
        }
    }

    private final int getInterpolatedColor(float fraction) {
        int length = this.colorPoints.length;
        float f = fraction * (length - 1);
        int iCoerceIn = kotlin.ranges.RangesKt.coerceIn((int) f, 0, length - 2);
        float f2 = f - iCoerceIn;
        int[] iArr = this.colorPoints;
        int i = iArr[iCoerceIn];
        int i2 = iArr[iCoerceIn + 1];
        return android.graphics.Color.rgb((int) (android.graphics.Color.red(i) + ((android.graphics.Color.red(i2) - android.graphics.Color.red(i)) * f2)), (int) (android.graphics.Color.green(i) + ((android.graphics.Color.green(i2) - android.graphics.Color.green(i)) * f2)), (int) (android.graphics.Color.blue(i) + (f2 * (android.graphics.Color.blue(i2) - android.graphics.Color.blue(i)))));
    }
}
