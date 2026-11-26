package androidx.compose.foundation.gestures;

/* JADX INFO: compiled from: TapGestureDetector.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000L\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u001c\u0010\t\u001a\u00020\n*\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0087@¢\u0006\u0002\u0010\u000e\u001a&\u0010\t\u001a\u00020\n*\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\u0011\u001a\u001c\u0010\u0012\u001a\u0004\u0018\u00010\n*\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\nH\u0082@¢\u0006\u0002\u0010\u0014\u001a\u0012\u0010\u0015\u001a\u00020\u0005*\u00020\u000bH\u0082@¢\u0006\u0002\u0010\u0016\u001a[\u0010\u0017\u001a\u00020\u0005*\u00020\u00182/\b\u0002\u0010\u0019\u001a)\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0001¢\u0006\u0002\b\u00072\u0016\b\u0002\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001bH\u0080@¢\u0006\u0002\u0010\u001c\u001a\u008b\u0001\u0010\u001d\u001a\u00020\u0005*\u00020\u00182\u0016\b\u0002\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001b2\u0016\b\u0002\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001b2/\b\u0002\u0010\u0019\u001a)\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0001¢\u0006\u0002\b\u00072\u0016\b\u0002\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001bH\u0086@¢\u0006\u0002\u0010 \u001a\u0014\u0010!\u001a\u0004\u0018\u00010\n*\u00020\u000bH\u0087@¢\u0006\u0002\u0010\u0016\u001a\u001e\u0010!\u001a\u0004\u0018\u00010\n*\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\"\"7\u0010\u0000\u001a)\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0001¢\u0006\u0002\b\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\b¨\u0006#"}, d2 = {"NoPressGesture", "Lkotlin/Function3;", "Landroidx/compose/foundation/gestures/PressGestureScope;", "Landroidx/compose/ui/geometry/Offset;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "Lkotlin/jvm/functions/Function3;", "awaitFirstDown", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;", "requireUnconsumed", "", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pass", "Landroidx/compose/ui/input/pointer/PointerEventPass;", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;ZLandroidx/compose/ui/input/pointer/PointerEventPass;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitSecondDown", "firstUp", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;Landroidx/compose/ui/input/pointer/PointerInputChange;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "consumeUntilUp", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "detectTapAndPress", "Landroidx/compose/ui/input/pointer/PointerInputScope;", "onPress", "onTap", "Lkotlin/Function1;", "(Landroidx/compose/ui/input/pointer/PointerInputScope;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "detectTapGestures", "onDoubleTap", "onLongPress", "(Landroidx/compose/ui/input/pointer/PointerInputScope;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "waitForUpOrCancellation", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;Landroidx/compose/ui/input/pointer/PointerEventPass;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TapGestureDetectorKt {
    private static final kotlin.jvm.functions.Function3<androidx.compose.foundation.gestures.PressGestureScope, androidx.compose.ui.geometry.Offset, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> NoPressGesture = new androidx.compose.foundation.gestures.TapGestureDetectorKt$NoPressGesture$1(null);

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitFirstDown$2, reason: invalid class name */
    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt", f = "TapGestureDetector.kt", i = {0, 0, 0}, l = {279}, m = "awaitFirstDown", n = {"$this$awaitFirstDown", "pass", "requireUnconsumed"}, s = {"L$0", "L$1", "Z$0"})
    static final class AnonymousClass2 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
        java.lang.Object L$0;
        java.lang.Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ java.lang.Object result;

        AnonymousClass2(kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.TapGestureDetectorKt.AnonymousClass2> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return androidx.compose.foundation.gestures.TapGestureDetectorKt.awaitFirstDown(null, false, null, this);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$consumeUntilUp$1, reason: invalid class name */
    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt", f = "TapGestureDetector.kt", i = {0}, l = {195}, m = "consumeUntilUp", n = {"$this$consumeUntilUp"}, s = {"L$0"})
    static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
        java.lang.Object L$0;
        int label;
        /* synthetic */ java.lang.Object result;

        AnonymousClass1(kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.TapGestureDetectorKt.AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return androidx.compose.foundation.gestures.TapGestureDetectorKt.consumeUntilUp(null, this);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$waitForUpOrCancellation$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt", f = "TapGestureDetector.kt", i = {0, 0, 1, 1}, l = {305, 320}, m = "waitForUpOrCancellation", n = {"$this$waitForUpOrCancellation", "pass", "$this$waitForUpOrCancellation", "pass"}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class C02472 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
        java.lang.Object L$0;
        java.lang.Object L$1;
        int label;
        /* synthetic */ java.lang.Object result;

        C02472(kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.TapGestureDetectorKt.C02472> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return androidx.compose.foundation.gestures.TapGestureDetectorKt.waitForUpOrCancellation(null, null, this);
        }
    }

    public static /* synthetic */ java.lang.Object detectTapGestures$default(androidx.compose.ui.input.pointer.PointerInputScope pointerInputScope, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function1 function2, kotlin.jvm.functions.Function3 function3, kotlin.jvm.functions.Function1 function4, kotlin.coroutines.Continuation continuation, int i, java.lang.Object obj) {
        kotlin.jvm.functions.Function1 function5 = (i & 1) != 0 ? null : function1;
        kotlin.jvm.functions.Function1 function6 = (i & 2) != 0 ? null : function2;
        if ((i & 4) != 0) {
            function3 = NoPressGesture;
        }
        return detectTapGestures(pointerInputScope, function5, function6, function3, (i & 8) != 0 ? null : function4, continuation);
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2", f = "TapGestureDetector.kt", i = {}, l = {99}, m = "invokeSuspend", n = {}, s = {})
    static final class C02462 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> $onDoubleTap;
        final /* synthetic */ kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> $onLongPress;
        final /* synthetic */ kotlin.jvm.functions.Function3<androidx.compose.foundation.gestures.PressGestureScope, androidx.compose.ui.geometry.Offset, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> $onPress;
        final /* synthetic */ kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> $onTap;
        final /* synthetic */ androidx.compose.ui.input.pointer.PointerInputScope $this_detectTapGestures;
        private /* synthetic */ java.lang.Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C02462(androidx.compose.ui.input.pointer.PointerInputScope pointerInputScope, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.gestures.PressGestureScope, ? super androidx.compose.ui.geometry.Offset, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> function3, kotlin.jvm.functions.Function1<? super androidx.compose.ui.geometry.Offset, kotlin.Unit> function1, kotlin.jvm.functions.Function1<? super androidx.compose.ui.geometry.Offset, kotlin.Unit> function2, kotlin.jvm.functions.Function1<? super androidx.compose.ui.geometry.Offset, kotlin.Unit> function4, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462> continuation) {
            super(2, continuation);
            this.$this_detectTapGestures = pointerInputScope;
            this.$onPress = function3;
            this.$onLongPress = function1;
            this.$onDoubleTap = function2;
            this.$onTap = function4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
            androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462 c02462 = new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462(this.$this_detectTapGestures, this.$onPress, this.$onLongPress, this.$onDoubleTap, this.$onTap, continuation);
            c02462.L$0 = obj;
            return c02462;
        }

        @Override // kotlin.jvm.functions.Function2
        public final java.lang.Object invoke(kotlinx.coroutines.CoroutineScope coroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
            return ((androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462) create(coroutineScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                kotlin.ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.CoroutineScope coroutineScope = (kotlinx.coroutines.CoroutineScope) this.L$0;
                androidx.compose.foundation.gestures.PressGestureScopeImpl pressGestureScopeImpl = new androidx.compose.foundation.gestures.PressGestureScopeImpl(this.$this_detectTapGestures);
                this.label = 1;
                if (androidx.compose.foundation.gestures.ForEachGestureKt.awaitEachGesture(this.$this_detectTapGestures, new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1(coroutineScope, this.$onPress, this.$onLongPress, this.$onDoubleTap, this.$onTap, pressGestureScopeImpl, null), this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: TapGestureDetector.kt */
        @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1", f = "TapGestureDetector.kt", i = {0, 1, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4}, l = {100, 114, 129, 141, 156, 178}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "down", "upOrCancel", "longPressTimeout", "$this$awaitEachGesture", "upOrCancel", "longPressTimeout", "$this$awaitEachGesture", "upOrCancel", "longPressTimeout", "$this$awaitEachGesture", "upOrCancel", "secondDown"}, s = {"L$0", "L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "J$0", "L$0", "L$1", "J$0", "L$0", "L$1", "L$2"})
        static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.RestrictedSuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.AwaitPointerEventScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            final /* synthetic */ kotlinx.coroutines.CoroutineScope $$this$coroutineScope;
            final /* synthetic */ kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> $onDoubleTap;
            final /* synthetic */ kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> $onLongPress;
            final /* synthetic */ kotlin.jvm.functions.Function3<androidx.compose.foundation.gestures.PressGestureScope, androidx.compose.ui.geometry.Offset, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> $onPress;
            final /* synthetic */ kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> $onTap;
            final /* synthetic */ androidx.compose.foundation.gestures.PressGestureScopeImpl $pressScope;
            long J$0;
            private /* synthetic */ java.lang.Object L$0;
            java.lang.Object L$1;
            java.lang.Object L$2;
            java.lang.Object L$3;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass1(kotlinx.coroutines.CoroutineScope coroutineScope, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.gestures.PressGestureScope, ? super androidx.compose.ui.geometry.Offset, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> function3, kotlin.jvm.functions.Function1<? super androidx.compose.ui.geometry.Offset, kotlin.Unit> function1, kotlin.jvm.functions.Function1<? super androidx.compose.ui.geometry.Offset, kotlin.Unit> function2, kotlin.jvm.functions.Function1<? super androidx.compose.ui.geometry.Offset, kotlin.Unit> function4, androidx.compose.foundation.gestures.PressGestureScopeImpl pressGestureScopeImpl, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1> continuation) {
                super(2, continuation);
                this.$$this$coroutineScope = coroutineScope;
                this.$onPress = function3;
                this.$onLongPress = function1;
                this.$onDoubleTap = function2;
                this.$onTap = function4;
                this.$pressScope = pressGestureScopeImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
                androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1 anonymousClass1 = new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1(this.$$this$coroutineScope, this.$onPress, this.$onLongPress, this.$onDoubleTap, this.$onTap, this.$pressScope, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final java.lang.Object invoke(androidx.compose.ui.input.pointer.AwaitPointerEventScope awaitPointerEventScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
                return ((androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1) create(awaitPointerEventScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:23:0x00b3  */
            /* JADX WARN: Code duplicated, block: B:26:0x00cc  */
            /* JADX WARN: Code duplicated, block: B:27:0x00d5  */
            /* JADX WARN: Code duplicated, block: B:31:0x00fc A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:32:0x00fd  */
            /* JADX WARN: Code duplicated, block: B:35:0x0106 A[Catch: PointerEventTimeoutCancellationException -> 0x0135, TryCatch #2 {PointerEventTimeoutCancellationException -> 0x0135, blocks: (B:33:0x0100, B:35:0x0106, B:36:0x011a), top: B:88:0x0100 }] */
            /* JADX WARN: Code duplicated, block: B:36:0x011a A[Catch: PointerEventTimeoutCancellationException -> 0x0135, TRY_LEAVE, TryCatch #2 {PointerEventTimeoutCancellationException -> 0x0135, blocks: (B:33:0x0100, B:35:0x0106, B:36:0x011a), top: B:88:0x0100 }] */
            /* JADX WARN: Code duplicated, block: B:41:0x013c  */
            /* JADX WARN: Code duplicated, block: B:44:0x015d A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:48:0x0176  */
            /* JADX WARN: Code duplicated, block: B:50:0x017a  */
            /* JADX WARN: Code duplicated, block: B:52:0x017e  */
            /* JADX WARN: Code duplicated, block: B:53:0x018f  */
            /* JADX WARN: Code duplicated, block: B:55:0x01a9 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:56:0x01aa  */
            /* JADX WARN: Code duplicated, block: B:59:0x01b0  */
            /* JADX WARN: Code duplicated, block: B:61:0x01b4  */
            /* JADX WARN: Code duplicated, block: B:62:0x01c5  */
            /* JADX WARN: Code duplicated, block: B:64:0x01df  */
            /* JADX WARN: Code duplicated, block: B:67:0x021d A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:71:0x0224  */
            /* JADX WARN: Code duplicated, block: B:74:0x0237  */
            /* JADX WARN: Code duplicated, block: B:77:0x0254 A[RETURN] */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object obj) {
                androidx.compose.ui.input.pointer.AwaitPointerEventScope awaitPointerEventScope;
                java.lang.Object objAwaitFirstDown$default;
                androidx.compose.ui.input.pointer.AwaitPointerEventScope awaitPointerEventScope2;
                androidx.compose.ui.input.pointer.PointerInputChange pointerInputChange;
                long longPressTimeoutMillis;
                kotlin.jvm.internal.Ref.ObjectRef objectRef;
                java.lang.Object objWithTimeout;
                androidx.compose.ui.input.pointer.AwaitPointerEventScope awaitPointerEventScope3;
                androidx.compose.ui.input.pointer.PointerInputChange pointerInputChange2;
                kotlin.jvm.internal.Ref.ObjectRef objectRef2;
                androidx.compose.ui.input.pointer.AwaitPointerEventScope awaitPointerEventScope4;
                kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> function1;
                T t;
                java.lang.Object objAwaitSecondDown;
                kotlin.jvm.internal.Ref.ObjectRef objectRef3;
                androidx.compose.ui.input.pointer.AwaitPointerEventScope awaitPointerEventScope5;
                kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> function2;
                androidx.compose.ui.input.pointer.PointerInputChange pointerInputChange3;
                kotlin.jvm.internal.Ref.ObjectRef objectRef4;
                androidx.compose.ui.input.pointer.AwaitPointerEventScope awaitPointerEventScope6;
                kotlin.jvm.internal.Ref.ObjectRef objectRef5;
                kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> function3;
                kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> function4;
                kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> function5;
                java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        kotlin.ResultKt.throwOnFailure(obj);
                        awaitPointerEventScope = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) this.L$0;
                        this.L$0 = awaitPointerEventScope;
                        this.label = 1;
                        objAwaitFirstDown$default = androidx.compose.foundation.gestures.TapGestureDetectorKt.awaitFirstDown$default(awaitPointerEventScope, false, null, this, 3, null);
                        if (objAwaitFirstDown$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        awaitPointerEventScope2 = awaitPointerEventScope;
                        pointerInputChange = (androidx.compose.ui.input.pointer.PointerInputChange) objAwaitFirstDown$default;
                        pointerInputChange.consume();
                        kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(this.$$this$coroutineScope, null, null, new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.C00251(this.$pressScope, null), 3, null);
                        if (this.$onPress != androidx.compose.foundation.gestures.TapGestureDetectorKt.NoPressGesture) {
                            kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(this.$$this$coroutineScope, null, null, new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.C00262(this.$onPress, this.$pressScope, pointerInputChange, null), 3, null);
                        }
                        if (this.$onLongPress != null) {
                            longPressTimeoutMillis = awaitPointerEventScope2.getViewConfiguration().getLongPressTimeoutMillis();
                        } else {
                            longPressTimeoutMillis = kotlin.time.DurationKt.MAX_MILLIS;
                        }
                        objectRef = new kotlin.jvm.internal.Ref.ObjectRef();
                        try {
                            this.L$0 = awaitPointerEventScope2;
                            this.L$1 = pointerInputChange;
                            this.L$2 = objectRef;
                            this.L$3 = objectRef;
                            this.J$0 = longPressTimeoutMillis;
                            this.label = 2;
                            objWithTimeout = awaitPointerEventScope2.withTimeout(longPressTimeoutMillis, new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass3(null), this);
                            if (objWithTimeout == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            awaitPointerEventScope3 = awaitPointerEventScope2;
                            pointerInputChange2 = pointerInputChange;
                            objectRef2 = objectRef;
                            t = objWithTimeout;
                            try {
                                objectRef.element = t;
                                if (objectRef2.element == 0) {
                                    kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(this.$$this$coroutineScope, null, null, new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass4(this.$pressScope, null), 3, null);
                                } else {
                                    ((androidx.compose.ui.input.pointer.PointerInputChange) objectRef2.element).consume();
                                    kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(this.$$this$coroutineScope, null, null, new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass5(this.$pressScope, null), 3, null);
                                }
                                break;
                            } catch (androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException unused) {
                                objectRef = objectRef2;
                                pointerInputChange = pointerInputChange2;
                                awaitPointerEventScope4 = awaitPointerEventScope3;
                                function1 = this.$onLongPress;
                                if (function1 != null) {
                                    function1.invoke(androidx.compose.ui.geometry.Offset.m3222boximpl(pointerInputChange.getPosition()));
                                }
                                this.L$0 = awaitPointerEventScope4;
                                this.L$1 = objectRef;
                                this.L$2 = null;
                                this.L$3 = null;
                                this.J$0 = longPressTimeoutMillis;
                                this.label = 3;
                                if (androidx.compose.foundation.gestures.TapGestureDetectorKt.consumeUntilUp(awaitPointerEventScope4, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(this.$$this$coroutineScope, null, null, new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass6(this.$pressScope, null), 3, null);
                                objectRef2 = objectRef;
                                awaitPointerEventScope3 = awaitPointerEventScope4;
                            }
                            if (objectRef2.element != 0) {
                                if (this.$onDoubleTap == null) {
                                    function2 = this.$onTap;
                                    if (function2 != null) {
                                        function2.invoke(androidx.compose.ui.geometry.Offset.m3222boximpl(((androidx.compose.ui.input.pointer.PointerInputChange) objectRef2.element).getPosition()));
                                    }
                                } else {
                                    this.L$0 = awaitPointerEventScope3;
                                    this.L$1 = objectRef2;
                                    this.L$2 = null;
                                    this.L$3 = null;
                                    this.J$0 = longPressTimeoutMillis;
                                    this.label = 4;
                                    objAwaitSecondDown = androidx.compose.foundation.gestures.TapGestureDetectorKt.awaitSecondDown(awaitPointerEventScope3, (androidx.compose.ui.input.pointer.PointerInputChange) objectRef2.element, this);
                                    if (objAwaitSecondDown == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    objectRef3 = objectRef2;
                                    awaitPointerEventScope5 = awaitPointerEventScope3;
                                    pointerInputChange3 = (androidx.compose.ui.input.pointer.PointerInputChange) objAwaitSecondDown;
                                    if (pointerInputChange3 == null) {
                                        function3 = this.$onTap;
                                        if (function3 != null) {
                                            function3.invoke(androidx.compose.ui.geometry.Offset.m3222boximpl(((androidx.compose.ui.input.pointer.PointerInputChange) objectRef3.element).getPosition()));
                                        }
                                    } else {
                                        kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(this.$$this$coroutineScope, null, null, new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass7(this.$pressScope, null), 3, null);
                                        if (this.$onPress != androidx.compose.foundation.gestures.TapGestureDetectorKt.NoPressGesture) {
                                            kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(this.$$this$coroutineScope, null, null, new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass8(this.$onPress, this.$pressScope, pointerInputChange3, null), 3, null);
                                        }
                                        try {
                                            objectRef5 = objectRef3;
                                            this.L$0 = awaitPointerEventScope5;
                                            this.L$1 = objectRef3;
                                            this.L$2 = pointerInputChange3;
                                            this.label = 5;
                                            if (awaitPointerEventScope5.withTimeout(longPressTimeoutMillis, new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass9(this.$$this$coroutineScope, this.$onDoubleTap, this.$onTap, objectRef5, this.$pressScope, null), this) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                        } catch (androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException unused2) {
                                            objectRef4 = objectRef3;
                                            awaitPointerEventScope6 = awaitPointerEventScope5;
                                            function4 = this.$onTap;
                                            if (function4 != null) {
                                                function4.invoke(androidx.compose.ui.geometry.Offset.m3222boximpl(((androidx.compose.ui.input.pointer.PointerInputChange) objectRef4.element).getPosition()));
                                            }
                                            function5 = this.$onLongPress;
                                            if (function5 != null) {
                                                function5.invoke(androidx.compose.ui.geometry.Offset.m3222boximpl(pointerInputChange3.getPosition()));
                                            }
                                            this.L$0 = null;
                                            this.L$1 = null;
                                            this.L$2 = null;
                                            this.label = 6;
                                            if (androidx.compose.foundation.gestures.TapGestureDetectorKt.consumeUntilUp(awaitPointerEventScope6, this) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(this.$$this$coroutineScope, null, null, new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass10(this.$pressScope, null), 3, null);
                                        }
                                    }
                                }
                            }
                            return kotlin.Unit.INSTANCE;
                        } catch (androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException unused3) {
                            awaitPointerEventScope4 = awaitPointerEventScope2;
                            function1 = this.$onLongPress;
                            if (function1 != null) {
                                function1.invoke(androidx.compose.ui.geometry.Offset.m3222boximpl(pointerInputChange.getPosition()));
                            }
                            this.L$0 = awaitPointerEventScope4;
                            this.L$1 = objectRef;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.J$0 = longPressTimeoutMillis;
                            this.label = 3;
                            if (androidx.compose.foundation.gestures.TapGestureDetectorKt.consumeUntilUp(awaitPointerEventScope4, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(this.$$this$coroutineScope, null, null, new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass6(this.$pressScope, null), 3, null);
                            objectRef2 = objectRef;
                            awaitPointerEventScope3 = awaitPointerEventScope4;
                            if (objectRef2.element != 0) {
                                if (this.$onDoubleTap == null) {
                                    function2 = this.$onTap;
                                    if (function2 != null) {
                                        function2.invoke(androidx.compose.ui.geometry.Offset.m3222boximpl(((androidx.compose.ui.input.pointer.PointerInputChange) objectRef2.element).getPosition()));
                                    }
                                } else {
                                    this.L$0 = awaitPointerEventScope3;
                                    this.L$1 = objectRef2;
                                    this.L$2 = null;
                                    this.L$3 = null;
                                    this.J$0 = longPressTimeoutMillis;
                                    this.label = 4;
                                    objAwaitSecondDown = androidx.compose.foundation.gestures.TapGestureDetectorKt.awaitSecondDown(awaitPointerEventScope3, (androidx.compose.ui.input.pointer.PointerInputChange) objectRef2.element, this);
                                    if (objAwaitSecondDown == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    objectRef3 = objectRef2;
                                    awaitPointerEventScope5 = awaitPointerEventScope3;
                                    pointerInputChange3 = (androidx.compose.ui.input.pointer.PointerInputChange) objAwaitSecondDown;
                                    if (pointerInputChange3 == null) {
                                        function3 = this.$onTap;
                                        if (function3 != null) {
                                            function3.invoke(androidx.compose.ui.geometry.Offset.m3222boximpl(((androidx.compose.ui.input.pointer.PointerInputChange) objectRef3.element).getPosition()));
                                        }
                                    } else {
                                        kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(this.$$this$coroutineScope, null, null, new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass7(this.$pressScope, null), 3, null);
                                        if (this.$onPress != androidx.compose.foundation.gestures.TapGestureDetectorKt.NoPressGesture) {
                                            kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(this.$$this$coroutineScope, null, null, new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass8(this.$onPress, this.$pressScope, pointerInputChange3, null), 3, null);
                                        }
                                        objectRef5 = objectRef3;
                                        this.L$0 = awaitPointerEventScope5;
                                        this.L$1 = objectRef3;
                                        this.L$2 = pointerInputChange3;
                                        this.label = 5;
                                        if (awaitPointerEventScope5.withTimeout(longPressTimeoutMillis, new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass9(this.$$this$coroutineScope, this.$onDoubleTap, this.$onTap, objectRef5, this.$pressScope, null), this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                    }
                                }
                            }
                            return kotlin.Unit.INSTANCE;
                        }
                    case 1:
                        awaitPointerEventScope = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) this.L$0;
                        kotlin.ResultKt.throwOnFailure(obj);
                        objAwaitFirstDown$default = obj;
                        awaitPointerEventScope2 = awaitPointerEventScope;
                        pointerInputChange = (androidx.compose.ui.input.pointer.PointerInputChange) objAwaitFirstDown$default;
                        pointerInputChange.consume();
                        kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(this.$$this$coroutineScope, null, null, new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.C00251(this.$pressScope, null), 3, null);
                        if (this.$onPress != androidx.compose.foundation.gestures.TapGestureDetectorKt.NoPressGesture) {
                            kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(this.$$this$coroutineScope, null, null, new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.C00262(this.$onPress, this.$pressScope, pointerInputChange, null), 3, null);
                        }
                        if (this.$onLongPress != null) {
                            longPressTimeoutMillis = awaitPointerEventScope2.getViewConfiguration().getLongPressTimeoutMillis();
                        } else {
                            longPressTimeoutMillis = kotlin.time.DurationKt.MAX_MILLIS;
                        }
                        objectRef = new kotlin.jvm.internal.Ref.ObjectRef();
                        this.L$0 = awaitPointerEventScope2;
                        this.L$1 = pointerInputChange;
                        this.L$2 = objectRef;
                        this.L$3 = objectRef;
                        this.J$0 = longPressTimeoutMillis;
                        this.label = 2;
                        objWithTimeout = awaitPointerEventScope2.withTimeout(longPressTimeoutMillis, new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass3(null), this);
                        if (objWithTimeout == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        awaitPointerEventScope3 = awaitPointerEventScope2;
                        pointerInputChange2 = pointerInputChange;
                        objectRef2 = objectRef;
                        t = objWithTimeout;
                        objectRef.element = t;
                        if (objectRef2.element == 0) {
                            kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(this.$$this$coroutineScope, null, null, new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass4(this.$pressScope, null), 3, null);
                        } else {
                            ((androidx.compose.ui.input.pointer.PointerInputChange) objectRef2.element).consume();
                            kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(this.$$this$coroutineScope, null, null, new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass5(this.$pressScope, null), 3, null);
                        }
                        if (objectRef2.element != 0) {
                            if (this.$onDoubleTap == null) {
                                function2 = this.$onTap;
                                if (function2 != null) {
                                    function2.invoke(androidx.compose.ui.geometry.Offset.m3222boximpl(((androidx.compose.ui.input.pointer.PointerInputChange) objectRef2.element).getPosition()));
                                }
                            } else {
                                this.L$0 = awaitPointerEventScope3;
                                this.L$1 = objectRef2;
                                this.L$2 = null;
                                this.L$3 = null;
                                this.J$0 = longPressTimeoutMillis;
                                this.label = 4;
                                objAwaitSecondDown = androidx.compose.foundation.gestures.TapGestureDetectorKt.awaitSecondDown(awaitPointerEventScope3, (androidx.compose.ui.input.pointer.PointerInputChange) objectRef2.element, this);
                                if (objAwaitSecondDown == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                objectRef3 = objectRef2;
                                awaitPointerEventScope5 = awaitPointerEventScope3;
                                pointerInputChange3 = (androidx.compose.ui.input.pointer.PointerInputChange) objAwaitSecondDown;
                                if (pointerInputChange3 == null) {
                                    function3 = this.$onTap;
                                    if (function3 != null) {
                                        function3.invoke(androidx.compose.ui.geometry.Offset.m3222boximpl(((androidx.compose.ui.input.pointer.PointerInputChange) objectRef3.element).getPosition()));
                                    }
                                } else {
                                    kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(this.$$this$coroutineScope, null, null, new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass7(this.$pressScope, null), 3, null);
                                    if (this.$onPress != androidx.compose.foundation.gestures.TapGestureDetectorKt.NoPressGesture) {
                                        kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(this.$$this$coroutineScope, null, null, new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass8(this.$onPress, this.$pressScope, pointerInputChange3, null), 3, null);
                                    }
                                    objectRef5 = objectRef3;
                                    this.L$0 = awaitPointerEventScope5;
                                    this.L$1 = objectRef3;
                                    this.L$2 = pointerInputChange3;
                                    this.label = 5;
                                    if (awaitPointerEventScope5.withTimeout(longPressTimeoutMillis, new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass9(this.$$this$coroutineScope, this.$onDoubleTap, this.$onTap, objectRef5, this.$pressScope, null), this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                }
                            }
                        }
                        return kotlin.Unit.INSTANCE;
                    case 2:
                        longPressTimeoutMillis = this.J$0;
                        objectRef = (kotlin.jvm.internal.Ref.ObjectRef) this.L$3;
                        kotlin.jvm.internal.Ref.ObjectRef objectRef6 = (kotlin.jvm.internal.Ref.ObjectRef) this.L$2;
                        pointerInputChange = (androidx.compose.ui.input.pointer.PointerInputChange) this.L$1;
                        awaitPointerEventScope2 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) this.L$0;
                        try {
                            kotlin.ResultKt.throwOnFailure(obj);
                            awaitPointerEventScope3 = awaitPointerEventScope2;
                            pointerInputChange2 = pointerInputChange;
                            objectRef2 = objectRef6;
                            t = obj;
                            objectRef.element = t;
                            if (objectRef2.element == 0) {
                                kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(this.$$this$coroutineScope, null, null, new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass4(this.$pressScope, null), 3, null);
                            } else {
                                ((androidx.compose.ui.input.pointer.PointerInputChange) objectRef2.element).consume();
                                kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(this.$$this$coroutineScope, null, null, new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass5(this.$pressScope, null), 3, null);
                            }
                            break;
                        } catch (androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException unused4) {
                            objectRef = objectRef6;
                            awaitPointerEventScope4 = awaitPointerEventScope2;
                            function1 = this.$onLongPress;
                            if (function1 != null) {
                                function1.invoke(androidx.compose.ui.geometry.Offset.m3222boximpl(pointerInputChange.getPosition()));
                            }
                            this.L$0 = awaitPointerEventScope4;
                            this.L$1 = objectRef;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.J$0 = longPressTimeoutMillis;
                            this.label = 3;
                            if (androidx.compose.foundation.gestures.TapGestureDetectorKt.consumeUntilUp(awaitPointerEventScope4, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(this.$$this$coroutineScope, null, null, new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass6(this.$pressScope, null), 3, null);
                            objectRef2 = objectRef;
                            awaitPointerEventScope3 = awaitPointerEventScope4;
                            if (objectRef2.element != 0) {
                                if (this.$onDoubleTap == null) {
                                    function2 = this.$onTap;
                                    if (function2 != null) {
                                        function2.invoke(androidx.compose.ui.geometry.Offset.m3222boximpl(((androidx.compose.ui.input.pointer.PointerInputChange) objectRef2.element).getPosition()));
                                    }
                                } else {
                                    this.L$0 = awaitPointerEventScope3;
                                    this.L$1 = objectRef2;
                                    this.L$2 = null;
                                    this.L$3 = null;
                                    this.J$0 = longPressTimeoutMillis;
                                    this.label = 4;
                                    objAwaitSecondDown = androidx.compose.foundation.gestures.TapGestureDetectorKt.awaitSecondDown(awaitPointerEventScope3, (androidx.compose.ui.input.pointer.PointerInputChange) objectRef2.element, this);
                                    if (objAwaitSecondDown == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    objectRef3 = objectRef2;
                                    awaitPointerEventScope5 = awaitPointerEventScope3;
                                    pointerInputChange3 = (androidx.compose.ui.input.pointer.PointerInputChange) objAwaitSecondDown;
                                    if (pointerInputChange3 == null) {
                                        function3 = this.$onTap;
                                        if (function3 != null) {
                                            function3.invoke(androidx.compose.ui.geometry.Offset.m3222boximpl(((androidx.compose.ui.input.pointer.PointerInputChange) objectRef3.element).getPosition()));
                                        }
                                    } else {
                                        kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(this.$$this$coroutineScope, null, null, new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass7(this.$pressScope, null), 3, null);
                                        if (this.$onPress != androidx.compose.foundation.gestures.TapGestureDetectorKt.NoPressGesture) {
                                            kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(this.$$this$coroutineScope, null, null, new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass8(this.$onPress, this.$pressScope, pointerInputChange3, null), 3, null);
                                        }
                                        objectRef5 = objectRef3;
                                        this.L$0 = awaitPointerEventScope5;
                                        this.L$1 = objectRef3;
                                        this.L$2 = pointerInputChange3;
                                        this.label = 5;
                                        if (awaitPointerEventScope5.withTimeout(longPressTimeoutMillis, new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass9(this.$$this$coroutineScope, this.$onDoubleTap, this.$onTap, objectRef5, this.$pressScope, null), this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                    }
                                }
                            }
                            return kotlin.Unit.INSTANCE;
                        }
                        if (objectRef2.element != 0) {
                            if (this.$onDoubleTap == null) {
                                function2 = this.$onTap;
                                if (function2 != null) {
                                    function2.invoke(androidx.compose.ui.geometry.Offset.m3222boximpl(((androidx.compose.ui.input.pointer.PointerInputChange) objectRef2.element).getPosition()));
                                }
                            } else {
                                this.L$0 = awaitPointerEventScope3;
                                this.L$1 = objectRef2;
                                this.L$2 = null;
                                this.L$3 = null;
                                this.J$0 = longPressTimeoutMillis;
                                this.label = 4;
                                objAwaitSecondDown = androidx.compose.foundation.gestures.TapGestureDetectorKt.awaitSecondDown(awaitPointerEventScope3, (androidx.compose.ui.input.pointer.PointerInputChange) objectRef2.element, this);
                                if (objAwaitSecondDown == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                objectRef3 = objectRef2;
                                awaitPointerEventScope5 = awaitPointerEventScope3;
                                pointerInputChange3 = (androidx.compose.ui.input.pointer.PointerInputChange) objAwaitSecondDown;
                                if (pointerInputChange3 == null) {
                                    function3 = this.$onTap;
                                    if (function3 != null) {
                                        function3.invoke(androidx.compose.ui.geometry.Offset.m3222boximpl(((androidx.compose.ui.input.pointer.PointerInputChange) objectRef3.element).getPosition()));
                                    }
                                } else {
                                    kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(this.$$this$coroutineScope, null, null, new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass7(this.$pressScope, null), 3, null);
                                    if (this.$onPress != androidx.compose.foundation.gestures.TapGestureDetectorKt.NoPressGesture) {
                                        kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(this.$$this$coroutineScope, null, null, new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass8(this.$onPress, this.$pressScope, pointerInputChange3, null), 3, null);
                                    }
                                    objectRef5 = objectRef3;
                                    this.L$0 = awaitPointerEventScope5;
                                    this.L$1 = objectRef3;
                                    this.L$2 = pointerInputChange3;
                                    this.label = 5;
                                    if (awaitPointerEventScope5.withTimeout(longPressTimeoutMillis, new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass9(this.$$this$coroutineScope, this.$onDoubleTap, this.$onTap, objectRef5, this.$pressScope, null), this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                }
                            }
                        }
                        return kotlin.Unit.INSTANCE;
                    case 3:
                        longPressTimeoutMillis = this.J$0;
                        objectRef = (kotlin.jvm.internal.Ref.ObjectRef) this.L$1;
                        awaitPointerEventScope4 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) this.L$0;
                        kotlin.ResultKt.throwOnFailure(obj);
                        kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(this.$$this$coroutineScope, null, null, new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass6(this.$pressScope, null), 3, null);
                        objectRef2 = objectRef;
                        awaitPointerEventScope3 = awaitPointerEventScope4;
                        if (objectRef2.element != 0) {
                            if (this.$onDoubleTap == null) {
                                function2 = this.$onTap;
                                if (function2 != null) {
                                    function2.invoke(androidx.compose.ui.geometry.Offset.m3222boximpl(((androidx.compose.ui.input.pointer.PointerInputChange) objectRef2.element).getPosition()));
                                }
                            } else {
                                this.L$0 = awaitPointerEventScope3;
                                this.L$1 = objectRef2;
                                this.L$2 = null;
                                this.L$3 = null;
                                this.J$0 = longPressTimeoutMillis;
                                this.label = 4;
                                objAwaitSecondDown = androidx.compose.foundation.gestures.TapGestureDetectorKt.awaitSecondDown(awaitPointerEventScope3, (androidx.compose.ui.input.pointer.PointerInputChange) objectRef2.element, this);
                                if (objAwaitSecondDown == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                objectRef3 = objectRef2;
                                awaitPointerEventScope5 = awaitPointerEventScope3;
                                pointerInputChange3 = (androidx.compose.ui.input.pointer.PointerInputChange) objAwaitSecondDown;
                                if (pointerInputChange3 == null) {
                                    function3 = this.$onTap;
                                    if (function3 != null) {
                                        function3.invoke(androidx.compose.ui.geometry.Offset.m3222boximpl(((androidx.compose.ui.input.pointer.PointerInputChange) objectRef3.element).getPosition()));
                                    }
                                } else {
                                    kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(this.$$this$coroutineScope, null, null, new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass7(this.$pressScope, null), 3, null);
                                    if (this.$onPress != androidx.compose.foundation.gestures.TapGestureDetectorKt.NoPressGesture) {
                                        kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(this.$$this$coroutineScope, null, null, new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass8(this.$onPress, this.$pressScope, pointerInputChange3, null), 3, null);
                                    }
                                    objectRef5 = objectRef3;
                                    this.L$0 = awaitPointerEventScope5;
                                    this.L$1 = objectRef3;
                                    this.L$2 = pointerInputChange3;
                                    this.label = 5;
                                    if (awaitPointerEventScope5.withTimeout(longPressTimeoutMillis, new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass9(this.$$this$coroutineScope, this.$onDoubleTap, this.$onTap, objectRef5, this.$pressScope, null), this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                }
                            }
                        }
                        return kotlin.Unit.INSTANCE;
                    case 4:
                        longPressTimeoutMillis = this.J$0;
                        kotlin.jvm.internal.Ref.ObjectRef objectRef7 = (kotlin.jvm.internal.Ref.ObjectRef) this.L$1;
                        androidx.compose.ui.input.pointer.AwaitPointerEventScope awaitPointerEventScope7 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) this.L$0;
                        kotlin.ResultKt.throwOnFailure(obj);
                        objectRef3 = objectRef7;
                        awaitPointerEventScope5 = awaitPointerEventScope7;
                        objAwaitSecondDown = obj;
                        pointerInputChange3 = (androidx.compose.ui.input.pointer.PointerInputChange) objAwaitSecondDown;
                        if (pointerInputChange3 == null) {
                            function3 = this.$onTap;
                            if (function3 != null) {
                                function3.invoke(androidx.compose.ui.geometry.Offset.m3222boximpl(((androidx.compose.ui.input.pointer.PointerInputChange) objectRef3.element).getPosition()));
                            }
                        } else {
                            kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(this.$$this$coroutineScope, null, null, new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass7(this.$pressScope, null), 3, null);
                            if (this.$onPress != androidx.compose.foundation.gestures.TapGestureDetectorKt.NoPressGesture) {
                                kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(this.$$this$coroutineScope, null, null, new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass8(this.$onPress, this.$pressScope, pointerInputChange3, null), 3, null);
                            }
                            objectRef5 = objectRef3;
                            this.L$0 = awaitPointerEventScope5;
                            this.L$1 = objectRef3;
                            this.L$2 = pointerInputChange3;
                            this.label = 5;
                            if (awaitPointerEventScope5.withTimeout(longPressTimeoutMillis, new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass9(this.$$this$coroutineScope, this.$onDoubleTap, this.$onTap, objectRef5, this.$pressScope, null), this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        return kotlin.Unit.INSTANCE;
                    case 5:
                        pointerInputChange3 = (androidx.compose.ui.input.pointer.PointerInputChange) this.L$2;
                        objectRef4 = (kotlin.jvm.internal.Ref.ObjectRef) this.L$1;
                        awaitPointerEventScope6 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) this.L$0;
                        try {
                            kotlin.ResultKt.throwOnFailure(obj);
                            break;
                        } catch (androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException unused5) {
                            function4 = this.$onTap;
                            if (function4 != null) {
                                function4.invoke(androidx.compose.ui.geometry.Offset.m3222boximpl(((androidx.compose.ui.input.pointer.PointerInputChange) objectRef4.element).getPosition()));
                            }
                            function5 = this.$onLongPress;
                            if (function5 != null) {
                                function5.invoke(androidx.compose.ui.geometry.Offset.m3222boximpl(pointerInputChange3.getPosition()));
                            }
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = 6;
                            if (androidx.compose.foundation.gestures.TapGestureDetectorKt.consumeUntilUp(awaitPointerEventScope6, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(this.$$this$coroutineScope, null, null, new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass10(this.$pressScope, null), 3, null);
                        }
                        return kotlin.Unit.INSTANCE;
                    case 6:
                        kotlin.ResultKt.throwOnFailure(obj);
                        kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(this.$$this$coroutineScope, null, null, new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass10(this.$pressScope, null), 3, null);
                        return kotlin.Unit.INSTANCE;
                    default:
                        throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: TapGestureDetector.kt */
            @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
            @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$1", f = "TapGestureDetector.kt", i = {}, l = {androidx.car.app.hardware.common.CarUnit.MILES_PER_HOUR}, m = "invokeSuspend", n = {}, s = {})
            static final class C00251 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
                final /* synthetic */ androidx.compose.foundation.gestures.PressGestureScopeImpl $pressScope;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C00251(androidx.compose.foundation.gestures.PressGestureScopeImpl pressGestureScopeImpl, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.C00251> continuation) {
                    super(2, continuation);
                    this.$pressScope = pressGestureScopeImpl;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
                    return new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.C00251(this.$pressScope, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final java.lang.Object invoke(kotlinx.coroutines.CoroutineScope coroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
                    return ((androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.C00251) create(coroutineScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final java.lang.Object invokeSuspend(java.lang.Object obj) {
                    java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        kotlin.ResultKt.throwOnFailure(obj);
                        this.label = 1;
                        if (this.$pressScope.reset(this) == coroutine_suspended) {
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

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$2, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: TapGestureDetector.kt */
            @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
            @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$2", f = "TapGestureDetector.kt", i = {}, l = {106}, m = "invokeSuspend", n = {}, s = {})
            static final class C00262 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
                final /* synthetic */ androidx.compose.ui.input.pointer.PointerInputChange $down;
                final /* synthetic */ kotlin.jvm.functions.Function3<androidx.compose.foundation.gestures.PressGestureScope, androidx.compose.ui.geometry.Offset, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> $onPress;
                final /* synthetic */ androidx.compose.foundation.gestures.PressGestureScopeImpl $pressScope;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C00262(kotlin.jvm.functions.Function3<? super androidx.compose.foundation.gestures.PressGestureScope, ? super androidx.compose.ui.geometry.Offset, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> function3, androidx.compose.foundation.gestures.PressGestureScopeImpl pressGestureScopeImpl, androidx.compose.ui.input.pointer.PointerInputChange pointerInputChange, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.C00262> continuation) {
                    super(2, continuation);
                    this.$onPress = function3;
                    this.$pressScope = pressGestureScopeImpl;
                    this.$down = pointerInputChange;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
                    return new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.C00262(this.$onPress, this.$pressScope, this.$down, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final java.lang.Object invoke(kotlinx.coroutines.CoroutineScope coroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
                    return ((androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.C00262) create(coroutineScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final java.lang.Object invokeSuspend(java.lang.Object obj) {
                    java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        kotlin.ResultKt.throwOnFailure(obj);
                        kotlin.jvm.functions.Function3<androidx.compose.foundation.gestures.PressGestureScope, androidx.compose.ui.geometry.Offset, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> function3 = this.$onPress;
                        androidx.compose.foundation.gestures.PressGestureScopeImpl pressGestureScopeImpl = this.$pressScope;
                        androidx.compose.ui.geometry.Offset offsetM3222boximpl = androidx.compose.ui.geometry.Offset.m3222boximpl(this.$down.getPosition());
                        this.label = 1;
                        if (function3.invoke(pressGestureScopeImpl, offsetM3222boximpl, this) == coroutine_suspended) {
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

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$3, reason: invalid class name */
            /* JADX INFO: compiled from: TapGestureDetector.kt */
            @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
            @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$3", f = "TapGestureDetector.kt", i = {}, l = {115}, m = "invokeSuspend", n = {}, s = {})
            static final class AnonymousClass3 extends kotlin.coroutines.jvm.internal.RestrictedSuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.AwaitPointerEventScope, kotlin.coroutines.Continuation<? super androidx.compose.ui.input.pointer.PointerInputChange>, java.lang.Object> {
                private /* synthetic */ java.lang.Object L$0;
                int label;

                AnonymousClass3(kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass3> continuation) {
                    super(2, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
                    androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass3 anonymousClass3 = new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass3(continuation);
                    anonymousClass3.L$0 = obj;
                    return anonymousClass3;
                }

                @Override // kotlin.jvm.functions.Function2
                public final java.lang.Object invoke(androidx.compose.ui.input.pointer.AwaitPointerEventScope awaitPointerEventScope, kotlin.coroutines.Continuation<? super androidx.compose.ui.input.pointer.PointerInputChange> continuation) {
                    return ((androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass3) create(awaitPointerEventScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final java.lang.Object invokeSuspend(java.lang.Object obj) {
                    java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        kotlin.ResultKt.throwOnFailure(obj);
                        this.label = 1;
                        obj = androidx.compose.foundation.gestures.TapGestureDetectorKt.waitForUpOrCancellation$default((androidx.compose.ui.input.pointer.AwaitPointerEventScope) this.L$0, null, this, 1, null);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        kotlin.ResultKt.throwOnFailure(obj);
                    }
                    return obj;
                }
            }

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$4, reason: invalid class name */
            /* JADX INFO: compiled from: TapGestureDetector.kt */
            @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
            @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$4", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class AnonymousClass4 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
                final /* synthetic */ androidx.compose.foundation.gestures.PressGestureScopeImpl $pressScope;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass4(androidx.compose.foundation.gestures.PressGestureScopeImpl pressGestureScopeImpl, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass4> continuation) {
                    super(2, continuation);
                    this.$pressScope = pressGestureScopeImpl;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
                    return new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass4(this.$pressScope, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final java.lang.Object invoke(kotlinx.coroutines.CoroutineScope coroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
                    return ((androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final java.lang.Object invokeSuspend(java.lang.Object obj) {
                    kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        kotlin.ResultKt.throwOnFailure(obj);
                        this.$pressScope.cancel();
                        return kotlin.Unit.INSTANCE;
                    }
                    throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$5, reason: invalid class name */
            /* JADX INFO: compiled from: TapGestureDetector.kt */
            @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
            @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$5", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class AnonymousClass5 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
                final /* synthetic */ androidx.compose.foundation.gestures.PressGestureScopeImpl $pressScope;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass5(androidx.compose.foundation.gestures.PressGestureScopeImpl pressGestureScopeImpl, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass5> continuation) {
                    super(2, continuation);
                    this.$pressScope = pressGestureScopeImpl;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
                    return new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass5(this.$pressScope, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final java.lang.Object invoke(kotlinx.coroutines.CoroutineScope coroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
                    return ((androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass5) create(coroutineScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final java.lang.Object invokeSuspend(java.lang.Object obj) {
                    kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        kotlin.ResultKt.throwOnFailure(obj);
                        this.$pressScope.release();
                        return kotlin.Unit.INSTANCE;
                    }
                    throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$6, reason: invalid class name */
            /* JADX INFO: compiled from: TapGestureDetector.kt */
            @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
            @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$6", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class AnonymousClass6 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
                final /* synthetic */ androidx.compose.foundation.gestures.PressGestureScopeImpl $pressScope;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass6(androidx.compose.foundation.gestures.PressGestureScopeImpl pressGestureScopeImpl, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass6> continuation) {
                    super(2, continuation);
                    this.$pressScope = pressGestureScopeImpl;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
                    return new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass6(this.$pressScope, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final java.lang.Object invoke(kotlinx.coroutines.CoroutineScope coroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
                    return ((androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass6) create(coroutineScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final java.lang.Object invokeSuspend(java.lang.Object obj) {
                    kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        kotlin.ResultKt.throwOnFailure(obj);
                        this.$pressScope.release();
                        return kotlin.Unit.INSTANCE;
                    }
                    throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$7, reason: invalid class name */
            /* JADX INFO: compiled from: TapGestureDetector.kt */
            @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
            @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$7", f = "TapGestureDetector.kt", i = {}, l = {148}, m = "invokeSuspend", n = {}, s = {})
            static final class AnonymousClass7 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
                final /* synthetic */ androidx.compose.foundation.gestures.PressGestureScopeImpl $pressScope;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass7(androidx.compose.foundation.gestures.PressGestureScopeImpl pressGestureScopeImpl, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass7> continuation) {
                    super(2, continuation);
                    this.$pressScope = pressGestureScopeImpl;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
                    return new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass7(this.$pressScope, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final java.lang.Object invoke(kotlinx.coroutines.CoroutineScope coroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
                    return ((androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass7) create(coroutineScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final java.lang.Object invokeSuspend(java.lang.Object obj) {
                    java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        kotlin.ResultKt.throwOnFailure(obj);
                        this.label = 1;
                        if (this.$pressScope.reset(this) == coroutine_suspended) {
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

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$8, reason: invalid class name */
            /* JADX INFO: compiled from: TapGestureDetector.kt */
            @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
            @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$8", f = "TapGestureDetector.kt", i = {}, l = {151}, m = "invokeSuspend", n = {}, s = {})
            static final class AnonymousClass8 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
                final /* synthetic */ kotlin.jvm.functions.Function3<androidx.compose.foundation.gestures.PressGestureScope, androidx.compose.ui.geometry.Offset, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> $onPress;
                final /* synthetic */ androidx.compose.foundation.gestures.PressGestureScopeImpl $pressScope;
                final /* synthetic */ androidx.compose.ui.input.pointer.PointerInputChange $secondDown;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                AnonymousClass8(kotlin.jvm.functions.Function3<? super androidx.compose.foundation.gestures.PressGestureScope, ? super androidx.compose.ui.geometry.Offset, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> function3, androidx.compose.foundation.gestures.PressGestureScopeImpl pressGestureScopeImpl, androidx.compose.ui.input.pointer.PointerInputChange pointerInputChange, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass8> continuation) {
                    super(2, continuation);
                    this.$onPress = function3;
                    this.$pressScope = pressGestureScopeImpl;
                    this.$secondDown = pointerInputChange;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
                    return new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass8(this.$onPress, this.$pressScope, this.$secondDown, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final java.lang.Object invoke(kotlinx.coroutines.CoroutineScope coroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
                    return ((androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass8) create(coroutineScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final java.lang.Object invokeSuspend(java.lang.Object obj) {
                    java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        kotlin.ResultKt.throwOnFailure(obj);
                        kotlin.jvm.functions.Function3<androidx.compose.foundation.gestures.PressGestureScope, androidx.compose.ui.geometry.Offset, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> function3 = this.$onPress;
                        androidx.compose.foundation.gestures.PressGestureScopeImpl pressGestureScopeImpl = this.$pressScope;
                        androidx.compose.ui.geometry.Offset offsetM3222boximpl = androidx.compose.ui.geometry.Offset.m3222boximpl(this.$secondDown.getPosition());
                        this.label = 1;
                        if (function3.invoke(pressGestureScopeImpl, offsetM3222boximpl, this) == coroutine_suspended) {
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

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$9, reason: invalid class name */
            /* JADX INFO: compiled from: TapGestureDetector.kt */
            @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
            @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$9", f = "TapGestureDetector.kt", i = {}, l = {157}, m = "invokeSuspend", n = {}, s = {})
            static final class AnonymousClass9 extends kotlin.coroutines.jvm.internal.RestrictedSuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.AwaitPointerEventScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
                final /* synthetic */ kotlinx.coroutines.CoroutineScope $$this$coroutineScope;
                final /* synthetic */ kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> $onDoubleTap;
                final /* synthetic */ kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> $onTap;
                final /* synthetic */ androidx.compose.foundation.gestures.PressGestureScopeImpl $pressScope;
                final /* synthetic */ kotlin.jvm.internal.Ref.ObjectRef<androidx.compose.ui.input.pointer.PointerInputChange> $upOrCancel;
                private /* synthetic */ java.lang.Object L$0;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                AnonymousClass9(kotlinx.coroutines.CoroutineScope coroutineScope, kotlin.jvm.functions.Function1<? super androidx.compose.ui.geometry.Offset, kotlin.Unit> function1, kotlin.jvm.functions.Function1<? super androidx.compose.ui.geometry.Offset, kotlin.Unit> function2, kotlin.jvm.internal.Ref.ObjectRef<androidx.compose.ui.input.pointer.PointerInputChange> objectRef, androidx.compose.foundation.gestures.PressGestureScopeImpl pressGestureScopeImpl, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass9> continuation) {
                    super(2, continuation);
                    this.$$this$coroutineScope = coroutineScope;
                    this.$onDoubleTap = function1;
                    this.$onTap = function2;
                    this.$upOrCancel = objectRef;
                    this.$pressScope = pressGestureScopeImpl;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
                    androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass9 anonymousClass9 = new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass9(this.$$this$coroutineScope, this.$onDoubleTap, this.$onTap, this.$upOrCancel, this.$pressScope, continuation);
                    anonymousClass9.L$0 = obj;
                    return anonymousClass9;
                }

                @Override // kotlin.jvm.functions.Function2
                public final java.lang.Object invoke(androidx.compose.ui.input.pointer.AwaitPointerEventScope awaitPointerEventScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
                    return ((androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass9) create(awaitPointerEventScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final java.lang.Object invokeSuspend(java.lang.Object obj) {
                    java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        kotlin.ResultKt.throwOnFailure(obj);
                        this.label = 1;
                        obj = androidx.compose.foundation.gestures.TapGestureDetectorKt.waitForUpOrCancellation$default((androidx.compose.ui.input.pointer.AwaitPointerEventScope) this.L$0, null, this, 1, null);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        kotlin.ResultKt.throwOnFailure(obj);
                    }
                    androidx.compose.ui.input.pointer.PointerInputChange pointerInputChange = (androidx.compose.ui.input.pointer.PointerInputChange) obj;
                    if (pointerInputChange == null) {
                        kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(this.$$this$coroutineScope, null, null, new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass9.C00282(this.$pressScope, null), 3, null);
                        kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> function1 = this.$onTap;
                        if (function1 == null) {
                            return null;
                        }
                        function1.invoke(androidx.compose.ui.geometry.Offset.m3222boximpl(this.$upOrCancel.element.getPosition()));
                        return kotlin.Unit.INSTANCE;
                    }
                    pointerInputChange.consume();
                    kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(this.$$this$coroutineScope, null, null, new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass9.C00271(this.$pressScope, null), 3, null);
                    this.$onDoubleTap.invoke(androidx.compose.ui.geometry.Offset.m3222boximpl(pointerInputChange.getPosition()));
                    return kotlin.Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$9$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: TapGestureDetector.kt */
                @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
                @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$9$1", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                static final class C00271 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
                    final /* synthetic */ androidx.compose.foundation.gestures.PressGestureScopeImpl $pressScope;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C00271(androidx.compose.foundation.gestures.PressGestureScopeImpl pressGestureScopeImpl, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass9.C00271> continuation) {
                        super(2, continuation);
                        this.$pressScope = pressGestureScopeImpl;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
                        return new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass9.C00271(this.$pressScope, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final java.lang.Object invoke(kotlinx.coroutines.CoroutineScope coroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
                        return ((androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass9.C00271) create(coroutineScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final java.lang.Object invokeSuspend(java.lang.Object obj) {
                        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label == 0) {
                            kotlin.ResultKt.throwOnFailure(obj);
                            this.$pressScope.release();
                            return kotlin.Unit.INSTANCE;
                        }
                        throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }

                /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$9$2, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: TapGestureDetector.kt */
                @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
                @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$9$2", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                static final class C00282 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
                    final /* synthetic */ androidx.compose.foundation.gestures.PressGestureScopeImpl $pressScope;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C00282(androidx.compose.foundation.gestures.PressGestureScopeImpl pressGestureScopeImpl, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass9.C00282> continuation) {
                        super(2, continuation);
                        this.$pressScope = pressGestureScopeImpl;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
                        return new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass9.C00282(this.$pressScope, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final java.lang.Object invoke(kotlinx.coroutines.CoroutineScope coroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
                        return ((androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass9.C00282) create(coroutineScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final java.lang.Object invokeSuspend(java.lang.Object obj) {
                        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label == 0) {
                            kotlin.ResultKt.throwOnFailure(obj);
                            this.$pressScope.cancel();
                            return kotlin.Unit.INSTANCE;
                        }
                        throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
            }

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$10, reason: invalid class name */
            /* JADX INFO: compiled from: TapGestureDetector.kt */
            @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
            @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$10", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class AnonymousClass10 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
                final /* synthetic */ androidx.compose.foundation.gestures.PressGestureScopeImpl $pressScope;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass10(androidx.compose.foundation.gestures.PressGestureScopeImpl pressGestureScopeImpl, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass10> continuation) {
                    super(2, continuation);
                    this.$pressScope = pressGestureScopeImpl;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
                    return new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass10(this.$pressScope, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final java.lang.Object invoke(kotlinx.coroutines.CoroutineScope coroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
                    return ((androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462.AnonymousClass1.AnonymousClass10) create(coroutineScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final java.lang.Object invokeSuspend(java.lang.Object obj) {
                    kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        kotlin.ResultKt.throwOnFailure(obj);
                        this.$pressScope.release();
                        return kotlin.Unit.INSTANCE;
                    }
                    throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
    }

    public static final java.lang.Object detectTapGestures(androidx.compose.ui.input.pointer.PointerInputScope pointerInputScope, kotlin.jvm.functions.Function1<? super androidx.compose.ui.geometry.Offset, kotlin.Unit> function1, kotlin.jvm.functions.Function1<? super androidx.compose.ui.geometry.Offset, kotlin.Unit> function2, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.gestures.PressGestureScope, ? super androidx.compose.ui.geometry.Offset, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> function3, kotlin.jvm.functions.Function1<? super androidx.compose.ui.geometry.Offset, kotlin.Unit> function4, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
        java.lang.Object objCoroutineScope = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02462(pointerInputScope, function3, function2, function1, function4, null), continuation);
        return objCoroutineScope == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0044 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0053 A[LOOP:0: B:19:0x0051->B:20:0x0053, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:23:0x0069  */
    /* JADX WARN: Code duplicated, block: B:26:0x0076 A[LOOP:1: B:22:0x0067->B:26:0x0076, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x0039 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0042 -> B:18:0x0045). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:23:0x0069
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object consumeUntilUp(androidx.compose.ui.input.pointer.AwaitPointerEventScope r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            boolean r0 = r9 instanceof androidx.compose.foundation.gestures.TapGestureDetectorKt.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r9
            androidx.compose.foundation.gestures.TapGestureDetectorKt$consumeUntilUp$1 r0 = (androidx.compose.foundation.gestures.TapGestureDetectorKt.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r9 = r0.label
            int r9 = r9 - r2
            r0.label = r9
            goto L19
        L14:
            androidx.compose.foundation.gestures.TapGestureDetectorKt$consumeUntilUp$1 r0 = new androidx.compose.foundation.gestures.TapGestureDetectorKt$consumeUntilUp$1
            r0.<init>(r9)
        L19:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r8 = r0.L$0
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r8 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L45
        L2e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L36:
            kotlin.ResultKt.throwOnFailure(r9)
        L39:
            r0.L$0 = r8
            r0.label = r3
            r9 = 0
            java.lang.Object r9 = androidx.compose.ui.input.pointer.AwaitPointerEventScope.awaitPointerEvent$default(r8, r9, r0, r3, r9)
            if (r9 != r1) goto L45
            return r1
        L45:
            androidx.compose.ui.input.pointer.PointerEvent r9 = (androidx.compose.ui.input.pointer.PointerEvent) r9
            java.util.List r2 = r9.getChanges()
            int r4 = r2.size()
            r5 = 0
            r6 = r5
        L51:
            if (r6 >= r4) goto L5f
            java.lang.Object r7 = r2.get(r6)
            androidx.compose.ui.input.pointer.PointerInputChange r7 = (androidx.compose.ui.input.pointer.PointerInputChange) r7
            r7.consume()
            int r6 = r6 + 1
            goto L51
        L5f:
            java.util.List r9 = r9.getChanges()
            int r2 = r9.size()
        L67:
            if (r5 >= r2) goto L79
            java.lang.Object r4 = r9.get(r5)
            androidx.compose.ui.input.pointer.PointerInputChange r4 = (androidx.compose.ui.input.pointer.PointerInputChange) r4
            boolean r4 = r4.getPressed()
            if (r4 == 0) goto L76
            goto L39
        L76:
            int r5 = r5 + 1
            goto L67
        L79:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.TapGestureDetectorKt.consumeUntilUp(androidx.compose.ui.input.pointer.AwaitPointerEventScope, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitSecondDown$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitSecondDown$2", f = "TapGestureDetector.kt", i = {0, 0}, l = {212}, m = "invokeSuspend", n = {"$this$withTimeoutOrNull", "minUptime"}, s = {"L$0", "J$0"})
    static final class C02442 extends kotlin.coroutines.jvm.internal.RestrictedSuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.AwaitPointerEventScope, kotlin.coroutines.Continuation<? super androidx.compose.ui.input.pointer.PointerInputChange>, java.lang.Object> {
        final /* synthetic */ androidx.compose.ui.input.pointer.PointerInputChange $firstUp;
        long J$0;
        private /* synthetic */ java.lang.Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02442(androidx.compose.ui.input.pointer.PointerInputChange pointerInputChange, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.TapGestureDetectorKt.C02442> continuation) {
            super(2, continuation);
            this.$firstUp = pointerInputChange;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
            androidx.compose.foundation.gestures.TapGestureDetectorKt.C02442 c02442 = new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02442(this.$firstUp, continuation);
            c02442.L$0 = obj;
            return c02442;
        }

        @Override // kotlin.jvm.functions.Function2
        public final java.lang.Object invoke(androidx.compose.ui.input.pointer.AwaitPointerEventScope awaitPointerEventScope, kotlin.coroutines.Continuation<? super androidx.compose.ui.input.pointer.PointerInputChange> continuation) {
            return ((androidx.compose.foundation.gestures.TapGestureDetectorKt.C02442) create(awaitPointerEventScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x004e A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:12:0x004f  */
        /* JADX WARN: Code duplicated, block: B:15:0x005e A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:16:0x005f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x004f -> B:13:0x0054). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r12.label
                r2 = 1
                if (r1 == 0) goto L21
                if (r1 != r2) goto L19
                long r3 = r12.J$0
                java.lang.Object r1 = r12.L$0
                androidx.compose.ui.input.pointer.AwaitPointerEventScope r1 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r1
                kotlin.ResultKt.throwOnFailure(r13)
                r9 = r3
                r3 = r1
                r1 = r0
                r0 = r12
                goto L54
            L19:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r0)
                throw r13
            L21:
                kotlin.ResultKt.throwOnFailure(r13)
                java.lang.Object r13 = r12.L$0
                androidx.compose.ui.input.pointer.AwaitPointerEventScope r13 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r13
                androidx.compose.ui.input.pointer.PointerInputChange r1 = r12.$firstUp
                long r3 = r1.getUptimeMillis()
                androidx.compose.ui.platform.ViewConfiguration r1 = r13.getViewConfiguration()
                long r5 = r1.getDoubleTapMinTimeMillis()
                long r3 = r3 + r5
                r1 = r13
                r9 = r3
                r13 = r12
            L3a:
                r4 = 0
                r5 = 0
                r6 = r13
                kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
                r7 = 3
                r8 = 0
                r13.L$0 = r1
                r13.J$0 = r9
                r13.label = r2
                r3 = r1
                java.lang.Object r3 = androidx.compose.foundation.gestures.TapGestureDetectorKt.awaitFirstDown$default(r3, r4, r5, r6, r7, r8)
                if (r3 != r0) goto L4f
                return r0
            L4f:
                r11 = r0
                r0 = r13
                r13 = r3
                r3 = r1
                r1 = r11
            L54:
                androidx.compose.ui.input.pointer.PointerInputChange r13 = (androidx.compose.ui.input.pointer.PointerInputChange) r13
                long r4 = r13.getUptimeMillis()
                int r4 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
                if (r4 < 0) goto L5f
                return r13
            L5f:
                r13 = r0
                r0 = r1
                r1 = r3
                goto L3a
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.TapGestureDetectorKt.C02442.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Object awaitSecondDown(androidx.compose.ui.input.pointer.AwaitPointerEventScope awaitPointerEventScope, androidx.compose.ui.input.pointer.PointerInputChange pointerInputChange, kotlin.coroutines.Continuation<? super androidx.compose.ui.input.pointer.PointerInputChange> continuation) {
        return awaitPointerEventScope.withTimeoutOrNull(awaitPointerEventScope.getViewConfiguration().getDoubleTapTimeoutMillis(), new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02442(pointerInputChange, null), continuation);
    }

    public static /* synthetic */ java.lang.Object detectTapAndPress$default(androidx.compose.ui.input.pointer.PointerInputScope pointerInputScope, kotlin.jvm.functions.Function3 function3, kotlin.jvm.functions.Function1 function1, kotlin.coroutines.Continuation continuation, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            function3 = NoPressGesture;
        }
        if ((i & 2) != 0) {
            function1 = null;
        }
        return detectTapAndPress(pointerInputScope, function3, function1, continuation);
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2", f = "TapGestureDetector.kt", i = {}, l = {232}, m = "invokeSuspend", n = {}, s = {})
    static final class C02452 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ kotlin.jvm.functions.Function3<androidx.compose.foundation.gestures.PressGestureScope, androidx.compose.ui.geometry.Offset, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> $onPress;
        final /* synthetic */ kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> $onTap;
        final /* synthetic */ androidx.compose.foundation.gestures.PressGestureScopeImpl $pressScope;
        final /* synthetic */ androidx.compose.ui.input.pointer.PointerInputScope $this_detectTapAndPress;
        private /* synthetic */ java.lang.Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C02452(androidx.compose.ui.input.pointer.PointerInputScope pointerInputScope, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.gestures.PressGestureScope, ? super androidx.compose.ui.geometry.Offset, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> function3, kotlin.jvm.functions.Function1<? super androidx.compose.ui.geometry.Offset, kotlin.Unit> function1, androidx.compose.foundation.gestures.PressGestureScopeImpl pressGestureScopeImpl, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.TapGestureDetectorKt.C02452> continuation) {
            super(2, continuation);
            this.$this_detectTapAndPress = pointerInputScope;
            this.$onPress = function3;
            this.$onTap = function1;
            this.$pressScope = pressGestureScopeImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
            androidx.compose.foundation.gestures.TapGestureDetectorKt.C02452 c02452 = new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02452(this.$this_detectTapAndPress, this.$onPress, this.$onTap, this.$pressScope, continuation);
            c02452.L$0 = obj;
            return c02452;
        }

        @Override // kotlin.jvm.functions.Function2
        public final java.lang.Object invoke(kotlinx.coroutines.CoroutineScope coroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
            return ((androidx.compose.foundation.gestures.TapGestureDetectorKt.C02452) create(coroutineScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: TapGestureDetector.kt */
        @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1", f = "TapGestureDetector.kt", i = {0}, l = {237, 245}, m = "invokeSuspend", n = {"$this$awaitEachGesture"}, s = {"L$0"})
        static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.RestrictedSuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.AwaitPointerEventScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            final /* synthetic */ kotlinx.coroutines.CoroutineScope $$this$coroutineScope;
            final /* synthetic */ kotlin.jvm.functions.Function3<androidx.compose.foundation.gestures.PressGestureScope, androidx.compose.ui.geometry.Offset, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> $onPress;
            final /* synthetic */ kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> $onTap;
            final /* synthetic */ androidx.compose.foundation.gestures.PressGestureScopeImpl $pressScope;
            private /* synthetic */ java.lang.Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass1(kotlinx.coroutines.CoroutineScope coroutineScope, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.gestures.PressGestureScope, ? super androidx.compose.ui.geometry.Offset, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> function3, kotlin.jvm.functions.Function1<? super androidx.compose.ui.geometry.Offset, kotlin.Unit> function1, androidx.compose.foundation.gestures.PressGestureScopeImpl pressGestureScopeImpl, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.TapGestureDetectorKt.C02452.AnonymousClass1> continuation) {
                super(2, continuation);
                this.$$this$coroutineScope = coroutineScope;
                this.$onPress = function3;
                this.$onTap = function1;
                this.$pressScope = pressGestureScopeImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
                androidx.compose.foundation.gestures.TapGestureDetectorKt.C02452.AnonymousClass1 anonymousClass1 = new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02452.AnonymousClass1(this.$$this$coroutineScope, this.$onPress, this.$onTap, this.$pressScope, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final java.lang.Object invoke(androidx.compose.ui.input.pointer.AwaitPointerEventScope awaitPointerEventScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
                return ((androidx.compose.foundation.gestures.TapGestureDetectorKt.C02452.AnonymousClass1) create(awaitPointerEventScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
            }

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: TapGestureDetector.kt */
            @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
            @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$1", f = "TapGestureDetector.kt", i = {}, l = {234}, m = "invokeSuspend", n = {}, s = {})
            static final class C00231 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
                final /* synthetic */ androidx.compose.foundation.gestures.PressGestureScopeImpl $pressScope;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C00231(androidx.compose.foundation.gestures.PressGestureScopeImpl pressGestureScopeImpl, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.TapGestureDetectorKt.C02452.AnonymousClass1.C00231> continuation) {
                    super(2, continuation);
                    this.$pressScope = pressGestureScopeImpl;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
                    return new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02452.AnonymousClass1.C00231(this.$pressScope, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final java.lang.Object invoke(kotlinx.coroutines.CoroutineScope coroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
                    return ((androidx.compose.foundation.gestures.TapGestureDetectorKt.C02452.AnonymousClass1.C00231) create(coroutineScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final java.lang.Object invokeSuspend(java.lang.Object obj) {
                    java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        kotlin.ResultKt.throwOnFailure(obj);
                        this.label = 1;
                        if (this.$pressScope.reset(this) == coroutine_suspended) {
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

            /* JADX WARN: Code duplicated, block: B:21:0x0086  */
            /* JADX WARN: Code duplicated, block: B:22:0x009a  */
            /* JADX WARN: Code duplicated, block: B:24:0x00b6  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object obj) {
                androidx.compose.ui.input.pointer.AwaitPointerEventScope awaitPointerEventScope;
                java.lang.Object objAwaitFirstDown$default;
                java.lang.Object objWaitForUpOrCancellation$default;
                androidx.compose.ui.input.pointer.PointerInputChange pointerInputChange;
                kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> function1;
                java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    kotlin.ResultKt.throwOnFailure(obj);
                    awaitPointerEventScope = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) this.L$0;
                    kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(this.$$this$coroutineScope, null, null, new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02452.AnonymousClass1.C00231(this.$pressScope, null), 3, null);
                    this.L$0 = awaitPointerEventScope;
                    this.label = 1;
                    objAwaitFirstDown$default = androidx.compose.foundation.gestures.TapGestureDetectorKt.awaitFirstDown$default(awaitPointerEventScope, false, null, this, 3, null);
                    if (objAwaitFirstDown$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i == 1) {
                        awaitPointerEventScope = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) this.L$0;
                        kotlin.ResultKt.throwOnFailure(obj);
                        objAwaitFirstDown$default = obj;
                    } else {
                        if (i != 2) {
                            throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        kotlin.ResultKt.throwOnFailure(obj);
                        objWaitForUpOrCancellation$default = obj;
                    }
                    pointerInputChange = (androidx.compose.ui.input.pointer.PointerInputChange) objWaitForUpOrCancellation$default;
                    if (pointerInputChange == null) {
                        kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(this.$$this$coroutineScope, null, null, new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02452.AnonymousClass1.AnonymousClass3(this.$pressScope, null), 3, null);
                    } else {
                        pointerInputChange.consume();
                        kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(this.$$this$coroutineScope, null, null, new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02452.AnonymousClass1.AnonymousClass4(this.$pressScope, null), 3, null);
                        function1 = this.$onTap;
                        if (function1 != null) {
                            function1.invoke(androidx.compose.ui.geometry.Offset.m3222boximpl(pointerInputChange.getPosition()));
                        }
                    }
                    return kotlin.Unit.INSTANCE;
                }
                androidx.compose.ui.input.pointer.PointerInputChange pointerInputChange2 = (androidx.compose.ui.input.pointer.PointerInputChange) objAwaitFirstDown$default;
                pointerInputChange2.consume();
                if (this.$onPress != androidx.compose.foundation.gestures.TapGestureDetectorKt.NoPressGesture) {
                    kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(this.$$this$coroutineScope, null, null, new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02452.AnonymousClass1.C00242(this.$onPress, this.$pressScope, pointerInputChange2, null), 3, null);
                }
                this.L$0 = null;
                this.label = 2;
                objWaitForUpOrCancellation$default = androidx.compose.foundation.gestures.TapGestureDetectorKt.waitForUpOrCancellation$default(awaitPointerEventScope, null, this, 1, null);
                if (objWaitForUpOrCancellation$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                pointerInputChange = (androidx.compose.ui.input.pointer.PointerInputChange) objWaitForUpOrCancellation$default;
                if (pointerInputChange == null) {
                    kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(this.$$this$coroutineScope, null, null, new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02452.AnonymousClass1.AnonymousClass3(this.$pressScope, null), 3, null);
                } else {
                    pointerInputChange.consume();
                    kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(this.$$this$coroutineScope, null, null, new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02452.AnonymousClass1.AnonymousClass4(this.$pressScope, null), 3, null);
                    function1 = this.$onTap;
                    if (function1 != null) {
                        function1.invoke(androidx.compose.ui.geometry.Offset.m3222boximpl(pointerInputChange.getPosition()));
                    }
                }
                return kotlin.Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$2, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: TapGestureDetector.kt */
            @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
            @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$2", f = "TapGestureDetector.kt", i = {}, l = {241}, m = "invokeSuspend", n = {}, s = {})
            static final class C00242 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
                final /* synthetic */ androidx.compose.ui.input.pointer.PointerInputChange $down;
                final /* synthetic */ kotlin.jvm.functions.Function3<androidx.compose.foundation.gestures.PressGestureScope, androidx.compose.ui.geometry.Offset, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> $onPress;
                final /* synthetic */ androidx.compose.foundation.gestures.PressGestureScopeImpl $pressScope;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C00242(kotlin.jvm.functions.Function3<? super androidx.compose.foundation.gestures.PressGestureScope, ? super androidx.compose.ui.geometry.Offset, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> function3, androidx.compose.foundation.gestures.PressGestureScopeImpl pressGestureScopeImpl, androidx.compose.ui.input.pointer.PointerInputChange pointerInputChange, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.TapGestureDetectorKt.C02452.AnonymousClass1.C00242> continuation) {
                    super(2, continuation);
                    this.$onPress = function3;
                    this.$pressScope = pressGestureScopeImpl;
                    this.$down = pointerInputChange;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
                    return new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02452.AnonymousClass1.C00242(this.$onPress, this.$pressScope, this.$down, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final java.lang.Object invoke(kotlinx.coroutines.CoroutineScope coroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
                    return ((androidx.compose.foundation.gestures.TapGestureDetectorKt.C02452.AnonymousClass1.C00242) create(coroutineScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final java.lang.Object invokeSuspend(java.lang.Object obj) {
                    java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        kotlin.ResultKt.throwOnFailure(obj);
                        kotlin.jvm.functions.Function3<androidx.compose.foundation.gestures.PressGestureScope, androidx.compose.ui.geometry.Offset, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> function3 = this.$onPress;
                        androidx.compose.foundation.gestures.PressGestureScopeImpl pressGestureScopeImpl = this.$pressScope;
                        androidx.compose.ui.geometry.Offset offsetM3222boximpl = androidx.compose.ui.geometry.Offset.m3222boximpl(this.$down.getPosition());
                        this.label = 1;
                        if (function3.invoke(pressGestureScopeImpl, offsetM3222boximpl, this) == coroutine_suspended) {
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

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$3, reason: invalid class name */
            /* JADX INFO: compiled from: TapGestureDetector.kt */
            @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
            @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$3", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class AnonymousClass3 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
                final /* synthetic */ androidx.compose.foundation.gestures.PressGestureScopeImpl $pressScope;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass3(androidx.compose.foundation.gestures.PressGestureScopeImpl pressGestureScopeImpl, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.TapGestureDetectorKt.C02452.AnonymousClass1.AnonymousClass3> continuation) {
                    super(2, continuation);
                    this.$pressScope = pressGestureScopeImpl;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
                    return new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02452.AnonymousClass1.AnonymousClass3(this.$pressScope, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final java.lang.Object invoke(kotlinx.coroutines.CoroutineScope coroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
                    return ((androidx.compose.foundation.gestures.TapGestureDetectorKt.C02452.AnonymousClass1.AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final java.lang.Object invokeSuspend(java.lang.Object obj) {
                    kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        kotlin.ResultKt.throwOnFailure(obj);
                        this.$pressScope.cancel();
                        return kotlin.Unit.INSTANCE;
                    }
                    throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$4, reason: invalid class name */
            /* JADX INFO: compiled from: TapGestureDetector.kt */
            @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
            @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$4", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class AnonymousClass4 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
                final /* synthetic */ androidx.compose.foundation.gestures.PressGestureScopeImpl $pressScope;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass4(androidx.compose.foundation.gestures.PressGestureScopeImpl pressGestureScopeImpl, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.TapGestureDetectorKt.C02452.AnonymousClass1.AnonymousClass4> continuation) {
                    super(2, continuation);
                    this.$pressScope = pressGestureScopeImpl;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
                    return new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02452.AnonymousClass1.AnonymousClass4(this.$pressScope, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final java.lang.Object invoke(kotlinx.coroutines.CoroutineScope coroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
                    return ((androidx.compose.foundation.gestures.TapGestureDetectorKt.C02452.AnonymousClass1.AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final java.lang.Object invokeSuspend(java.lang.Object obj) {
                    kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        kotlin.ResultKt.throwOnFailure(obj);
                        this.$pressScope.release();
                        return kotlin.Unit.INSTANCE;
                    }
                    throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                kotlin.ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.CoroutineScope coroutineScope = (kotlinx.coroutines.CoroutineScope) this.L$0;
                this.label = 1;
                if (androidx.compose.foundation.gestures.ForEachGestureKt.awaitEachGesture(this.$this_detectTapAndPress, new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02452.AnonymousClass1(coroutineScope, this.$onPress, this.$onTap, this.$pressScope, null), this) == coroutine_suspended) {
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

    public static final java.lang.Object detectTapAndPress(androidx.compose.ui.input.pointer.PointerInputScope pointerInputScope, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.gestures.PressGestureScope, ? super androidx.compose.ui.geometry.Offset, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> function3, kotlin.jvm.functions.Function1<? super androidx.compose.ui.geometry.Offset, kotlin.Unit> function1, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
        java.lang.Object objCoroutineScope = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(new androidx.compose.foundation.gestures.TapGestureDetectorKt.C02452(pointerInputScope, function3, function1, new androidx.compose.foundation.gestures.PressGestureScopeImpl(pointerInputScope), null), continuation);
        return objCoroutineScope == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : kotlin.Unit.INSTANCE;
    }

    public static /* synthetic */ java.lang.Object awaitFirstDown$default(androidx.compose.ui.input.pointer.AwaitPointerEventScope awaitPointerEventScope, boolean z, kotlin.coroutines.Continuation continuation, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return awaitFirstDown(awaitPointerEventScope, z, continuation);
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use version with PointerEventPass instead.")
    public static final /* synthetic */ java.lang.Object awaitFirstDown(androidx.compose.ui.input.pointer.AwaitPointerEventScope awaitPointerEventScope, boolean z, kotlin.coroutines.Continuation continuation) {
        return awaitFirstDown(awaitPointerEventScope, z, androidx.compose.ui.input.pointer.PointerEventPass.Main, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0051 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0060  */
    /* JADX WARN: Code duplicated, block: B:22:0x0068  */
    /* JADX WARN: Code duplicated, block: B:23:0x006d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0074 A[LOOP:0: B:19:0x005e->B:26:0x0074, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0043 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x004f -> B:18:0x0052). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:20:0x0060
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object awaitFirstDown(androidx.compose.ui.input.pointer.AwaitPointerEventScope r9, boolean r10, androidx.compose.ui.input.pointer.PointerEventPass r11, kotlin.coroutines.Continuation<? super androidx.compose.ui.input.pointer.PointerInputChange> r12) {
        /*
            boolean r0 = r12 instanceof androidx.compose.foundation.gestures.TapGestureDetectorKt.AnonymousClass2
            if (r0 == 0) goto L14
            r0 = r12
            androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitFirstDown$2 r0 = (androidx.compose.foundation.gestures.TapGestureDetectorKt.AnonymousClass2) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r12 = r0.label
            int r12 = r12 - r2
            r0.label = r12
            goto L19
        L14:
            androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitFirstDown$2 r0 = new androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitFirstDown$2
            r0.<init>(r12)
        L19:
            java.lang.Object r12 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L40
            if (r2 != r3) goto L38
            boolean r9 = r0.Z$0
            java.lang.Object r10 = r0.L$1
            androidx.compose.ui.input.pointer.PointerEventPass r10 = (androidx.compose.ui.input.pointer.PointerEventPass) r10
            java.lang.Object r11 = r0.L$0
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r11 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r11
            kotlin.ResultKt.throwOnFailure(r12)
            r8 = r10
            r10 = r9
            r9 = r11
            r11 = r8
            goto L52
        L38:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L40:
            kotlin.ResultKt.throwOnFailure(r12)
        L43:
            r0.L$0 = r9
            r0.L$1 = r11
            r0.Z$0 = r10
            r0.label = r3
            java.lang.Object r12 = r9.awaitPointerEvent(r11, r0)
            if (r12 != r1) goto L52
            return r1
        L52:
            androidx.compose.ui.input.pointer.PointerEvent r12 = (androidx.compose.ui.input.pointer.PointerEvent) r12
            java.util.List r2 = r12.getChanges()
            int r4 = r2.size()
            r5 = 0
            r6 = r5
        L5e:
            if (r6 >= r4) goto L77
            java.lang.Object r7 = r2.get(r6)
            androidx.compose.ui.input.pointer.PointerInputChange r7 = (androidx.compose.ui.input.pointer.PointerInputChange) r7
            if (r10 == 0) goto L6d
            boolean r7 = androidx.compose.ui.input.pointer.PointerEventKt.changedToDown(r7)
            goto L71
        L6d:
            boolean r7 = androidx.compose.ui.input.pointer.PointerEventKt.changedToDownIgnoreConsumed(r7)
        L71:
            if (r7 != 0) goto L74
            goto L43
        L74:
            int r6 = r6 + 1
            goto L5e
        L77:
            java.util.List r9 = r12.getChanges()
            java.lang.Object r9 = r9.get(r5)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.TapGestureDetectorKt.awaitFirstDown(androidx.compose.ui.input.pointer.AwaitPointerEventScope, boolean, androidx.compose.ui.input.pointer.PointerEventPass, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ java.lang.Object awaitFirstDown$default(androidx.compose.ui.input.pointer.AwaitPointerEventScope awaitPointerEventScope, boolean z, androidx.compose.ui.input.pointer.PointerEventPass pointerEventPass, kotlin.coroutines.Continuation continuation, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            pointerEventPass = androidx.compose.ui.input.pointer.PointerEventPass.Main;
        }
        return awaitFirstDown(awaitPointerEventScope, z, pointerEventPass, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0082  */
    /* JADX WARN: Code duplicated, block: B:28:0x0099  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x00e7 A[LOOP:1: B:23:0x0080->B:45:0x00e7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:51:0x008e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x00b7 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00c4 -> B:13:0x0038). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object waitForUpOrCancellation(androidx.compose.ui.input.pointer.AwaitPointerEventScope r18, androidx.compose.ui.input.pointer.PointerEventPass r19, kotlin.coroutines.Continuation<? super androidx.compose.ui.input.pointer.PointerInputChange> r20) {
        /*
            Method dump skipped, instruction units count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.TapGestureDetectorKt.waitForUpOrCancellation(androidx.compose.ui.input.pointer.AwaitPointerEventScope, androidx.compose.ui.input.pointer.PointerEventPass, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ java.lang.Object waitForUpOrCancellation$default(androidx.compose.ui.input.pointer.AwaitPointerEventScope awaitPointerEventScope, androidx.compose.ui.input.pointer.PointerEventPass pointerEventPass, kotlin.coroutines.Continuation continuation, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            pointerEventPass = androidx.compose.ui.input.pointer.PointerEventPass.Main;
        }
        return waitForUpOrCancellation(awaitPointerEventScope, pointerEventPass, continuation);
    }
}
