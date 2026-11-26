package androidx.compose.ui.input.nestedscroll;

/* JADX INFO: compiled from: NestedScrollNode.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u001cH\u0016J#\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001fH\u0096@ø\u0001\u0000¢\u0006\u0004\b\"\u0010#J*\u0010$\u001a\u00020%2\u0006\u0010 \u001a\u00020%2\u0006\u0010!\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0016ø\u0001\u0000¢\u0006\u0004\b(\u0010)J\u001b\u0010*\u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001fH\u0096@ø\u0001\u0000¢\u0006\u0004\b+\u0010,J\"\u0010-\u001a\u00020%2\u0006\u0010!\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0016ø\u0001\u0000¢\u0006\u0004\b.\u0010/J\b\u00100\u001a\u00020\u001cH\u0002J\u0012\u00101\u001a\u00020\u001c2\b\u00102\u001a\u0004\u0018\u00010\u0007H\u0002J\b\u00103\u001a\u00020\u001cH\u0002J\u001f\u00104\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0002\b5R\u001a\u0010\u0005\u001a\u00020\u0002X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\nR\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u0017X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00066"}, d2 = {"Landroidx/compose/ui/input/nestedscroll/NestedScrollNode;", "Landroidx/compose/ui/modifier/ModifierLocalModifierNode;", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "Landroidx/compose/ui/node/DelegatableNode;", "Landroidx/compose/ui/Modifier$Node;", "connection", "dispatcher", "Landroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;", "(Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;Landroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;)V", "getConnection", "()Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "setConnection", "(Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;)V", "nestedCoroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "getNestedCoroutineScope", "()Lkotlinx/coroutines/CoroutineScope;", "parentConnection", "getParentConnection", "parentModifierLocal", "getParentModifierLocal", "()Landroidx/compose/ui/input/nestedscroll/NestedScrollNode;", "providedValues", "Landroidx/compose/ui/modifier/ModifierLocalMap;", "getProvidedValues", "()Landroidx/compose/ui/modifier/ModifierLocalMap;", "resolvedDispatcher", "onAttach", "", "onDetach", "onPostFling", "Landroidx/compose/ui/unit/Velocity;", "consumed", "available", "onPostFling-RZ2iAVY", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPostScroll", "Landroidx/compose/ui/geometry/Offset;", "source", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "onPostScroll-DzOQY0M", "(JJI)J", "onPreFling", "onPreFling-QWom1Mo", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPreScroll", "onPreScroll-OzD1aCk", "(JI)J", "resetDispatcherFields", "updateDispatcher", "newDispatcher", "updateDispatcherFields", "updateNode", "updateNode$ui_release", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class NestedScrollNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.modifier.ModifierLocalModifierNode, androidx.compose.ui.input.nestedscroll.NestedScrollConnection, androidx.compose.ui.node.DelegatableNode {
    public static final int $stable = 8;
    private androidx.compose.ui.input.nestedscroll.NestedScrollConnection connection;
    private final androidx.compose.ui.modifier.ModifierLocalMap providedValues;
    private androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher resolvedDispatcher;

    public final androidx.compose.ui.input.nestedscroll.NestedScrollConnection getConnection() {
        return this.connection;
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalModifierNode
    public androidx.compose.ui.modifier.ModifierLocalMap getProvidedValues() {
        return this.providedValues;
    }

    public final void setConnection(androidx.compose.ui.input.nestedscroll.NestedScrollConnection nestedScrollConnection) {
        this.connection = nestedScrollConnection;
    }

    public NestedScrollNode(androidx.compose.ui.input.nestedscroll.NestedScrollConnection nestedScrollConnection, androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher nestedScrollDispatcher) {
        this.connection = nestedScrollConnection;
        this.resolvedDispatcher = nestedScrollDispatcher == null ? new androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher() : nestedScrollDispatcher;
        this.providedValues = androidx.compose.ui.modifier.ModifierLocalModifierNodeKt.modifierLocalMapOf(kotlin.TuplesKt.to(androidx.compose.ui.input.nestedscroll.NestedScrollNodeKt.getModifierLocalNestedScroll(), this));
    }

    private final androidx.compose.ui.input.nestedscroll.NestedScrollNode getParentModifierLocal() {
        if (getIsAttached()) {
            return (androidx.compose.ui.input.nestedscroll.NestedScrollNode) getCurrent(androidx.compose.ui.input.nestedscroll.NestedScrollNodeKt.getModifierLocalNestedScroll());
        }
        return null;
    }

    private final androidx.compose.ui.input.nestedscroll.NestedScrollConnection getParentConnection() {
        if (getIsAttached()) {
            return (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) getCurrent(androidx.compose.ui.input.nestedscroll.NestedScrollNodeKt.getModifierLocalNestedScroll());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final kotlinx.coroutines.CoroutineScope getNestedCoroutineScope() {
        kotlinx.coroutines.CoroutineScope scope$ui_release;
        androidx.compose.ui.input.nestedscroll.NestedScrollNode parentModifierLocal = getParentModifierLocal();
        if ((parentModifierLocal == null || (scope$ui_release = parentModifierLocal.getNestedCoroutineScope()) == null) && (scope$ui_release = this.resolvedDispatcher.getScope()) == null) {
            throw new java.lang.IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
        }
        return scope$ui_release;
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: onPreScroll-OzD1aCk */
    public long mo465onPreScrollOzD1aCk(long available, int source) {
        androidx.compose.ui.input.nestedscroll.NestedScrollConnection parentConnection = getParentConnection();
        long jMo465onPreScrollOzD1aCk = parentConnection != null ? parentConnection.mo465onPreScrollOzD1aCk(available, source) : androidx.compose.ui.geometry.Offset.INSTANCE.m3249getZeroF1C5BW0();
        return androidx.compose.ui.geometry.Offset.m3238plusMKHz9U(jMo465onPreScrollOzD1aCk, this.connection.mo465onPreScrollOzD1aCk(androidx.compose.ui.geometry.Offset.m3237minusMKHz9U(available, jMo465onPreScrollOzD1aCk), source));
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: onPostScroll-DzOQY0M */
    public long mo464onPostScrollDzOQY0M(long consumed, long available, int source) {
        long jM3249getZeroF1C5BW0;
        long jMo464onPostScrollDzOQY0M = this.connection.mo464onPostScrollDzOQY0M(consumed, available, source);
        androidx.compose.ui.input.nestedscroll.NestedScrollConnection parentConnection = getParentConnection();
        if (parentConnection != null) {
            jM3249getZeroF1C5BW0 = parentConnection.mo464onPostScrollDzOQY0M(androidx.compose.ui.geometry.Offset.m3238plusMKHz9U(consumed, jMo464onPostScrollDzOQY0M), androidx.compose.ui.geometry.Offset.m3237minusMKHz9U(available, jMo464onPostScrollDzOQY0M), source);
        } else {
            jM3249getZeroF1C5BW0 = androidx.compose.ui.geometry.Offset.INSTANCE.m3249getZeroF1C5BW0();
        }
        return androidx.compose.ui.geometry.Offset.m3238plusMKHz9U(jMo464onPostScrollDzOQY0M, jM3249getZeroF1C5BW0);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: onPreFling-QWom1Mo */
    public java.lang.Object mo705onPreFlingQWom1Mo(long j, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity> continuation) {
        androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPreFling$1 nestedScrollNode$onPreFling$1;
        long jM6041getZero9UxMQ8M;
        androidx.compose.ui.input.nestedscroll.NestedScrollNode nestedScrollNode;
        long j2;
        if (continuation instanceof androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPreFling$1) {
            nestedScrollNode$onPreFling$1 = (androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPreFling$1) continuation;
            if ((nestedScrollNode$onPreFling$1.label & Integer.MIN_VALUE) != 0) {
                nestedScrollNode$onPreFling$1.label -= Integer.MIN_VALUE;
            } else {
                nestedScrollNode$onPreFling$1 = new androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPreFling$1(this, continuation);
            }
        } else {
            nestedScrollNode$onPreFling$1 = new androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPreFling$1(this, continuation);
        }
        java.lang.Object objMo705onPreFlingQWom1Mo = nestedScrollNode$onPreFling$1.result;
        java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = nestedScrollNode$onPreFling$1.label;
        if (i == 0) {
            kotlin.ResultKt.throwOnFailure(objMo705onPreFlingQWom1Mo);
            androidx.compose.ui.input.nestedscroll.NestedScrollConnection parentConnection = getParentConnection();
            if (parentConnection != null) {
                nestedScrollNode$onPreFling$1.L$0 = this;
                nestedScrollNode$onPreFling$1.J$0 = j;
                nestedScrollNode$onPreFling$1.label = 1;
                objMo705onPreFlingQWom1Mo = parentConnection.mo705onPreFlingQWom1Mo(j, nestedScrollNode$onPreFling$1);
                if (objMo705onPreFlingQWom1Mo == coroutine_suspended) {
                    return coroutine_suspended;
                }
                nestedScrollNode = this;
            } else {
                jM6041getZero9UxMQ8M = androidx.compose.ui.unit.Velocity.INSTANCE.m6041getZero9UxMQ8M();
                nestedScrollNode = this;
            }
            long j3 = j;
            j2 = jM6041getZero9UxMQ8M;
            androidx.compose.ui.input.nestedscroll.NestedScrollConnection nestedScrollConnection = nestedScrollNode.connection;
            long jM6033minusAH228Gc = androidx.compose.ui.unit.Velocity.m6033minusAH228Gc(j3, j2);
            nestedScrollNode$onPreFling$1.L$0 = null;
            nestedScrollNode$onPreFling$1.J$0 = j2;
            nestedScrollNode$onPreFling$1.label = 2;
            objMo705onPreFlingQWom1Mo = nestedScrollConnection.mo705onPreFlingQWom1Mo(jM6033minusAH228Gc, nestedScrollNode$onPreFling$1);
            if (objMo705onPreFlingQWom1Mo == coroutine_suspended) {
                return coroutine_suspended;
            }
            return androidx.compose.ui.unit.Velocity.m6021boximpl(androidx.compose.ui.unit.Velocity.m6034plusAH228Gc(j2, ((androidx.compose.ui.unit.Velocity) objMo705onPreFlingQWom1Mo).getPackedValue()));
        }
        if (i == 1) {
            j = nestedScrollNode$onPreFling$1.J$0;
            nestedScrollNode = (androidx.compose.ui.input.nestedscroll.NestedScrollNode) nestedScrollNode$onPreFling$1.L$0;
            kotlin.ResultKt.throwOnFailure(objMo705onPreFlingQWom1Mo);
        } else {
            if (i != 2) {
                throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j2 = nestedScrollNode$onPreFling$1.J$0;
            kotlin.ResultKt.throwOnFailure(objMo705onPreFlingQWom1Mo);
        }
        return androidx.compose.ui.unit.Velocity.m6021boximpl(androidx.compose.ui.unit.Velocity.m6034plusAH228Gc(j2, ((androidx.compose.ui.unit.Velocity) objMo705onPreFlingQWom1Mo).getPackedValue()));
        jM6041getZero9UxMQ8M = ((androidx.compose.ui.unit.Velocity) objMo705onPreFlingQWom1Mo).getPackedValue();
        long j4 = j;
        j2 = jM6041getZero9UxMQ8M;
        androidx.compose.ui.input.nestedscroll.NestedScrollConnection nestedScrollConnection2 = nestedScrollNode.connection;
        long jM6033minusAH228Gc2 = androidx.compose.ui.unit.Velocity.m6033minusAH228Gc(j4, j2);
        nestedScrollNode$onPreFling$1.L$0 = null;
        nestedScrollNode$onPreFling$1.J$0 = j2;
        nestedScrollNode$onPreFling$1.label = 2;
        objMo705onPreFlingQWom1Mo = nestedScrollConnection2.mo705onPreFlingQWom1Mo(jM6033minusAH228Gc2, nestedScrollNode$onPreFling$1);
        if (objMo705onPreFlingQWom1Mo == coroutine_suspended) {
            return coroutine_suspended;
        }
        return androidx.compose.ui.unit.Velocity.m6021boximpl(androidx.compose.ui.unit.Velocity.m6034plusAH228Gc(j2, ((androidx.compose.ui.unit.Velocity) objMo705onPreFlingQWom1Mo).getPackedValue()));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: onPostFling-RZ2iAVY */
    public java.lang.Object mo463onPostFlingRZ2iAVY(long j, long j2, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity> continuation) {
        androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPostFling$1 nestedScrollNode$onPostFling$1;
        long j3;
        long j4;
        androidx.compose.ui.input.nestedscroll.NestedScrollNode nestedScrollNode;
        long j5;
        long jM6041getZero9UxMQ8M;
        long j6;
        if (continuation instanceof androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPostFling$1) {
            nestedScrollNode$onPostFling$1 = (androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPostFling$1) continuation;
            if ((nestedScrollNode$onPostFling$1.label & Integer.MIN_VALUE) != 0) {
                nestedScrollNode$onPostFling$1.label -= Integer.MIN_VALUE;
            } else {
                nestedScrollNode$onPostFling$1 = new androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPostFling$1(this, continuation);
            }
        } else {
            nestedScrollNode$onPostFling$1 = new androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPostFling$1(this, continuation);
        }
        java.lang.Object objMo463onPostFlingRZ2iAVY = nestedScrollNode$onPostFling$1.result;
        java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = nestedScrollNode$onPostFling$1.label;
        if (i == 0) {
            kotlin.ResultKt.throwOnFailure(objMo463onPostFlingRZ2iAVY);
            androidx.compose.ui.input.nestedscroll.NestedScrollConnection nestedScrollConnection = this.connection;
            nestedScrollNode$onPostFling$1.L$0 = this;
            j3 = j;
            nestedScrollNode$onPostFling$1.J$0 = j3;
            j4 = j2;
            nestedScrollNode$onPostFling$1.J$1 = j4;
            nestedScrollNode$onPostFling$1.label = 1;
            objMo463onPostFlingRZ2iAVY = nestedScrollConnection.mo463onPostFlingRZ2iAVY(j, j2, nestedScrollNode$onPostFling$1);
            if (objMo463onPostFlingRZ2iAVY == coroutine_suspended) {
                return coroutine_suspended;
            }
            nestedScrollNode = this;
        } else {
            if (i == 1) {
                long j7 = nestedScrollNode$onPostFling$1.J$1;
                long j8 = nestedScrollNode$onPostFling$1.J$0;
                nestedScrollNode = (androidx.compose.ui.input.nestedscroll.NestedScrollNode) nestedScrollNode$onPostFling$1.L$0;
                kotlin.ResultKt.throwOnFailure(objMo463onPostFlingRZ2iAVY);
                j4 = j7;
                j3 = j8;
            } else {
                if (i != 2) {
                    throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j6 = nestedScrollNode$onPostFling$1.J$0;
                kotlin.ResultKt.throwOnFailure(objMo463onPostFlingRZ2iAVY);
            }
            jM6041getZero9UxMQ8M = ((androidx.compose.ui.unit.Velocity) objMo463onPostFlingRZ2iAVY).getPackedValue();
            j5 = j6;
            return androidx.compose.ui.unit.Velocity.m6021boximpl(androidx.compose.ui.unit.Velocity.m6034plusAH228Gc(j5, jM6041getZero9UxMQ8M));
        }
        long packedValue = ((androidx.compose.ui.unit.Velocity) objMo463onPostFlingRZ2iAVY).getPackedValue();
        androidx.compose.ui.input.nestedscroll.NestedScrollConnection parentConnection = nestedScrollNode.getParentConnection();
        if (parentConnection != null) {
            long jM6034plusAH228Gc = androidx.compose.ui.unit.Velocity.m6034plusAH228Gc(j3, packedValue);
            long jM6033minusAH228Gc = androidx.compose.ui.unit.Velocity.m6033minusAH228Gc(j4, packedValue);
            nestedScrollNode$onPostFling$1.L$0 = null;
            nestedScrollNode$onPostFling$1.J$0 = packedValue;
            nestedScrollNode$onPostFling$1.label = 2;
            objMo463onPostFlingRZ2iAVY = parentConnection.mo463onPostFlingRZ2iAVY(jM6034plusAH228Gc, jM6033minusAH228Gc, nestedScrollNode$onPostFling$1);
            if (objMo463onPostFlingRZ2iAVY == coroutine_suspended) {
                return coroutine_suspended;
            }
            j6 = packedValue;
            jM6041getZero9UxMQ8M = ((androidx.compose.ui.unit.Velocity) objMo463onPostFlingRZ2iAVY).getPackedValue();
            j5 = j6;
        } else {
            j5 = packedValue;
            jM6041getZero9UxMQ8M = androidx.compose.ui.unit.Velocity.INSTANCE.m6041getZero9UxMQ8M();
        }
        return androidx.compose.ui.unit.Velocity.m6021boximpl(androidx.compose.ui.unit.Velocity.m6034plusAH228Gc(j5, jM6041getZero9UxMQ8M));
    }

    private final void updateDispatcher(androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher newDispatcher) {
        resetDispatcherFields();
        if (newDispatcher == null) {
            this.resolvedDispatcher = new androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher();
        } else if (!kotlin.jvm.internal.Intrinsics.areEqual(newDispatcher, this.resolvedDispatcher)) {
            this.resolvedDispatcher = newDispatcher;
        }
        if (getIsAttached()) {
            updateDispatcherFields();
        }
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onAttach() {
        updateDispatcherFields();
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onDetach() {
        resetDispatcherFields();
    }

    private final void updateDispatcherFields() {
        this.resolvedDispatcher.setModifierLocalNode$ui_release(this);
        this.resolvedDispatcher.setCalculateNestedScrollScope$ui_release(new kotlin.jvm.functions.Function0<kotlinx.coroutines.CoroutineScope>() { // from class: androidx.compose.ui.input.nestedscroll.NestedScrollNode.updateDispatcherFields.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final kotlinx.coroutines.CoroutineScope invoke() {
                return androidx.compose.ui.input.nestedscroll.NestedScrollNode.this.getNestedCoroutineScope();
            }
        });
        this.resolvedDispatcher.setScope$ui_release(getCoroutineScope());
    }

    private final void resetDispatcherFields() {
        if (this.resolvedDispatcher.getModifierLocalNode() == this) {
            this.resolvedDispatcher.setModifierLocalNode$ui_release(null);
        }
    }

    public final void updateNode$ui_release(androidx.compose.ui.input.nestedscroll.NestedScrollConnection connection, androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher dispatcher) {
        this.connection = connection;
        updateDispatcher(dispatcher);
    }
}
