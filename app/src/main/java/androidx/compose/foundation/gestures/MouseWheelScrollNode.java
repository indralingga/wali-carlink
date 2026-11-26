package androidx.compose.foundation.gestures;

/* JADX INFO: compiled from: Scrollable.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\f\u001a\u00020\rH\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Landroidx/compose/foundation/gestures/MouseWheelScrollNode;", "Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "scrollingLogic", "Landroidx/compose/foundation/gestures/ScrollingLogic;", "(Landroidx/compose/foundation/gestures/ScrollingLogic;)V", "scrollConfig", "Landroidx/compose/foundation/gestures/ScrollConfig;", "getScrollConfig", "()Landroidx/compose/foundation/gestures/ScrollConfig;", "setScrollConfig", "(Landroidx/compose/foundation/gestures/ScrollConfig;)V", "onAttach", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class MouseWheelScrollNode extends androidx.compose.ui.node.DelegatingNode implements androidx.compose.ui.node.CompositionLocalConsumerModifierNode {
    private androidx.compose.foundation.gestures.ScrollConfig scrollConfig;
    private final androidx.compose.foundation.gestures.ScrollingLogic scrollingLogic;

    public final androidx.compose.foundation.gestures.ScrollConfig getScrollConfig() {
        return this.scrollConfig;
    }

    public final void setScrollConfig(androidx.compose.foundation.gestures.ScrollConfig scrollConfig) {
        this.scrollConfig = scrollConfig;
    }

    public MouseWheelScrollNode(androidx.compose.foundation.gestures.ScrollingLogic scrollingLogic) {
        this.scrollingLogic = scrollingLogic;
        delegate(androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.SuspendingPointerInputModifierNode(new androidx.compose.foundation.gestures.MouseWheelScrollNode.AnonymousClass1(null)));
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onAttach() {
        this.scrollConfig = androidx.compose.foundation.gestures.AndroidScrollable_androidKt.platformScrollConfig(this);
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.MouseWheelScrollNode$1, reason: invalid class name */
    /* JADX INFO: compiled from: Scrollable.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.MouseWheelScrollNode$1", f = "Scrollable.kt", i = {}, l = {669}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.PointerInputScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        private /* synthetic */ java.lang.Object L$0;
        int label;

        AnonymousClass1(kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.MouseWheelScrollNode.AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
            androidx.compose.foundation.gestures.MouseWheelScrollNode.AnonymousClass1 anonymousClass1 = androidx.compose.foundation.gestures.MouseWheelScrollNode.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final java.lang.Object invoke(androidx.compose.ui.input.pointer.PointerInputScope pointerInputScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
            return ((androidx.compose.foundation.gestures.MouseWheelScrollNode.AnonymousClass1) create(pointerInputScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.MouseWheelScrollNode$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: Scrollable.kt */
        @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.MouseWheelScrollNode$1$1", f = "Scrollable.kt", i = {0}, l = {671}, m = "invokeSuspend", n = {"$this$awaitPointerEventScope"}, s = {"L$0"})
        static final class C00221 extends kotlin.coroutines.jvm.internal.RestrictedSuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.AwaitPointerEventScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            private /* synthetic */ java.lang.Object L$0;
            int label;
            final /* synthetic */ androidx.compose.foundation.gestures.MouseWheelScrollNode this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00221(androidx.compose.foundation.gestures.MouseWheelScrollNode mouseWheelScrollNode, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.MouseWheelScrollNode.AnonymousClass1.C00221> continuation) {
                super(2, continuation);
                this.this$0 = mouseWheelScrollNode;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
                androidx.compose.foundation.gestures.MouseWheelScrollNode.AnonymousClass1.C00221 c00221 = new androidx.compose.foundation.gestures.MouseWheelScrollNode.AnonymousClass1.C00221(this.this$0, continuation);
                c00221.L$0 = obj;
                return c00221;
            }

            @Override // kotlin.jvm.functions.Function2
            public final java.lang.Object invoke(androidx.compose.ui.input.pointer.AwaitPointerEventScope awaitPointerEventScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
                return ((androidx.compose.foundation.gestures.MouseWheelScrollNode.AnonymousClass1.C00221) create(awaitPointerEventScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:14:0x0044  */
            /* JADX WARN: Code duplicated, block: B:17:0x0052 A[LOOP:0: B:13:0x0042->B:17:0x0052, LOOP_END] */
            /* JADX WARN: Code duplicated, block: B:20:0x008e A[LOOP:1: B:19:0x008c->B:20:0x008e, LOOP_END] */
            /* JADX WARN: Code duplicated, block: B:21:0x0055 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:22:0x0028 A[EDGE_INSN: B:22:0x0028->B:9:0x0028 BREAK  A[LOOP:0: B:13:0x0042->B:17:0x0052], SYNTHETIC] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0033 -> B:12:0x0036). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object r18) {
                /*
                    r17 = this;
                    r0 = r17
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r0.label
                    r3 = 1
                    if (r2 == 0) goto L20
                    if (r2 != r3) goto L18
                    java.lang.Object r2 = r0.L$0
                    androidx.compose.ui.input.pointer.AwaitPointerEventScope r2 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r2
                    kotlin.ResultKt.throwOnFailure(r18)
                    r5 = r18
                    r4 = r0
                    goto L36
                L18:
                    java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                    java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                    r1.<init>(r2)
                    throw r1
                L20:
                    kotlin.ResultKt.throwOnFailure(r18)
                    java.lang.Object r2 = r0.L$0
                    androidx.compose.ui.input.pointer.AwaitPointerEventScope r2 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r2
                    r4 = r0
                L28:
                    r5 = r4
                    kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                    r4.L$0 = r2
                    r4.label = r3
                    java.lang.Object r5 = androidx.compose.foundation.gestures.ScrollableKt.access$awaitScrollEvent(r2, r5)
                    if (r5 != r1) goto L36
                    return r1
                L36:
                    androidx.compose.ui.input.pointer.PointerEvent r5 = (androidx.compose.ui.input.pointer.PointerEvent) r5
                    java.util.List r6 = r5.getChanges()
                    int r7 = r6.size()
                    r8 = 0
                    r9 = r8
                L42:
                    if (r9 >= r7) goto L55
                    java.lang.Object r10 = r6.get(r9)
                    androidx.compose.ui.input.pointer.PointerInputChange r10 = (androidx.compose.ui.input.pointer.PointerInputChange) r10
                    boolean r10 = r10.isConsumed()
                    r10 = r10 ^ r3
                    if (r10 != 0) goto L52
                    goto L28
                L52:
                    int r9 = r9 + 1
                    goto L42
                L55:
                    androidx.compose.foundation.gestures.MouseWheelScrollNode r6 = r4.this$0
                    androidx.compose.foundation.gestures.ScrollConfig r6 = r6.getScrollConfig()
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
                    androidx.compose.foundation.gestures.MouseWheelScrollNode r7 = r4.this$0
                    r9 = r2
                    androidx.compose.ui.unit.Density r9 = (androidx.compose.ui.unit.Density) r9
                    long r10 = r2.mo4530getSizeYbymL2g()
                    long r9 = r6.mo383calculateMouseWheelScroll8xgXZGE(r9, r5, r10)
                    androidx.compose.foundation.gestures.ScrollingLogic r6 = androidx.compose.foundation.gestures.MouseWheelScrollNode.access$getScrollingLogic$p(r7)
                    kotlinx.coroutines.CoroutineScope r11 = r7.getCoroutineScope()
                    r12 = 0
                    r13 = 0
                    androidx.compose.foundation.gestures.MouseWheelScrollNode$1$1$2$1$1 r7 = new androidx.compose.foundation.gestures.MouseWheelScrollNode$1$1$2$1$1
                    r14 = 0
                    r7.<init>(r6, r9, r14)
                    r14 = r7
                    kotlin.jvm.functions.Function2 r14 = (kotlin.jvm.functions.Function2) r14
                    r15 = 3
                    r16 = 0
                    kotlinx.coroutines.BuildersKt.launch$default(r11, r12, r13, r14, r15, r16)
                    java.util.List r5 = r5.getChanges()
                    int r6 = r5.size()
                L8c:
                    if (r8 >= r6) goto L28
                    java.lang.Object r7 = r5.get(r8)
                    androidx.compose.ui.input.pointer.PointerInputChange r7 = (androidx.compose.ui.input.pointer.PointerInputChange) r7
                    r7.consume()
                    int r8 = r8 + 1
                    goto L8c
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.MouseWheelScrollNode.AnonymousClass1.C00221.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                kotlin.ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (((androidx.compose.ui.input.pointer.PointerInputScope) this.L$0).awaitPointerEventScope(new androidx.compose.foundation.gestures.MouseWheelScrollNode.AnonymousClass1.C00221(androidx.compose.foundation.gestures.MouseWheelScrollNode.this, null), this) == coroutine_suspended) {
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
