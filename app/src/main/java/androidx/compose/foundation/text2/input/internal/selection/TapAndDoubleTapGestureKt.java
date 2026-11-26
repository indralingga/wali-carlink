package androidx.compose.foundation.text2.input.internal.selection;

/* JADX INFO: compiled from: TapAndDoubleTapGesture.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001c\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0001H\u0082@¢\u0006\u0002\u0010\u0004\u001a\u0012\u0010\u0005\u001a\u00020\u0006*\u00020\u0002H\u0082@¢\u0006\u0002\u0010\u0007\u001a*\u0010\b\u001a\u00020\u0006*\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0080@¢\u0006\u0002\u0010\r¨\u0006\u000e"}, d2 = {"awaitSecondDown", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;", "firstUp", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;Landroidx/compose/ui/input/pointer/PointerInputChange;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "consumeUntilUp", "", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "detectTapAndDoubleTap", "Landroidx/compose/ui/input/pointer/PointerInputScope;", "onTap", "Landroidx/compose/foundation/text2/input/internal/selection/TapOnPosition;", "onDoubleTap", "(Landroidx/compose/ui/input/pointer/PointerInputScope;Landroidx/compose/foundation/text2/input/internal/selection/TapOnPosition;Landroidx/compose/foundation/text2/input/internal/selection/TapOnPosition;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TapAndDoubleTapGestureKt {

    /* JADX INFO: renamed from: androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt$consumeUntilUp$1, reason: invalid class name */
    /* JADX INFO: compiled from: TapAndDoubleTapGesture.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt", f = "TapAndDoubleTapGesture.kt", i = {0}, l = {androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR}, m = "consumeUntilUp", n = {"$this$consumeUntilUp"}, s = {"L$0"})
    static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
        java.lang.Object L$0;
        int label;
        /* synthetic */ java.lang.Object result;

        AnonymousClass1(kotlin.coroutines.Continuation<? super androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt.AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt.consumeUntilUp(null, this);
        }
    }

    public static /* synthetic */ java.lang.Object detectTapAndDoubleTap$default(androidx.compose.ui.input.pointer.PointerInputScope pointerInputScope, androidx.compose.foundation.text2.input.internal.selection.TapOnPosition tapOnPosition, androidx.compose.foundation.text2.input.internal.selection.TapOnPosition tapOnPosition2, kotlin.coroutines.Continuation continuation, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            tapOnPosition = null;
        }
        if ((i & 2) != 0) {
            tapOnPosition2 = null;
        }
        return detectTapAndDoubleTap(pointerInputScope, tapOnPosition, tapOnPosition2, continuation);
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt$detectTapAndDoubleTap$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TapAndDoubleTapGesture.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt$detectTapAndDoubleTap$2", f = "TapAndDoubleTapGesture.kt", i = {}, l = {43}, m = "invokeSuspend", n = {}, s = {})
    static final class C03412 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ androidx.compose.foundation.text2.input.internal.selection.TapOnPosition $onDoubleTap;
        final /* synthetic */ androidx.compose.foundation.text2.input.internal.selection.TapOnPosition $onTap;
        final /* synthetic */ androidx.compose.ui.input.pointer.PointerInputScope $this_detectTapAndDoubleTap;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03412(androidx.compose.ui.input.pointer.PointerInputScope pointerInputScope, androidx.compose.foundation.text2.input.internal.selection.TapOnPosition tapOnPosition, androidx.compose.foundation.text2.input.internal.selection.TapOnPosition tapOnPosition2, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt.C03412> continuation) {
            super(2, continuation);
            this.$this_detectTapAndDoubleTap = pointerInputScope;
            this.$onTap = tapOnPosition;
            this.$onDoubleTap = tapOnPosition2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
            return new androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt.C03412(this.$this_detectTapAndDoubleTap, this.$onTap, this.$onDoubleTap, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final java.lang.Object invoke(kotlinx.coroutines.CoroutineScope coroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
            return ((androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt.C03412) create(coroutineScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt$detectTapAndDoubleTap$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: TapAndDoubleTapGesture.kt */
        @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt$detectTapAndDoubleTap$2$1", f = "TapAndDoubleTapGesture.kt", i = {0, 1, 1, 2, 2, 3, 3, 4}, l = {44, 50, androidx.constraintlayout.widget.ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE, 64, 69, 77}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "longPressTimeout", "$this$awaitEachGesture", "longPressTimeout", "$this$awaitEachGesture", "longPressTimeout", "$this$awaitEachGesture"}, s = {"L$0", "L$0", "J$0", "L$0", "J$0", "L$0", "J$0", "L$0"})
        static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.RestrictedSuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.AwaitPointerEventScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            final /* synthetic */ androidx.compose.foundation.text2.input.internal.selection.TapOnPosition $onDoubleTap;
            final /* synthetic */ androidx.compose.foundation.text2.input.internal.selection.TapOnPosition $onTap;
            long J$0;
            private /* synthetic */ java.lang.Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(androidx.compose.foundation.text2.input.internal.selection.TapOnPosition tapOnPosition, androidx.compose.foundation.text2.input.internal.selection.TapOnPosition tapOnPosition2, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt.C03412.AnonymousClass1> continuation) {
                super(2, continuation);
                this.$onTap = tapOnPosition;
                this.$onDoubleTap = tapOnPosition2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
                androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt.C03412.AnonymousClass1 anonymousClass1 = new androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt.C03412.AnonymousClass1(this.$onTap, this.$onDoubleTap, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final java.lang.Object invoke(androidx.compose.ui.input.pointer.AwaitPointerEventScope awaitPointerEventScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
                return ((androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt.C03412.AnonymousClass1) create(awaitPointerEventScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:23:0x0089 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:31:0x00a1  */
            /* JADX WARN: Code duplicated, block: B:33:0x00a8  */
            /* JADX WARN: Code duplicated, block: B:36:0x00b3  */
            /* JADX WARN: Code duplicated, block: B:38:0x00c3 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:41:0x00c8 A[Catch: PointerEventTimeoutCancellationException -> 0x00e0, TRY_ENTER, TRY_LEAVE, TryCatch #0 {PointerEventTimeoutCancellationException -> 0x00e0, blocks: (B:8:0x001b, B:41:0x00c8), top: B:50:0x0007 }] */
            /* JADX WARN: Code duplicated, block: B:43:0x00df A[RETURN] */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v0, types: [int] */
            /* JADX WARN: Type inference failed for: r1v1, types: [androidx.compose.ui.input.pointer.AwaitPointerEventScope, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r1v13 */
            /* JADX WARN: Type inference failed for: r1v2, types: [androidx.compose.ui.input.pointer.AwaitPointerEventScope] */
            /* JADX WARN: Type inference failed for: r1v22 */
            /* JADX WARN: Type inference failed for: r1v23 */
            /* JADX WARN: Type inference failed for: r1v24 */
            /* JADX WARN: Type inference failed for: r1v25 */
            /* JADX WARN: Type inference failed for: r1v26 */
            /* JADX WARN: Type inference failed for: r1v27 */
            /* JADX WARN: Type inference failed for: r1v28 */
            /* JADX WARN: Type inference failed for: r1v29 */
            /* JADX WARN: Type inference failed for: r1v3, types: [androidx.compose.ui.input.pointer.AwaitPointerEventScope, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r1v30 */
            /* JADX WARN: Type inference failed for: r1v31 */
            /* JADX WARN: Type inference failed for: r1v4 */
            /* JADX WARN: Type inference failed for: r1v5, types: [androidx.compose.ui.input.pointer.AwaitPointerEventScope, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r1v6 */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object obj) {
                androidx.compose.ui.input.pointer.PointerInputChange pointerInputChange;
                long longPressTimeoutMillis;
                ?? r1;
                androidx.compose.foundation.text2.input.internal.selection.TapOnPosition tapOnPosition;
                ?? r2;
                ?? r3;
                androidx.compose.ui.input.pointer.AwaitPointerEventScope awaitPointerEventScope;
                java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ?? r4 = this.label;
                try {
                    try {
                        switch (r4) {
                            case 0:
                                kotlin.ResultKt.throwOnFailure(obj);
                                androidx.compose.ui.input.pointer.AwaitPointerEventScope awaitPointerEventScope2 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) this.L$0;
                                this.L$0 = awaitPointerEventScope2;
                                this.label = 1;
                                java.lang.Object objAwaitFirstDown$default = androidx.compose.foundation.gestures.TapGestureDetectorKt.awaitFirstDown$default(awaitPointerEventScope2, false, null, this, 3, null);
                                if (objAwaitFirstDown$default == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                awaitPointerEventScope = awaitPointerEventScope2;
                                obj = objAwaitFirstDown$default;
                                ((androidx.compose.ui.input.pointer.PointerInputChange) obj).consume();
                                longPressTimeoutMillis = awaitPointerEventScope.getViewConfiguration().getLongPressTimeoutMillis();
                                this.L$0 = awaitPointerEventScope;
                                this.J$0 = longPressTimeoutMillis;
                                this.label = 2;
                                obj = awaitPointerEventScope.withTimeout(longPressTimeoutMillis, new androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt.C03412.AnonymousClass1.C00701(null), this);
                                r4 = awaitPointerEventScope;
                                if (obj == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                pointerInputChange = (androidx.compose.ui.input.pointer.PointerInputChange) obj;
                                r1 = r4;
                                if (pointerInputChange != null) {
                                    pointerInputChange.consume();
                                    tapOnPosition = this.$onTap;
                                    if (tapOnPosition != null) {
                                        tapOnPosition.mo1227onEventk4lQ0M(pointerInputChange.getPosition());
                                    }
                                    if (this.$onDoubleTap != null) {
                                        this.L$0 = r1;
                                        this.J$0 = longPressTimeoutMillis;
                                        this.label = 4;
                                        obj = androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt.awaitSecondDown(r1, pointerInputChange, this);
                                        if (obj == coroutine_suspended) {
                                            r3 = r1;
                                            return coroutine_suspended;
                                        }
                                        r3 = r1;
                                        if (((androidx.compose.ui.input.pointer.PointerInputChange) obj) != null) {
                                            this.L$0 = r3;
                                            this.label = 5;
                                            if (r3.withTimeout(longPressTimeoutMillis, new androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt.C03412.AnonymousClass1.C00712(this.$onDoubleTap, null), this) == coroutine_suspended) {
                                                r4 = r3;
                                                return coroutine_suspended;
                                            }
                                            r4 = r3;
                                        }
                                    }
                                    break;
                                }
                                return kotlin.Unit.INSTANCE;
                            case 1:
                                androidx.compose.ui.input.pointer.AwaitPointerEventScope awaitPointerEventScope3 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) this.L$0;
                                kotlin.ResultKt.throwOnFailure(obj);
                                awaitPointerEventScope = awaitPointerEventScope3;
                                ((androidx.compose.ui.input.pointer.PointerInputChange) obj).consume();
                                longPressTimeoutMillis = awaitPointerEventScope.getViewConfiguration().getLongPressTimeoutMillis();
                                this.L$0 = awaitPointerEventScope;
                                this.J$0 = longPressTimeoutMillis;
                                this.label = 2;
                                obj = awaitPointerEventScope.withTimeout(longPressTimeoutMillis, new androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt.C03412.AnonymousClass1.C00701(null), this);
                                r4 = awaitPointerEventScope;
                                if (obj == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                pointerInputChange = (androidx.compose.ui.input.pointer.PointerInputChange) obj;
                                r1 = r4;
                                if (pointerInputChange != null) {
                                    pointerInputChange.consume();
                                    tapOnPosition = this.$onTap;
                                    if (tapOnPosition != null) {
                                        tapOnPosition.mo1227onEventk4lQ0M(pointerInputChange.getPosition());
                                    }
                                    if (this.$onDoubleTap != null) {
                                        this.L$0 = r1;
                                        this.J$0 = longPressTimeoutMillis;
                                        this.label = 4;
                                        obj = androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt.awaitSecondDown(r1, pointerInputChange, this);
                                        if (obj == coroutine_suspended) {
                                            r3 = r1;
                                            return coroutine_suspended;
                                        }
                                        r3 = r1;
                                        if (((androidx.compose.ui.input.pointer.PointerInputChange) obj) != null) {
                                            this.L$0 = r3;
                                            this.label = 5;
                                            if (r3.withTimeout(longPressTimeoutMillis, new androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt.C03412.AnonymousClass1.C00712(this.$onDoubleTap, null), this) == coroutine_suspended) {
                                                r4 = r3;
                                                return coroutine_suspended;
                                            }
                                            r4 = r3;
                                        }
                                    }
                                    break;
                                }
                                return kotlin.Unit.INSTANCE;
                            case 2:
                                longPressTimeoutMillis = this.J$0;
                                androidx.compose.ui.input.pointer.AwaitPointerEventScope awaitPointerEventScope4 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) this.L$0;
                                kotlin.ResultKt.throwOnFailure(obj);
                                r4 = awaitPointerEventScope4;
                                pointerInputChange = (androidx.compose.ui.input.pointer.PointerInputChange) obj;
                                r1 = r4;
                                if (pointerInputChange != null) {
                                    pointerInputChange.consume();
                                    tapOnPosition = this.$onTap;
                                    if (tapOnPosition != null) {
                                        tapOnPosition.mo1227onEventk4lQ0M(pointerInputChange.getPosition());
                                    }
                                    if (this.$onDoubleTap != null) {
                                        this.L$0 = r1;
                                        this.J$0 = longPressTimeoutMillis;
                                        this.label = 4;
                                        obj = androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt.awaitSecondDown(r1, pointerInputChange, this);
                                        if (obj == coroutine_suspended) {
                                            r3 = r1;
                                            return coroutine_suspended;
                                        }
                                        r3 = r1;
                                        if (((androidx.compose.ui.input.pointer.PointerInputChange) obj) != null) {
                                            this.L$0 = r3;
                                            this.label = 5;
                                            if (r3.withTimeout(longPressTimeoutMillis, new androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt.C03412.AnonymousClass1.C00712(this.$onDoubleTap, null), this) == coroutine_suspended) {
                                                r4 = r3;
                                                return coroutine_suspended;
                                            }
                                            r4 = r3;
                                        }
                                    }
                                    break;
                                }
                                return kotlin.Unit.INSTANCE;
                            case 3:
                                longPressTimeoutMillis = this.J$0;
                                androidx.compose.ui.input.pointer.AwaitPointerEventScope awaitPointerEventScope5 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) this.L$0;
                                kotlin.ResultKt.throwOnFailure(obj);
                                r2 = awaitPointerEventScope5;
                                pointerInputChange = null;
                                r1 = r2;
                                if (pointerInputChange != null) {
                                    pointerInputChange.consume();
                                    tapOnPosition = this.$onTap;
                                    if (tapOnPosition != null) {
                                        tapOnPosition.mo1227onEventk4lQ0M(pointerInputChange.getPosition());
                                    }
                                    if (this.$onDoubleTap != null) {
                                        this.L$0 = r1;
                                        this.J$0 = longPressTimeoutMillis;
                                        this.label = 4;
                                        obj = androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt.awaitSecondDown(r1, pointerInputChange, this);
                                        if (obj == coroutine_suspended) {
                                            r3 = r1;
                                            return coroutine_suspended;
                                        }
                                        r3 = r1;
                                        if (((androidx.compose.ui.input.pointer.PointerInputChange) obj) != null) {
                                            this.L$0 = r3;
                                            this.label = 5;
                                            if (r3.withTimeout(longPressTimeoutMillis, new androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt.C03412.AnonymousClass1.C00712(this.$onDoubleTap, null), this) == coroutine_suspended) {
                                                r4 = r3;
                                                return coroutine_suspended;
                                            }
                                            r4 = r3;
                                        }
                                    }
                                    break;
                                }
                                return kotlin.Unit.INSTANCE;
                            case 4:
                                longPressTimeoutMillis = this.J$0;
                                androidx.compose.ui.input.pointer.AwaitPointerEventScope awaitPointerEventScope6 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) this.L$0;
                                kotlin.ResultKt.throwOnFailure(obj);
                                r3 = awaitPointerEventScope6;
                                r3 = r1;
                                if (((androidx.compose.ui.input.pointer.PointerInputChange) obj) != null) {
                                    this.L$0 = r3;
                                    this.label = 5;
                                    if (r3.withTimeout(longPressTimeoutMillis, new androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt.C03412.AnonymousClass1.C00712(this.$onDoubleTap, null), this) == coroutine_suspended) {
                                        r4 = r3;
                                        return coroutine_suspended;
                                    }
                                    r4 = r3;
                                    break;
                                }
                                return kotlin.Unit.INSTANCE;
                            case 5:
                                androidx.compose.ui.input.pointer.AwaitPointerEventScope awaitPointerEventScope7 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) this.L$0;
                                kotlin.ResultKt.throwOnFailure(obj);
                                r4 = awaitPointerEventScope7;
                                r4 = r3;
                                return kotlin.Unit.INSTANCE;
                            case 6:
                                kotlin.ResultKt.throwOnFailure(obj);
                                return kotlin.Unit.INSTANCE;
                            default:
                                throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } catch (androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException unused) {
                        this.L$0 = null;
                        this.label = 6;
                        if (androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt.consumeUntilUp(r4, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } catch (androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException unused2) {
                    this.L$0 = r4;
                    this.J$0 = longPressTimeoutMillis;
                    this.label = 3;
                    java.lang.Object objConsumeUntilUp = androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt.consumeUntilUp(r4, this);
                    r2 = r4;
                    if (objConsumeUntilUp == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }

            /* JADX INFO: renamed from: androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt$detectTapAndDoubleTap$2$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: TapAndDoubleTapGesture.kt */
            @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
            @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt$detectTapAndDoubleTap$2$1$1", f = "TapAndDoubleTapGesture.kt", i = {}, l = {androidx.constraintlayout.widget.ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG}, m = "invokeSuspend", n = {}, s = {})
            static final class C00701 extends kotlin.coroutines.jvm.internal.RestrictedSuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.AwaitPointerEventScope, kotlin.coroutines.Continuation<? super androidx.compose.ui.input.pointer.PointerInputChange>, java.lang.Object> {
                private /* synthetic */ java.lang.Object L$0;
                int label;

                C00701(kotlin.coroutines.Continuation<? super androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt.C03412.AnonymousClass1.C00701> continuation) {
                    super(2, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
                    androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt.C03412.AnonymousClass1.C00701 c00701 = new androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt.C03412.AnonymousClass1.C00701(continuation);
                    c00701.L$0 = obj;
                    return c00701;
                }

                @Override // kotlin.jvm.functions.Function2
                public final java.lang.Object invoke(androidx.compose.ui.input.pointer.AwaitPointerEventScope awaitPointerEventScope, kotlin.coroutines.Continuation<? super androidx.compose.ui.input.pointer.PointerInputChange> continuation) {
                    return ((androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt.C03412.AnonymousClass1.C00701) create(awaitPointerEventScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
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

            /* JADX INFO: renamed from: androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt$detectTapAndDoubleTap$2$1$2, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: TapAndDoubleTapGesture.kt */
            @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
            @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt$detectTapAndDoubleTap$2$1$2", f = "TapAndDoubleTapGesture.kt", i = {}, l = {70}, m = "invokeSuspend", n = {}, s = {})
            static final class C00712 extends kotlin.coroutines.jvm.internal.RestrictedSuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.AwaitPointerEventScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
                final /* synthetic */ androidx.compose.foundation.text2.input.internal.selection.TapOnPosition $onDoubleTap;
                private /* synthetic */ java.lang.Object L$0;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C00712(androidx.compose.foundation.text2.input.internal.selection.TapOnPosition tapOnPosition, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt.C03412.AnonymousClass1.C00712> continuation) {
                    super(2, continuation);
                    this.$onDoubleTap = tapOnPosition;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
                    androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt.C03412.AnonymousClass1.C00712 c00712 = new androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt.C03412.AnonymousClass1.C00712(this.$onDoubleTap, continuation);
                    c00712.L$0 = obj;
                    return c00712;
                }

                @Override // kotlin.jvm.functions.Function2
                public final java.lang.Object invoke(androidx.compose.ui.input.pointer.AwaitPointerEventScope awaitPointerEventScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
                    return ((androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt.C03412.AnonymousClass1.C00712) create(awaitPointerEventScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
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
                    if (pointerInputChange != null) {
                        pointerInputChange.consume();
                        this.$onDoubleTap.mo1227onEventk4lQ0M(pointerInputChange.getPosition());
                    }
                    return kotlin.Unit.INSTANCE;
                }
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                kotlin.ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (androidx.compose.foundation.gestures.ForEachGestureKt.awaitEachGesture(this.$this_detectTapAndDoubleTap, new androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt.C03412.AnonymousClass1(this.$onTap, this.$onDoubleTap, null), this) == coroutine_suspended) {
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

    public static final java.lang.Object detectTapAndDoubleTap(androidx.compose.ui.input.pointer.PointerInputScope pointerInputScope, androidx.compose.foundation.text2.input.internal.selection.TapOnPosition tapOnPosition, androidx.compose.foundation.text2.input.internal.selection.TapOnPosition tapOnPosition2, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
        java.lang.Object objCoroutineScope = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(new androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt.C03412(pointerInputScope, tapOnPosition, tapOnPosition2, null), continuation);
        return objCoroutineScope == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt$awaitSecondDown$2, reason: invalid class name */
    /* JADX INFO: compiled from: TapAndDoubleTapGesture.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt$awaitSecondDown$2", f = "TapAndDoubleTapGesture.kt", i = {0, 0}, l = {97}, m = "invokeSuspend", n = {"$this$withTimeoutOrNull", "minUptime"}, s = {"L$0", "J$0"})
    static final class AnonymousClass2 extends kotlin.coroutines.jvm.internal.RestrictedSuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.AwaitPointerEventScope, kotlin.coroutines.Continuation<? super androidx.compose.ui.input.pointer.PointerInputChange>, java.lang.Object> {
        final /* synthetic */ androidx.compose.ui.input.pointer.PointerInputChange $firstUp;
        long J$0;
        private /* synthetic */ java.lang.Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(androidx.compose.ui.input.pointer.PointerInputChange pointerInputChange, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt.AnonymousClass2> continuation) {
            super(2, continuation);
            this.$firstUp = pointerInputChange;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
            androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt.AnonymousClass2 anonymousClass2 = new androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt.AnonymousClass2(this.$firstUp, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final java.lang.Object invoke(androidx.compose.ui.input.pointer.AwaitPointerEventScope awaitPointerEventScope, kotlin.coroutines.Continuation<? super androidx.compose.ui.input.pointer.PointerInputChange> continuation) {
            return ((androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt.AnonymousClass2) create(awaitPointerEventScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Object awaitSecondDown(androidx.compose.ui.input.pointer.AwaitPointerEventScope awaitPointerEventScope, androidx.compose.ui.input.pointer.PointerInputChange pointerInputChange, kotlin.coroutines.Continuation<? super androidx.compose.ui.input.pointer.PointerInputChange> continuation) {
        return awaitPointerEventScope.withTimeoutOrNull(awaitPointerEventScope.getViewConfiguration().getDoubleTapTimeoutMillis(), new androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt.AnonymousClass2(pointerInputChange, null), continuation);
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
            boolean r0 = r9 instanceof androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r9
            androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt$consumeUntilUp$1 r0 = (androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r9 = r0.label
            int r9 = r9 - r2
            r0.label = r9
            goto L19
        L14:
            androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt$consumeUntilUp$1 r0 = new androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt$consumeUntilUp$1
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt.consumeUntilUp(androidx.compose.ui.input.pointer.AwaitPointerEventScope, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
