package androidx.compose.foundation.lazy.layout;

/* JADX INFO: compiled from: LazyAnimateScroll.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0082\b\u001a2\u0010\f\u001a\u00020\b*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0080@¢\u0006\u0002\u0010\u0014\u001a\u0014\u0010\u0015\u001a\u00020\u0004*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0000\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0005\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0006\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002¨\u0006\u0016"}, d2 = {"BoundDistance", "Landroidx/compose/ui/unit/Dp;", "F", "DEBUG", "", "MinimumDistance", "TargetDistance", "debugLog", "", "generateMsg", "Lkotlin/Function0;", "", "animateScrollToItem", "Landroidx/compose/foundation/lazy/layout/LazyLayoutAnimateScrollScope;", "index", "", "scrollOffset", "numOfItemsForTeleport", "density", "Landroidx/compose/ui/unit/Density;", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutAnimateScrollScope;IIILandroidx/compose/ui/unit/Density;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isItemVisible", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LazyAnimateScrollKt {
    private static final boolean DEBUG = false;
    private static final float TargetDistance = androidx.compose.ui.unit.Dp.m5795constructorimpl(2500);
    private static final float BoundDistance = androidx.compose.ui.unit.Dp.m5795constructorimpl(1500);
    private static final float MinimumDistance = androidx.compose.ui.unit.Dp.m5795constructorimpl(50);

    private static final void debugLog(kotlin.jvm.functions.Function0<java.lang.String> function0) {
    }

    public static final boolean isItemVisible(androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope lazyLayoutAnimateScrollScope, int i) {
        return i <= lazyLayoutAnimateScrollScope.getLastVisibleItemIndex() && lazyLayoutAnimateScrollScope.getFirstVisibleItemIndex() <= i;
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt$animateScrollToItem$2, reason: invalid class name */
    /* JADX INFO: compiled from: LazyAnimateScroll.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/ScrollScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt$animateScrollToItem$2", f = "LazyAnimateScroll.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1}, l = {182, 280}, m = "invokeSuspend", n = {"$this$scroll", "loop", "anim", "loops", "targetDistancePx", "boundDistancePx", "minDistancePx", "forward", "$this$scroll"}, s = {"L$0", "L$1", "L$2", "L$3", "F$0", "F$1", "F$2", "I$0", "L$0"})
    static final class AnonymousClass2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.foundation.gestures.ScrollScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ androidx.compose.ui.unit.Density $density;
        final /* synthetic */ int $index;
        final /* synthetic */ int $numOfItemsForTeleport;
        final /* synthetic */ int $scrollOffset;
        final /* synthetic */ androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope $this_animateScrollToItem;
        float F$0;
        float F$1;
        float F$2;
        int I$0;
        private /* synthetic */ java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        java.lang.Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(int i, androidx.compose.ui.unit.Density density, androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope lazyLayoutAnimateScrollScope, int i2, int i3, kotlin.coroutines.Continuation<? super androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt.AnonymousClass2> continuation) {
            super(2, continuation);
            this.$index = i;
            this.$density = density;
            this.$this_animateScrollToItem = lazyLayoutAnimateScrollScope;
            this.$scrollOffset = i2;
            this.$numOfItemsForTeleport = i3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
            androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt.AnonymousClass2 anonymousClass2 = new androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt.AnonymousClass2(this.$index, this.$density, this.$this_animateScrollToItem, this.$scrollOffset, this.$numOfItemsForTeleport, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final java.lang.Object invoke(androidx.compose.foundation.gestures.ScrollScope scrollScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
            return ((androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt.AnonymousClass2) create(scrollScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:29:0x00cd A[Catch: ItemFoundInScroll -> 0x01d6, TryCatch #0 {ItemFoundInScroll -> 0x01d6, blocks: (B:27:0x00c9, B:29:0x00cd, B:31:0x00d5, B:43:0x00fc, B:47:0x0144, B:51:0x0151), top: B:92:0x00c9 }] */
        /* JADX WARN: Code duplicated, block: B:82:0x0239  */
        /* JADX WARN: Code duplicated, block: B:83:0x023b  */
        /* JADX WARN: Code duplicated, block: B:86:0x0262 A[RETURN] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r12v1, types: [T, androidx.compose.animation.core.AnimationState] */
        /* JADX WARN: Type inference failed for: r5v15, types: [T, androidx.compose.animation.core.AnimationState] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x01a9 -> B:104:0x01b5). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            androidx.compose.foundation.lazy.layout.ItemFoundInScroll itemFoundInScroll;
            androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt.AnonymousClass2 anonymousClass2;
            final androidx.compose.foundation.gestures.ScrollScope scrollScope;
            kotlin.jvm.internal.Ref.IntRef intRef;
            float f;
            float f2;
            int i;
            kotlin.jvm.internal.Ref.ObjectRef objectRef;
            kotlin.jvm.internal.Ref.BooleanRef booleanRef;
            androidx.compose.foundation.gestures.ScrollScope scrollScope2;
            float f3;
            androidx.compose.foundation.lazy.layout.ItemFoundInScroll e;
            androidx.compose.animation.core.AnimationState animationStateCopy$default;
            final float itemOffset;
            final kotlin.jvm.internal.Ref.FloatRef floatRef;
            java.lang.Float fBoxFloat;
            boolean z;
            androidx.compose.foundation.gestures.ScrollScope scrollScope3;
            java.lang.Object obj2;
            androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt.AnonymousClass2 anonymousClass3;
            float fMax;
            java.lang.Object obj3;
            final androidx.compose.foundation.gestures.ScrollScope scrollScope4;
            java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            float f4 = 0.0f;
            boolean z2 = true;
            if (i2 == 0) {
                kotlin.ResultKt.throwOnFailure(obj);
                androidx.compose.foundation.gestures.ScrollScope scrollScope5 = (androidx.compose.foundation.gestures.ScrollScope) this.L$0;
                int i3 = this.$index;
                if (!(((float) i3) >= 0.0f)) {
                    throw new java.lang.IllegalArgumentException(("Index should be non-negative (" + i3 + ')').toString());
                }
                try {
                    float fMo377toPx0680j_4 = this.$density.mo377toPx0680j_4(androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt.TargetDistance);
                    float fMo377toPx0680j_5 = this.$density.mo377toPx0680j_4(androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt.BoundDistance);
                    float fMo377toPx0680j_6 = this.$density.mo377toPx0680j_4(androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt.MinimumDistance);
                    kotlin.jvm.internal.Ref.BooleanRef booleanRef2 = new kotlin.jvm.internal.Ref.BooleanRef();
                    booleanRef2.element = true;
                    kotlin.jvm.internal.Ref.ObjectRef objectRef2 = new kotlin.jvm.internal.Ref.ObjectRef();
                    objectRef2.element = androidx.compose.animation.core.AnimationStateKt.AnimationState$default(0.0f, 0.0f, 0L, 0L, false, 30, null);
                    if (androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt.isItemVisible(this.$this_animateScrollToItem, this.$index)) {
                        throw new androidx.compose.foundation.lazy.layout.ItemFoundInScroll(this.$this_animateScrollToItem.getVisibleItemScrollOffset(this.$index), (androidx.compose.animation.core.AnimationState) objectRef2.element);
                    }
                    try {
                        int i4 = this.$index > this.$this_animateScrollToItem.getFirstVisibleItemIndex() ? 1 : 0;
                        intRef = new kotlin.jvm.internal.Ref.IntRef();
                        intRef.element = 1;
                        f = fMo377toPx0680j_4;
                        f2 = fMo377toPx0680j_5;
                        i = i4;
                        objectRef = objectRef2;
                        booleanRef = booleanRef2;
                        scrollScope2 = scrollScope5;
                        f3 = fMo377toPx0680j_6;
                        anonymousClass2 = this;
                        if (!booleanRef.element) {
                        }
                    } catch (androidx.compose.foundation.lazy.layout.ItemFoundInScroll e2) {
                        anonymousClass2 = this;
                        itemFoundInScroll = e2;
                        scrollScope = scrollScope5;
                    }
                    return kotlin.Unit.INSTANCE;
                } catch (androidx.compose.foundation.lazy.layout.ItemFoundInScroll e3) {
                    itemFoundInScroll = e3;
                    anonymousClass2 = this;
                }
                scrollScope = scrollScope5;
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    scrollScope = (androidx.compose.foundation.gestures.ScrollScope) this.L$0;
                    kotlin.ResultKt.throwOnFailure(obj);
                    anonymousClass2 = this;
                    anonymousClass2.$this_animateScrollToItem.snapToItem(scrollScope, anonymousClass2.$index, anonymousClass2.$scrollOffset);
                    return kotlin.Unit.INSTANCE;
                }
                i = this.I$0;
                f3 = this.F$2;
                float f5 = this.F$1;
                float f6 = this.F$0;
                kotlin.jvm.internal.Ref.IntRef intRef2 = (kotlin.jvm.internal.Ref.IntRef) this.L$3;
                kotlin.jvm.internal.Ref.ObjectRef objectRef3 = (kotlin.jvm.internal.Ref.ObjectRef) this.L$2;
                kotlin.jvm.internal.Ref.BooleanRef booleanRef3 = (kotlin.jvm.internal.Ref.BooleanRef) this.L$1;
                androidx.compose.foundation.gestures.ScrollScope scrollScope6 = (androidx.compose.foundation.gestures.ScrollScope) this.L$0;
                try {
                    kotlin.ResultKt.throwOnFailure(obj);
                    f2 = f5;
                    f = f6;
                    anonymousClass2 = this;
                    intRef = intRef2;
                    scrollScope2 = scrollScope6;
                    objectRef = objectRef3;
                    booleanRef = booleanRef3;
                    try {
                        try {
                            intRef.element++;
                            f4 = 0.0f;
                            z2 = true;
                            if (!booleanRef.element && anonymousClass2.$this_animateScrollToItem.getItemCount() > 0) {
                                try {
                                    try {
                                        float fCalculateDistanceTo = anonymousClass2.$this_animateScrollToItem.calculateDistanceTo(anonymousClass2.$index, anonymousClass2.$scrollOffset);
                                        if (java.lang.Math.abs(fCalculateDistanceTo) >= f) {
                                            fMax = i != 0 ? f : -f;
                                        } else {
                                            try {
                                                fMax = java.lang.Math.max(java.lang.Math.abs(fCalculateDistanceTo), f3);
                                                if (i == 0) {
                                                    fMax = -fMax;
                                                }
                                            } catch (androidx.compose.foundation.lazy.layout.ItemFoundInScroll e4) {
                                                e = e4;
                                                itemFoundInScroll = e;
                                                scrollScope = scrollScope2;
                                                animationStateCopy$default = androidx.compose.animation.core.AnimationStateKt.copy$default((androidx.compose.animation.core.AnimationState) itemFoundInScroll.getPreviousAnimation(), 0.0f, 0.0f, 0L, 0L, false, 30, (java.lang.Object) null);
                                                itemOffset = itemFoundInScroll.getItemOffset() + anonymousClass2.$scrollOffset;
                                                floatRef = new kotlin.jvm.internal.Ref.FloatRef();
                                                fBoxFloat = kotlin.coroutines.jvm.internal.Boxing.boxFloat(itemOffset);
                                                if (((java.lang.Number) animationStateCopy$default.getVelocity()).floatValue() == 0.0f) {
                                                    z = true;
                                                } else {
                                                    z = false;
                                                }
                                                anonymousClass2.L$0 = scrollScope;
                                                anonymousClass2.L$1 = null;
                                                anonymousClass2.L$2 = null;
                                                anonymousClass2.L$3 = null;
                                                anonymousClass2.label = 2;
                                                if (androidx.compose.animation.core.SuspendAnimationKt.animateTo$default(animationStateCopy$default, fBoxFloat, null, !z, new kotlin.jvm.functions.Function1<androidx.compose.animation.core.AnimationScope<java.lang.Float, androidx.compose.animation.core.AnimationVector1D>, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt.animateScrollToItem.2.5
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
                                                        float f7 = itemOffset;
                                                        float fCoerceAtLeast = 0.0f;
                                                        if (f7 > 0.0f) {
                                                            fCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtMost(animationScope.getValue().floatValue(), itemOffset);
                                                        } else if (f7 < 0.0f) {
                                                            fCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast(animationScope.getValue().floatValue(), itemOffset);
                                                        }
                                                        float f8 = fCoerceAtLeast - floatRef.element;
                                                        if (f8 != scrollScope.scrollBy(f8) || fCoerceAtLeast != animationScope.getValue().floatValue()) {
                                                            animationScope.cancelAnimation();
                                                        }
                                                        floatRef.element += f8;
                                                    }
                                                }, anonymousClass2, 2, null) == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                                anonymousClass2.$this_animateScrollToItem.snapToItem(scrollScope, anonymousClass2.$index, anonymousClass2.$scrollOffset);
                                                return kotlin.Unit.INSTANCE;
                                            }
                                        }
                                        int i5 = anonymousClass2.$index;
                                        int i6 = anonymousClass2.$scrollOffset;
                                        androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope lazyLayoutAnimateScrollScope = anonymousClass2.$this_animateScrollToItem;
                                        objectRef.element = androidx.compose.animation.core.AnimationStateKt.copy$default((androidx.compose.animation.core.AnimationState) objectRef.element, 0.0f, 0.0f, 0L, 0L, false, 30, (java.lang.Object) null);
                                        final kotlin.jvm.internal.Ref.FloatRef floatRef2 = new kotlin.jvm.internal.Ref.FloatRef();
                                        androidx.compose.animation.core.AnimationState animationState = (androidx.compose.animation.core.AnimationState) objectRef.element;
                                        java.lang.Float fBoxFloat2 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(fMax);
                                        boolean z3 = ((java.lang.Number) ((androidx.compose.animation.core.AnimationState) objectRef.element).getVelocity()).floatValue() == f4 ? false : z2;
                                        final androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope lazyLayoutAnimateScrollScope2 = anonymousClass2.$this_animateScrollToItem;
                                        final int i7 = anonymousClass2.$index;
                                        boolean z4 = i != 0 ? z2 : false;
                                        final int i8 = anonymousClass2.$numOfItemsForTeleport;
                                        final int i9 = anonymousClass2.$scrollOffset;
                                        obj3 = coroutine_suspended;
                                        anonymousClass3 = anonymousClass2;
                                        scrollScope4 = scrollScope2;
                                        final kotlin.jvm.internal.Ref.BooleanRef booleanRef4 = booleanRef;
                                        final float f7 = fMax;
                                        final kotlin.jvm.internal.Ref.ObjectRef objectRef4 = objectRef;
                                        final kotlin.jvm.internal.Ref.IntRef intRef3 = intRef;
                                        int i10 = i;
                                        float f8 = f;
                                        final float f9 = f2;
                                        final boolean z5 = z4;
                                        kotlin.jvm.functions.Function1<androidx.compose.animation.core.AnimationScope<java.lang.Float, androidx.compose.animation.core.AnimationVector1D>, kotlin.Unit> function1 = new kotlin.jvm.functions.Function1<androidx.compose.animation.core.AnimationScope<java.lang.Float, androidx.compose.animation.core.AnimationVector1D>, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt.animateScrollToItem.2.3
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
                                                float fCoerceAtLeast;
                                                if (!androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt.isItemVisible(lazyLayoutAnimateScrollScope2, i7)) {
                                                    if (f7 > 0.0f) {
                                                        fCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtMost(animationScope.getValue().floatValue(), f7);
                                                    } else {
                                                        fCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast(animationScope.getValue().floatValue(), f7);
                                                    }
                                                    float f10 = fCoerceAtLeast - floatRef2.element;
                                                    float fScrollBy = scrollScope4.scrollBy(f10);
                                                    if (!androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt.isItemVisible(lazyLayoutAnimateScrollScope2, i7) && !androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt.AnonymousClass2.invokeSuspend$isOvershot(z5, lazyLayoutAnimateScrollScope2, i7, i9)) {
                                                        if (f10 != fScrollBy) {
                                                            animationScope.cancelAnimation();
                                                            booleanRef4.element = false;
                                                            return;
                                                        }
                                                        floatRef2.element += f10;
                                                        if (z5) {
                                                            if (animationScope.getValue().floatValue() > f9) {
                                                                animationScope.cancelAnimation();
                                                            }
                                                        } else if (animationScope.getValue().floatValue() < (-f9)) {
                                                            animationScope.cancelAnimation();
                                                        }
                                                        if (z5) {
                                                            if (intRef3.element >= 2) {
                                                                int lastVisibleItemIndex = i7 - lazyLayoutAnimateScrollScope2.getLastVisibleItemIndex();
                                                                int i11 = i8;
                                                                if (lastVisibleItemIndex > i11) {
                                                                    lazyLayoutAnimateScrollScope2.snapToItem(scrollScope4, i7 - i11, 0);
                                                                }
                                                            }
                                                        } else if (intRef3.element >= 2) {
                                                            int firstVisibleItemIndex = lazyLayoutAnimateScrollScope2.getFirstVisibleItemIndex();
                                                            int i12 = i7;
                                                            int i13 = firstVisibleItemIndex - i12;
                                                            int i14 = i8;
                                                            if (i13 > i14) {
                                                                lazyLayoutAnimateScrollScope2.snapToItem(scrollScope4, i12 + i14, 0);
                                                            }
                                                        }
                                                    }
                                                }
                                                if (androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt.AnonymousClass2.invokeSuspend$isOvershot(z5, lazyLayoutAnimateScrollScope2, i7, i9)) {
                                                    lazyLayoutAnimateScrollScope2.snapToItem(scrollScope4, i7, i9);
                                                    booleanRef4.element = false;
                                                    animationScope.cancelAnimation();
                                                    return;
                                                }
                                                if (androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt.isItemVisible(lazyLayoutAnimateScrollScope2, i7)) {
                                                    throw new androidx.compose.foundation.lazy.layout.ItemFoundInScroll(lazyLayoutAnimateScrollScope2.getVisibleItemScrollOffset(i7), objectRef4.element);
                                                }
                                            }
                                        };
                                        androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt.AnonymousClass2 anonymousClass4 = anonymousClass3;
                                        scrollScope3 = scrollScope4;
                                        anonymousClass3.L$0 = scrollScope3;
                                        anonymousClass3.L$1 = booleanRef4;
                                        anonymousClass3.L$2 = objectRef4;
                                        anonymousClass3.L$3 = intRef3;
                                        anonymousClass3.F$0 = f8;
                                        anonymousClass3.F$1 = f9;
                                        anonymousClass3.F$2 = f3;
                                        anonymousClass3.I$0 = i10;
                                        anonymousClass3.label = 1;
                                        if (androidx.compose.animation.core.SuspendAnimationKt.animateTo$default(animationState, fBoxFloat2, null, z3, function1, anonymousClass4, 2, null) == obj3) {
                                            return obj3;
                                        }
                                        f = f8;
                                        scrollScope2 = scrollScope3;
                                        booleanRef = booleanRef4;
                                        intRef = intRef3;
                                        f2 = f9;
                                        i = i10;
                                        objectRef = objectRef4;
                                        anonymousClass2 = anonymousClass3;
                                        coroutine_suspended = obj3;
                                        intRef.element++;
                                        f4 = 0.0f;
                                        z2 = true;
                                        if (!booleanRef.element) {
                                        }
                                        return kotlin.Unit.INSTANCE;
                                    } catch (androidx.compose.foundation.lazy.layout.ItemFoundInScroll e5) {
                                        e = e5;
                                        obj2 = obj3;
                                    }
                                } catch (androidx.compose.foundation.lazy.layout.ItemFoundInScroll e6) {
                                    e = e6;
                                    obj2 = obj3;
                                    scrollScope3 = scrollScope4;
                                }
                            } else {
                                return kotlin.Unit.INSTANCE;
                            }
                        } catch (androidx.compose.foundation.lazy.layout.ItemFoundInScroll e7) {
                            e = e7;
                            scrollScope3 = scrollScope2;
                            androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt.AnonymousClass2 anonymousClass5 = anonymousClass2;
                            obj2 = coroutine_suspended;
                            anonymousClass3 = anonymousClass5;
                        }
                        itemFoundInScroll = e;
                        scrollScope = scrollScope3;
                        java.lang.Object obj4 = obj2;
                        anonymousClass2 = anonymousClass3;
                        coroutine_suspended = obj4;
                    } catch (androidx.compose.foundation.lazy.layout.ItemFoundInScroll e8) {
                        e = e8;
                        itemFoundInScroll = e;
                        scrollScope = scrollScope2;
                        animationStateCopy$default = androidx.compose.animation.core.AnimationStateKt.copy$default((androidx.compose.animation.core.AnimationState) itemFoundInScroll.getPreviousAnimation(), 0.0f, 0.0f, 0L, 0L, false, 30, (java.lang.Object) null);
                        itemOffset = itemFoundInScroll.getItemOffset() + anonymousClass2.$scrollOffset;
                        floatRef = new kotlin.jvm.internal.Ref.FloatRef();
                        fBoxFloat = kotlin.coroutines.jvm.internal.Boxing.boxFloat(itemOffset);
                        if (((java.lang.Number) animationStateCopy$default.getVelocity()).floatValue() == 0.0f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        anonymousClass2.L$0 = scrollScope;
                        anonymousClass2.L$1 = null;
                        anonymousClass2.L$2 = null;
                        anonymousClass2.L$3 = null;
                        anonymousClass2.label = 2;
                        if (androidx.compose.animation.core.SuspendAnimationKt.animateTo$default(animationStateCopy$default, fBoxFloat, null, !z, new kotlin.jvm.functions.Function1<androidx.compose.animation.core.AnimationScope<java.lang.Float, androidx.compose.animation.core.AnimationVector1D>, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt.animateScrollToItem.2.5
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
                                float f10 = itemOffset;
                                float fCoerceAtLeast = 0.0f;
                                if (f10 > 0.0f) {
                                    fCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtMost(animationScope.getValue().floatValue(), itemOffset);
                                } else if (f10 < 0.0f) {
                                    fCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast(animationScope.getValue().floatValue(), itemOffset);
                                }
                                float f11 = fCoerceAtLeast - floatRef.element;
                                if (f11 != scrollScope.scrollBy(f11) || fCoerceAtLeast != animationScope.getValue().floatValue()) {
                                    animationScope.cancelAnimation();
                                }
                                floatRef.element += f11;
                            }
                        }, anonymousClass2, 2, null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        anonymousClass2.$this_animateScrollToItem.snapToItem(scrollScope, anonymousClass2.$index, anonymousClass2.$scrollOffset);
                        return kotlin.Unit.INSTANCE;
                    }
                } catch (androidx.compose.foundation.lazy.layout.ItemFoundInScroll e9) {
                    itemFoundInScroll = e9;
                    anonymousClass2 = this;
                    scrollScope = scrollScope6;
                }
            }
            animationStateCopy$default = androidx.compose.animation.core.AnimationStateKt.copy$default((androidx.compose.animation.core.AnimationState) itemFoundInScroll.getPreviousAnimation(), 0.0f, 0.0f, 0L, 0L, false, 30, (java.lang.Object) null);
            itemOffset = itemFoundInScroll.getItemOffset() + anonymousClass2.$scrollOffset;
            floatRef = new kotlin.jvm.internal.Ref.FloatRef();
            fBoxFloat = kotlin.coroutines.jvm.internal.Boxing.boxFloat(itemOffset);
            if (((java.lang.Number) animationStateCopy$default.getVelocity()).floatValue() == 0.0f) {
                z = true;
            } else {
                z = false;
            }
            anonymousClass2.L$0 = scrollScope;
            anonymousClass2.L$1 = null;
            anonymousClass2.L$2 = null;
            anonymousClass2.L$3 = null;
            anonymousClass2.label = 2;
            if (androidx.compose.animation.core.SuspendAnimationKt.animateTo$default(animationStateCopy$default, fBoxFloat, null, !z, new kotlin.jvm.functions.Function1<androidx.compose.animation.core.AnimationScope<java.lang.Float, androidx.compose.animation.core.AnimationVector1D>, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt.animateScrollToItem.2.5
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
                    float f10 = itemOffset;
                    float fCoerceAtLeast = 0.0f;
                    if (f10 > 0.0f) {
                        fCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtMost(animationScope.getValue().floatValue(), itemOffset);
                    } else if (f10 < 0.0f) {
                        fCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast(animationScope.getValue().floatValue(), itemOffset);
                    }
                    float f11 = fCoerceAtLeast - floatRef.element;
                    if (f11 != scrollScope.scrollBy(f11) || fCoerceAtLeast != animationScope.getValue().floatValue()) {
                        animationScope.cancelAnimation();
                    }
                    floatRef.element += f11;
                }
            }, anonymousClass2, 2, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
            anonymousClass2.$this_animateScrollToItem.snapToItem(scrollScope, anonymousClass2.$index, anonymousClass2.$scrollOffset);
            return kotlin.Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$isOvershot(boolean z, androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope lazyLayoutAnimateScrollScope, int i, int i2) {
            if (z) {
                if (lazyLayoutAnimateScrollScope.getFirstVisibleItemIndex() <= i && (lazyLayoutAnimateScrollScope.getFirstVisibleItemIndex() != i || lazyLayoutAnimateScrollScope.getFirstVisibleItemScrollOffset() <= i2)) {
                    return false;
                }
            } else if (lazyLayoutAnimateScrollScope.getFirstVisibleItemIndex() >= i && (lazyLayoutAnimateScrollScope.getFirstVisibleItemIndex() != i || lazyLayoutAnimateScrollScope.getFirstVisibleItemScrollOffset() >= i2)) {
                return false;
            }
            return true;
        }
    }

    public static final java.lang.Object animateScrollToItem(androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope lazyLayoutAnimateScrollScope, int i, int i2, int i3, androidx.compose.ui.unit.Density density, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
        java.lang.Object objScroll = lazyLayoutAnimateScrollScope.scroll(new androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt.AnonymousClass2(i, density, lazyLayoutAnimateScrollScope, i2, i3, null), continuation);
        return objScroll == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objScroll : kotlin.Unit.INSTANCE;
    }
}
