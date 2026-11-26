package androidx.compose.foundation;

/* JADX INFO: compiled from: AndroidOverscroll.android.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u00105\u001a\u00020+H\u0002J?\u00106\u001a\u00020+2\u0006\u00107\u001a\u0002082\"\u00109\u001a\u001e\b\u0001\u0012\u0004\u0012\u000208\u0012\n\u0012\b\u0012\u0004\u0012\u0002080;\u0012\u0006\u0012\u0004\u0018\u00010<0:H\u0096@ø\u0001\u0000¢\u0006\u0004\b=\u0010>J6\u0010?\u001a\u00020/2\u0006\u0010@\u001a\u00020/2\u0006\u0010A\u001a\u00020B2\u0012\u0010C\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020/0)H\u0016ø\u0001\u0000¢\u0006\u0004\bD\u0010EJ\b\u0010F\u001a\u00020+H\u0002J\"\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020/2\u0006\u0010J\u001a\u00020/H\u0002ø\u0001\u0000¢\u0006\u0004\bK\u0010LJ\"\u0010M\u001a\u00020H2\u0006\u0010I\u001a\u00020/2\u0006\u0010J\u001a\u00020/H\u0002ø\u0001\u0000¢\u0006\u0004\bN\u0010LJ\"\u0010O\u001a\u00020H2\u0006\u0010I\u001a\u00020/2\u0006\u0010J\u001a\u00020/H\u0002ø\u0001\u0000¢\u0006\u0004\bP\u0010LJ\"\u0010Q\u001a\u00020H2\u0006\u0010I\u001a\u00020/2\u0006\u0010J\u001a\u00020/H\u0002ø\u0001\u0000¢\u0006\u0004\bR\u0010LJ\u001a\u0010S\u001a\u00020\u001e2\u0006\u0010@\u001a\u00020/H\u0002ø\u0001\u0000¢\u0006\u0004\bT\u0010UJ\b\u0010V\u001a\u00020\u001eH\u0002J \u0010W\u001a\u00020\u001e*\u00020X2\u0006\u0010Y\u001a\u00020\t2\n\u0010Z\u001a\u00060[j\u0002`\\H\u0002J \u0010]\u001a\u00020\u001e*\u00020X2\u0006\u0010^\u001a\u00020\t2\n\u0010Z\u001a\u00060[j\u0002`\\H\u0002J\n\u0010_\u001a\u00020+*\u00020XJ \u0010`\u001a\u00020\u001e*\u00020X2\u0006\u0010a\u001a\u00020\t2\n\u0010Z\u001a\u00060[j\u0002`\\H\u0002J \u0010b\u001a\u00020\u001e*\u00020X2\u0006\u0010c\u001a\u00020\t2\n\u0010Z\u001a\u00060[j\u0002`\\H\u0002R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\u00020\u000fX\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u0012X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R+\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\r8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\u001d\u001a\u00020\u001e8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0014\u0010%\u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\"R\u000e\u0010&\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010(\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020+0)X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010,\u001a\u0004\u0018\u00010-X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0002\n\u0000R\u0016\u0010.\u001a\u0004\u0018\u00010/X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006d"}, d2 = {"Landroidx/compose/foundation/AndroidEdgeEffectOverscrollEffect;", "Landroidx/compose/foundation/OverscrollEffect;", "context", "Landroid/content/Context;", "overscrollConfig", "Landroidx/compose/foundation/OverscrollConfiguration;", "(Landroid/content/Context;Landroidx/compose/foundation/OverscrollConfiguration;)V", "allEffects", "", "Landroid/widget/EdgeEffect;", "bottomEffect", "bottomEffectNegation", "consumeCount", "", "containerSize", "Landroidx/compose/ui/geometry/Size;", "J", "effectModifier", "Landroidx/compose/ui/Modifier;", "getEffectModifier", "()Landroidx/compose/ui/Modifier;", "<set-?>", "invalidateCount", "getInvalidateCount", "()I", "setInvalidateCount", "(I)V", "invalidateCount$delegate", "Landroidx/compose/runtime/MutableIntState;", "invalidationEnabled", "", "getInvalidationEnabled$foundation_release$annotations", "()V", "getInvalidationEnabled$foundation_release", "()Z", "setInvalidationEnabled$foundation_release", "(Z)V", "isInProgress", "leftEffect", "leftEffectNegation", "onNewSize", "Lkotlin/Function1;", "Landroidx/compose/ui/unit/IntSize;", "", "pointerId", "Landroidx/compose/ui/input/pointer/PointerId;", "pointerPosition", "Landroidx/compose/ui/geometry/Offset;", "rightEffect", "rightEffectNegation", "scrollCycleInProgress", "topEffect", "topEffectNegation", "animateToRelease", "applyToFling", "velocity", "Landroidx/compose/ui/unit/Velocity;", "performFling", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "applyToFling-BMRW4eQ", "(JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "applyToScroll", "delta", "source", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "performScroll", "applyToScroll-Rhakbz0", "(JILkotlin/jvm/functions/Function1;)J", "invalidateOverscroll", "pullBottom", "", "scroll", "displacement", "pullBottom-0a9Yr6o", "(JJ)F", "pullLeft", "pullLeft-0a9Yr6o", "pullRight", "pullRight-0a9Yr6o", "pullTop", "pullTop-0a9Yr6o", "releaseOppositeOverscroll", "releaseOppositeOverscroll-k-4lQ0M", "(J)Z", "stopOverscrollAnimation", "drawBottom", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "bottom", "canvas", "Landroid/graphics/Canvas;", "Landroidx/compose/ui/graphics/NativeCanvas;", "drawLeft", "left", "drawOverscroll", "drawRight", "right", "drawTop", "top", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AndroidEdgeEffectOverscrollEffect implements androidx.compose.foundation.OverscrollEffect {
    public static final int $stable = 0;
    private final java.util.List<android.widget.EdgeEffect> allEffects;
    private final android.widget.EdgeEffect bottomEffect;
    private final android.widget.EdgeEffect bottomEffectNegation;
    private int consumeCount;
    private long containerSize;
    private final androidx.compose.ui.Modifier effectModifier;

    /* JADX INFO: renamed from: invalidateCount$delegate, reason: from kotlin metadata */
    private final androidx.compose.runtime.MutableIntState invalidateCount;
    private boolean invalidationEnabled;
    private final android.widget.EdgeEffect leftEffect;
    private final android.widget.EdgeEffect leftEffectNegation;
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.unit.IntSize, kotlin.Unit> onNewSize;
    private final androidx.compose.foundation.OverscrollConfiguration overscrollConfig;
    private androidx.compose.ui.input.pointer.PointerId pointerId;
    private androidx.compose.ui.geometry.Offset pointerPosition;
    private final android.widget.EdgeEffect rightEffect;
    private final android.widget.EdgeEffect rightEffectNegation;
    private boolean scrollCycleInProgress;
    private final android.widget.EdgeEffect topEffect;
    private final android.widget.EdgeEffect topEffectNegation;

    public static /* synthetic */ void getInvalidationEnabled$foundation_release$annotations() {
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    public androidx.compose.ui.Modifier getEffectModifier() {
        return this.effectModifier;
    }

    /* JADX INFO: renamed from: getInvalidationEnabled$foundation_release, reason: from getter */
    public final boolean getInvalidationEnabled() {
        return this.invalidationEnabled;
    }

    public final void setInvalidationEnabled$foundation_release(boolean z) {
        this.invalidationEnabled = z;
    }

    public AndroidEdgeEffectOverscrollEffect(android.content.Context context, androidx.compose.foundation.OverscrollConfiguration overscrollConfiguration) {
        this.overscrollConfig = overscrollConfiguration;
        android.widget.EdgeEffect edgeEffectCreate = androidx.compose.foundation.EdgeEffectCompat.INSTANCE.create(context, null);
        this.topEffect = edgeEffectCreate;
        android.widget.EdgeEffect edgeEffectCreate2 = androidx.compose.foundation.EdgeEffectCompat.INSTANCE.create(context, null);
        this.bottomEffect = edgeEffectCreate2;
        android.widget.EdgeEffect edgeEffectCreate3 = androidx.compose.foundation.EdgeEffectCompat.INSTANCE.create(context, null);
        this.leftEffect = edgeEffectCreate3;
        android.widget.EdgeEffect edgeEffectCreate4 = androidx.compose.foundation.EdgeEffectCompat.INSTANCE.create(context, null);
        this.rightEffect = edgeEffectCreate4;
        java.util.List<android.widget.EdgeEffect> listListOf = kotlin.collections.CollectionsKt.listOf((java.lang.Object[]) new android.widget.EdgeEffect[]{edgeEffectCreate3, edgeEffectCreate, edgeEffectCreate4, edgeEffectCreate2});
        this.allEffects = listListOf;
        this.topEffectNegation = androidx.compose.foundation.EdgeEffectCompat.INSTANCE.create(context, null);
        this.bottomEffectNegation = androidx.compose.foundation.EdgeEffectCompat.INSTANCE.create(context, null);
        this.leftEffectNegation = androidx.compose.foundation.EdgeEffectCompat.INSTANCE.create(context, null);
        this.rightEffectNegation = androidx.compose.foundation.EdgeEffectCompat.INSTANCE.create(context, null);
        int size = listListOf.size();
        for (int i = 0; i < size; i++) {
            listListOf.get(i).setColor(androidx.compose.ui.graphics.ColorKt.m3528toArgb8_81llA(this.overscrollConfig.getGlowColor()));
        }
        this.consumeCount = -1;
        this.invalidateCount = androidx.compose.runtime.SnapshotIntStateKt.mutableIntStateOf(0);
        this.invalidationEnabled = true;
        this.containerSize = androidx.compose.ui.geometry.Size.INSTANCE.m3311getZeroNHjbRc();
        kotlin.jvm.functions.Function1<androidx.compose.ui.unit.IntSize, kotlin.Unit> function1 = new kotlin.jvm.functions.Function1<androidx.compose.ui.unit.IntSize, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$onNewSize$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.unit.IntSize intSize) {
                m255invokeozmzZPI(intSize.getPackedValue());
                return kotlin.Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke-ozmzZPI, reason: not valid java name */
            public final void m255invokeozmzZPI(long j) {
                boolean z = !androidx.compose.ui.geometry.Size.m3298equalsimpl0(androidx.compose.ui.unit.IntSizeKt.m5975toSizeozmzZPI(j), this.this$0.containerSize);
                this.this$0.containerSize = androidx.compose.ui.unit.IntSizeKt.m5975toSizeozmzZPI(j);
                if (z) {
                    this.this$0.topEffect.setSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j));
                    this.this$0.bottomEffect.setSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j));
                    this.this$0.leftEffect.setSize(androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j), androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j));
                    this.this$0.rightEffect.setSize(androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j), androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j));
                    this.this$0.topEffectNegation.setSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j));
                    this.this$0.bottomEffectNegation.setSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j));
                    this.this$0.leftEffectNegation.setSize(androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j), androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j));
                    this.this$0.rightEffectNegation.setSize(androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j), androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j));
                }
                if (z) {
                    this.this$0.invalidateOverscroll();
                    this.this$0.animateToRelease();
                }
            }
        };
        this.onNewSize = function1;
        this.effectModifier = androidx.compose.ui.layout.OnRemeasuredModifierKt.onSizeChanged(androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.pointerInput(androidx.compose.ui.Modifier.INSTANCE.then(androidx.compose.foundation.AndroidOverscroll_androidKt.StretchOverscrollNonClippingLayer), kotlin.Unit.INSTANCE, new androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$effectModifier$1(this, null)), function1).then(new androidx.compose.foundation.DrawOverscrollModifier(this, androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled() ? new kotlin.jvm.functions.Function1<androidx.compose.ui.platform.InspectorInfo, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$special$$inlined$debugInspectorInfo$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.platform.InspectorInfo inspectorInfo) {
                invoke2(inspectorInfo);
                return kotlin.Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(androidx.compose.ui.platform.InspectorInfo inspectorInfo) {
                inspectorInfo.setName("overscroll");
                inspectorInfo.setValue(this.this$0);
            }
        } : androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()));
    }

    private final int getInvalidateCount() {
        return this.invalidateCount.getIntValue();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003f  */
    /* JADX WARN: Code duplicated, block: B:57:0x0131  */
    /* JADX WARN: Code duplicated, block: B:59:0x0136  */
    /* JADX WARN: Code duplicated, block: B:61:0x013e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0142  */
    /* JADX WARN: Code duplicated, block: B:64:0x0145 A[ADDED_TO_REGION] */
    @Override // androidx.compose.foundation.OverscrollEffect
    /* JADX INFO: renamed from: applyToScroll-Rhakbz0, reason: not valid java name */
    public long mo254applyToScrollRhakbz0(long delta, int source, kotlin.jvm.functions.Function1<? super androidx.compose.ui.geometry.Offset, androidx.compose.ui.geometry.Offset> performScroll) {
        float fM251pullTop0a9Yr6o;
        boolean z;
        boolean z2;
        float fM249pullLeft0a9Yr6o;
        if (androidx.compose.ui.geometry.Size.m3304isEmptyimpl(this.containerSize)) {
            return performScroll.invoke(androidx.compose.ui.geometry.Offset.m3222boximpl(delta)).getPackedValue();
        }
        boolean z3 = true;
        if (!this.scrollCycleInProgress) {
            stopOverscrollAnimation();
            this.scrollCycleInProgress = true;
        }
        androidx.compose.ui.geometry.Offset offset = this.pointerPosition;
        long packedValue = offset != null ? offset.getPackedValue() : androidx.compose.ui.geometry.SizeKt.m3312getCenteruvyYCjk(this.containerSize);
        float f = 0.0f;
        if (androidx.compose.ui.geometry.Offset.m3234getYimpl(delta) == 0.0f) {
            fM251pullTop0a9Yr6o = 0.0f;
        } else if (androidx.compose.foundation.EdgeEffectCompat.INSTANCE.getDistanceCompat(this.topEffect) != 0.0f) {
            fM251pullTop0a9Yr6o = m251pullTop0a9Yr6o(delta, packedValue);
            if (androidx.compose.foundation.EdgeEffectCompat.INSTANCE.getDistanceCompat(this.topEffect) == 0.0f) {
                this.topEffect.onRelease();
            }
        } else if (androidx.compose.foundation.EdgeEffectCompat.INSTANCE.getDistanceCompat(this.bottomEffect) == 0.0f) {
            fM251pullTop0a9Yr6o = 0.0f;
        } else {
            fM251pullTop0a9Yr6o = m248pullBottom0a9Yr6o(delta, packedValue);
            if (androidx.compose.foundation.EdgeEffectCompat.INSTANCE.getDistanceCompat(this.bottomEffect) == 0.0f) {
                this.bottomEffect.onRelease();
            }
        }
        if (androidx.compose.ui.geometry.Offset.m3233getXimpl(delta) != 0.0f) {
            if (androidx.compose.foundation.EdgeEffectCompat.INSTANCE.getDistanceCompat(this.leftEffect) != 0.0f) {
                fM249pullLeft0a9Yr6o = m249pullLeft0a9Yr6o(delta, packedValue);
                if (androidx.compose.foundation.EdgeEffectCompat.INSTANCE.getDistanceCompat(this.leftEffect) == 0.0f) {
                    this.leftEffect.onRelease();
                }
            } else if (androidx.compose.foundation.EdgeEffectCompat.INSTANCE.getDistanceCompat(this.rightEffect) != 0.0f) {
                fM249pullLeft0a9Yr6o = m250pullRight0a9Yr6o(delta, packedValue);
                if (androidx.compose.foundation.EdgeEffectCompat.INSTANCE.getDistanceCompat(this.rightEffect) == 0.0f) {
                    this.rightEffect.onRelease();
                }
            }
            f = fM249pullLeft0a9Yr6o;
        }
        long jOffset = androidx.compose.ui.geometry.OffsetKt.Offset(f, fM251pullTop0a9Yr6o);
        if (!androidx.compose.ui.geometry.Offset.m3230equalsimpl0(jOffset, androidx.compose.ui.geometry.Offset.INSTANCE.m3249getZeroF1C5BW0())) {
            invalidateOverscroll();
        }
        long jM3237minusMKHz9U = androidx.compose.ui.geometry.Offset.m3237minusMKHz9U(delta, jOffset);
        long packedValue2 = performScroll.invoke(androidx.compose.ui.geometry.Offset.m3222boximpl(jM3237minusMKHz9U)).getPackedValue();
        long jM3237minusMKHz9U2 = androidx.compose.ui.geometry.Offset.m3237minusMKHz9U(jM3237minusMKHz9U, packedValue2);
        boolean z4 = false;
        if (androidx.compose.ui.input.nestedscroll.NestedScrollSource.m4507equalsimpl0(source, androidx.compose.ui.input.nestedscroll.NestedScrollSource.INSTANCE.m4512getDragWNlRxjI())) {
            if (androidx.compose.ui.geometry.Offset.m3233getXimpl(jM3237minusMKHz9U2) > 0.5f) {
                m249pullLeft0a9Yr6o(jM3237minusMKHz9U2, packedValue);
            } else {
                if (androidx.compose.ui.geometry.Offset.m3233getXimpl(jM3237minusMKHz9U2) < -0.5f) {
                    m250pullRight0a9Yr6o(jM3237minusMKHz9U2, packedValue);
                } else {
                    z = false;
                }
                if (androidx.compose.ui.geometry.Offset.m3234getYimpl(jM3237minusMKHz9U2) > 0.5f) {
                    m251pullTop0a9Yr6o(jM3237minusMKHz9U2, packedValue);
                } else {
                    if (androidx.compose.ui.geometry.Offset.m3234getYimpl(jM3237minusMKHz9U2) < -0.5f) {
                        m248pullBottom0a9Yr6o(jM3237minusMKHz9U2, packedValue);
                    } else {
                        z2 = false;
                    }
                    if (!z && !z2) {
                        z3 = false;
                    }
                    z4 = z3;
                }
                z2 = true;
                if (!z) {
                    z3 = false;
                }
                z4 = z3;
            }
            z = true;
            if (androidx.compose.ui.geometry.Offset.m3234getYimpl(jM3237minusMKHz9U2) > 0.5f) {
                m251pullTop0a9Yr6o(jM3237minusMKHz9U2, packedValue);
            } else {
                if (androidx.compose.ui.geometry.Offset.m3234getYimpl(jM3237minusMKHz9U2) < -0.5f) {
                    m248pullBottom0a9Yr6o(jM3237minusMKHz9U2, packedValue);
                } else {
                    z2 = false;
                }
                if (!z) {
                    z3 = false;
                }
                z4 = z3;
            }
            z2 = true;
            if (!z) {
                z3 = false;
            }
            z4 = z3;
        }
        if (m252releaseOppositeOverscrollk4lQ0M(delta) || z4) {
            invalidateOverscroll();
        }
        return androidx.compose.ui.geometry.Offset.m3238plusMKHz9U(jOffset, packedValue2);
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0142  */
    /* JADX WARN: Code duplicated, block: B:59:0x0152  */
    /* JADX WARN: Code duplicated, block: B:61:0x015a  */
    /* JADX WARN: Code duplicated, block: B:64:0x0172  */
    /* JADX WARN: Code duplicated, block: B:65:0x0182  */
    /* JADX WARN: Code duplicated, block: B:67:0x018a  */
    /* JADX WARN: Code duplicated, block: B:70:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // androidx.compose.foundation.OverscrollEffect
    /* JADX INFO: renamed from: applyToFling-BMRW4eQ, reason: not valid java name */
    public java.lang.Object mo253applyToFlingBMRW4eQ(long j, kotlin.jvm.functions.Function2<? super androidx.compose.ui.unit.Velocity, ? super kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity>, ? extends java.lang.Object> function2, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
        androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$applyToFling$1 androidEdgeEffectOverscrollEffect$applyToFling$1;
        float fM6030getXimpl;
        float fM6031getYimpl;
        long jM6033minusAH228Gc;
        androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect;
        long jM6033minusAH228Gc2;
        if (continuation instanceof androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$applyToFling$1) {
            androidEdgeEffectOverscrollEffect$applyToFling$1 = (androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$applyToFling$1) continuation;
            if ((androidEdgeEffectOverscrollEffect$applyToFling$1.label & Integer.MIN_VALUE) != 0) {
                androidEdgeEffectOverscrollEffect$applyToFling$1.label -= Integer.MIN_VALUE;
            } else {
                androidEdgeEffectOverscrollEffect$applyToFling$1 = new androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$applyToFling$1(this, continuation);
            }
        } else {
            androidEdgeEffectOverscrollEffect$applyToFling$1 = new androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$applyToFling$1(this, continuation);
        }
        java.lang.Object objInvoke = androidEdgeEffectOverscrollEffect$applyToFling$1.result;
        java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = androidEdgeEffectOverscrollEffect$applyToFling$1.label;
        if (i != 0) {
            if (i == 1) {
                kotlin.ResultKt.throwOnFailure(objInvoke);
                return kotlin.Unit.INSTANCE;
            }
            if (i != 2) {
                throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jM6033minusAH228Gc = androidEdgeEffectOverscrollEffect$applyToFling$1.J$0;
            androidEdgeEffectOverscrollEffect = (androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect) androidEdgeEffectOverscrollEffect$applyToFling$1.L$0;
            kotlin.ResultKt.throwOnFailure(objInvoke);
            jM6033minusAH228Gc2 = androidx.compose.ui.unit.Velocity.m6033minusAH228Gc(jM6033minusAH228Gc, ((androidx.compose.ui.unit.Velocity) objInvoke).getPackedValue());
            androidEdgeEffectOverscrollEffect.scrollCycleInProgress = false;
            if (androidx.compose.ui.unit.Velocity.m6030getXimpl(jM6033minusAH228Gc2) > 0.0f) {
                androidx.compose.foundation.EdgeEffectCompat.INSTANCE.onAbsorbCompat(androidEdgeEffectOverscrollEffect.leftEffect, kotlin.math.MathKt.roundToInt(androidx.compose.ui.unit.Velocity.m6030getXimpl(jM6033minusAH228Gc2)));
            } else if (androidx.compose.ui.unit.Velocity.m6030getXimpl(jM6033minusAH228Gc2) < 0.0f) {
                androidx.compose.foundation.EdgeEffectCompat.INSTANCE.onAbsorbCompat(androidEdgeEffectOverscrollEffect.rightEffect, -kotlin.math.MathKt.roundToInt(androidx.compose.ui.unit.Velocity.m6030getXimpl(jM6033minusAH228Gc2)));
            }
            if (androidx.compose.ui.unit.Velocity.m6031getYimpl(jM6033minusAH228Gc2) > 0.0f) {
                androidx.compose.foundation.EdgeEffectCompat.INSTANCE.onAbsorbCompat(androidEdgeEffectOverscrollEffect.topEffect, kotlin.math.MathKt.roundToInt(androidx.compose.ui.unit.Velocity.m6031getYimpl(jM6033minusAH228Gc2)));
            } else if (androidx.compose.ui.unit.Velocity.m6031getYimpl(jM6033minusAH228Gc2) < 0.0f) {
                androidx.compose.foundation.EdgeEffectCompat.INSTANCE.onAbsorbCompat(androidEdgeEffectOverscrollEffect.bottomEffect, -kotlin.math.MathKt.roundToInt(androidx.compose.ui.unit.Velocity.m6031getYimpl(jM6033minusAH228Gc2)));
            }
            if (!androidx.compose.ui.unit.Velocity.m6029equalsimpl0(jM6033minusAH228Gc2, androidx.compose.ui.unit.Velocity.INSTANCE.m6041getZero9UxMQ8M())) {
                androidEdgeEffectOverscrollEffect.invalidateOverscroll();
            }
            androidEdgeEffectOverscrollEffect.animateToRelease();
            return kotlin.Unit.INSTANCE;
        }
        kotlin.ResultKt.throwOnFailure(objInvoke);
        if (androidx.compose.ui.geometry.Size.m3304isEmptyimpl(this.containerSize)) {
            androidx.compose.ui.unit.Velocity velocityM6021boximpl = androidx.compose.ui.unit.Velocity.m6021boximpl(j);
            androidEdgeEffectOverscrollEffect$applyToFling$1.label = 1;
            if (function2.invoke(velocityM6021boximpl, androidEdgeEffectOverscrollEffect$applyToFling$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return kotlin.Unit.INSTANCE;
        }
        if (androidx.compose.ui.unit.Velocity.m6030getXimpl(j) > 0.0f && androidx.compose.foundation.EdgeEffectCompat.INSTANCE.getDistanceCompat(this.leftEffect) != 0.0f) {
            androidx.compose.foundation.EdgeEffectCompat.INSTANCE.onAbsorbCompat(this.leftEffect, kotlin.math.MathKt.roundToInt(androidx.compose.ui.unit.Velocity.m6030getXimpl(j)));
            fM6030getXimpl = androidx.compose.ui.unit.Velocity.m6030getXimpl(j);
        } else if (androidx.compose.ui.unit.Velocity.m6030getXimpl(j) >= 0.0f || androidx.compose.foundation.EdgeEffectCompat.INSTANCE.getDistanceCompat(this.rightEffect) == 0.0f) {
            fM6030getXimpl = 0.0f;
        } else {
            androidx.compose.foundation.EdgeEffectCompat.INSTANCE.onAbsorbCompat(this.rightEffect, -kotlin.math.MathKt.roundToInt(androidx.compose.ui.unit.Velocity.m6030getXimpl(j)));
            fM6030getXimpl = androidx.compose.ui.unit.Velocity.m6030getXimpl(j);
        }
        if (androidx.compose.ui.unit.Velocity.m6031getYimpl(j) > 0.0f && androidx.compose.foundation.EdgeEffectCompat.INSTANCE.getDistanceCompat(this.topEffect) != 0.0f) {
            androidx.compose.foundation.EdgeEffectCompat.INSTANCE.onAbsorbCompat(this.topEffect, kotlin.math.MathKt.roundToInt(androidx.compose.ui.unit.Velocity.m6031getYimpl(j)));
            fM6031getYimpl = androidx.compose.ui.unit.Velocity.m6031getYimpl(j);
        } else if (androidx.compose.ui.unit.Velocity.m6031getYimpl(j) >= 0.0f || androidx.compose.foundation.EdgeEffectCompat.INSTANCE.getDistanceCompat(this.bottomEffect) == 0.0f) {
            fM6031getYimpl = 0.0f;
        } else {
            androidx.compose.foundation.EdgeEffectCompat.INSTANCE.onAbsorbCompat(this.bottomEffect, -kotlin.math.MathKt.roundToInt(androidx.compose.ui.unit.Velocity.m6031getYimpl(j)));
            fM6031getYimpl = androidx.compose.ui.unit.Velocity.m6031getYimpl(j);
        }
        long jVelocity = androidx.compose.ui.unit.VelocityKt.Velocity(fM6030getXimpl, fM6031getYimpl);
        if (!androidx.compose.ui.unit.Velocity.m6029equalsimpl0(jVelocity, androidx.compose.ui.unit.Velocity.INSTANCE.m6041getZero9UxMQ8M())) {
            invalidateOverscroll();
        }
        jM6033minusAH228Gc = androidx.compose.ui.unit.Velocity.m6033minusAH228Gc(j, jVelocity);
        androidx.compose.ui.unit.Velocity velocityM6021boximpl2 = androidx.compose.ui.unit.Velocity.m6021boximpl(jM6033minusAH228Gc);
        androidEdgeEffectOverscrollEffect$applyToFling$1.L$0 = this;
        androidEdgeEffectOverscrollEffect$applyToFling$1.J$0 = jM6033minusAH228Gc;
        androidEdgeEffectOverscrollEffect$applyToFling$1.label = 2;
        objInvoke = function2.invoke(velocityM6021boximpl2, androidEdgeEffectOverscrollEffect$applyToFling$1);
        if (objInvoke == coroutine_suspended) {
            return coroutine_suspended;
        }
        androidEdgeEffectOverscrollEffect = this;
        jM6033minusAH228Gc2 = androidx.compose.ui.unit.Velocity.m6033minusAH228Gc(jM6033minusAH228Gc, ((androidx.compose.ui.unit.Velocity) objInvoke).getPackedValue());
        androidEdgeEffectOverscrollEffect.scrollCycleInProgress = false;
        if (androidx.compose.ui.unit.Velocity.m6030getXimpl(jM6033minusAH228Gc2) > 0.0f) {
            androidx.compose.foundation.EdgeEffectCompat.INSTANCE.onAbsorbCompat(androidEdgeEffectOverscrollEffect.leftEffect, kotlin.math.MathKt.roundToInt(androidx.compose.ui.unit.Velocity.m6030getXimpl(jM6033minusAH228Gc2)));
        } else if (androidx.compose.ui.unit.Velocity.m6030getXimpl(jM6033minusAH228Gc2) < 0.0f) {
            androidx.compose.foundation.EdgeEffectCompat.INSTANCE.onAbsorbCompat(androidEdgeEffectOverscrollEffect.rightEffect, -kotlin.math.MathKt.roundToInt(androidx.compose.ui.unit.Velocity.m6030getXimpl(jM6033minusAH228Gc2)));
        }
        if (androidx.compose.ui.unit.Velocity.m6031getYimpl(jM6033minusAH228Gc2) > 0.0f) {
            androidx.compose.foundation.EdgeEffectCompat.INSTANCE.onAbsorbCompat(androidEdgeEffectOverscrollEffect.topEffect, kotlin.math.MathKt.roundToInt(androidx.compose.ui.unit.Velocity.m6031getYimpl(jM6033minusAH228Gc2)));
        } else if (androidx.compose.ui.unit.Velocity.m6031getYimpl(jM6033minusAH228Gc2) < 0.0f) {
            androidx.compose.foundation.EdgeEffectCompat.INSTANCE.onAbsorbCompat(androidEdgeEffectOverscrollEffect.bottomEffect, -kotlin.math.MathKt.roundToInt(androidx.compose.ui.unit.Velocity.m6031getYimpl(jM6033minusAH228Gc2)));
        }
        if (!androidx.compose.ui.unit.Velocity.m6029equalsimpl0(jM6033minusAH228Gc2, androidx.compose.ui.unit.Velocity.INSTANCE.m6041getZero9UxMQ8M())) {
            androidEdgeEffectOverscrollEffect.invalidateOverscroll();
        }
        androidEdgeEffectOverscrollEffect.animateToRelease();
        return kotlin.Unit.INSTANCE;
    }

    private final boolean stopOverscrollAnimation() {
        boolean z;
        long jM3312getCenteruvyYCjk = androidx.compose.ui.geometry.SizeKt.m3312getCenteruvyYCjk(this.containerSize);
        if (androidx.compose.foundation.EdgeEffectCompat.INSTANCE.getDistanceCompat(this.leftEffect) == 0.0f) {
            z = false;
        } else {
            m249pullLeft0a9Yr6o(androidx.compose.ui.geometry.Offset.INSTANCE.m3249getZeroF1C5BW0(), jM3312getCenteruvyYCjk);
            z = true;
        }
        if (androidx.compose.foundation.EdgeEffectCompat.INSTANCE.getDistanceCompat(this.rightEffect) != 0.0f) {
            m250pullRight0a9Yr6o(androidx.compose.ui.geometry.Offset.INSTANCE.m3249getZeroF1C5BW0(), jM3312getCenteruvyYCjk);
            z = true;
        }
        if (androidx.compose.foundation.EdgeEffectCompat.INSTANCE.getDistanceCompat(this.topEffect) != 0.0f) {
            m251pullTop0a9Yr6o(androidx.compose.ui.geometry.Offset.INSTANCE.m3249getZeroF1C5BW0(), jM3312getCenteruvyYCjk);
            z = true;
        }
        if (androidx.compose.foundation.EdgeEffectCompat.INSTANCE.getDistanceCompat(this.bottomEffect) == 0.0f) {
            return z;
        }
        m248pullBottom0a9Yr6o(androidx.compose.ui.geometry.Offset.INSTANCE.m3249getZeroF1C5BW0(), jM3312getCenteruvyYCjk);
        return true;
    }

    public final void drawOverscroll(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
        boolean zDrawLeft;
        if (androidx.compose.ui.geometry.Size.m3304isEmptyimpl(this.containerSize)) {
            return;
        }
        androidx.compose.ui.graphics.Canvas canvas = drawScope.getDrawContext().getCanvas();
        this.consumeCount = getInvalidateCount();
        android.graphics.Canvas nativeCanvas = androidx.compose.ui.graphics.AndroidCanvas_androidKt.getNativeCanvas(canvas);
        if (androidx.compose.foundation.EdgeEffectCompat.INSTANCE.getDistanceCompat(this.leftEffectNegation) != 0.0f) {
            drawRight(drawScope, this.leftEffectNegation, nativeCanvas);
            this.leftEffectNegation.finish();
        }
        if (this.leftEffect.isFinished()) {
            zDrawLeft = false;
        } else {
            zDrawLeft = drawLeft(drawScope, this.leftEffect, nativeCanvas);
            androidx.compose.foundation.EdgeEffectCompat.INSTANCE.onPullDistanceCompat(this.leftEffectNegation, androidx.compose.foundation.EdgeEffectCompat.INSTANCE.getDistanceCompat(this.leftEffect), 0.0f);
        }
        if (androidx.compose.foundation.EdgeEffectCompat.INSTANCE.getDistanceCompat(this.topEffectNegation) != 0.0f) {
            drawBottom(drawScope, this.topEffectNegation, nativeCanvas);
            this.topEffectNegation.finish();
        }
        if (!this.topEffect.isFinished()) {
            zDrawLeft = drawTop(drawScope, this.topEffect, nativeCanvas) || zDrawLeft;
            androidx.compose.foundation.EdgeEffectCompat.INSTANCE.onPullDistanceCompat(this.topEffectNegation, androidx.compose.foundation.EdgeEffectCompat.INSTANCE.getDistanceCompat(this.topEffect), 0.0f);
        }
        if (androidx.compose.foundation.EdgeEffectCompat.INSTANCE.getDistanceCompat(this.rightEffectNegation) != 0.0f) {
            drawLeft(drawScope, this.rightEffectNegation, nativeCanvas);
            this.rightEffectNegation.finish();
        }
        if (!this.rightEffect.isFinished()) {
            zDrawLeft = drawRight(drawScope, this.rightEffect, nativeCanvas) || zDrawLeft;
            androidx.compose.foundation.EdgeEffectCompat.INSTANCE.onPullDistanceCompat(this.rightEffectNegation, androidx.compose.foundation.EdgeEffectCompat.INSTANCE.getDistanceCompat(this.rightEffect), 0.0f);
        }
        if (androidx.compose.foundation.EdgeEffectCompat.INSTANCE.getDistanceCompat(this.bottomEffectNegation) != 0.0f) {
            drawTop(drawScope, this.bottomEffectNegation, nativeCanvas);
            this.bottomEffectNegation.finish();
        }
        if (!this.bottomEffect.isFinished()) {
            boolean z = drawBottom(drawScope, this.bottomEffect, nativeCanvas) || zDrawLeft;
            androidx.compose.foundation.EdgeEffectCompat.INSTANCE.onPullDistanceCompat(this.bottomEffectNegation, androidx.compose.foundation.EdgeEffectCompat.INSTANCE.getDistanceCompat(this.bottomEffect), 0.0f);
            zDrawLeft = z;
        }
        if (zDrawLeft) {
            invalidateOverscroll();
        }
    }

    private final boolean drawLeft(androidx.compose.ui.graphics.drawscope.DrawScope drawScope, android.widget.EdgeEffect edgeEffect, android.graphics.Canvas canvas) {
        int iSave = canvas.save();
        canvas.rotate(270.0f);
        canvas.translate(-androidx.compose.ui.geometry.Size.m3299getHeightimpl(this.containerSize), drawScope.mo377toPx0680j_4(this.overscrollConfig.getDrawPadding().mo577calculateLeftPaddingu2uoSUM(drawScope.getLayoutDirection())));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    private final boolean drawTop(androidx.compose.ui.graphics.drawscope.DrawScope drawScope, android.widget.EdgeEffect edgeEffect, android.graphics.Canvas canvas) {
        int iSave = canvas.save();
        canvas.translate(0.0f, drawScope.mo377toPx0680j_4(this.overscrollConfig.getDrawPadding().getTop()));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    private final boolean drawRight(androidx.compose.ui.graphics.drawscope.DrawScope drawScope, android.widget.EdgeEffect edgeEffect, android.graphics.Canvas canvas) {
        int iSave = canvas.save();
        int iRoundToInt = kotlin.math.MathKt.roundToInt(androidx.compose.ui.geometry.Size.m3302getWidthimpl(this.containerSize));
        float fMo578calculateRightPaddingu2uoSUM = this.overscrollConfig.getDrawPadding().mo578calculateRightPaddingu2uoSUM(drawScope.getLayoutDirection());
        canvas.rotate(90.0f);
        canvas.translate(0.0f, (-iRoundToInt) + drawScope.mo377toPx0680j_4(fMo578calculateRightPaddingu2uoSUM));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    private final boolean drawBottom(androidx.compose.ui.graphics.drawscope.DrawScope drawScope, android.widget.EdgeEffect edgeEffect, android.graphics.Canvas canvas) {
        int iSave = canvas.save();
        canvas.rotate(180.0f);
        canvas.translate(-androidx.compose.ui.geometry.Size.m3302getWidthimpl(this.containerSize), (-androidx.compose.ui.geometry.Size.m3299getHeightimpl(this.containerSize)) + drawScope.mo377toPx0680j_4(this.overscrollConfig.getDrawPadding().getBottom()));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void invalidateOverscroll() {
        if (this.invalidationEnabled && this.consumeCount == getInvalidateCount()) {
            setInvalidateCount(getInvalidateCount() + 1);
        }
    }

    /* JADX INFO: renamed from: releaseOppositeOverscroll-k-4lQ0M, reason: not valid java name */
    private final boolean m252releaseOppositeOverscrollk4lQ0M(long delta) {
        boolean zIsFinished;
        if (this.leftEffect.isFinished() || androidx.compose.ui.geometry.Offset.m3233getXimpl(delta) >= 0.0f) {
            zIsFinished = false;
        } else {
            androidx.compose.foundation.EdgeEffectCompat.INSTANCE.onReleaseWithOppositeDelta(this.leftEffect, androidx.compose.ui.geometry.Offset.m3233getXimpl(delta));
            zIsFinished = this.leftEffect.isFinished();
        }
        if (!this.rightEffect.isFinished() && androidx.compose.ui.geometry.Offset.m3233getXimpl(delta) > 0.0f) {
            androidx.compose.foundation.EdgeEffectCompat.INSTANCE.onReleaseWithOppositeDelta(this.rightEffect, androidx.compose.ui.geometry.Offset.m3233getXimpl(delta));
            zIsFinished = zIsFinished || this.rightEffect.isFinished();
        }
        if (!this.topEffect.isFinished() && androidx.compose.ui.geometry.Offset.m3234getYimpl(delta) < 0.0f) {
            androidx.compose.foundation.EdgeEffectCompat.INSTANCE.onReleaseWithOppositeDelta(this.topEffect, androidx.compose.ui.geometry.Offset.m3234getYimpl(delta));
            zIsFinished = zIsFinished || this.topEffect.isFinished();
        }
        if (this.bottomEffect.isFinished() || androidx.compose.ui.geometry.Offset.m3234getYimpl(delta) <= 0.0f) {
            return zIsFinished;
        }
        androidx.compose.foundation.EdgeEffectCompat.INSTANCE.onReleaseWithOppositeDelta(this.bottomEffect, androidx.compose.ui.geometry.Offset.m3234getYimpl(delta));
        return zIsFinished || this.bottomEffect.isFinished();
    }

    /* JADX INFO: renamed from: pullTop-0a9Yr6o, reason: not valid java name */
    private final float m251pullTop0a9Yr6o(long scroll, long displacement) {
        return androidx.compose.foundation.EdgeEffectCompat.INSTANCE.getDistanceCompat(this.topEffect) == 0.0f ? androidx.compose.foundation.EdgeEffectCompat.INSTANCE.onPullDistanceCompat(this.topEffect, androidx.compose.ui.geometry.Offset.m3234getYimpl(scroll) / androidx.compose.ui.geometry.Size.m3299getHeightimpl(this.containerSize), androidx.compose.ui.geometry.Offset.m3233getXimpl(displacement) / androidx.compose.ui.geometry.Size.m3302getWidthimpl(this.containerSize)) * androidx.compose.ui.geometry.Size.m3299getHeightimpl(this.containerSize) : androidx.compose.ui.geometry.Offset.m3234getYimpl(scroll);
    }

    /* JADX INFO: renamed from: pullBottom-0a9Yr6o, reason: not valid java name */
    private final float m248pullBottom0a9Yr6o(long scroll, long displacement) {
        return androidx.compose.foundation.EdgeEffectCompat.INSTANCE.getDistanceCompat(this.bottomEffect) == 0.0f ? (-androidx.compose.foundation.EdgeEffectCompat.INSTANCE.onPullDistanceCompat(this.bottomEffect, -(androidx.compose.ui.geometry.Offset.m3234getYimpl(scroll) / androidx.compose.ui.geometry.Size.m3299getHeightimpl(this.containerSize)), 1 - (androidx.compose.ui.geometry.Offset.m3233getXimpl(displacement) / androidx.compose.ui.geometry.Size.m3302getWidthimpl(this.containerSize)))) * androidx.compose.ui.geometry.Size.m3299getHeightimpl(this.containerSize) : androidx.compose.ui.geometry.Offset.m3234getYimpl(scroll);
    }

    /* JADX INFO: renamed from: pullLeft-0a9Yr6o, reason: not valid java name */
    private final float m249pullLeft0a9Yr6o(long scroll, long displacement) {
        return androidx.compose.foundation.EdgeEffectCompat.INSTANCE.getDistanceCompat(this.leftEffect) == 0.0f ? androidx.compose.foundation.EdgeEffectCompat.INSTANCE.onPullDistanceCompat(this.leftEffect, androidx.compose.ui.geometry.Offset.m3233getXimpl(scroll) / androidx.compose.ui.geometry.Size.m3302getWidthimpl(this.containerSize), 1 - (androidx.compose.ui.geometry.Offset.m3234getYimpl(displacement) / androidx.compose.ui.geometry.Size.m3299getHeightimpl(this.containerSize))) * androidx.compose.ui.geometry.Size.m3302getWidthimpl(this.containerSize) : androidx.compose.ui.geometry.Offset.m3233getXimpl(scroll);
    }

    /* JADX INFO: renamed from: pullRight-0a9Yr6o, reason: not valid java name */
    private final float m250pullRight0a9Yr6o(long scroll, long displacement) {
        return androidx.compose.foundation.EdgeEffectCompat.INSTANCE.getDistanceCompat(this.rightEffect) == 0.0f ? (-androidx.compose.foundation.EdgeEffectCompat.INSTANCE.onPullDistanceCompat(this.rightEffect, -(androidx.compose.ui.geometry.Offset.m3233getXimpl(scroll) / androidx.compose.ui.geometry.Size.m3302getWidthimpl(this.containerSize)), androidx.compose.ui.geometry.Offset.m3234getYimpl(displacement) / androidx.compose.ui.geometry.Size.m3299getHeightimpl(this.containerSize))) * androidx.compose.ui.geometry.Size.m3302getWidthimpl(this.containerSize) : androidx.compose.ui.geometry.Offset.m3233getXimpl(scroll);
    }

    private final void setInvalidateCount(int i) {
        this.invalidateCount.setIntValue(i);
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    public boolean isInProgress() {
        java.util.List<android.widget.EdgeEffect> list = this.allEffects;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!(androidx.compose.foundation.EdgeEffectCompat.INSTANCE.getDistanceCompat(list.get(i)) == 0.0f)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void animateToRelease() {
        java.util.List<android.widget.EdgeEffect> list = this.allEffects;
        int size = list.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            android.widget.EdgeEffect edgeEffect = list.get(i);
            edgeEffect.onRelease();
            z = edgeEffect.isFinished() || z;
        }
        if (z) {
            invalidateOverscroll();
        }
    }
}
