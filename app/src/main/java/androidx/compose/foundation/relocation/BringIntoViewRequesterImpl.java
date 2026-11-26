package androidx.compose.foundation.relocation;

/* JADX INFO: compiled from: BringIntoViewRequester.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0096@¢\u0006\u0002\u0010\fR\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\r"}, d2 = {"Landroidx/compose/foundation/relocation/BringIntoViewRequesterImpl;", "Landroidx/compose/foundation/relocation/BringIntoViewRequester;", "()V", "modifiers", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/foundation/relocation/BringIntoViewRequesterNode;", "getModifiers", "()Landroidx/compose/runtime/collection/MutableVector;", "bringIntoView", "", "rect", "Landroidx/compose/ui/geometry/Rect;", "(Landroidx/compose/ui/geometry/Rect;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class BringIntoViewRequesterImpl implements androidx.compose.foundation.relocation.BringIntoViewRequester {
    private final androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.relocation.BringIntoViewRequesterNode> modifiers = new androidx.compose.runtime.collection.MutableVector<>(new androidx.compose.foundation.relocation.BringIntoViewRequesterNode[16], 0);

    /* JADX INFO: renamed from: androidx.compose.foundation.relocation.BringIntoViewRequesterImpl$bringIntoView$1, reason: invalid class name */
    /* JADX INFO: compiled from: BringIntoViewRequester.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.relocation.BringIntoViewRequesterImpl", f = "BringIntoViewRequester.kt", i = {0, 0, 0, 0}, l = {119}, m = "bringIntoView", n = {"rect", "content$iv", "size$iv", "i$iv"}, s = {"L$0", "L$1", "I$0", "I$1"})
    static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
        int I$0;
        int I$1;
        java.lang.Object L$0;
        java.lang.Object L$1;
        int label;
        /* synthetic */ java.lang.Object result;

        AnonymousClass1(kotlin.coroutines.Continuation<? super androidx.compose.foundation.relocation.BringIntoViewRequesterImpl.AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return androidx.compose.foundation.relocation.BringIntoViewRequesterImpl.this.bringIntoView(null, this);
        }
    }

    public final androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.relocation.BringIntoViewRequesterNode> getModifiers() {
        return this.modifiers;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0069, code lost:
    
        if (r8 >= r2) goto L22;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0065 -> B:20:0x0068). Please report as a decompilation issue!!! */
    @Override // androidx.compose.foundation.relocation.BringIntoViewRequester
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public java.lang.Object bringIntoView(androidx.compose.ui.geometry.Rect rect, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
        androidx.compose.foundation.relocation.BringIntoViewRequesterImpl.AnonymousClass1 anonymousClass1;
        int size;
        androidx.compose.ui.geometry.Rect rect2;
        int i;
        java.lang.Object[] objArr;
        if (continuation instanceof androidx.compose.foundation.relocation.BringIntoViewRequesterImpl.AnonymousClass1) {
            anonymousClass1 = (androidx.compose.foundation.relocation.BringIntoViewRequesterImpl.AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new androidx.compose.foundation.relocation.BringIntoViewRequesterImpl.AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new androidx.compose.foundation.relocation.BringIntoViewRequesterImpl.AnonymousClass1(continuation);
        }
        java.lang.Object obj = anonymousClass1.result;
        java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            kotlin.ResultKt.throwOnFailure(obj);
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.relocation.BringIntoViewRequesterNode> mutableVector = this.modifiers;
            size = mutableVector.getSize();
            if (size > 0) {
                androidx.compose.foundation.relocation.BringIntoViewRequesterNode[] content = mutableVector.getContent();
                rect2 = rect;
                i = 0;
                objArr = content;
                androidx.compose.foundation.relocation.BringIntoViewRequesterNode bringIntoViewRequesterNode = (androidx.compose.foundation.relocation.BringIntoViewRequesterNode) objArr[i];
                anonymousClass1.L$0 = rect2;
                anonymousClass1.L$1 = objArr;
                anonymousClass1.I$0 = size;
                anonymousClass1.I$1 = i;
                anonymousClass1.label = 1;
                if (bringIntoViewRequesterNode.bringIntoView(rect2, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i++;
            }
        } else {
            if (i2 != 1) {
                throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = anonymousClass1.I$1;
            size = anonymousClass1.I$0;
            objArr = (java.lang.Object[]) anonymousClass1.L$1;
            androidx.compose.ui.geometry.Rect rect3 = (androidx.compose.ui.geometry.Rect) anonymousClass1.L$0;
            kotlin.ResultKt.throwOnFailure(obj);
            rect2 = rect3;
            i++;
        }
        return kotlin.Unit.INSTANCE;
    }
}
