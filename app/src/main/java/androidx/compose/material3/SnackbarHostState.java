package androidx.compose.material3;

/* JADX INFO: compiled from: SnackbarHost.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0002\u001b\u001cB\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u0010\u0012J6\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u0019H\u0086@¢\u0006\u0002\u0010\u001aR/\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00048F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Landroidx/compose/material3/SnackbarHostState;", "", "()V", "<set-?>", "Landroidx/compose/material3/SnackbarData;", "currentSnackbarData", "getCurrentSnackbarData", "()Landroidx/compose/material3/SnackbarData;", "setCurrentSnackbarData", "(Landroidx/compose/material3/SnackbarData;)V", "currentSnackbarData$delegate", "Landroidx/compose/runtime/MutableState;", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "showSnackbar", "Landroidx/compose/material3/SnackbarResult;", "visuals", "Landroidx/compose/material3/SnackbarVisuals;", "(Landroidx/compose/material3/SnackbarVisuals;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "message", "", "actionLabel", "withDismissAction", "", androidx.constraintlayout.core.motion.utils.TypedValues.TransitionType.S_DURATION, "Landroidx/compose/material3/SnackbarDuration;", "(Ljava/lang/String;Ljava/lang/String;ZLandroidx/compose/material3/SnackbarDuration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "SnackbarDataImpl", "SnackbarVisualsImpl", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SnackbarHostState {
    public static final int $stable = 0;
    private final kotlinx.coroutines.sync.Mutex mutex = kotlinx.coroutines.sync.MutexKt.Mutex$default(false, 1, null);

    /* JADX INFO: renamed from: currentSnackbarData$delegate, reason: from kotlin metadata */
    private final androidx.compose.runtime.MutableState currentSnackbarData = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);

    /* JADX INFO: renamed from: androidx.compose.material3.SnackbarHostState$showSnackbar$2, reason: invalid class name */
    /* JADX INFO: compiled from: SnackbarHost.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.material3.SnackbarHostState", f = "SnackbarHost.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {470, 473}, m = "showSnackbar", n = {"this", "visuals", "$this$withLock_u24default$iv", "this", "visuals", "$this$withLock_u24default$iv", "$completion$iv"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"})
    static final class AnonymousClass2 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        java.lang.Object L$3;
        int label;
        /* synthetic */ java.lang.Object result;

        AnonymousClass2(kotlin.coroutines.Continuation<? super androidx.compose.material3.SnackbarHostState.AnonymousClass2> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return androidx.compose.material3.SnackbarHostState.this.showSnackbar(null, this);
        }
    }

    public final androidx.compose.material3.SnackbarData getCurrentSnackbarData() {
        return (androidx.compose.material3.SnackbarData) this.currentSnackbarData.getValue();
    }

    public static /* synthetic */ java.lang.Object showSnackbar$default(androidx.compose.material3.SnackbarHostState snackbarHostState, java.lang.String str, java.lang.String str2, boolean z, androidx.compose.material3.SnackbarDuration snackbarDuration, kotlin.coroutines.Continuation continuation, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        java.lang.String str3 = str2;
        if ((i & 4) != 0) {
            z = false;
        }
        boolean z2 = z;
        if ((i & 8) != 0) {
            snackbarDuration = str3 == null ? androidx.compose.material3.SnackbarDuration.Short : androidx.compose.material3.SnackbarDuration.Indefinite;
        }
        return snackbarHostState.showSnackbar(str, str3, z2, snackbarDuration, continuation);
    }

    public final java.lang.Object showSnackbar(java.lang.String str, java.lang.String str2, boolean z, androidx.compose.material3.SnackbarDuration snackbarDuration, kotlin.coroutines.Continuation<? super androidx.compose.material3.SnackbarResult> continuation) {
        return showSnackbar(new androidx.compose.material3.SnackbarHostState.SnackbarVisualsImpl(str, str2, z, snackbarDuration), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    public final java.lang.Object showSnackbar(androidx.compose.material3.SnackbarVisuals snackbarVisuals, kotlin.coroutines.Continuation<? super androidx.compose.material3.SnackbarResult> continuation) {
        androidx.compose.material3.SnackbarHostState.AnonymousClass2 anonymousClass2;
        kotlinx.coroutines.sync.Mutex mutex;
        androidx.compose.material3.SnackbarHostState snackbarHostState;
        androidx.compose.material3.SnackbarVisuals snackbarVisuals2;
        androidx.compose.material3.SnackbarHostState snackbarHostState2;
        java.lang.Throwable th;
        kotlinx.coroutines.sync.Mutex mutex2;
        if (continuation instanceof androidx.compose.material3.SnackbarHostState.AnonymousClass2) {
            anonymousClass2 = (androidx.compose.material3.SnackbarHostState.AnonymousClass2) continuation;
            if ((anonymousClass2.label & Integer.MIN_VALUE) != 0) {
                anonymousClass2.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass2 = new androidx.compose.material3.SnackbarHostState.AnonymousClass2(continuation);
            }
        } else {
            anonymousClass2 = new androidx.compose.material3.SnackbarHostState.AnonymousClass2(continuation);
        }
        java.lang.Object obj = anonymousClass2.result;
        java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        try {
            try {
                if (i == 0) {
                    kotlin.ResultKt.throwOnFailure(obj);
                    mutex = this.mutex;
                    anonymousClass2.L$0 = this;
                    anonymousClass2.L$1 = snackbarVisuals;
                    anonymousClass2.L$2 = mutex;
                    anonymousClass2.label = 1;
                    if (mutex.lock(null, anonymousClass2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    snackbarHostState = this;
                    snackbarVisuals2 = snackbarVisuals;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        mutex2 = (kotlinx.coroutines.sync.Mutex) anonymousClass2.L$2;
                        snackbarHostState2 = (androidx.compose.material3.SnackbarHostState) anonymousClass2.L$0;
                        try {
                            kotlin.ResultKt.throwOnFailure(obj);
                            snackbarHostState2.setCurrentSnackbarData(null);
                            mutex2.unlock(null);
                            return obj;
                        } catch (java.lang.Throwable th2) {
                            th = th2;
                            snackbarHostState2.setCurrentSnackbarData(null);
                            throw th;
                        }
                    }
                    kotlinx.coroutines.sync.Mutex mutex3 = (kotlinx.coroutines.sync.Mutex) anonymousClass2.L$2;
                    androidx.compose.material3.SnackbarVisuals snackbarVisuals3 = (androidx.compose.material3.SnackbarVisuals) anonymousClass2.L$1;
                    snackbarHostState = (androidx.compose.material3.SnackbarHostState) anonymousClass2.L$0;
                    kotlin.ResultKt.throwOnFailure(obj);
                    mutex = mutex3;
                    snackbarVisuals2 = snackbarVisuals3;
                }
                anonymousClass2.L$0 = snackbarHostState;
                anonymousClass2.L$1 = snackbarVisuals2;
                anonymousClass2.L$2 = mutex;
                anonymousClass2.L$3 = anonymousClass2;
                anonymousClass2.label = 2;
                kotlinx.coroutines.CancellableContinuationImpl cancellableContinuationImpl = new kotlinx.coroutines.CancellableContinuationImpl(kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(anonymousClass2), 1);
                cancellableContinuationImpl.initCancellability();
                snackbarHostState.setCurrentSnackbarData(new androidx.compose.material3.SnackbarHostState.SnackbarDataImpl(snackbarVisuals2, cancellableContinuationImpl));
                java.lang.Object result = cancellableContinuationImpl.getResult();
                if (result == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(anonymousClass2);
                }
                if (result == coroutine_suspended) {
                    return coroutine_suspended;
                }
                snackbarHostState2 = snackbarHostState;
                kotlinx.coroutines.sync.Mutex mutex4 = mutex;
                obj = result;
                mutex2 = mutex4;
                snackbarHostState2.setCurrentSnackbarData(null);
                mutex2.unlock(null);
                return obj;
            } catch (java.lang.Throwable th3) {
                snackbarHostState2 = snackbarHostState;
                th = th3;
                snackbarHostState2.setCurrentSnackbarData(null);
                throw th;
            }
        } catch (java.lang.Throwable th4) {
            snackbarVisuals.unlock(null);
            throw th4;
        }
    }

    /* JADX INFO: compiled from: SnackbarHost.kt */
    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0013\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0096\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0016R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0016"}, d2 = {"Landroidx/compose/material3/SnackbarHostState$SnackbarVisualsImpl;", "Landroidx/compose/material3/SnackbarVisuals;", "message", "", "actionLabel", "withDismissAction", "", androidx.constraintlayout.core.motion.utils.TypedValues.TransitionType.S_DURATION, "Landroidx/compose/material3/SnackbarDuration;", "(Ljava/lang/String;Ljava/lang/String;ZLandroidx/compose/material3/SnackbarDuration;)V", "getActionLabel", "()Ljava/lang/String;", "getDuration", "()Landroidx/compose/material3/SnackbarDuration;", "getMessage", "getWithDismissAction", "()Z", "equals", "other", "", "hashCode", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class SnackbarVisualsImpl implements androidx.compose.material3.SnackbarVisuals {
        private final java.lang.String actionLabel;
        private final androidx.compose.material3.SnackbarDuration duration;
        private final java.lang.String message;
        private final boolean withDismissAction;

        @Override // androidx.compose.material3.SnackbarVisuals
        public java.lang.String getActionLabel() {
            return this.actionLabel;
        }

        @Override // androidx.compose.material3.SnackbarVisuals
        public androidx.compose.material3.SnackbarDuration getDuration() {
            return this.duration;
        }

        @Override // androidx.compose.material3.SnackbarVisuals
        public java.lang.String getMessage() {
            return this.message;
        }

        @Override // androidx.compose.material3.SnackbarVisuals
        public boolean getWithDismissAction() {
            return this.withDismissAction;
        }

        public SnackbarVisualsImpl(java.lang.String str, java.lang.String str2, boolean z, androidx.compose.material3.SnackbarDuration snackbarDuration) {
            this.message = str;
            this.actionLabel = str2;
            this.withDismissAction = z;
            this.duration = snackbarDuration;
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (other == null || getClass() != other.getClass()) {
                return false;
            }
            androidx.compose.material3.SnackbarHostState.SnackbarVisualsImpl snackbarVisualsImpl = (androidx.compose.material3.SnackbarHostState.SnackbarVisualsImpl) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(getMessage(), snackbarVisualsImpl.getMessage()) && kotlin.jvm.internal.Intrinsics.areEqual(getActionLabel(), snackbarVisualsImpl.getActionLabel()) && getWithDismissAction() == snackbarVisualsImpl.getWithDismissAction() && getDuration() == snackbarVisualsImpl.getDuration();
        }

        public int hashCode() {
            int iHashCode = getMessage().hashCode() * 31;
            java.lang.String actionLabel = getActionLabel();
            return ((((iHashCode + (actionLabel != null ? actionLabel.hashCode() : 0)) * 31) + java.lang.Boolean.hashCode(getWithDismissAction())) * 31) + getDuration().hashCode();
        }
    }

    /* JADX INFO: compiled from: SnackbarHost.kt */
    @kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0096\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u000bH\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0013"}, d2 = {"Landroidx/compose/material3/SnackbarHostState$SnackbarDataImpl;", "Landroidx/compose/material3/SnackbarData;", "visuals", "Landroidx/compose/material3/SnackbarVisuals;", "continuation", "Lkotlinx/coroutines/CancellableContinuation;", "Landroidx/compose/material3/SnackbarResult;", "(Landroidx/compose/material3/SnackbarVisuals;Lkotlinx/coroutines/CancellableContinuation;)V", "getVisuals", "()Landroidx/compose/material3/SnackbarVisuals;", "dismiss", "", "equals", "", "other", "", "hashCode", "", "performAction", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class SnackbarDataImpl implements androidx.compose.material3.SnackbarData {
        private final kotlinx.coroutines.CancellableContinuation<androidx.compose.material3.SnackbarResult> continuation;
        private final androidx.compose.material3.SnackbarVisuals visuals;

        @Override // androidx.compose.material3.SnackbarData
        public androidx.compose.material3.SnackbarVisuals getVisuals() {
            return this.visuals;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public SnackbarDataImpl(androidx.compose.material3.SnackbarVisuals snackbarVisuals, kotlinx.coroutines.CancellableContinuation<? super androidx.compose.material3.SnackbarResult> cancellableContinuation) {
            this.visuals = snackbarVisuals;
            this.continuation = cancellableContinuation;
        }

        @Override // androidx.compose.material3.SnackbarData
        public void performAction() {
            if (this.continuation.isActive()) {
                kotlinx.coroutines.CancellableContinuation<androidx.compose.material3.SnackbarResult> cancellableContinuation = this.continuation;
                kotlin.Result.Companion companion = kotlin.Result.INSTANCE;
                cancellableContinuation.resumeWith(kotlin.Result.m6374constructorimpl(androidx.compose.material3.SnackbarResult.ActionPerformed));
            }
        }

        @Override // androidx.compose.material3.SnackbarData
        public void dismiss() {
            if (this.continuation.isActive()) {
                kotlinx.coroutines.CancellableContinuation<androidx.compose.material3.SnackbarResult> cancellableContinuation = this.continuation;
                kotlin.Result.Companion companion = kotlin.Result.INSTANCE;
                cancellableContinuation.resumeWith(kotlin.Result.m6374constructorimpl(androidx.compose.material3.SnackbarResult.Dismissed));
            }
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (other == null || getClass() != other.getClass()) {
                return false;
            }
            androidx.compose.material3.SnackbarHostState.SnackbarDataImpl snackbarDataImpl = (androidx.compose.material3.SnackbarHostState.SnackbarDataImpl) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(getVisuals(), snackbarDataImpl.getVisuals()) && kotlin.jvm.internal.Intrinsics.areEqual(this.continuation, snackbarDataImpl.continuation);
        }

        public int hashCode() {
            return (getVisuals().hashCode() * 31) + this.continuation.hashCode();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCurrentSnackbarData(androidx.compose.material3.SnackbarData snackbarData) {
        this.currentSnackbarData.setValue(snackbarData);
    }
}
