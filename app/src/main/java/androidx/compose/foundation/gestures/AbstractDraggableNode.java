package androidx.compose.foundation.gestures;

/* JADX INFO: compiled from: Draggable.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b \u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B½\u0001\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\f\u0012<\u0010\r\u001a8\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u000e¢\u0006\u0002\b\u0017\u0012<\u0010\u0018\u001a8\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u000e¢\u0006\u0002\b\u0017\u0012\u0006\u0010\u001b\u001a\u00020\u0007¢\u0006\u0002\u0010\u001cJ\u0006\u0010H\u001a\u00020\u0015J7\u0010I\u001a\u00020\u00152'\u0010J\u001a#\b\u0001\u0012\u0004\u0012\u00020L\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00160K¢\u0006\u0002\b\u0017H¦@¢\u0006\u0002\u0010MJ\b\u0010N\u001a\u00020\u0015H\u0016J\b\u0010O\u001a\u00020\u0015H\u0016J*\u0010P\u001a\u00020\u00152\u0006\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020T2\u0006\u0010U\u001a\u00020VH\u0016ø\u0001\u0000¢\u0006\u0004\bW\u0010XJ\b\u0010Y\u001a\u00020\u0015H\u0002J\u001a\u0010Z\u001a\u00020\u0015*\u00020L2\u0006\u0010[\u001a\u00020\\H¦@¢\u0006\u0002\u0010]J\u0012\u0010^\u001a\u00020\u0015*\u00020\u000fH\u0082@¢\u0006\u0002\u0010_J\u001a\u0010`\u001a\u00020\u0015*\u00020\u000f2\u0006\u0010a\u001a\u00020bH\u0082@¢\u0006\u0002\u0010cJ\u001a\u0010d\u001a\u00020\u0015*\u00020\u000f2\u0006\u0010a\u001a\u00020eH\u0082@¢\u0006\u0002\u0010fR\u001a\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\fX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u000e\u00100\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000RR\u0010\r\u001a8\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u000e¢\u0006\u0002\b\u0017X\u0086\u000e¢\u0006\u0010\n\u0002\u00105\u001a\u0004\b1\u00102\"\u0004\b3\u00104RR\u0010\u0018\u001a8\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u000e¢\u0006\u0002\b\u0017X\u0086\u000e¢\u0006\u0010\n\u0002\u00105\u001a\u0004\b6\u00102\"\u0004\b7\u00104R\u0012\u00108\u001a\u000209X¦\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;R\u0011\u0010<\u001a\u00020=¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u001a\u0010\u001b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010)\"\u0004\bA\u0010+R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u000e\u0010F\u001a\u00020GX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006g"}, d2 = {"Landroidx/compose/foundation/gestures/AbstractDraggableNode;", "Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/node/PointerInputModifierNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "canDrag", "Lkotlin/Function1;", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "", "enabled", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "startDragImmediately", "Lkotlin/Function0;", "onDragStarted", "Lkotlin/Function3;", "Lkotlinx/coroutines/CoroutineScope;", "Landroidx/compose/ui/geometry/Offset;", "Lkotlin/ParameterName;", androidx.autofill.HintConstants.AUTOFILL_HINT_NAME, "startedPosition", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "onDragStopped", "Landroidx/compose/ui/unit/Velocity;", "velocity", "reverseDirection", "(Lkotlin/jvm/functions/Function1;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Z)V", "_canDrag", "_startDragImmediately", "getCanDrag", "()Lkotlin/jvm/functions/Function1;", "setCanDrag", "(Lkotlin/jvm/functions/Function1;)V", "channel", "Lkotlinx/coroutines/channels/Channel;", "Landroidx/compose/foundation/gestures/DragEvent;", "dragInteraction", "Landroidx/compose/foundation/interaction/DragInteraction$Start;", "getEnabled", "()Z", "setEnabled", "(Z)V", "getInteractionSource", "()Landroidx/compose/foundation/interaction/MutableInteractionSource;", "setInteractionSource", "(Landroidx/compose/foundation/interaction/MutableInteractionSource;)V", "isListeningForEvents", "getOnDragStarted", "()Lkotlin/jvm/functions/Function3;", "setOnDragStarted", "(Lkotlin/jvm/functions/Function3;)V", "Lkotlin/jvm/functions/Function3;", "getOnDragStopped", "setOnDragStopped", "pointerDirectionConfig", "Landroidx/compose/foundation/gestures/PointerDirectionConfig;", "getPointerDirectionConfig", "()Landroidx/compose/foundation/gestures/PointerDirectionConfig;", "pointerInputNode", "Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNode;", "getPointerInputNode", "()Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNode;", "getReverseDirection", "setReverseDirection", "getStartDragImmediately", "()Lkotlin/jvm/functions/Function0;", "setStartDragImmediately", "(Lkotlin/jvm/functions/Function0;)V", "velocityTracker", "Landroidx/compose/ui/input/pointer/util/VelocityTracker;", "disposeInteractionSource", "drag", "block", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/AbstractDragScope;", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onCancelPointerInput", "onDetach", "onPointerEvent", "pointerEvent", "Landroidx/compose/ui/input/pointer/PointerEvent;", "pass", "Landroidx/compose/ui/input/pointer/PointerEventPass;", "bounds", "Landroidx/compose/ui/unit/IntSize;", "onPointerEvent-H0pRuoY", "(Landroidx/compose/ui/input/pointer/PointerEvent;Landroidx/compose/ui/input/pointer/PointerEventPass;J)V", "startListeningForEvents", "draggingBy", "dragDelta", "Landroidx/compose/foundation/gestures/DragEvent$DragDelta;", "(Landroidx/compose/foundation/gestures/AbstractDragScope;Landroidx/compose/foundation/gestures/DragEvent$DragDelta;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processDragCancel", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processDragStart", androidx.core.app.NotificationCompat.CATEGORY_EVENT, "Landroidx/compose/foundation/gestures/DragEvent$DragStarted;", "(Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/foundation/gestures/DragEvent$DragStarted;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processDragStop", "Landroidx/compose/foundation/gestures/DragEvent$DragStopped;", "(Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/foundation/gestures/DragEvent$DragStopped;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class AbstractDraggableNode extends androidx.compose.ui.node.DelegatingNode implements androidx.compose.ui.node.PointerInputModifierNode, androidx.compose.ui.node.CompositionLocalConsumerModifierNode {
    public static final int $stable = 8;
    private kotlin.jvm.functions.Function1<? super androidx.compose.ui.input.pointer.PointerInputChange, java.lang.Boolean> canDrag;
    private androidx.compose.foundation.interaction.DragInteraction.Start dragInteraction;
    private boolean enabled;
    private androidx.compose.foundation.interaction.MutableInteractionSource interactionSource;
    private boolean isListeningForEvents;
    private kotlin.jvm.functions.Function3<? super kotlinx.coroutines.CoroutineScope, ? super androidx.compose.ui.geometry.Offset, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> onDragStarted;
    private kotlin.jvm.functions.Function3<? super kotlinx.coroutines.CoroutineScope, ? super androidx.compose.ui.unit.Velocity, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> onDragStopped;
    private boolean reverseDirection;
    private kotlin.jvm.functions.Function0<java.lang.Boolean> startDragImmediately;
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.input.pointer.PointerInputChange, java.lang.Boolean> _canDrag = new kotlin.jvm.functions.Function1<androidx.compose.ui.input.pointer.PointerInputChange, java.lang.Boolean>() { // from class: androidx.compose.foundation.gestures.AbstractDraggableNode$_canDrag$1
        {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final java.lang.Boolean invoke(androidx.compose.ui.input.pointer.PointerInputChange pointerInputChange) {
            return this.this$0.getCanDrag().invoke(pointerInputChange);
        }
    };
    private final kotlin.jvm.functions.Function0<java.lang.Boolean> _startDragImmediately = new kotlin.jvm.functions.Function0<java.lang.Boolean>() { // from class: androidx.compose.foundation.gestures.AbstractDraggableNode$_startDragImmediately$1
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final java.lang.Boolean invoke() {
            return this.this$0.getStartDragImmediately().invoke();
        }
    };
    private final androidx.compose.ui.input.pointer.util.VelocityTracker velocityTracker = new androidx.compose.ui.input.pointer.util.VelocityTracker();
    private final androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode pointerInputNode = (androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode) delegate(androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.SuspendingPointerInputModifierNode(new androidx.compose.foundation.gestures.AbstractDraggableNode$pointerInputNode$1(this, null)));
    private final kotlinx.coroutines.channels.Channel<androidx.compose.foundation.gestures.DragEvent> channel = kotlinx.coroutines.channels.ChannelKt.Channel$default(Integer.MAX_VALUE, null, null, 6, null);

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.AbstractDraggableNode$processDragCancel$1, reason: invalid class name */
    /* JADX INFO: compiled from: Draggable.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.AbstractDraggableNode", f = "Draggable.kt", i = {0, 0}, l = {554, 557}, m = "processDragCancel", n = {"this", "$this$processDragCancel"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
        java.lang.Object L$0;
        java.lang.Object L$1;
        int label;
        /* synthetic */ java.lang.Object result;

        AnonymousClass1(kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.AbstractDraggableNode.AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return androidx.compose.foundation.gestures.AbstractDraggableNode.this.processDragCancel(null, this);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.AbstractDraggableNode$processDragStart$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Draggable.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.AbstractDraggableNode", f = "Draggable.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {536, 539, 541}, m = "processDragStart", n = {"this", "$this$processDragStart", androidx.core.app.NotificationCompat.CATEGORY_EVENT, "this", "$this$processDragStart", androidx.core.app.NotificationCompat.CATEGORY_EVENT, "interaction"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"})
    static final class C02161 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        java.lang.Object L$3;
        int label;
        /* synthetic */ java.lang.Object result;

        C02161(kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.AbstractDraggableNode.C02161> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return androidx.compose.foundation.gestures.AbstractDraggableNode.this.processDragStart(null, null, this);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.AbstractDraggableNode$processDragStop$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Draggable.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.AbstractDraggableNode", f = "Draggable.kt", i = {0, 0, 0}, l = {546, 549}, m = "processDragStop", n = {"this", "$this$processDragStop", androidx.core.app.NotificationCompat.CATEGORY_EVENT}, s = {"L$0", "L$1", "L$2"})
    static final class C02171 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        int label;
        /* synthetic */ java.lang.Object result;

        C02171(kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.AbstractDraggableNode.C02171> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return androidx.compose.foundation.gestures.AbstractDraggableNode.this.processDragStop(null, null, this);
        }
    }

    public abstract java.lang.Object drag(kotlin.jvm.functions.Function2<? super androidx.compose.foundation.gestures.AbstractDragScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> function2, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation);

    public abstract java.lang.Object draggingBy(androidx.compose.foundation.gestures.AbstractDragScope abstractDragScope, androidx.compose.foundation.gestures.DragEvent.DragDelta dragDelta, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation);

    public final kotlin.jvm.functions.Function1<androidx.compose.ui.input.pointer.PointerInputChange, java.lang.Boolean> getCanDrag() {
        return this.canDrag;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final androidx.compose.foundation.interaction.MutableInteractionSource getInteractionSource() {
        return this.interactionSource;
    }

    public final kotlin.jvm.functions.Function3<kotlinx.coroutines.CoroutineScope, androidx.compose.ui.geometry.Offset, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> getOnDragStarted() {
        return this.onDragStarted;
    }

    public final kotlin.jvm.functions.Function3<kotlinx.coroutines.CoroutineScope, androidx.compose.ui.unit.Velocity, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> getOnDragStopped() {
        return this.onDragStopped;
    }

    public abstract androidx.compose.foundation.gestures.PointerDirectionConfig getPointerDirectionConfig();

    public final androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode getPointerInputNode() {
        return this.pointerInputNode;
    }

    public final boolean getReverseDirection() {
        return this.reverseDirection;
    }

    public final kotlin.jvm.functions.Function0<java.lang.Boolean> getStartDragImmediately() {
        return this.startDragImmediately;
    }

    public final void setCanDrag(kotlin.jvm.functions.Function1<? super androidx.compose.ui.input.pointer.PointerInputChange, java.lang.Boolean> function1) {
        this.canDrag = function1;
    }

    public final void setEnabled(boolean z) {
        this.enabled = z;
    }

    public final void setInteractionSource(androidx.compose.foundation.interaction.MutableInteractionSource mutableInteractionSource) {
        this.interactionSource = mutableInteractionSource;
    }

    public final void setOnDragStarted(kotlin.jvm.functions.Function3<? super kotlinx.coroutines.CoroutineScope, ? super androidx.compose.ui.geometry.Offset, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> function3) {
        this.onDragStarted = function3;
    }

    public final void setOnDragStopped(kotlin.jvm.functions.Function3<? super kotlinx.coroutines.CoroutineScope, ? super androidx.compose.ui.unit.Velocity, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> function3) {
        this.onDragStopped = function3;
    }

    public final void setReverseDirection(boolean z) {
        this.reverseDirection = z;
    }

    public final void setStartDragImmediately(kotlin.jvm.functions.Function0<java.lang.Boolean> function0) {
        this.startDragImmediately = function0;
    }

    public AbstractDraggableNode(kotlin.jvm.functions.Function1<? super androidx.compose.ui.input.pointer.PointerInputChange, java.lang.Boolean> function1, boolean z, androidx.compose.foundation.interaction.MutableInteractionSource mutableInteractionSource, kotlin.jvm.functions.Function0<java.lang.Boolean> function0, kotlin.jvm.functions.Function3<? super kotlinx.coroutines.CoroutineScope, ? super androidx.compose.ui.geometry.Offset, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> function3, kotlin.jvm.functions.Function3<? super kotlinx.coroutines.CoroutineScope, ? super androidx.compose.ui.unit.Velocity, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> function4, boolean z2) {
        this.canDrag = function1;
        this.enabled = z;
        this.interactionSource = mutableInteractionSource;
        this.startDragImmediately = function0;
        this.onDragStarted = function3;
        this.onDragStopped = function4;
        this.reverseDirection = z2;
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.AbstractDraggableNode$startListeningForEvents$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Draggable.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.AbstractDraggableNode$startListeningForEvents$1", f = "Draggable.kt", i = {0, 0, 1, 1, 2, 2, 3, 4, 5}, l = {431, 433, 435, 442, 444, 447}, m = "invokeSuspend", n = {"$this$launch", androidx.core.app.NotificationCompat.CATEGORY_EVENT, "$this$launch", androidx.core.app.NotificationCompat.CATEGORY_EVENT, "$this$launch", androidx.core.app.NotificationCompat.CATEGORY_EVENT, "$this$launch", "$this$launch", "$this$launch"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$0", "L$0"})
    static final class C02181 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        private /* synthetic */ java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        int label;

        C02181(kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.AbstractDraggableNode.C02181> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
            androidx.compose.foundation.gestures.AbstractDraggableNode.C02181 c02181 = androidx.compose.foundation.gestures.AbstractDraggableNode.this.new C02181(continuation);
            c02181.L$0 = obj;
            return c02181;
        }

        @Override // kotlin.jvm.functions.Function2
        public final java.lang.Object invoke(kotlinx.coroutines.CoroutineScope coroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
            return ((androidx.compose.foundation.gestures.AbstractDraggableNode.C02181) create(coroutineScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x006b  */
        /* JADX WARN: Code duplicated, block: B:25:0x0088 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:26:0x0089  */
        /* JADX WARN: Code duplicated, block: B:29:0x0097  */
        /* JADX WARN: Code duplicated, block: B:31:0x00af A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:32:0x00b0  */
        /* JADX WARN: Code duplicated, block: B:35:0x00cc A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:36:0x00cd  */
        /* JADX WARN: Code duplicated, block: B:39:0x00d4 A[Catch: CancellationException -> 0x010c, TryCatch #0 {CancellationException -> 0x010c, blocks: (B:37:0x00ce, B:39:0x00d4, B:42:0x00f0, B:44:0x00f6), top: B:58:0x00ce }] */
        /* JADX WARN: Code duplicated, block: B:41:0x00ef A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:42:0x00f0 A[Catch: CancellationException -> 0x010c, TryCatch #0 {CancellationException -> 0x010c, blocks: (B:37:0x00ce, B:39:0x00d4, B:42:0x00f0, B:44:0x00f6), top: B:58:0x00ce }] */
        /* JADX WARN: Code duplicated, block: B:44:0x00f6 A[Catch: CancellationException -> 0x010c, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x010c, blocks: (B:37:0x00ce, B:39:0x00d4, B:42:0x00f0, B:44:0x00f6), top: B:58:0x00ce }] */
        /* JADX WARN: Code duplicated, block: B:46:0x0108 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:54:0x0124  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x0109 -> B:21:0x0065). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x0124 -> B:21:0x0065). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                Method dump skipped, instruction units count: 318
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.AbstractDraggableNode.C02181.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.AbstractDraggableNode$startListeningForEvents$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: Draggable.kt */
        @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/AbstractDragScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.AbstractDraggableNode$startListeningForEvents$1$1", f = "Draggable.kt", i = {0, 1}, l = {437, 438}, m = "invokeSuspend", n = {"$this$drag", "$this$drag"}, s = {"L$0", "L$0"})
        static final class C00161 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.foundation.gestures.AbstractDragScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            final /* synthetic */ kotlin.jvm.internal.Ref.ObjectRef<androidx.compose.foundation.gestures.DragEvent> $event;
            private /* synthetic */ java.lang.Object L$0;
            java.lang.Object L$1;
            int label;
            final /* synthetic */ androidx.compose.foundation.gestures.AbstractDraggableNode this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00161(kotlin.jvm.internal.Ref.ObjectRef<androidx.compose.foundation.gestures.DragEvent> objectRef, androidx.compose.foundation.gestures.AbstractDraggableNode abstractDraggableNode, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.AbstractDraggableNode.C02181.C00161> continuation) {
                super(2, continuation);
                this.$event = objectRef;
                this.this$0 = abstractDraggableNode;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
                androidx.compose.foundation.gestures.AbstractDraggableNode.C02181.C00161 c00161 = new androidx.compose.foundation.gestures.AbstractDraggableNode.C02181.C00161(this.$event, this.this$0, continuation);
                c00161.L$0 = obj;
                return c00161;
            }

            @Override // kotlin.jvm.functions.Function2
            public final java.lang.Object invoke(androidx.compose.foundation.gestures.AbstractDragScope abstractDragScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
                return ((androidx.compose.foundation.gestures.AbstractDraggableNode.C02181.C00161) create(abstractDragScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:25:0x008a A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:26:0x008b  */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x008b -> B:27:0x0091). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object obj) {
                androidx.compose.foundation.gestures.AbstractDragScope abstractDragScope;
                androidx.compose.foundation.gestures.AbstractDraggableNode.C02181.C00161 c00161;
                androidx.compose.foundation.gestures.AbstractDragScope abstractDragScope2;
                kotlin.jvm.internal.Ref.ObjectRef<androidx.compose.foundation.gestures.DragEvent> objectRef;
                java.lang.Object objReceive;
                androidx.compose.foundation.gestures.AbstractDraggableNode.C02181.C00161 c00162;
                T t;
                androidx.compose.foundation.gestures.AbstractDragScope abstractDragScope3;
                kotlin.jvm.internal.Ref.ObjectRef<androidx.compose.foundation.gestures.DragEvent> objectRef2;
                java.lang.Object obj2;
                java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    kotlin.ResultKt.throwOnFailure(obj);
                    abstractDragScope = (androidx.compose.foundation.gestures.AbstractDragScope) this.L$0;
                    c00161 = this;
                    if ((c00161.$event.element instanceof androidx.compose.foundation.gestures.DragEvent.DragStopped) && !(c00161.$event.element instanceof androidx.compose.foundation.gestures.DragEvent.DragCancelled)) {
                        androidx.compose.foundation.gestures.DragEvent dragEvent = c00161.$event.element;
                        if ((dragEvent instanceof androidx.compose.foundation.gestures.DragEvent.DragDelta ? (androidx.compose.foundation.gestures.DragEvent.DragDelta) dragEvent : null) != null) {
                            androidx.compose.foundation.gestures.AbstractDraggableNode abstractDraggableNode = c00161.this$0;
                            androidx.compose.foundation.gestures.DragEvent dragEvent2 = c00161.$event.element;
                            kotlin.jvm.internal.Intrinsics.checkNotNull(dragEvent2, "null cannot be cast to non-null type androidx.compose.foundation.gestures.DragEvent.DragDelta");
                            c00161.L$0 = abstractDragScope;
                            c00161.L$1 = null;
                            c00161.label = 1;
                            if (abstractDraggableNode.draggingBy(abstractDragScope, (androidx.compose.foundation.gestures.DragEvent.DragDelta) dragEvent2, c00161) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        abstractDragScope2 = abstractDragScope;
                        objectRef = c00161.$event;
                        c00161.L$0 = abstractDragScope2;
                        c00161.L$1 = objectRef;
                        c00161.label = 2;
                        objReceive = c00161.this$0.channel.receive(c00161);
                        if (objReceive == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        java.lang.Object obj3 = coroutine_suspended;
                        c00162 = c00161;
                        t = objReceive;
                        abstractDragScope3 = abstractDragScope2;
                        objectRef2 = objectRef;
                        obj2 = obj3;
                    } else {
                        return kotlin.Unit.INSTANCE;
                    }
                } else if (i == 1) {
                    abstractDragScope = (androidx.compose.foundation.gestures.AbstractDragScope) this.L$0;
                    kotlin.ResultKt.throwOnFailure(obj);
                    c00161 = this;
                    abstractDragScope2 = abstractDragScope;
                    objectRef = c00161.$event;
                    c00161.L$0 = abstractDragScope2;
                    c00161.L$1 = objectRef;
                    c00161.label = 2;
                    objReceive = c00161.this$0.channel.receive(c00161);
                    if (objReceive == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    java.lang.Object obj4 = coroutine_suspended;
                    c00162 = c00161;
                    t = objReceive;
                    abstractDragScope3 = abstractDragScope2;
                    objectRef2 = objectRef;
                    obj2 = obj4;
                } else {
                    if (i != 2) {
                        throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.jvm.internal.Ref.ObjectRef<androidx.compose.foundation.gestures.DragEvent> objectRef3 = (kotlin.jvm.internal.Ref.ObjectRef) this.L$1;
                    androidx.compose.foundation.gestures.AbstractDragScope abstractDragScope4 = (androidx.compose.foundation.gestures.AbstractDragScope) this.L$0;
                    kotlin.ResultKt.throwOnFailure(obj);
                    abstractDragScope3 = abstractDragScope4;
                    objectRef2 = objectRef3;
                    obj2 = coroutine_suspended;
                    c00162 = this;
                    t = obj;
                }
                objectRef2.element = t;
                c00161 = c00162;
                coroutine_suspended = obj2;
                abstractDragScope = abstractDragScope3;
                if (c00161.$event.element instanceof androidx.compose.foundation.gestures.DragEvent.DragStopped) {
                }
                return kotlin.Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startListeningForEvents() {
        this.isListeningForEvents = true;
        kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), null, null, new androidx.compose.foundation.gestures.AbstractDraggableNode.C02181(null), 3, null);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onDetach() {
        this.isListeningForEvents = false;
        disposeInteractionSource();
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    /* JADX INFO: renamed from: onPointerEvent-H0pRuoY */
    public void mo242onPointerEventH0pRuoY(androidx.compose.ui.input.pointer.PointerEvent pointerEvent, androidx.compose.ui.input.pointer.PointerEventPass pass, long bounds) {
        this.pointerInputNode.mo242onPointerEventH0pRuoY(pointerEvent, pass, bounds);
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public void onCancelPointerInput() {
        this.pointerInputNode.onCancelPointerInput();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:35:0x00c2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final java.lang.Object processDragStart(kotlinx.coroutines.CoroutineScope coroutineScope, androidx.compose.foundation.gestures.DragEvent.DragStarted dragStarted, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
        androidx.compose.foundation.gestures.AbstractDraggableNode.C02161 c02161;
        androidx.compose.foundation.gestures.AbstractDraggableNode abstractDraggableNode;
        androidx.compose.foundation.interaction.MutableInteractionSource mutableInteractionSource;
        androidx.compose.foundation.interaction.DragInteraction.Start start;
        androidx.compose.foundation.gestures.AbstractDraggableNode abstractDraggableNode2;
        kotlinx.coroutines.CoroutineScope coroutineScope2;
        androidx.compose.foundation.interaction.DragInteraction.Start start2;
        kotlin.jvm.functions.Function3<? super kotlinx.coroutines.CoroutineScope, ? super androidx.compose.ui.geometry.Offset, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> function3;
        androidx.compose.ui.geometry.Offset offsetM3222boximpl;
        if (continuation instanceof androidx.compose.foundation.gestures.AbstractDraggableNode.C02161) {
            c02161 = (androidx.compose.foundation.gestures.AbstractDraggableNode.C02161) continuation;
            if ((c02161.label & Integer.MIN_VALUE) != 0) {
                c02161.label -= Integer.MIN_VALUE;
            } else {
                c02161 = new androidx.compose.foundation.gestures.AbstractDraggableNode.C02161(continuation);
            }
        } else {
            c02161 = new androidx.compose.foundation.gestures.AbstractDraggableNode.C02161(continuation);
        }
        java.lang.Object obj = c02161.result;
        java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c02161.label;
        if (i != 0) {
            if (i == 1) {
                androidx.compose.foundation.gestures.DragEvent.DragStarted dragStarted2 = (androidx.compose.foundation.gestures.DragEvent.DragStarted) c02161.L$2;
                kotlinx.coroutines.CoroutineScope coroutineScope3 = (kotlinx.coroutines.CoroutineScope) c02161.L$1;
                abstractDraggableNode = (androidx.compose.foundation.gestures.AbstractDraggableNode) c02161.L$0;
                kotlin.ResultKt.throwOnFailure(obj);
                dragStarted = dragStarted2;
                coroutineScope = coroutineScope3;
            } else if (i == 2) {
                start2 = (androidx.compose.foundation.interaction.DragInteraction.Start) c02161.L$3;
                dragStarted = (androidx.compose.foundation.gestures.DragEvent.DragStarted) c02161.L$2;
                coroutineScope2 = (kotlinx.coroutines.CoroutineScope) c02161.L$1;
                abstractDraggableNode2 = (androidx.compose.foundation.gestures.AbstractDraggableNode) c02161.L$0;
                kotlin.ResultKt.throwOnFailure(obj);
                start = start2;
                coroutineScope = coroutineScope2;
                abstractDraggableNode = abstractDraggableNode2;
                abstractDraggableNode.dragInteraction = start;
                function3 = abstractDraggableNode.onDragStarted;
                offsetM3222boximpl = androidx.compose.ui.geometry.Offset.m3222boximpl(dragStarted.getStartPoint());
                c02161.L$0 = null;
                c02161.L$1 = null;
                c02161.L$2 = null;
                c02161.L$3 = null;
                c02161.label = 3;
                if (function3.invoke(coroutineScope, offsetM3222boximpl, c02161) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 3) {
                    throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.ResultKt.throwOnFailure(obj);
            }
            return kotlin.Unit.INSTANCE;
        }
        kotlin.ResultKt.throwOnFailure(obj);
        androidx.compose.foundation.interaction.DragInteraction.Start start3 = this.dragInteraction;
        if (start3 != null && (mutableInteractionSource = this.interactionSource) != null) {
            androidx.compose.foundation.interaction.DragInteraction.Cancel cancel = new androidx.compose.foundation.interaction.DragInteraction.Cancel(start3);
            c02161.L$0 = this;
            c02161.L$1 = coroutineScope;
            c02161.L$2 = dragStarted;
            c02161.label = 1;
            if (mutableInteractionSource.emit(cancel, c02161) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        abstractDraggableNode = this;
        start = new androidx.compose.foundation.interaction.DragInteraction.Start();
        androidx.compose.foundation.interaction.MutableInteractionSource mutableInteractionSource2 = abstractDraggableNode.interactionSource;
        if (mutableInteractionSource2 != null) {
            c02161.L$0 = abstractDraggableNode;
            c02161.L$1 = coroutineScope;
            c02161.L$2 = dragStarted;
            c02161.L$3 = start;
            c02161.label = 2;
            if (mutableInteractionSource2.emit(start, c02161) == coroutine_suspended) {
                return coroutine_suspended;
            }
            abstractDraggableNode2 = abstractDraggableNode;
            coroutineScope2 = coroutineScope;
            start2 = start;
            start = start2;
            coroutineScope = coroutineScope2;
            abstractDraggableNode = abstractDraggableNode2;
        }
        abstractDraggableNode.dragInteraction = start;
        function3 = abstractDraggableNode.onDragStarted;
        offsetM3222boximpl = androidx.compose.ui.geometry.Offset.m3222boximpl(dragStarted.getStartPoint());
        c02161.L$0 = null;
        c02161.L$1 = null;
        c02161.L$2 = null;
        c02161.L$3 = null;
        c02161.label = 3;
        if (function3.invoke(coroutineScope, offsetM3222boximpl, c02161) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x0087 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final java.lang.Object processDragStop(kotlinx.coroutines.CoroutineScope coroutineScope, androidx.compose.foundation.gestures.DragEvent.DragStopped dragStopped, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
        androidx.compose.foundation.gestures.AbstractDraggableNode.C02171 c02171;
        androidx.compose.foundation.gestures.AbstractDraggableNode abstractDraggableNode;
        kotlin.jvm.functions.Function3<? super kotlinx.coroutines.CoroutineScope, ? super androidx.compose.ui.unit.Velocity, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> function3;
        androidx.compose.ui.unit.Velocity velocityM6021boximpl;
        if (continuation instanceof androidx.compose.foundation.gestures.AbstractDraggableNode.C02171) {
            c02171 = (androidx.compose.foundation.gestures.AbstractDraggableNode.C02171) continuation;
            if ((c02171.label & Integer.MIN_VALUE) != 0) {
                c02171.label -= Integer.MIN_VALUE;
            } else {
                c02171 = new androidx.compose.foundation.gestures.AbstractDraggableNode.C02171(continuation);
            }
        } else {
            c02171 = new androidx.compose.foundation.gestures.AbstractDraggableNode.C02171(continuation);
        }
        java.lang.Object obj = c02171.result;
        java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c02171.label;
        if (i == 0) {
            kotlin.ResultKt.throwOnFailure(obj);
            androidx.compose.foundation.interaction.DragInteraction.Start start = this.dragInteraction;
            if (start != null) {
                androidx.compose.foundation.interaction.MutableInteractionSource mutableInteractionSource = this.interactionSource;
                if (mutableInteractionSource != null) {
                    androidx.compose.foundation.interaction.DragInteraction.Stop stop = new androidx.compose.foundation.interaction.DragInteraction.Stop(start);
                    c02171.L$0 = this;
                    c02171.L$1 = coroutineScope;
                    c02171.L$2 = dragStopped;
                    c02171.label = 1;
                    if (mutableInteractionSource.emit(stop, c02171) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                abstractDraggableNode = this;
            } else {
                abstractDraggableNode = this;
            }
            function3 = abstractDraggableNode.onDragStopped;
            velocityM6021boximpl = androidx.compose.ui.unit.Velocity.m6021boximpl(dragStopped.getVelocity());
            c02171.L$0 = null;
            c02171.L$1 = null;
            c02171.L$2 = null;
            c02171.label = 2;
            if (function3.invoke(coroutineScope, velocityM6021boximpl, c02171) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return kotlin.Unit.INSTANCE;
        }
        if (i == 1) {
            androidx.compose.foundation.gestures.DragEvent.DragStopped dragStopped2 = (androidx.compose.foundation.gestures.DragEvent.DragStopped) c02171.L$2;
            kotlinx.coroutines.CoroutineScope coroutineScope2 = (kotlinx.coroutines.CoroutineScope) c02171.L$1;
            abstractDraggableNode = (androidx.compose.foundation.gestures.AbstractDraggableNode) c02171.L$0;
            kotlin.ResultKt.throwOnFailure(obj);
            dragStopped = dragStopped2;
            coroutineScope = coroutineScope2;
        } else {
            if (i != 2) {
                throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.ResultKt.throwOnFailure(obj);
        }
        return kotlin.Unit.INSTANCE;
        abstractDraggableNode.dragInteraction = null;
        function3 = abstractDraggableNode.onDragStopped;
        velocityM6021boximpl = androidx.compose.ui.unit.Velocity.m6021boximpl(dragStopped.getVelocity());
        c02171.L$0 = null;
        c02171.L$1 = null;
        c02171.L$2 = null;
        c02171.label = 2;
        if (function3.invoke(coroutineScope, velocityM6021boximpl, c02171) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x007e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final java.lang.Object processDragCancel(kotlinx.coroutines.CoroutineScope coroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
        androidx.compose.foundation.gestures.AbstractDraggableNode.AnonymousClass1 anonymousClass1;
        androidx.compose.foundation.gestures.AbstractDraggableNode abstractDraggableNode;
        kotlin.jvm.functions.Function3<? super kotlinx.coroutines.CoroutineScope, ? super androidx.compose.ui.unit.Velocity, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> function3;
        androidx.compose.ui.unit.Velocity velocityM6021boximpl;
        if (continuation instanceof androidx.compose.foundation.gestures.AbstractDraggableNode.AnonymousClass1) {
            anonymousClass1 = (androidx.compose.foundation.gestures.AbstractDraggableNode.AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new androidx.compose.foundation.gestures.AbstractDraggableNode.AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new androidx.compose.foundation.gestures.AbstractDraggableNode.AnonymousClass1(continuation);
        }
        java.lang.Object obj = anonymousClass1.result;
        java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            kotlin.ResultKt.throwOnFailure(obj);
            androidx.compose.foundation.interaction.DragInteraction.Start start = this.dragInteraction;
            if (start != null) {
                androidx.compose.foundation.interaction.MutableInteractionSource mutableInteractionSource = this.interactionSource;
                if (mutableInteractionSource != null) {
                    androidx.compose.foundation.interaction.DragInteraction.Cancel cancel = new androidx.compose.foundation.interaction.DragInteraction.Cancel(start);
                    anonymousClass1.L$0 = this;
                    anonymousClass1.L$1 = coroutineScope;
                    anonymousClass1.label = 1;
                    if (mutableInteractionSource.emit(cancel, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                abstractDraggableNode = this;
            } else {
                abstractDraggableNode = this;
            }
            function3 = abstractDraggableNode.onDragStopped;
            velocityM6021boximpl = androidx.compose.ui.unit.Velocity.m6021boximpl(androidx.compose.ui.unit.Velocity.INSTANCE.m6041getZero9UxMQ8M());
            anonymousClass1.L$0 = null;
            anonymousClass1.L$1 = null;
            anonymousClass1.label = 2;
            if (function3.invoke(coroutineScope, velocityM6021boximpl, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return kotlin.Unit.INSTANCE;
        }
        if (i == 1) {
            coroutineScope = (kotlinx.coroutines.CoroutineScope) anonymousClass1.L$1;
            abstractDraggableNode = (androidx.compose.foundation.gestures.AbstractDraggableNode) anonymousClass1.L$0;
            kotlin.ResultKt.throwOnFailure(obj);
        } else {
            if (i != 2) {
                throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.ResultKt.throwOnFailure(obj);
        }
        return kotlin.Unit.INSTANCE;
        abstractDraggableNode.dragInteraction = null;
        function3 = abstractDraggableNode.onDragStopped;
        velocityM6021boximpl = androidx.compose.ui.unit.Velocity.m6021boximpl(androidx.compose.ui.unit.Velocity.INSTANCE.m6041getZero9UxMQ8M());
        anonymousClass1.L$0 = null;
        anonymousClass1.L$1 = null;
        anonymousClass1.label = 2;
        if (function3.invoke(coroutineScope, velocityM6021boximpl, anonymousClass1) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return kotlin.Unit.INSTANCE;
    }

    public final void disposeInteractionSource() {
        androidx.compose.foundation.interaction.DragInteraction.Start start = this.dragInteraction;
        if (start != null) {
            androidx.compose.foundation.interaction.MutableInteractionSource mutableInteractionSource = this.interactionSource;
            if (mutableInteractionSource != null) {
                mutableInteractionSource.tryEmit(new androidx.compose.foundation.interaction.DragInteraction.Cancel(start));
            }
            this.dragInteraction = null;
        }
    }
}
