package androidx.compose.material3;

/* JADX INFO: compiled from: SnapFlingBehavior.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0081\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\b\f*\u0001\u0014\b\u0001\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u0018\u0010!\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\u0019H\u0002J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'H\u0096\u0002J\u0018\u0010(\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\b\u0010*\u001a\u00020\u001dH\u0016JH\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020-0,*\u00020.2\u0006\u0010/\u001a\u00020\u00062\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020-012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0082@¢\u0006\u0002\u00102JP\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020-0,*\u00020.2\u0006\u0010/\u001a\u00020\u00062\u0006\u00104\u001a\u00020\u00062\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020-012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0082@¢\u0006\u0002\u00105J\u0014\u00106\u001a\u00020\u0006*\u00020\u00062\u0006\u00107\u001a\u00020\u0006H\u0002J(\u00108\u001a\u0002H9\"\u000e\b\u0000\u00109*\b\u0012\u0004\u0012\u0002H90:*\b\u0012\u0004\u0012\u0002H90;H\u0082\u0002¢\u0006\u0002\u0010<J(\u0010=\u001a\u0002H9\"\u000e\b\u0000\u00109*\b\u0012\u0004\u0012\u0002H90:*\b\u0012\u0004\u0012\u0002H90;H\u0082\u0002¢\u0006\u0002\u0010<J&\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020-0,*\u00020.2\u0006\u0010?\u001a\u00020\u0006H\u0082@¢\u0006\u0002\u0010@J&\u0010A\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020-0,*\u00020.2\u0006\u0010?\u001a\u00020\u0006H\u0082@¢\u0006\u0002\u0010@J\u001a\u0010B\u001a\u00020\u0006*\u00020.2\u0006\u0010?\u001a\u00020\u0006H\u0096@¢\u0006\u0002\u0010@J.\u0010C\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020-0,*\u00020.2\u0006\u0010D\u001a\u00020\u00062\u0006\u0010?\u001a\u00020\u0006H\u0082@¢\u0006\u0002\u0010EJ&\u0010F\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020-0,*\u00020.2\u0006\u0010)\u001a\u00020\u0006H\u0082@¢\u0006\u0002\u0010@R\u000e\u0010\f\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\u00020\u000eX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u000fR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0015R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001c\u001a\u00020\u001d*\u00020\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 \u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006G"}, d2 = {"Landroidx/compose/material3/SnapFlingBehavior;", "Landroidx/compose/foundation/gestures/FlingBehavior;", "lazyListState", "Landroidx/compose/foundation/lazy/LazyListState;", "decayAnimationSpec", "Landroidx/compose/animation/core/DecayAnimationSpec;", "", "snapAnimationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "density", "Landroidx/compose/ui/unit/Density;", "(Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/animation/core/DecayAnimationSpec;Landroidx/compose/animation/core/AnimationSpec;Landroidx/compose/ui/unit/Density;)V", "DefaultScrollMotionDurationScaleFactor", "MinFlingVelocityDp", "Landroidx/compose/ui/unit/Dp;", "F", "itemSize", "getItemSize", "()F", "motionScaleDuration", "androidx/compose/material3/SnapFlingBehavior$motionScaleDuration$1", "Landroidx/compose/material3/SnapFlingBehavior$motionScaleDuration$1;", "velocityThreshold", "visibleItemsInfo", "", "Landroidx/compose/foundation/lazy/LazyListItemInfo;", "getVisibleItemsInfo", "()Ljava/util/List;", "singleAxisViewportSize", "", "Landroidx/compose/foundation/lazy/LazyListLayoutInfo;", "getSingleAxisViewportSize", "(Landroidx/compose/foundation/lazy/LazyListLayoutInfo;)I", "calculateDistanceToDesiredSnapPosition", "layoutInfo", "item", "equals", "", "other", "", "findClosestOffset", "velocity", "hashCode", "animateDecay", "Landroidx/compose/material3/AnimationResult;", "Landroidx/compose/animation/core/AnimationVector1D;", "Landroidx/compose/foundation/gestures/ScrollScope;", "targetOffset", "animationState", "Landroidx/compose/animation/core/AnimationState;", "(Landroidx/compose/foundation/gestures/ScrollScope;FLandroidx/compose/animation/core/AnimationState;Landroidx/compose/animation/core/DecayAnimationSpec;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "animateSnap", "cancelOffset", "(Landroidx/compose/foundation/gestures/ScrollScope;FFLandroidx/compose/animation/core/AnimationState;Landroidx/compose/animation/core/AnimationSpec;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "coerceToTarget", androidx.constraintlayout.core.motion.utils.TypedValues.AttributesType.S_TARGET, "component1", "T", "", "Lkotlin/ranges/ClosedFloatingPointRange;", "(Lkotlin/ranges/ClosedFloatingPointRange;)Ljava/lang/Comparable;", "component2", "fling", "initialVelocity", "(Landroidx/compose/foundation/gestures/ScrollScope;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "longSnap", "performFling", "runApproach", "initialTargetOffset", "(Landroidx/compose/foundation/gestures/ScrollScope;FFLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shortSnap", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SnapFlingBehavior implements androidx.compose.foundation.gestures.FlingBehavior {
    public static final int $stable = 0;
    private final androidx.compose.animation.core.DecayAnimationSpec<java.lang.Float> decayAnimationSpec;
    private final androidx.compose.ui.unit.Density density;
    private final androidx.compose.foundation.lazy.LazyListState lazyListState;
    private final androidx.compose.animation.core.AnimationSpec<java.lang.Float> snapAnimationSpec;
    private final float velocityThreshold;
    private androidx.compose.material3.SnapFlingBehavior$motionScaleDuration$1 motionScaleDuration = new androidx.compose.ui.MotionDurationScale() { // from class: androidx.compose.material3.SnapFlingBehavior$motionScaleDuration$1
        @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
        public <R> R fold(R r, kotlin.jvm.functions.Function2<? super R, ? super kotlin.coroutines.CoroutineContext.Element, ? extends R> function2) {
            return (R) androidx.compose.ui.MotionDurationScale.DefaultImpls.fold(this, r, function2);
        }

        @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
        public <E extends kotlin.coroutines.CoroutineContext.Element> E get(kotlin.coroutines.CoroutineContext.Key<E> key) {
            return (E) androidx.compose.ui.MotionDurationScale.DefaultImpls.get(this, key);
        }

        @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
        public kotlin.coroutines.CoroutineContext minusKey(kotlin.coroutines.CoroutineContext.Key<?> key) {
            return androidx.compose.ui.MotionDurationScale.DefaultImpls.minusKey(this, key);
        }

        @Override // kotlin.coroutines.CoroutineContext
        public kotlin.coroutines.CoroutineContext plus(kotlin.coroutines.CoroutineContext coroutineContext) {
            return androidx.compose.ui.MotionDurationScale.DefaultImpls.plus(this, coroutineContext);
        }

        @Override // androidx.compose.ui.MotionDurationScale
        public float getScaleFactor() {
            return this.this$0.DefaultScrollMotionDurationScaleFactor;
        }
    };
    private final float DefaultScrollMotionDurationScaleFactor = 1.0f;
    private final float MinFlingVelocityDp = androidx.compose.ui.unit.Dp.m5795constructorimpl(400);

    /* JADX INFO: renamed from: androidx.compose.material3.SnapFlingBehavior$animateDecay$1, reason: invalid class name */
    /* JADX INFO: compiled from: SnapFlingBehavior.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.material3.SnapFlingBehavior", f = "SnapFlingBehavior.kt", i = {0, 0, 0}, l = {261}, m = "animateDecay", n = {"animationState", "previousValue", "targetOffset"}, s = {"L$0", "L$1", "F$0"})
    static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
        float F$0;
        java.lang.Object L$0;
        java.lang.Object L$1;
        int label;
        /* synthetic */ java.lang.Object result;

        AnonymousClass1(kotlin.coroutines.Continuation<? super androidx.compose.material3.SnapFlingBehavior.AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return androidx.compose.material3.SnapFlingBehavior.this.animateDecay(null, 0.0f, null, null, this);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.material3.SnapFlingBehavior$animateSnap$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SnapFlingBehavior.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.material3.SnapFlingBehavior", f = "SnapFlingBehavior.kt", i = {0, 0, 0, 0, 0}, l = {299}, m = "animateSnap", n = {"this", "animationState", "consumedUpToNow", "targetOffset", "initialVelocity"}, s = {"L$0", "L$1", "L$2", "F$0", "F$1"})
    static final class C04671 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
        float F$0;
        float F$1;
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        int label;
        /* synthetic */ java.lang.Object result;

        C04671(kotlin.coroutines.Continuation<? super androidx.compose.material3.SnapFlingBehavior.C04671> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return androidx.compose.material3.SnapFlingBehavior.this.animateSnap(null, 0.0f, 0.0f, null, null, this);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.material3.SnapFlingBehavior$fling$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SnapFlingBehavior.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.material3.SnapFlingBehavior", f = "SnapFlingBehavior.kt", i = {}, l = {95}, m = "fling", n = {}, s = {})
    static final class C04691 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
        int label;
        /* synthetic */ java.lang.Object result;

        C04691(kotlin.coroutines.Continuation<? super androidx.compose.material3.SnapFlingBehavior.C04691> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return androidx.compose.material3.SnapFlingBehavior.this.fling(null, 0.0f, this);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.material3.SnapFlingBehavior$longSnap$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SnapFlingBehavior.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.material3.SnapFlingBehavior", f = "SnapFlingBehavior.kt", i = {0, 0}, l = {135, 140}, m = "longSnap", n = {"this", "$this$longSnap"}, s = {"L$0", "L$1"})
    static final class C04701 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
        java.lang.Object L$0;
        java.lang.Object L$1;
        int label;
        /* synthetic */ java.lang.Object result;

        C04701(kotlin.coroutines.Continuation<? super androidx.compose.material3.SnapFlingBehavior.C04701> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return androidx.compose.material3.SnapFlingBehavior.this.longSnap(null, 0.0f, this);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.material3.SnapFlingBehavior$performFling$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SnapFlingBehavior.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.material3.SnapFlingBehavior", f = "SnapFlingBehavior.kt", i = {}, l = {83}, m = "performFling", n = {}, s = {})
    static final class C04711 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
        int label;
        /* synthetic */ java.lang.Object result;

        C04711(kotlin.coroutines.Continuation<? super androidx.compose.material3.SnapFlingBehavior.C04711> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return androidx.compose.material3.SnapFlingBehavior.this.performFling(null, 0.0f, this);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.material3.SnapFlingBehavior$runApproach$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SnapFlingBehavior.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.material3.SnapFlingBehavior", f = "SnapFlingBehavior.kt", i = {0}, l = {154}, m = "runApproach", n = {"this"}, s = {"L$0"})
    static final class C04721 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
        java.lang.Object L$0;
        int label;
        /* synthetic */ java.lang.Object result;

        C04721(kotlin.coroutines.Continuation<? super androidx.compose.material3.SnapFlingBehavior.C04721> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return androidx.compose.material3.SnapFlingBehavior.this.runApproach(null, 0.0f, 0.0f, this);
        }
    }

    private static final boolean findClosestOffset$isValidDistance(float f) {
        return (f == Float.POSITIVE_INFINITY || f == Float.NEGATIVE_INFINITY) ? false : true;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [androidx.compose.material3.SnapFlingBehavior$motionScaleDuration$1] */
    public SnapFlingBehavior(androidx.compose.foundation.lazy.LazyListState lazyListState, androidx.compose.animation.core.DecayAnimationSpec<java.lang.Float> decayAnimationSpec, androidx.compose.animation.core.AnimationSpec<java.lang.Float> animationSpec, androidx.compose.ui.unit.Density density) {
        this.lazyListState = lazyListState;
        this.decayAnimationSpec = decayAnimationSpec;
        this.snapAnimationSpec = animationSpec;
        this.density = density;
        this.velocityThreshold = density.mo377toPx0680j_4(this.MinFlingVelocityDp);
    }

    private final java.util.List<androidx.compose.foundation.lazy.LazyListItemInfo> getVisibleItemsInfo() {
        return this.lazyListState.getLayoutInfo().getVisibleItemsInfo();
    }

    private final float getItemSize() {
        if (!(!getVisibleItemsInfo().isEmpty())) {
            return 0.0f;
        }
        java.util.List<androidx.compose.foundation.lazy.LazyListItemInfo> visibleItemsInfo = getVisibleItemsInfo();
        int size = visibleItemsInfo.size();
        int size2 = 0;
        for (int i = 0; i < size; i++) {
            size2 += visibleItemsInfo.get(i).getSize();
        }
        return size2 / getVisibleItemsInfo().size();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // androidx.compose.foundation.gestures.FlingBehavior
    public java.lang.Object performFling(androidx.compose.foundation.gestures.ScrollScope scrollScope, float f, kotlin.coroutines.Continuation<? super java.lang.Float> continuation) throws java.lang.Throwable {
        androidx.compose.material3.SnapFlingBehavior.C04711 c04711;
        if (continuation instanceof androidx.compose.material3.SnapFlingBehavior.C04711) {
            c04711 = (androidx.compose.material3.SnapFlingBehavior.C04711) continuation;
            if ((c04711.label & Integer.MIN_VALUE) != 0) {
                c04711.label -= Integer.MIN_VALUE;
            } else {
                c04711 = new androidx.compose.material3.SnapFlingBehavior.C04711(continuation);
            }
        } else {
            c04711 = new androidx.compose.material3.SnapFlingBehavior.C04711(continuation);
        }
        java.lang.Object objFling = c04711.result;
        java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c04711.label;
        if (i == 0) {
            kotlin.ResultKt.throwOnFailure(objFling);
            c04711.label = 1;
            objFling = fling(scrollScope, f, c04711);
            if (objFling == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.ResultKt.throwOnFailure(objFling);
        }
        androidx.compose.material3.AnimationResult animationResult = (androidx.compose.material3.AnimationResult) objFling;
        return kotlin.coroutines.jvm.internal.Boxing.boxFloat(((java.lang.Number) animationResult.component1()).floatValue() != 0.0f ? ((java.lang.Number) animationResult.component2().getVelocity()).floatValue() : 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final java.lang.Object fling(androidx.compose.foundation.gestures.ScrollScope scrollScope, float f, kotlin.coroutines.Continuation<? super androidx.compose.material3.AnimationResult<java.lang.Float, androidx.compose.animation.core.AnimationVector1D>> continuation) throws java.lang.Throwable {
        androidx.compose.material3.SnapFlingBehavior.C04691 c04691;
        if (continuation instanceof androidx.compose.material3.SnapFlingBehavior.C04691) {
            c04691 = (androidx.compose.material3.SnapFlingBehavior.C04691) continuation;
            if ((c04691.label & Integer.MIN_VALUE) != 0) {
                c04691.label -= Integer.MIN_VALUE;
            } else {
                c04691 = new androidx.compose.material3.SnapFlingBehavior.C04691(continuation);
            }
        } else {
            c04691 = new androidx.compose.material3.SnapFlingBehavior.C04691(continuation);
        }
        java.lang.Object objWithContext = c04691.result;
        java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c04691.label;
        if (i == 0) {
            kotlin.ResultKt.throwOnFailure(objWithContext);
            androidx.compose.material3.SnapFlingBehavior$motionScaleDuration$1 snapFlingBehavior$motionScaleDuration$1 = this.motionScaleDuration;
            androidx.compose.material3.SnapFlingBehavior$fling$result$1 snapFlingBehavior$fling$result$1 = new androidx.compose.material3.SnapFlingBehavior$fling$result$1(f, this, scrollScope, null);
            c04691.label = 1;
            objWithContext = kotlinx.coroutines.BuildersKt.withContext(snapFlingBehavior$motionScaleDuration$1, snapFlingBehavior$fling$result$1, c04691);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.ResultKt.throwOnFailure(objWithContext);
        }
        return (androidx.compose.material3.AnimationResult) objWithContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final java.lang.Object shortSnap(androidx.compose.foundation.gestures.ScrollScope scrollScope, float f, kotlin.coroutines.Continuation<? super androidx.compose.material3.AnimationResult<java.lang.Float, androidx.compose.animation.core.AnimationVector1D>> continuation) {
        float fFindClosestOffset = findClosestOffset(0.0f, this.lazyListState);
        return animateSnap(scrollScope, fFindClosestOffset, fFindClosestOffset, androidx.compose.animation.core.AnimationStateKt.AnimationState$default(0.0f, f, 0L, 0L, false, 28, null), this.snapAnimationSpec, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    public final java.lang.Object longSnap(androidx.compose.foundation.gestures.ScrollScope scrollScope, float f, kotlin.coroutines.Continuation<? super androidx.compose.material3.AnimationResult<java.lang.Float, androidx.compose.animation.core.AnimationVector1D>> continuation) {
        androidx.compose.material3.SnapFlingBehavior.C04701 c04701;
        androidx.compose.material3.SnapFlingBehavior snapFlingBehavior;
        androidx.compose.foundation.gestures.ScrollScope scrollScope2 = scrollScope;
        if (continuation instanceof androidx.compose.material3.SnapFlingBehavior.C04701) {
            c04701 = (androidx.compose.material3.SnapFlingBehavior.C04701) continuation;
            if ((c04701.label & Integer.MIN_VALUE) != 0) {
                c04701.label -= Integer.MIN_VALUE;
            } else {
                c04701 = new androidx.compose.material3.SnapFlingBehavior.C04701(continuation);
            }
        } else {
            c04701 = new androidx.compose.material3.SnapFlingBehavior.C04701(continuation);
        }
        androidx.compose.material3.SnapFlingBehavior.C04701 c04702 = c04701;
        java.lang.Object objRunApproach = c04702.result;
        java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c04702.label;
        if (i != 0) {
            if (i == 1) {
                scrollScope2 = (androidx.compose.foundation.gestures.ScrollScope) c04702.L$1;
                androidx.compose.material3.SnapFlingBehavior snapFlingBehavior2 = (androidx.compose.material3.SnapFlingBehavior) c04702.L$0;
                kotlin.ResultKt.throwOnFailure(objRunApproach);
                snapFlingBehavior = snapFlingBehavior2;
            } else {
                if (i != 2) {
                    throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.ResultKt.throwOnFailure(objRunApproach);
            }
        }
        kotlin.ResultKt.throwOnFailure(objRunApproach);
        float fCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast(java.lang.Math.abs(androidx.compose.animation.core.DecayAnimationSpecKt.calculateTargetValue(this.decayAnimationSpec, 0.0f, f)) - getItemSize(), 0.0f);
        if (fCoerceAtLeast != 0.0f) {
            fCoerceAtLeast *= java.lang.Math.signum(f);
        }
        c04702.L$0 = this;
        c04702.L$1 = scrollScope2;
        c04702.label = 1;
        objRunApproach = runApproach(scrollScope2, fCoerceAtLeast, f, c04702);
        if (objRunApproach == coroutine_suspended) {
            return coroutine_suspended;
        }
        snapFlingBehavior = this;
        androidx.compose.material3.AnimationResult animationResult = (androidx.compose.material3.AnimationResult) objRunApproach;
        float fFloatValue = ((java.lang.Number) animationResult.component1()).floatValue();
        androidx.compose.animation.core.AnimationState<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> animationStateCopy$default = androidx.compose.animation.core.AnimationStateKt.copy$default(animationResult.component2(), 0.0f, 0.0f, 0L, 0L, false, 30, (java.lang.Object) null);
        androidx.compose.animation.core.AnimationSpec<java.lang.Float> animationSpec = snapFlingBehavior.snapAnimationSpec;
        c04702.L$0 = null;
        c04702.L$1 = null;
        c04702.label = 2;
        objRunApproach = snapFlingBehavior.animateSnap(scrollScope2, fFloatValue, fFloatValue, animationStateCopy$default, animationSpec, c04702);
        return objRunApproach == coroutine_suspended ? coroutine_suspended : objRunApproach;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final java.lang.Object runApproach(androidx.compose.foundation.gestures.ScrollScope scrollScope, float f, float f2, kotlin.coroutines.Continuation<? super androidx.compose.material3.AnimationResult<java.lang.Float, androidx.compose.animation.core.AnimationVector1D>> continuation) {
        androidx.compose.material3.SnapFlingBehavior.C04721 c04721;
        androidx.compose.material3.SnapFlingBehavior snapFlingBehavior;
        if (continuation instanceof androidx.compose.material3.SnapFlingBehavior.C04721) {
            c04721 = (androidx.compose.material3.SnapFlingBehavior.C04721) continuation;
            if ((c04721.label & Integer.MIN_VALUE) != 0) {
                c04721.label -= Integer.MIN_VALUE;
            } else {
                c04721 = new androidx.compose.material3.SnapFlingBehavior.C04721(continuation);
            }
        } else {
            c04721 = new androidx.compose.material3.SnapFlingBehavior.C04721(continuation);
        }
        androidx.compose.material3.SnapFlingBehavior.C04721 c04722 = c04721;
        java.lang.Object objAnimateDecay = c04722.result;
        java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c04722.label;
        if (i == 0) {
            kotlin.ResultKt.throwOnFailure(objAnimateDecay);
            androidx.compose.animation.core.AnimationState<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> animationStateAnimationState$default = androidx.compose.animation.core.AnimationStateKt.AnimationState$default(0.0f, f2, 0L, 0L, false, 28, null);
            androidx.compose.animation.core.DecayAnimationSpec<java.lang.Float> decayAnimationSpec = this.decayAnimationSpec;
            c04722.L$0 = this;
            c04722.label = 1;
            objAnimateDecay = animateDecay(scrollScope, f, animationStateAnimationState$default, decayAnimationSpec, c04722);
            if (objAnimateDecay == coroutine_suspended) {
                return coroutine_suspended;
            }
            snapFlingBehavior = this;
        } else {
            if (i != 1) {
                throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            snapFlingBehavior = (androidx.compose.material3.SnapFlingBehavior) c04722.L$0;
            kotlin.ResultKt.throwOnFailure(objAnimateDecay);
        }
        androidx.compose.animation.core.AnimationState animationStateComponent2 = ((androidx.compose.material3.AnimationResult) objAnimateDecay).component2();
        return new androidx.compose.material3.AnimationResult(kotlin.coroutines.jvm.internal.Boxing.boxFloat(snapFlingBehavior.findClosestOffset(((java.lang.Number) animationStateComponent2.getVelocity()).floatValue(), snapFlingBehavior.lazyListState)), animationStateComponent2);
    }

    public boolean equals(java.lang.Object other) {
        if (!(other instanceof androidx.compose.material3.SnapFlingBehavior)) {
            return false;
        }
        androidx.compose.material3.SnapFlingBehavior snapFlingBehavior = (androidx.compose.material3.SnapFlingBehavior) other;
        return kotlin.jvm.internal.Intrinsics.areEqual(snapFlingBehavior.snapAnimationSpec, this.snapAnimationSpec) && kotlin.jvm.internal.Intrinsics.areEqual(snapFlingBehavior.decayAnimationSpec, this.decayAnimationSpec) && kotlin.jvm.internal.Intrinsics.areEqual(snapFlingBehavior.lazyListState, this.lazyListState) && kotlin.jvm.internal.Intrinsics.areEqual(snapFlingBehavior.density, this.density);
    }

    public int hashCode() {
        return (((((this.snapAnimationSpec.hashCode() * 31) + this.decayAnimationSpec.hashCode()) * 31) + this.lazyListState.hashCode()) * 31) + this.density.hashCode();
    }

    private final <T extends java.lang.Comparable<? super T>> T component1(kotlin.ranges.ClosedFloatingPointRange<T> closedFloatingPointRange) {
        return closedFloatingPointRange.getStart();
    }

    private final <T extends java.lang.Comparable<? super T>> T component2(kotlin.ranges.ClosedFloatingPointRange<T> closedFloatingPointRange) {
        return closedFloatingPointRange.getEndInclusive();
    }

    private static final kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> findClosestOffset$calculateSnappingOffsetBounds(androidx.compose.foundation.lazy.LazyListState lazyListState, androidx.compose.material3.SnapFlingBehavior snapFlingBehavior) {
        androidx.compose.foundation.lazy.LazyListLayoutInfo layoutInfo = lazyListState.getLayoutInfo();
        java.util.List<androidx.compose.foundation.lazy.LazyListItemInfo> visibleItemsInfo = layoutInfo.getVisibleItemsInfo();
        int size = visibleItemsInfo.size();
        float f = Float.NEGATIVE_INFINITY;
        float f2 = Float.POSITIVE_INFINITY;
        for (int i = 0; i < size; i++) {
            float fCalculateDistanceToDesiredSnapPosition = snapFlingBehavior.calculateDistanceToDesiredSnapPosition(layoutInfo, visibleItemsInfo.get(i));
            if (fCalculateDistanceToDesiredSnapPosition <= 0.0f && fCalculateDistanceToDesiredSnapPosition > f) {
                f = fCalculateDistanceToDesiredSnapPosition;
            }
            if (fCalculateDistanceToDesiredSnapPosition >= 0.0f && fCalculateDistanceToDesiredSnapPosition < f2) {
                f2 = fCalculateDistanceToDesiredSnapPosition;
            }
        }
        return kotlin.ranges.RangesKt.rangeTo(f, f2);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0034  */
    private final float findClosestOffset(float velocity, androidx.compose.foundation.lazy.LazyListState lazyListState) {
        kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> closedFloatingPointRangeFindClosestOffset$calculateSnappingOffsetBounds = findClosestOffset$calculateSnappingOffsetBounds(lazyListState, this);
        float fFloatValue = ((java.lang.Number) component1(closedFloatingPointRangeFindClosestOffset$calculateSnappingOffsetBounds)).floatValue();
        float fFloatValue2 = ((java.lang.Number) component2(closedFloatingPointRangeFindClosestOffset$calculateSnappingOffsetBounds)).floatValue();
        float fSignum = java.lang.Math.signum(velocity);
        if (fSignum == 0.0f) {
            if (java.lang.Math.abs(fFloatValue2) <= java.lang.Math.abs(fFloatValue)) {
                fFloatValue = fFloatValue2;
            }
        } else if (fSignum == 1.0f) {
            fFloatValue = fFloatValue2;
        } else if (fSignum != -1.0f) {
            fFloatValue = 0.0f;
        }
        if (findClosestOffset$isValidDistance(fFloatValue)) {
            return fFloatValue;
        }
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final java.lang.Object animateDecay(final androidx.compose.foundation.gestures.ScrollScope scrollScope, final float f, androidx.compose.animation.core.AnimationState<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> animationState, androidx.compose.animation.core.DecayAnimationSpec<java.lang.Float> decayAnimationSpec, kotlin.coroutines.Continuation<? super androidx.compose.material3.AnimationResult<java.lang.Float, androidx.compose.animation.core.AnimationVector1D>> continuation) {
        androidx.compose.material3.SnapFlingBehavior.AnonymousClass1 anonymousClass1;
        kotlin.jvm.internal.Ref.FloatRef floatRef;
        if (continuation instanceof androidx.compose.material3.SnapFlingBehavior.AnonymousClass1) {
            anonymousClass1 = (androidx.compose.material3.SnapFlingBehavior.AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new androidx.compose.material3.SnapFlingBehavior.AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new androidx.compose.material3.SnapFlingBehavior.AnonymousClass1(continuation);
        }
        java.lang.Object obj = anonymousClass1.result;
        java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            kotlin.ResultKt.throwOnFailure(obj);
            final kotlin.jvm.internal.Ref.FloatRef floatRef2 = new kotlin.jvm.internal.Ref.FloatRef();
            boolean z = animationState.getVelocity().floatValue() == 0.0f;
            kotlin.jvm.functions.Function1<androidx.compose.animation.core.AnimationScope<java.lang.Float, androidx.compose.animation.core.AnimationVector1D>, kotlin.Unit> function1 = new kotlin.jvm.functions.Function1<androidx.compose.animation.core.AnimationScope<java.lang.Float, androidx.compose.animation.core.AnimationVector1D>, kotlin.Unit>() { // from class: androidx.compose.material3.SnapFlingBehavior.animateDecay.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.animation.core.AnimationScope<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> animationScope) {
                    invoke2(animationScope);
                    return kotlin.Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(androidx.compose.animation.core.AnimationScope<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> animationScope) {
                    if (java.lang.Math.abs(animationScope.getValue().floatValue()) >= java.lang.Math.abs(f)) {
                        androidx.compose.material3.SnapFlingBehavior.animateDecay$consumeDelta(animationScope, scrollScope, this.coerceToTarget(animationScope.getValue().floatValue(), f) - floatRef2.element);
                        animationScope.cancelAnimation();
                    } else {
                        androidx.compose.material3.SnapFlingBehavior.animateDecay$consumeDelta(animationScope, scrollScope, animationScope.getValue().floatValue() - floatRef2.element);
                        floatRef2.element = animationScope.getValue().floatValue();
                    }
                }
            };
            anonymousClass1.L$0 = animationState;
            anonymousClass1.L$1 = floatRef2;
            anonymousClass1.F$0 = f;
            anonymousClass1.label = 1;
            if (androidx.compose.animation.core.SuspendAnimationKt.animateDecay(animationState, decayAnimationSpec, !z, function1, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            floatRef = floatRef2;
        } else {
            if (i != 1) {
                throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f = anonymousClass1.F$0;
            floatRef = (kotlin.jvm.internal.Ref.FloatRef) anonymousClass1.L$1;
            animationState = (androidx.compose.animation.core.AnimationState) anonymousClass1.L$0;
            kotlin.ResultKt.throwOnFailure(obj);
        }
        return new androidx.compose.material3.AnimationResult(kotlin.coroutines.jvm.internal.Boxing.boxFloat(f - floatRef.element), animationState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateDecay$consumeDelta(androidx.compose.animation.core.AnimationScope<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> animationScope, androidx.compose.foundation.gestures.ScrollScope scrollScope, float f) {
        if (java.lang.Math.abs(f - scrollScope.scrollBy(f)) > 0.5f) {
            animationScope.cancelAnimation();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final java.lang.Object animateSnap(final androidx.compose.foundation.gestures.ScrollScope scrollScope, float f, final float f2, androidx.compose.animation.core.AnimationState<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> animationState, androidx.compose.animation.core.AnimationSpec<java.lang.Float> animationSpec, kotlin.coroutines.Continuation<? super androidx.compose.material3.AnimationResult<java.lang.Float, androidx.compose.animation.core.AnimationVector1D>> continuation) {
        androidx.compose.material3.SnapFlingBehavior.C04671 c04671;
        float f3;
        androidx.compose.material3.SnapFlingBehavior snapFlingBehavior;
        kotlin.jvm.internal.Ref.FloatRef floatRef;
        float f4;
        androidx.compose.animation.core.AnimationState<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> animationState2;
        if (continuation instanceof androidx.compose.material3.SnapFlingBehavior.C04671) {
            c04671 = (androidx.compose.material3.SnapFlingBehavior.C04671) continuation;
            if ((c04671.label & Integer.MIN_VALUE) != 0) {
                c04671.label -= Integer.MIN_VALUE;
            } else {
                c04671 = new androidx.compose.material3.SnapFlingBehavior.C04671(continuation);
            }
        } else {
            c04671 = new androidx.compose.material3.SnapFlingBehavior.C04671(continuation);
        }
        androidx.compose.material3.SnapFlingBehavior.C04671 c04672 = c04671;
        java.lang.Object obj = c04672.result;
        java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c04672.label;
        if (i == 0) {
            kotlin.ResultKt.throwOnFailure(obj);
            final kotlin.jvm.internal.Ref.FloatRef floatRef2 = new kotlin.jvm.internal.Ref.FloatRef();
            float fFloatValue = animationState.getVelocity().floatValue();
            java.lang.Float fBoxFloat = kotlin.coroutines.jvm.internal.Boxing.boxFloat(f);
            boolean z = !(animationState.getVelocity().floatValue() == 0.0f);
            kotlin.jvm.functions.Function1<androidx.compose.animation.core.AnimationScope<java.lang.Float, androidx.compose.animation.core.AnimationVector1D>, kotlin.Unit> function1 = new kotlin.jvm.functions.Function1<androidx.compose.animation.core.AnimationScope<java.lang.Float, androidx.compose.animation.core.AnimationVector1D>, kotlin.Unit>() { // from class: androidx.compose.material3.SnapFlingBehavior.animateSnap.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.animation.core.AnimationScope<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> animationScope) {
                    invoke2(animationScope);
                    return kotlin.Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(androidx.compose.animation.core.AnimationScope<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> animationScope) {
                    float fCoerceToTarget = androidx.compose.material3.SnapFlingBehavior.this.coerceToTarget(animationScope.getValue().floatValue(), f2);
                    float f5 = fCoerceToTarget - floatRef2.element;
                    float fScrollBy = scrollScope.scrollBy(f5);
                    if (java.lang.Math.abs(f5 - fScrollBy) > 0.5f || fCoerceToTarget != animationScope.getValue().floatValue()) {
                        animationScope.cancelAnimation();
                    }
                    floatRef2.element += fScrollBy;
                }
            };
            c04672.L$0 = this;
            c04672.L$1 = animationState;
            c04672.L$2 = floatRef2;
            f3 = f;
            c04672.F$0 = f3;
            c04672.F$1 = fFloatValue;
            c04672.label = 1;
            if (androidx.compose.animation.core.SuspendAnimationKt.animateTo(animationState, fBoxFloat, animationSpec, z, function1, c04672) == coroutine_suspended) {
                return coroutine_suspended;
            }
            snapFlingBehavior = this;
            floatRef = floatRef2;
            f4 = fFloatValue;
            animationState2 = animationState;
        } else {
            if (i != 1) {
                throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f4 = c04672.F$1;
            float f5 = c04672.F$0;
            floatRef = (kotlin.jvm.internal.Ref.FloatRef) c04672.L$2;
            androidx.compose.animation.core.AnimationState<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> animationState3 = (androidx.compose.animation.core.AnimationState) c04672.L$1;
            snapFlingBehavior = (androidx.compose.material3.SnapFlingBehavior) c04672.L$0;
            kotlin.ResultKt.throwOnFailure(obj);
            f3 = f5;
            animationState2 = animationState3;
        }
        return new androidx.compose.material3.AnimationResult(kotlin.coroutines.jvm.internal.Boxing.boxFloat(f3 - floatRef.element), androidx.compose.animation.core.AnimationStateKt.copy$default((androidx.compose.animation.core.AnimationState) animationState2, 0.0f, snapFlingBehavior.coerceToTarget(animationState2.getVelocity().floatValue(), f4), 0L, 0L, false, 29, (java.lang.Object) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float coerceToTarget(float f, float f2) {
        if (f2 == 0.0f) {
            return 0.0f;
        }
        return f2 > 0.0f ? kotlin.ranges.RangesKt.coerceAtMost(f, f2) : kotlin.ranges.RangesKt.coerceAtLeast(f, f2);
    }

    private final float calculateDistanceToDesiredSnapPosition(androidx.compose.foundation.lazy.LazyListLayoutInfo layoutInfo, androidx.compose.foundation.lazy.LazyListItemInfo item) {
        float f = 2;
        return item.getOffset() - ((((getSingleAxisViewportSize(layoutInfo) - layoutInfo.getBeforeContentPadding()) - layoutInfo.getAfterContentPadding()) / f) - (item.getSize() / f));
    }

    private final int getSingleAxisViewportSize(androidx.compose.foundation.lazy.LazyListLayoutInfo lazyListLayoutInfo) {
        return lazyListLayoutInfo.getOrientation() == androidx.compose.foundation.gestures.Orientation.Vertical ? androidx.compose.ui.unit.IntSize.m5964getHeightimpl(lazyListLayoutInfo.mo733getViewportSizeYbymL2g()) : androidx.compose.ui.unit.IntSize.m5965getWidthimpl(lazyListLayoutInfo.mo733getViewportSizeYbymL2g());
    }
}
