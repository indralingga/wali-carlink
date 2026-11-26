package androidx.compose.foundation.gestures;

/* JADX INFO: compiled from: ContentInViewNode.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001EB%\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u001e\u0010\u001e\u001a\u00020\u001f2\u000e\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150!H\u0096@¢\u0006\u0002\u0010\"J\u0010\u0010#\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u0015H\u0016J\b\u0010$\u001a\u00020%H\u0002J\"\u0010&\u001a\u00020\u00152\u0006\u0010'\u001a\u00020\u00152\u0006\u0010(\u001a\u00020\u0019H\u0002ø\u0001\u0000¢\u0006\u0004\b)\u0010*J\n\u0010+\u001a\u0004\u0018\u00010\u0015H\u0002J\n\u0010,\u001a\u0004\u0018\u00010\u0015H\u0002J\b\u0010-\u001a\u00020\u001fH\u0002J\u0010\u0010.\u001a\u00020\u001f2\b\u0010/\u001a\u0004\u0018\u00010\u0012J\u0010\u00100\u001a\u00020\u001f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u001a\u00101\u001a\u00020\u001f2\u0006\u00102\u001a\u00020\u0019H\u0016ø\u0001\u0000¢\u0006\u0004\b3\u00104J\"\u00105\u001a\u0002062\u0006\u0010'\u001a\u00020\u00152\u0006\u0010(\u001a\u00020\u0019H\u0002ø\u0001\u0000¢\u0006\u0004\b7\u00108J&\u00109\u001a\u00020\u001f2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u001f\u0010;\u001a\u00020<*\u00020=2\u0006\u0010>\u001a\u00020=H\u0082\u0002ø\u0001\u0000¢\u0006\u0004\b?\u0010@J\u001f\u0010;\u001a\u00020<*\u00020\u00192\u0006\u0010>\u001a\u00020\u0019H\u0082\u0002ø\u0001\u0000¢\u0006\u0004\bA\u0010@J \u0010B\u001a\u00020\t*\u00020\u00152\b\b\u0002\u00102\u001a\u00020\u0019H\u0002ø\u0001\u0000¢\u0006\u0004\bC\u0010DR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R&\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0019@BX\u0080\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001c\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006F"}, d2 = {"Landroidx/compose/foundation/gestures/ContentInViewNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/foundation/relocation/BringIntoViewResponder;", "Landroidx/compose/ui/node/LayoutAwareModifierNode;", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "scrollState", "Landroidx/compose/foundation/gestures/ScrollableState;", "reverseDirection", "", "bringIntoViewSpec", "Landroidx/compose/foundation/gestures/BringIntoViewSpec;", "(Landroidx/compose/foundation/gestures/Orientation;Landroidx/compose/foundation/gestures/ScrollableState;ZLandroidx/compose/foundation/gestures/BringIntoViewSpec;)V", "animationState", "Landroidx/compose/foundation/gestures/UpdatableAnimationState;", "bringIntoViewRequests", "Landroidx/compose/foundation/gestures/BringIntoViewRequestPriorityQueue;", "coordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "focusedChild", "focusedChildBoundsFromPreviousRemeasure", "Landroidx/compose/ui/geometry/Rect;", "isAnimationRunning", "trackingFocusedChild", "<set-?>", "Landroidx/compose/ui/unit/IntSize;", "viewportSize", "getViewportSize-YbymL2g$foundation_release", "()J", "J", "bringChildIntoView", "", "localRect", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "calculateRectForParent", "calculateScrollDelta", "", "computeDestination", "childBounds", "containerSize", "computeDestination-O0kMr_c", "(Landroidx/compose/ui/geometry/Rect;J)Landroidx/compose/ui/geometry/Rect;", "findBringIntoViewRequest", "getFocusedChildBounds", "launchAnimation", "onFocusBoundsChanged", "newBounds", "onPlaced", "onRemeasured", "size", "onRemeasured-ozmzZPI", "(J)V", "relocationOffset", "Landroidx/compose/ui/geometry/Offset;", "relocationOffset-BMxPBkI", "(Landroidx/compose/ui/geometry/Rect;J)J", "update", "state", "compareTo", "", "Landroidx/compose/ui/geometry/Size;", "other", "compareTo-iLBOSCw", "(JJ)I", "compareTo-TemP2vQ", "isMaxVisible", "isMaxVisible-O0kMr_c", "(Landroidx/compose/ui/geometry/Rect;J)Z", "Request", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ContentInViewNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.foundation.relocation.BringIntoViewResponder, androidx.compose.ui.node.LayoutAwareModifierNode {
    public static final int $stable = 8;
    private final androidx.compose.foundation.gestures.UpdatableAnimationState animationState;
    private androidx.compose.foundation.gestures.BringIntoViewSpec bringIntoViewSpec;
    private androidx.compose.ui.layout.LayoutCoordinates coordinates;
    private androidx.compose.ui.layout.LayoutCoordinates focusedChild;
    private androidx.compose.ui.geometry.Rect focusedChildBoundsFromPreviousRemeasure;
    private boolean isAnimationRunning;
    private androidx.compose.foundation.gestures.Orientation orientation;
    private boolean reverseDirection;
    private androidx.compose.foundation.gestures.ScrollableState scrollState;
    private boolean trackingFocusedChild;
    private final androidx.compose.foundation.gestures.BringIntoViewRequestPriorityQueue bringIntoViewRequests = new androidx.compose.foundation.gestures.BringIntoViewRequestPriorityQueue();
    private long viewportSize = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();

    /* JADX INFO: compiled from: ContentInViewNode.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[androidx.compose.foundation.gestures.Orientation.values().length];
            try {
                iArr[androidx.compose.foundation.gestures.Orientation.Vertical.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[androidx.compose.foundation.gestures.Orientation.Horizontal.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: getViewportSize-YbymL2g$foundation_release, reason: not valid java name and from getter */
    public final long getViewportSize() {
        return this.viewportSize;
    }

    public final void onFocusBoundsChanged(androidx.compose.ui.layout.LayoutCoordinates newBounds) {
        this.focusedChild = newBounds;
    }

    @Override // androidx.compose.ui.node.LayoutAwareModifierNode
    public void onPlaced(androidx.compose.ui.layout.LayoutCoordinates coordinates) {
        this.coordinates = coordinates;
    }

    public final void update(androidx.compose.foundation.gestures.Orientation orientation, androidx.compose.foundation.gestures.ScrollableState state, boolean reverseDirection, androidx.compose.foundation.gestures.BringIntoViewSpec bringIntoViewSpec) {
        this.orientation = orientation;
        this.scrollState = state;
        this.reverseDirection = reverseDirection;
        this.bringIntoViewSpec = bringIntoViewSpec;
    }

    public ContentInViewNode(androidx.compose.foundation.gestures.Orientation orientation, androidx.compose.foundation.gestures.ScrollableState scrollableState, boolean z, androidx.compose.foundation.gestures.BringIntoViewSpec bringIntoViewSpec) {
        this.orientation = orientation;
        this.scrollState = scrollableState;
        this.reverseDirection = z;
        this.bringIntoViewSpec = bringIntoViewSpec;
        this.animationState = new androidx.compose.foundation.gestures.UpdatableAnimationState(this.bringIntoViewSpec.getScrollAnimationSpec());
    }

    @Override // androidx.compose.foundation.relocation.BringIntoViewResponder
    public androidx.compose.ui.geometry.Rect calculateRectForParent(androidx.compose.ui.geometry.Rect localRect) {
        if (!(!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(this.viewportSize, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g()))) {
            throw new java.lang.IllegalStateException("Expected BringIntoViewRequester to not be used before parents are placed.".toString());
        }
        return m386computeDestinationO0kMr_c(localRect, this.viewportSize);
    }

    @Override // androidx.compose.foundation.relocation.BringIntoViewResponder
    public java.lang.Object bringChildIntoView(kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Rect> function0, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
        androidx.compose.ui.geometry.Rect rectInvoke = function0.invoke();
        if (rectInvoke == null || m388isMaxVisibleO0kMr_c$default(this, rectInvoke, 0L, 1, null)) {
            return kotlin.Unit.INSTANCE;
        }
        kotlinx.coroutines.CancellableContinuationImpl cancellableContinuationImpl = new kotlinx.coroutines.CancellableContinuationImpl(kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        if (this.bringIntoViewRequests.enqueue(new androidx.compose.foundation.gestures.ContentInViewNode.Request(function0, cancellableContinuationImpl)) && !this.isAnimationRunning) {
            launchAnimation();
        }
        java.lang.Object result = cancellableContinuationImpl.getResult();
        if (result == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : kotlin.Unit.INSTANCE;
    }

    @Override // androidx.compose.ui.node.LayoutAwareModifierNode
    /* JADX INFO: renamed from: onRemeasured-ozmzZPI */
    public void mo367onRemeasuredozmzZPI(long size) {
        androidx.compose.ui.geometry.Rect focusedChildBounds;
        long j = this.viewportSize;
        this.viewportSize = size;
        if (m384compareToTemP2vQ(size, j) < 0 && (focusedChildBounds = getFocusedChildBounds()) != null) {
            androidx.compose.ui.geometry.Rect rect = this.focusedChildBoundsFromPreviousRemeasure;
            if (rect == null) {
                rect = focusedChildBounds;
            }
            if (!this.isAnimationRunning && !this.trackingFocusedChild && m387isMaxVisibleO0kMr_c(rect, j) && !m387isMaxVisibleO0kMr_c(focusedChildBounds, size)) {
                this.trackingFocusedChild = true;
                launchAnimation();
            }
            this.focusedChildBoundsFromPreviousRemeasure = focusedChildBounds;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final androidx.compose.ui.geometry.Rect getFocusedChildBounds() {
        androidx.compose.ui.layout.LayoutCoordinates layoutCoordinates;
        androidx.compose.ui.layout.LayoutCoordinates layoutCoordinates2 = this.coordinates;
        if (layoutCoordinates2 != null) {
            if (!layoutCoordinates2.isAttached()) {
                layoutCoordinates2 = null;
            }
            if (layoutCoordinates2 != null && (layoutCoordinates = this.focusedChild) != null) {
                if (!layoutCoordinates.isAttached()) {
                    layoutCoordinates = null;
                }
                if (layoutCoordinates != null) {
                    return layoutCoordinates2.localBoundingBoxOf(layoutCoordinates, false);
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2, reason: invalid class name */
    /* JADX INFO: compiled from: ContentInViewNode.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2", f = "ContentInViewNode.kt", i = {}, l = {190}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        private /* synthetic */ java.lang.Object L$0;
        int label;

        AnonymousClass2(kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.ContentInViewNode.AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
            androidx.compose.foundation.gestures.ContentInViewNode.AnonymousClass2 anonymousClass2 = androidx.compose.foundation.gestures.ContentInViewNode.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final java.lang.Object invoke(kotlinx.coroutines.CoroutineScope coroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
            return ((androidx.compose.foundation.gestures.ContentInViewNode.AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            java.util.concurrent.CancellationException cancellationException = null;
            try {
                try {
                    if (i == 0) {
                        kotlin.ResultKt.throwOnFailure(obj);
                        kotlinx.coroutines.Job job = kotlinx.coroutines.JobKt.getJob(((kotlinx.coroutines.CoroutineScope) this.L$0).getCoroutineContext());
                        androidx.compose.foundation.gestures.ContentInViewNode.this.isAnimationRunning = true;
                        this.label = 1;
                        if (androidx.compose.foundation.gestures.ScrollableState.scroll$default(androidx.compose.foundation.gestures.ContentInViewNode.this.scrollState, null, new androidx.compose.foundation.gestures.ContentInViewNode.AnonymousClass2.AnonymousClass1(androidx.compose.foundation.gestures.ContentInViewNode.this, job, null), this, 1, null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        kotlin.ResultKt.throwOnFailure(obj);
                    }
                    androidx.compose.foundation.gestures.ContentInViewNode.this.bringIntoViewRequests.resumeAndRemoveAll();
                    androidx.compose.foundation.gestures.ContentInViewNode.this.isAnimationRunning = false;
                    androidx.compose.foundation.gestures.ContentInViewNode.this.bringIntoViewRequests.cancelAndRemoveAll(null);
                    androidx.compose.foundation.gestures.ContentInViewNode.this.trackingFocusedChild = false;
                    return kotlin.Unit.INSTANCE;
                } catch (java.util.concurrent.CancellationException e) {
                    cancellationException = e;
                    throw cancellationException;
                }
            } catch (java.lang.Throwable th) {
                androidx.compose.foundation.gestures.ContentInViewNode.this.isAnimationRunning = false;
                androidx.compose.foundation.gestures.ContentInViewNode.this.bringIntoViewRequests.cancelAndRemoveAll(cancellationException);
                androidx.compose.foundation.gestures.ContentInViewNode.this.trackingFocusedChild = false;
                throw th;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: ContentInViewNode.kt */
        @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/ScrollScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2$1", f = "ContentInViewNode.kt", i = {}, l = {195}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.foundation.gestures.ScrollScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            final /* synthetic */ kotlinx.coroutines.Job $animationJob;
            private /* synthetic */ java.lang.Object L$0;
            int label;
            final /* synthetic */ androidx.compose.foundation.gestures.ContentInViewNode this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(androidx.compose.foundation.gestures.ContentInViewNode contentInViewNode, kotlinx.coroutines.Job job, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.ContentInViewNode.AnonymousClass2.AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = contentInViewNode;
                this.$animationJob = job;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
                androidx.compose.foundation.gestures.ContentInViewNode.AnonymousClass2.AnonymousClass1 anonymousClass1 = new androidx.compose.foundation.gestures.ContentInViewNode.AnonymousClass2.AnonymousClass1(this.this$0, this.$animationJob, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final java.lang.Object invoke(androidx.compose.foundation.gestures.ScrollScope scrollScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
                return ((androidx.compose.foundation.gestures.ContentInViewNode.AnonymousClass2.AnonymousClass1) create(scrollScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object obj) {
                java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    kotlin.ResultKt.throwOnFailure(obj);
                    final androidx.compose.foundation.gestures.ScrollScope scrollScope = (androidx.compose.foundation.gestures.ScrollScope) this.L$0;
                    this.this$0.animationState.setValue(this.this$0.calculateScrollDelta());
                    androidx.compose.foundation.gestures.UpdatableAnimationState updatableAnimationState = this.this$0.animationState;
                    final androidx.compose.foundation.gestures.ContentInViewNode contentInViewNode = this.this$0;
                    final kotlinx.coroutines.Job job = this.$animationJob;
                    kotlin.jvm.functions.Function1<java.lang.Float, kotlin.Unit> function1 = new kotlin.jvm.functions.Function1<java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.foundation.gestures.ContentInViewNode.launchAnimation.2.1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Float f) {
                            invoke(f.floatValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(float f) {
                            float f2 = contentInViewNode.reverseDirection ? 1.0f : -1.0f;
                            float fScrollBy = f2 * scrollScope.scrollBy(f2 * f);
                            if (java.lang.Math.abs(fScrollBy) < java.lang.Math.abs(f)) {
                                kotlinx.coroutines.JobKt__JobKt.cancel$default(job, "Scroll animation cancelled because scroll was not consumed (" + fScrollBy + " < " + f + ')', null, 2, null);
                            }
                        }
                    };
                    final androidx.compose.foundation.gestures.ContentInViewNode contentInViewNode2 = this.this$0;
                    this.label = 1;
                    if (updatableAnimationState.animateToZero(function1, new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.foundation.gestures.ContentInViewNode.launchAnimation.2.1.2
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                            invoke2();
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            androidx.compose.ui.geometry.Rect focusedChildBounds;
                            androidx.compose.ui.geometry.Rect rectInvoke;
                            androidx.compose.foundation.gestures.BringIntoViewRequestPriorityQueue bringIntoViewRequestPriorityQueue = contentInViewNode2.bringIntoViewRequests;
                            androidx.compose.foundation.gestures.ContentInViewNode contentInViewNode3 = contentInViewNode2;
                            while (bringIntoViewRequestPriorityQueue.requests.isNotEmpty() && ((rectInvoke = ((androidx.compose.foundation.gestures.ContentInViewNode.Request) bringIntoViewRequestPriorityQueue.requests.last()).getCurrentBounds().invoke()) == null || androidx.compose.foundation.gestures.ContentInViewNode.m388isMaxVisibleO0kMr_c$default(contentInViewNode3, rectInvoke, 0L, 1, null))) {
                                kotlinx.coroutines.CancellableContinuation<kotlin.Unit> continuation = ((androidx.compose.foundation.gestures.ContentInViewNode.Request) bringIntoViewRequestPriorityQueue.requests.removeAt(bringIntoViewRequestPriorityQueue.requests.getSize() - 1)).getContinuation();
                                kotlin.Unit unit = kotlin.Unit.INSTANCE;
                                kotlin.Result.Companion companion = kotlin.Result.INSTANCE;
                                continuation.resumeWith(kotlin.Result.m6374constructorimpl(unit));
                            }
                            if (contentInViewNode2.trackingFocusedChild && (focusedChildBounds = contentInViewNode2.getFocusedChildBounds()) != null && androidx.compose.foundation.gestures.ContentInViewNode.m388isMaxVisibleO0kMr_c$default(contentInViewNode2, focusedChildBounds, 0L, 1, null)) {
                                contentInViewNode2.trackingFocusedChild = false;
                            }
                            contentInViewNode2.animationState.setValue(contentInViewNode2.calculateScrollDelta());
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.ResultKt.throwOnFailure(obj);
                }
                return kotlin.Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void launchAnimation() {
        if (!this.isAnimationRunning) {
            kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), null, kotlinx.coroutines.CoroutineStart.UNDISPATCHED, new androidx.compose.foundation.gestures.ContentInViewNode.AnonymousClass2(null), 1, null);
            return;
        }
        throw new java.lang.IllegalStateException("launchAnimation called when previous animation was running".toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float calculateScrollDelta() {
        if (androidx.compose.ui.unit.IntSize.m5963equalsimpl0(this.viewportSize, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
            return 0.0f;
        }
        androidx.compose.ui.geometry.Rect rectFindBringIntoViewRequest = findBringIntoViewRequest();
        if (rectFindBringIntoViewRequest == null) {
            rectFindBringIntoViewRequest = this.trackingFocusedChild ? getFocusedChildBounds() : null;
            if (rectFindBringIntoViewRequest == null) {
                return 0.0f;
            }
        }
        long jM5975toSizeozmzZPI = androidx.compose.ui.unit.IntSizeKt.m5975toSizeozmzZPI(this.viewportSize);
        int i = androidx.compose.foundation.gestures.ContentInViewNode.WhenMappings.$EnumSwitchMapping$0[this.orientation.ordinal()];
        if (i == 1) {
            return this.bringIntoViewSpec.calculateScrollDistance(rectFindBringIntoViewRequest.getTop(), rectFindBringIntoViewRequest.getBottom() - rectFindBringIntoViewRequest.getTop(), androidx.compose.ui.geometry.Size.m3299getHeightimpl(jM5975toSizeozmzZPI));
        }
        if (i == 2) {
            return this.bringIntoViewSpec.calculateScrollDistance(rectFindBringIntoViewRequest.getLeft(), rectFindBringIntoViewRequest.getRight() - rectFindBringIntoViewRequest.getLeft(), androidx.compose.ui.geometry.Size.m3302getWidthimpl(jM5975toSizeozmzZPI));
        }
        throw new kotlin.NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: computeDestination-O0kMr_c, reason: not valid java name */
    private final androidx.compose.ui.geometry.Rect m386computeDestinationO0kMr_c(androidx.compose.ui.geometry.Rect childBounds, long containerSize) {
        return childBounds.m3270translatek4lQ0M(androidx.compose.ui.geometry.Offset.m3242unaryMinusF1C5BW0(m389relocationOffsetBMxPBkI(childBounds, containerSize)));
    }

    /* JADX INFO: renamed from: isMaxVisible-O0kMr_c$default, reason: not valid java name */
    static /* synthetic */ boolean m388isMaxVisibleO0kMr_c$default(androidx.compose.foundation.gestures.ContentInViewNode contentInViewNode, androidx.compose.ui.geometry.Rect rect, long j, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            j = contentInViewNode.viewportSize;
        }
        return contentInViewNode.m387isMaxVisibleO0kMr_c(rect, j);
    }

    /* JADX INFO: renamed from: isMaxVisible-O0kMr_c, reason: not valid java name */
    private final boolean m387isMaxVisibleO0kMr_c(androidx.compose.ui.geometry.Rect rect, long j) {
        long jM389relocationOffsetBMxPBkI = m389relocationOffsetBMxPBkI(rect, j);
        return java.lang.Math.abs(androidx.compose.ui.geometry.Offset.m3233getXimpl(jM389relocationOffsetBMxPBkI)) <= 0.5f && java.lang.Math.abs(androidx.compose.ui.geometry.Offset.m3234getYimpl(jM389relocationOffsetBMxPBkI)) <= 0.5f;
    }

    /* JADX INFO: renamed from: relocationOffset-BMxPBkI, reason: not valid java name */
    private final long m389relocationOffsetBMxPBkI(androidx.compose.ui.geometry.Rect childBounds, long containerSize) {
        long jM5975toSizeozmzZPI = androidx.compose.ui.unit.IntSizeKt.m5975toSizeozmzZPI(containerSize);
        int i = androidx.compose.foundation.gestures.ContentInViewNode.WhenMappings.$EnumSwitchMapping$0[this.orientation.ordinal()];
        if (i == 1) {
            return androidx.compose.ui.geometry.OffsetKt.Offset(0.0f, this.bringIntoViewSpec.calculateScrollDistance(childBounds.getTop(), childBounds.getBottom() - childBounds.getTop(), androidx.compose.ui.geometry.Size.m3299getHeightimpl(jM5975toSizeozmzZPI)));
        }
        if (i == 2) {
            return androidx.compose.ui.geometry.OffsetKt.Offset(this.bringIntoViewSpec.calculateScrollDistance(childBounds.getLeft(), childBounds.getRight() - childBounds.getLeft(), androidx.compose.ui.geometry.Size.m3302getWidthimpl(jM5975toSizeozmzZPI)), 0.0f);
        }
        throw new kotlin.NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: compareTo-TemP2vQ, reason: not valid java name */
    private final int m384compareToTemP2vQ(long j, long j2) {
        int i = androidx.compose.foundation.gestures.ContentInViewNode.WhenMappings.$EnumSwitchMapping$0[this.orientation.ordinal()];
        if (i == 1) {
            return kotlin.jvm.internal.Intrinsics.compare(androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j2));
        }
        if (i == 2) {
            return kotlin.jvm.internal.Intrinsics.compare(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j), androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j2));
        }
        throw new kotlin.NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: compareTo-iLBOSCw, reason: not valid java name */
    private final int m385compareToiLBOSCw(long j, long j2) {
        int i = androidx.compose.foundation.gestures.ContentInViewNode.WhenMappings.$EnumSwitchMapping$0[this.orientation.ordinal()];
        if (i == 1) {
            return java.lang.Float.compare(androidx.compose.ui.geometry.Size.m3299getHeightimpl(j), androidx.compose.ui.geometry.Size.m3299getHeightimpl(j2));
        }
        if (i == 2) {
            return java.lang.Float.compare(androidx.compose.ui.geometry.Size.m3302getWidthimpl(j), androidx.compose.ui.geometry.Size.m3302getWidthimpl(j2));
        }
        throw new kotlin.NoWhenBranchMatchedException();
    }

    /* JADX INFO: compiled from: ContentInViewNode.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u00002\u00020\u0001B#\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\bJ\b\u0010\r\u001a\u00020\u000eH\u0016R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Landroidx/compose/foundation/gestures/ContentInViewNode$Request;", "", "currentBounds", "Lkotlin/Function0;", "Landroidx/compose/ui/geometry/Rect;", "continuation", "Lkotlinx/coroutines/CancellableContinuation;", "", "(Lkotlin/jvm/functions/Function0;Lkotlinx/coroutines/CancellableContinuation;)V", "getContinuation", "()Lkotlinx/coroutines/CancellableContinuation;", "getCurrentBounds", "()Lkotlin/jvm/functions/Function0;", "toString", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Request {
        public static final int $stable = 8;
        private final kotlinx.coroutines.CancellableContinuation<kotlin.Unit> continuation;
        private final kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Rect> currentBounds;

        public final kotlinx.coroutines.CancellableContinuation<kotlin.Unit> getContinuation() {
            return this.continuation;
        }

        public final kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Rect> getCurrentBounds() {
            return this.currentBounds;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Request(kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Rect> function0, kotlinx.coroutines.CancellableContinuation<? super kotlin.Unit> cancellableContinuation) {
            this.currentBounds = function0;
            this.continuation = cancellableContinuation;
        }

        public java.lang.String toString() {
            java.lang.String str;
            kotlinx.coroutines.CoroutineName coroutineName = (kotlinx.coroutines.CoroutineName) this.continuation.get$context().get(kotlinx.coroutines.CoroutineName.INSTANCE);
            java.lang.String name = coroutineName != null ? coroutineName.getName() : null;
            java.lang.StringBuilder sb = new java.lang.StringBuilder("Request@");
            java.lang.String string = java.lang.Integer.toString(hashCode(), kotlin.text.CharsKt.checkRadix(16));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(this, checkRadix(radix))");
            java.lang.StringBuilder sbAppend = sb.append(string);
            if (name == null || (str = "[" + name + "](") == null) {
                str = "(";
            }
            return sbAppend.append(str).append("currentBounds()=").append(this.currentBounds.invoke()).append(", continuation=").append(this.continuation).append(')').toString();
        }
    }

    private final androidx.compose.ui.geometry.Rect findBringIntoViewRequest() {
        androidx.compose.runtime.collection.MutableVector mutableVector = this.bringIntoViewRequests.requests;
        int size = mutableVector.getSize();
        androidx.compose.ui.geometry.Rect rect = null;
        if (size > 0) {
            int i = size - 1;
            java.lang.Object[] content = mutableVector.getContent();
            do {
                androidx.compose.ui.geometry.Rect rectInvoke = ((androidx.compose.foundation.gestures.ContentInViewNode.Request) content[i]).getCurrentBounds().invoke();
                if (rectInvoke != null) {
                    if (m385compareToiLBOSCw(rectInvoke.m3266getSizeNHjbRc(), androidx.compose.ui.unit.IntSizeKt.m5975toSizeozmzZPI(this.viewportSize)) > 0) {
                        return rect == null ? rectInvoke : rect;
                    }
                    rect = rectInvoke;
                }
                i--;
            } while (i >= 0);
        }
        return rect;
    }
}
