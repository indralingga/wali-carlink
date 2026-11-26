package androidx.compose.runtime.snapshots;

/* JADX INFO: compiled from: SnapshotStateObserver.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0001\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u00017B.\u0012'\u0010\u0002\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\u0010\tJ\u0016\u0010\u001d\u001a\u00020\u00052\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00010\fH\u0002J\u0006\u0010\u001f\u001a\u00020\u0005J\u000e\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0001J)\u0010!\u001a\u00020\u00052!\u0010\"\u001a\u001d\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\u00150\u0003J\b\u0010#\u001a\u00020\u0015H\u0002J&\u0010$\u001a\u00020\u0011\"\b\b\u0000\u0010%*\u00020\u00012\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u0002H%\u0012\u0004\u0012\u00020\u00050\u0003H\u0002J\u001d\u0010'\u001a\u00020\u00052\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00050\u0003H\u0082\bJ\u001e\u0010)\u001a\u00020\u00052\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00010\f2\u0006\u0010+\u001a\u00020\rH\u0007J?\u0010,\u001a\u00020\u0005\"\b\b\u0000\u0010%*\u00020\u00012\u0006\u0010 \u001a\u0002H%2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u0002H%\u0012\u0004\u0012\u00020\u00050\u00032\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\u0010.J\u0010\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\fH\u0002J\u001d\u00100\u001a\u00020\u00052\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00150\u0003H\u0082\bJ\b\u00101\u001a\u000202H\u0002J\b\u00103\u001a\u00020\u0005H\u0002J\u0006\u00104\u001a\u00020\u0005J\u0006\u00105\u001a\u00020\u0005J\u0016\u00106\u001a\u00020\u00052\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007R&\u0010\n\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\f\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00050\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R/\u0010\u0002\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0018\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0019j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0001`\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Landroidx/compose/runtime/snapshots/SnapshotStateObserver;", "", "onChangedExecutor", "Lkotlin/Function1;", "Lkotlin/Function0;", "", "Lkotlin/ParameterName;", androidx.autofill.HintConstants.AUTOFILL_HINT_NAME, "callback", "(Lkotlin/jvm/functions/Function1;)V", "applyObserver", "Lkotlin/Function2;", "", "Landroidx/compose/runtime/snapshots/Snapshot;", "applyUnsubscribe", "Landroidx/compose/runtime/snapshots/ObserverHandle;", "currentMap", "Landroidx/compose/runtime/snapshots/SnapshotStateObserver$ObservedScopeMap;", "currentMapThreadId", "", "isPaused", "", "observedScopeMaps", "Landroidx/compose/runtime/collection/MutableVector;", "pendingChanges", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/runtime/AtomicReference;", "readObserver", "sendingNotifications", "addChanges", "set", "clear", "scope", "clearIf", "predicate", "drainChanges", "ensureMap", "T", "onChanged", "forEachScopeMap", "block", "notifyChanges", "changes", "snapshot", "observeReads", "onValueChangedForScope", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "removeChanges", "removeScopeMapIf", "report", "", "sendNotifications", "start", "stop", "withNoObservations", "ObservedScopeMap", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SnapshotStateObserver {
    public static final int $stable = 8;
    private androidx.compose.runtime.snapshots.ObserverHandle applyUnsubscribe;
    private androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap currentMap;
    private boolean isPaused;
    private final kotlin.jvm.functions.Function1<kotlin.jvm.functions.Function0<kotlin.Unit>, kotlin.Unit> onChangedExecutor;
    private boolean sendingNotifications;
    private final java.util.concurrent.atomic.AtomicReference<java.lang.Object> pendingChanges = new java.util.concurrent.atomic.AtomicReference<>(null);
    private final kotlin.jvm.functions.Function2<java.util.Set<? extends java.lang.Object>, androidx.compose.runtime.snapshots.Snapshot, kotlin.Unit> applyObserver = new kotlin.jvm.functions.Function2<java.util.Set<? extends java.lang.Object>, androidx.compose.runtime.snapshots.Snapshot, kotlin.Unit>() { // from class: androidx.compose.runtime.snapshots.SnapshotStateObserver$applyObserver$1
        {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.util.Set<? extends java.lang.Object> set, androidx.compose.runtime.snapshots.Snapshot snapshot) {
            invoke2(set, snapshot);
            return kotlin.Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(java.util.Set<? extends java.lang.Object> set, androidx.compose.runtime.snapshots.Snapshot snapshot) {
            this.this$0.addChanges(set);
            if (this.this$0.drainChanges()) {
                this.this$0.sendNotifications();
            }
        }
    };
    private final kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> readObserver = new kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit>() { // from class: androidx.compose.runtime.snapshots.SnapshotStateObserver$readObserver$1
        {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Object obj) {
            invoke2(obj);
            return kotlin.Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(java.lang.Object obj) {
            if (this.this$0.isPaused) {
                return;
            }
            androidx.compose.runtime.collection.MutableVector mutableVector = this.this$0.observedScopeMaps;
            androidx.compose.runtime.snapshots.SnapshotStateObserver snapshotStateObserver = this.this$0;
            synchronized (mutableVector) {
                androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap observedScopeMap = snapshotStateObserver.currentMap;
                kotlin.jvm.internal.Intrinsics.checkNotNull(observedScopeMap);
                observedScopeMap.recordRead(obj);
                kotlin.Unit unit = kotlin.Unit.INSTANCE;
            }
        }
    };
    private final androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap> observedScopeMaps = new androidx.compose.runtime.collection.MutableVector<>(new androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap[16], 0);
    private long currentMapThreadId = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public SnapshotStateObserver(kotlin.jvm.functions.Function1<? super kotlin.jvm.functions.Function0<kotlin.Unit>, kotlin.Unit> function1) {
        this.onChangedExecutor = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean drainChanges() {
        boolean z;
        synchronized (this.observedScopeMaps) {
            z = this.sendingNotifications;
        }
        if (z) {
            return false;
        }
        boolean z2 = false;
        while (true) {
            java.util.Set<? extends java.lang.Object> setRemoveChanges = removeChanges();
            if (setRemoveChanges == null) {
                return z2;
            }
            synchronized (this.observedScopeMaps) {
                androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap> mutableVector = this.observedScopeMaps;
                int size = mutableVector.getSize();
                if (size > 0) {
                    androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap[] content = mutableVector.getContent();
                    int i = 0;
                    do {
                        z2 = content[i].recordInvalidation(setRemoveChanges) || z2;
                        i++;
                    } while (i < size);
                }
                kotlin.Unit unit = kotlin.Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendNotifications() {
        this.onChangedExecutor.invoke(new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.runtime.snapshots.SnapshotStateObserver.sendNotifications.1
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
                do {
                    androidx.compose.runtime.collection.MutableVector mutableVector = androidx.compose.runtime.snapshots.SnapshotStateObserver.this.observedScopeMaps;
                    androidx.compose.runtime.snapshots.SnapshotStateObserver snapshotStateObserver = androidx.compose.runtime.snapshots.SnapshotStateObserver.this;
                    synchronized (mutableVector) {
                        if (!snapshotStateObserver.sendingNotifications) {
                            snapshotStateObserver.sendingNotifications = true;
                            try {
                                androidx.compose.runtime.collection.MutableVector mutableVector2 = snapshotStateObserver.observedScopeMaps;
                                int size = mutableVector2.getSize();
                                if (size > 0) {
                                    java.lang.Object[] content = mutableVector2.getContent();
                                    int i = 0;
                                    do {
                                        ((androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap) content[i]).notifyInvalidatedScopes();
                                        i++;
                                    } while (i < size);
                                }
                                snapshotStateObserver.sendingNotifications = false;
                            } catch (java.lang.Throwable th) {
                                snapshotStateObserver.sendingNotifications = false;
                                throw th;
                            }
                        }
                        kotlin.Unit unit = kotlin.Unit.INSTANCE;
                    }
                } while (androidx.compose.runtime.snapshots.SnapshotStateObserver.this.drainChanges());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void addChanges(java.util.Set<? extends java.lang.Object> set) {
        java.lang.Object obj;
        java.util.List listPlus;
        do {
            obj = this.pendingChanges.get();
            if (obj == null) {
                listPlus = set;
            } else if (obj instanceof java.util.Set) {
                listPlus = kotlin.collections.CollectionsKt.listOf((java.lang.Object[]) new java.util.Set[]{obj, set});
            } else {
                if (!(obj instanceof java.util.List)) {
                    report();
                    throw new kotlin.KotlinNothingValueException();
                }
                listPlus = kotlin.collections.CollectionsKt.plus((java.util.Collection) obj, (java.lang.Iterable) kotlin.collections.CollectionsKt.listOf(set));
            }
        } while (!androidx.compose.animation.core.MutatorMutex$$ExternalSyntheticBackportWithForwarding0.m(this.pendingChanges, obj, listPlus));
    }

    private final java.util.Set<java.lang.Object> removeChanges() {
        java.lang.Object obj;
        java.lang.Object objSubList;
        java.util.Set<java.lang.Object> set;
        do {
            obj = this.pendingChanges.get();
            objSubList = null;
            if (obj == null) {
                return null;
            }
            if (obj instanceof java.util.Set) {
                set = (java.util.Set) obj;
            } else if (obj instanceof java.util.List) {
                java.util.List list = (java.util.List) obj;
                java.util.Set<java.lang.Object> set2 = (java.util.Set) list.get(0);
                if (list.size() == 2) {
                    objSubList = list.get(1);
                } else if (list.size() > 2) {
                    objSubList = list.subList(1, list.size());
                }
                set = set2;
            } else {
                report();
                throw new kotlin.KotlinNothingValueException();
            }
        } while (!androidx.compose.animation.core.MutatorMutex$$ExternalSyntheticBackportWithForwarding0.m(this.pendingChanges, obj, objSubList));
        return set;
    }

    private final java.lang.Void report() {
        androidx.compose.runtime.ComposerKt.composeRuntimeError("Unexpected notification");
        throw new kotlin.KotlinNothingValueException();
    }

    private final void forEachScopeMap(kotlin.jvm.functions.Function1<? super androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap, kotlin.Unit> block) {
        synchronized (this.observedScopeMaps) {
            try {
                androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap> mutableVector = this.observedScopeMaps;
                int size = mutableVector.getSize();
                if (size > 0) {
                    androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap[] content = mutableVector.getContent();
                    int i = 0;
                    do {
                        block.invoke(content[i]);
                        i++;
                    } while (i < size);
                }
                kotlin.Unit unit = kotlin.Unit.INSTANCE;
                kotlin.jvm.internal.InlineMarker.finallyStart(1);
            } finally {
                kotlin.jvm.internal.InlineMarker.finallyStart(1);
                kotlin.jvm.internal.InlineMarker.finallyEnd(1);
            }
        }
    }

    private final void removeScopeMapIf(kotlin.jvm.functions.Function1<? super androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap, java.lang.Boolean> block) {
        synchronized (this.observedScopeMaps) {
            try {
                androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap> mutableVector = this.observedScopeMaps;
                int size = mutableVector.getSize();
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    if (block.invoke(mutableVector.getContent()[i2]).booleanValue()) {
                        i++;
                    } else if (i > 0) {
                        mutableVector.getContent()[i2 - i] = mutableVector.getContent()[i2];
                    }
                }
                int i3 = size - i;
                kotlin.collections.ArraysKt.fill(mutableVector.getContent(), (java.lang.Object) null, i3, size);
                mutableVector.setSize(i3);
                kotlin.Unit unit = kotlin.Unit.INSTANCE;
                kotlin.jvm.internal.InlineMarker.finallyStart(1);
            } finally {
                kotlin.jvm.internal.InlineMarker.finallyStart(1);
                kotlin.jvm.internal.InlineMarker.finallyEnd(1);
            }
        }
    }

    public final <T> void observeReads(T scope, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> onValueChangedForScope, kotlin.jvm.functions.Function0<kotlin.Unit> block) {
        androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap observedScopeMapEnsureMap;
        synchronized (this.observedScopeMaps) {
            observedScopeMapEnsureMap = ensureMap(onValueChangedForScope);
        }
        boolean z = this.isPaused;
        androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap observedScopeMap = this.currentMap;
        long j = this.currentMapThreadId;
        if (j != -1 && j != androidx.compose.runtime.ActualJvm_jvmKt.currentThreadId()) {
            throw new java.lang.IllegalArgumentException(("Detected multithreaded access to SnapshotStateObserver: previousThreadId=" + j + "), currentThread={id=" + androidx.compose.runtime.ActualJvm_jvmKt.currentThreadId() + ", name=" + androidx.compose.runtime.ActualJvm_jvmKt.currentThreadName() + "}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.").toString());
        }
        try {
            this.isPaused = false;
            this.currentMap = observedScopeMapEnsureMap;
            this.currentMapThreadId = java.lang.Thread.currentThread().getId();
            observedScopeMapEnsureMap.observe(scope, this.readObserver, block);
        } finally {
            this.currentMap = observedScopeMap;
            this.isPaused = z;
            this.currentMapThreadId = j;
        }
    }

    @kotlin.Deprecated(message = "Replace with Snapshot.withoutReadObservation()", replaceWith = @kotlin.ReplaceWith(expression = "Snapshot.withoutReadObservation(block)", imports = {"androidx.compose.runtime.snapshots.Snapshot"}))
    public final void withNoObservations(kotlin.jvm.functions.Function0<kotlin.Unit> block) {
        boolean z = this.isPaused;
        this.isPaused = true;
        try {
            block.invoke();
        } finally {
            this.isPaused = z;
        }
    }

    public final void start() {
        this.applyUnsubscribe = androidx.compose.runtime.snapshots.Snapshot.INSTANCE.registerApplyObserver(this.applyObserver);
    }

    public final void stop() {
        androidx.compose.runtime.snapshots.ObserverHandle observerHandle = this.applyUnsubscribe;
        if (observerHandle != null) {
            observerHandle.dispose();
        }
    }

    public final void notifyChanges(java.util.Set<? extends java.lang.Object> changes, androidx.compose.runtime.snapshots.Snapshot snapshot) {
        this.applyObserver.invoke(changes, snapshot);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SnapshotStateObserver.kt */
    @kotlin.Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u0006\u0010\u001f\u001a\u00020\u0004J\u0010\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0001H\u0002J\u000e\u0010\"\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0001J\u0006\u0010#\u001a\u00020$J\u0006\u0010%\u001a\u00020\u0004J0\u0010&\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00012\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00040)J\u0014\u0010*\u001a\u00020$2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00010,J\u000e\u0010-\u001a\u00020\u00042\u0006\u0010.\u001a\u00020\u0001J.\u0010-\u001a\u00020\u00042\u0006\u0010.\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00012\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0002J\u0018\u00100\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00012\u0006\u0010.\u001a\u00020\u0001H\u0002J)\u00101\u001a\u00020\u00042!\u00102\u001a\u001d\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(!\u0012\u0004\u0012\u00020$0\u0003J\u0012\u00105\u001a\u00020\u00042\n\u00106\u001a\u0006\u0012\u0002\b\u00030\rR\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u000b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R6\u0010\u0017\u001a*\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0018j\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\u0006\u0012\u0004\u0018\u00010\u0001`\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\b0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u001c\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Landroidx/compose/runtime/snapshots/SnapshotStateObserver$ObservedScopeMap;", "", "onChanged", "Lkotlin/Function1;", "", "(Lkotlin/jvm/functions/Function1;)V", "currentScope", "currentScopeReads", "Landroidx/collection/MutableObjectIntMap;", "currentToken", "", "dependencyToDerivedStates", "Landroidx/compose/runtime/collection/ScopeMap;", "Landroidx/compose/runtime/DerivedState;", "deriveStateScopeCount", "derivedStateObserver", "Landroidx/compose/runtime/DerivedStateObserver;", "getDerivedStateObserver", "()Landroidx/compose/runtime/DerivedStateObserver;", "invalidated", "Landroidx/collection/MutableScatterSet;", "getOnChanged", "()Lkotlin/jvm/functions/Function1;", "recordedDerivedStateValues", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "scopeToValues", "Landroidx/collection/MutableScatterMap;", "statesToReread", "Landroidx/compose/runtime/collection/MutableVector;", "valueToScopes", "clear", "clearObsoleteStateReads", "scope", "clearScopeObservations", "hasScopeObservations", "", "notifyInvalidatedScopes", "observe", "readObserver", "block", "Lkotlin/Function0;", "recordInvalidation", "changes", "", "recordRead", "value", "recordedValues", "removeObservation", "removeScopeIf", "predicate", "Lkotlin/ParameterName;", androidx.autofill.HintConstants.AUTOFILL_HINT_NAME, "rereadDerivedState", "derivedState", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class ObservedScopeMap {
        private java.lang.Object currentScope;
        private androidx.collection.MutableObjectIntMap<java.lang.Object> currentScopeReads;
        private int deriveStateScopeCount;
        private final androidx.collection.MutableScatterSet<java.lang.Object> invalidated;
        private final kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> onChanged;
        private final androidx.collection.MutableScatterMap<java.lang.Object, androidx.collection.MutableObjectIntMap<java.lang.Object>> scopeToValues;
        private int currentToken = -1;
        private final androidx.compose.runtime.collection.ScopeMap<java.lang.Object> valueToScopes = new androidx.compose.runtime.collection.ScopeMap<>();
        private final androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.DerivedState<?>> statesToReread = new androidx.compose.runtime.collection.MutableVector<>(new androidx.compose.runtime.DerivedState[16], 0);
        private final androidx.compose.runtime.DerivedStateObserver derivedStateObserver = new androidx.compose.runtime.DerivedStateObserver() { // from class: androidx.compose.runtime.snapshots.SnapshotStateObserver$ObservedScopeMap$derivedStateObserver$1
            @Override // androidx.compose.runtime.DerivedStateObserver
            public void start(androidx.compose.runtime.DerivedState<?> derivedState) {
                this.this$0.deriveStateScopeCount++;
            }

            @Override // androidx.compose.runtime.DerivedStateObserver
            public void done(androidx.compose.runtime.DerivedState<?> derivedState) {
                this.this$0.deriveStateScopeCount--;
            }
        };
        private final androidx.compose.runtime.collection.ScopeMap<androidx.compose.runtime.DerivedState<?>> dependencyToDerivedStates = new androidx.compose.runtime.collection.ScopeMap<>();
        private final java.util.HashMap<androidx.compose.runtime.DerivedState<?>, java.lang.Object> recordedDerivedStateValues = new java.util.HashMap<>();

        public final androidx.compose.runtime.DerivedStateObserver getDerivedStateObserver() {
            return this.derivedStateObserver;
        }

        public final kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> getOnChanged() {
            return this.onChanged;
        }

        public ObservedScopeMap(kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> function1) {
            this.onChanged = function1;
            int i = 0;
            int i2 = 1;
            kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker = null;
            this.scopeToValues = new androidx.collection.MutableScatterMap<>(i, i2, defaultConstructorMarker);
            this.invalidated = new androidx.collection.MutableScatterSet<>(i, i2, defaultConstructorMarker);
        }

        public final void recordRead(java.lang.Object value) {
            java.lang.Object obj = this.currentScope;
            kotlin.jvm.internal.Intrinsics.checkNotNull(obj);
            int i = this.currentToken;
            androidx.collection.MutableObjectIntMap<java.lang.Object> mutableObjectIntMap = this.currentScopeReads;
            if (mutableObjectIntMap == null) {
                mutableObjectIntMap = new androidx.collection.MutableObjectIntMap<>(0, 1, null);
                this.currentScopeReads = mutableObjectIntMap;
                this.scopeToValues.set(obj, mutableObjectIntMap);
                kotlin.Unit unit = kotlin.Unit.INSTANCE;
            }
            recordRead(value, i, obj, mutableObjectIntMap);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x008d A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:26:0x008f A[LOOP:0: B:11:0x003d->B:26:0x008f, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:36:0x0093 A[EDGE_INSN: B:36:0x0093->B:27:0x0093 BREAK  A[LOOP:0: B:11:0x003d->B:26:0x008f], SYNTHETIC] */
        private final void recordRead(java.lang.Object value, int currentToken, java.lang.Object currentScope, androidx.collection.MutableObjectIntMap<java.lang.Object> recordedValues) {
            int i;
            int i2;
            if (this.deriveStateScopeCount > 0) {
                return;
            }
            int iPut = recordedValues.put(value, currentToken, -1);
            if (!(value instanceof androidx.compose.runtime.DerivedState) || iPut == currentToken) {
                i = -1;
            } else {
                androidx.compose.runtime.DerivedState.Record currentRecord = ((androidx.compose.runtime.DerivedState) value).getCurrentRecord();
                this.recordedDerivedStateValues.put(value, currentRecord.getCurrentValue());
                androidx.collection.ObjectIntMap<androidx.compose.runtime.snapshots.StateObject> dependencies = currentRecord.getDependencies();
                androidx.compose.runtime.collection.ScopeMap<androidx.compose.runtime.DerivedState<?>> scopeMap = this.dependencyToDerivedStates;
                scopeMap.removeScope(value);
                java.lang.Object[] objArr = dependencies.keys;
                long[] jArr = dependencies.metadata;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i3 = 0;
                    while (true) {
                        long j = jArr[i3];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i3 != length) {
                                break;
                                break;
                            }
                            i3++;
                        } else {
                            int i4 = 8;
                            int i5 = 8 - ((~(i3 - length)) >>> 31);
                            int i6 = 0;
                            while (i6 < i5) {
                                if ((j & 255) < 128) {
                                    androidx.compose.runtime.snapshots.StateObject stateObject = (androidx.compose.runtime.snapshots.StateObject) objArr[(i3 << 3) + i6];
                                    if (stateObject instanceof androidx.compose.runtime.snapshots.StateObjectImpl) {
                                        androidx.compose.runtime.snapshots.ReaderKind.Companion companion = androidx.compose.runtime.snapshots.ReaderKind.INSTANCE;
                                        ((androidx.compose.runtime.snapshots.StateObjectImpl) stateObject).m3109recordReadInh_f27i8$runtime_release(androidx.compose.runtime.snapshots.ReaderKind.m3096constructorimpl(2));
                                    }
                                    scopeMap.add(stateObject, value);
                                    i2 = 8;
                                } else {
                                    i2 = i4;
                                }
                                j >>= i2;
                                i6++;
                                i4 = i2;
                            }
                            if (i5 != i4) {
                                break;
                            } else if (i3 != length) {
                                break;
                            } else {
                                i3++;
                            }
                        }
                    }
                }
                i = -1;
            }
            if (iPut == i) {
                if (value instanceof androidx.compose.runtime.snapshots.StateObjectImpl) {
                    androidx.compose.runtime.snapshots.ReaderKind.Companion companion2 = androidx.compose.runtime.snapshots.ReaderKind.INSTANCE;
                    ((androidx.compose.runtime.snapshots.StateObjectImpl) value).m3109recordReadInh_f27i8$runtime_release(androidx.compose.runtime.snapshots.ReaderKind.m3096constructorimpl(2));
                }
                this.valueToScopes.add(value, currentScope);
            }
        }

        public final void observe(java.lang.Object scope, kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> readObserver, kotlin.jvm.functions.Function0<kotlin.Unit> block) {
            java.lang.Object obj = this.currentScope;
            androidx.collection.MutableObjectIntMap<java.lang.Object> mutableObjectIntMap = this.currentScopeReads;
            int i = this.currentToken;
            this.currentScope = scope;
            this.currentScopeReads = this.scopeToValues.get(scope);
            if (this.currentToken == -1) {
                this.currentToken = androidx.compose.runtime.snapshots.SnapshotKt.currentSnapshot().getId();
            }
            androidx.compose.runtime.DerivedStateObserver derivedStateObserver = this.derivedStateObserver;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.DerivedStateObserver> mutableVectorDerivedStateObservers = androidx.compose.runtime.SnapshotStateKt.derivedStateObservers();
            try {
                mutableVectorDerivedStateObservers.add(derivedStateObserver);
                androidx.compose.runtime.snapshots.Snapshot.INSTANCE.observe(readObserver, null, block);
                mutableVectorDerivedStateObservers.removeAt(mutableVectorDerivedStateObservers.getSize() - 1);
                java.lang.Object obj2 = this.currentScope;
                kotlin.jvm.internal.Intrinsics.checkNotNull(obj2);
                clearObsoleteStateReads(obj2);
                this.currentScope = obj;
                this.currentScopeReads = mutableObjectIntMap;
                this.currentToken = i;
            } catch (java.lang.Throwable th) {
                mutableVectorDerivedStateObservers.removeAt(mutableVectorDerivedStateObservers.getSize() - 1);
                throw th;
            }
        }

        public final void clearScopeObservations(java.lang.Object scope) {
            androidx.collection.MutableObjectIntMap<java.lang.Object> mutableObjectIntMapRemove = this.scopeToValues.remove(scope);
            if (mutableObjectIntMapRemove == null) {
                return;
            }
            androidx.collection.MutableObjectIntMap<java.lang.Object> mutableObjectIntMap = mutableObjectIntMapRemove;
            java.lang.Object[] objArr = mutableObjectIntMap.keys;
            int[] iArr = mutableObjectIntMap.values;
            long[] jArr = mutableObjectIntMap.metadata;
            int length = jArr.length - 2;
            if (length < 0) {
                return;
            }
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            java.lang.Object obj = objArr[i4];
                            int i5 = iArr[i4];
                            removeObservation(scope, obj);
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        return;
                    }
                }
                if (i == length) {
                    return;
                } else {
                    i++;
                }
            }
        }

        public final boolean hasScopeObservations() {
            return this.scopeToValues.isNotEmpty();
        }

        private final void removeObservation(java.lang.Object scope, java.lang.Object value) {
            this.valueToScopes.remove(value, scope);
            if (!(value instanceof androidx.compose.runtime.DerivedState) || this.valueToScopes.contains(value)) {
                return;
            }
            this.dependencyToDerivedStates.removeScope(value);
            this.recordedDerivedStateValues.remove(value);
        }

        public final void clear() {
            this.valueToScopes.clear();
            this.scopeToValues.clear();
            this.dependencyToDerivedStates.clear();
            this.recordedDerivedStateValues.clear();
        }

        public final void rereadDerivedState(androidx.compose.runtime.DerivedState<?> derivedState) {
            long[] jArr;
            int i;
            androidx.collection.MutableObjectIntMap<java.lang.Object> mutableObjectIntMap;
            androidx.collection.MutableScatterMap<java.lang.Object, androidx.collection.MutableObjectIntMap<java.lang.Object>> mutableScatterMap = this.scopeToValues;
            int id = androidx.compose.runtime.snapshots.SnapshotKt.currentSnapshot().getId();
            java.lang.Object obj = this.valueToScopes.getMap().get(derivedState);
            if (obj == null) {
                return;
            }
            if (!(obj instanceof androidx.collection.MutableScatterSet)) {
                androidx.collection.MutableObjectIntMap<java.lang.Object> mutableObjectIntMap2 = mutableScatterMap.get(obj);
                if (mutableObjectIntMap2 == null) {
                    mutableObjectIntMap2 = new androidx.collection.MutableObjectIntMap<>(0, 1, null);
                    mutableScatterMap.set(obj, mutableObjectIntMap2);
                    kotlin.Unit unit = kotlin.Unit.INSTANCE;
                }
                recordRead(derivedState, id, obj, mutableObjectIntMap2);
                return;
            }
            androidx.collection.MutableScatterSet mutableScatterSet = (androidx.collection.MutableScatterSet) obj;
            java.lang.Object[] objArr = mutableScatterSet.elements;
            long[] jArr2 = mutableScatterSet.metadata;
            int length = jArr2.length - 2;
            if (length < 0) {
                return;
            }
            int i2 = 0;
            while (true) {
                long j = jArr2[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8;
                    int i4 = 8 - ((~(i2 - length)) >>> 31);
                    int i5 = 0;
                    while (i5 < i4) {
                        if ((j & 255) < 128) {
                            java.lang.Object obj2 = objArr[(i2 << 3) + i5];
                            androidx.collection.MutableObjectIntMap<java.lang.Object> mutableObjectIntMap3 = mutableScatterMap.get(obj2);
                            if (mutableObjectIntMap3 == null) {
                                mutableObjectIntMap = new androidx.collection.MutableObjectIntMap<>(0, 1, null);
                                mutableScatterMap.set(obj2, mutableObjectIntMap);
                                kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
                            } else {
                                mutableObjectIntMap = mutableObjectIntMap3;
                            }
                            recordRead(derivedState, id, obj2, mutableObjectIntMap);
                            i = 8;
                        } else {
                            i = i3;
                        }
                        j >>= i;
                        i5++;
                        i3 = i;
                        jArr2 = jArr2;
                    }
                    jArr = jArr2;
                    if (i4 != i3) {
                        return;
                    }
                } else {
                    jArr = jArr2;
                }
                if (i2 == length) {
                    return;
                }
                i2++;
                jArr2 = jArr;
            }
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0047 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:15:0x0049 A[LOOP:0: B:5:0x0014->B:15:0x0049, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:19:0x004c A[EDGE_INSN: B:19:0x004c->B:16:0x004c BREAK  A[LOOP:0: B:5:0x0014->B:15:0x0049], SYNTHETIC] */
        public final void notifyInvalidatedScopes() {
            androidx.collection.MutableScatterSet<java.lang.Object> mutableScatterSet = this.invalidated;
            androidx.collection.MutableScatterSet<java.lang.Object> mutableScatterSet2 = mutableScatterSet;
            kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> function1 = this.onChanged;
            java.lang.Object[] objArr = mutableScatterSet2.elements;
            long[] jArr = mutableScatterSet2.metadata;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i != length) {
                            break;
                            break;
                        }
                        i++;
                    } else {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                function1.invoke(objArr[(i << 3) + i3]);
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            break;
                        } else if (i != length) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
            }
            mutableScatterSet.clear();
        }

        private final void clearObsoleteStateReads(java.lang.Object scope) {
            int i = this.currentToken;
            androidx.collection.MutableObjectIntMap<java.lang.Object> mutableObjectIntMap = this.currentScopeReads;
            if (mutableObjectIntMap == null) {
                return;
            }
            long[] jArr = mutableObjectIntMap.metadata;
            int length = jArr.length - 2;
            if (length < 0) {
                return;
            }
            int i2 = 0;
            while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            int i5 = (i2 << 3) + i4;
                            java.lang.Object obj = mutableObjectIntMap.keys[i5];
                            boolean z = mutableObjectIntMap.values[i5] != i;
                            if (z) {
                                removeObservation(scope, obj);
                            }
                            if (z) {
                                mutableObjectIntMap.removeValueAt(i5);
                            }
                        }
                        j >>= 8;
                    }
                    if (i3 != 8) {
                        return;
                    }
                }
                if (i2 == length) {
                    return;
                } else {
                    i2++;
                }
            }
        }

        public final void removeScopeIf(kotlin.jvm.functions.Function1<java.lang.Object, java.lang.Boolean> predicate) {
            long[] jArr;
            int i;
            long[] jArr2;
            int i2;
            long j;
            int i3;
            long j2;
            int i4;
            androidx.collection.MutableScatterMap<java.lang.Object, androidx.collection.MutableObjectIntMap<java.lang.Object>> mutableScatterMap = this.scopeToValues;
            long[] jArr3 = mutableScatterMap.metadata;
            int length = jArr3.length - 2;
            if (length < 0) {
                return;
            }
            int i5 = 0;
            while (true) {
                long j3 = jArr3[i5];
                long j4 = -9187201950435737472L;
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i6 = 8;
                    int i7 = 8 - ((~(i5 - length)) >>> 31);
                    int i8 = 0;
                    while (i8 < i7) {
                        if ((j3 & 255) < 128) {
                            int i9 = (i5 << 3) + i8;
                            java.lang.Object obj = mutableScatterMap.keys[i9];
                            androidx.collection.MutableObjectIntMap mutableObjectIntMap = (androidx.collection.MutableObjectIntMap) mutableScatterMap.values[i9];
                            java.lang.Boolean boolInvoke = predicate.invoke(obj);
                            if (boolInvoke.booleanValue()) {
                                androidx.collection.MutableObjectIntMap mutableObjectIntMap2 = mutableObjectIntMap;
                                java.lang.Object[] objArr = mutableObjectIntMap2.keys;
                                int[] iArr = mutableObjectIntMap2.values;
                                long[] jArr4 = mutableObjectIntMap2.metadata;
                                int length2 = jArr4.length - 2;
                                jArr2 = jArr3;
                                if (length2 >= 0) {
                                    i3 = i7;
                                    int i10 = 0;
                                    while (true) {
                                        long j5 = jArr4[i10];
                                        i2 = i5;
                                        j = j3;
                                        j2 = -9187201950435737472L;
                                        if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i11 = 8 - ((~(i10 - length2)) >>> 31);
                                            for (int i12 = 0; i12 < i11; i12++) {
                                                if ((j5 & 255) < 128) {
                                                    int i13 = (i10 << 3) + i12;
                                                    java.lang.Object obj2 = objArr[i13];
                                                    int i14 = iArr[i13];
                                                    removeObservation(obj, obj2);
                                                }
                                                j5 >>= 8;
                                            }
                                            if (i11 != 8) {
                                                break;
                                            }
                                        }
                                        if (i10 == length2) {
                                            break;
                                        }
                                        i10++;
                                        i5 = i2;
                                        j3 = j;
                                    }
                                } else {
                                    i2 = i5;
                                    j = j3;
                                    i3 = i7;
                                    j2 = -9187201950435737472L;
                                }
                            } else {
                                jArr2 = jArr3;
                                i2 = i5;
                                j = j3;
                                i3 = i7;
                                j2 = j4;
                            }
                            if (boolInvoke.booleanValue()) {
                                mutableScatterMap.removeValueAt(i9);
                            }
                            i4 = 8;
                        } else {
                            jArr2 = jArr3;
                            i2 = i5;
                            j = j3;
                            i3 = i7;
                            j2 = j4;
                            i4 = i6;
                        }
                        j3 = j >> i4;
                        i8++;
                        i6 = i4;
                        j4 = j2;
                        jArr3 = jArr2;
                        i7 = i3;
                        i5 = i2;
                    }
                    jArr = jArr3;
                    int i15 = i5;
                    if (i7 != i6) {
                        return;
                    } else {
                        i = i15;
                    }
                } else {
                    jArr = jArr3;
                    i = i5;
                }
                if (i == length) {
                    return;
                }
                i5 = i + 1;
                jArr3 = jArr;
            }
        }

        /* JADX WARN: Code duplicated, block: B:102:0x02a7  */
        /* JADX WARN: Code duplicated, block: B:104:0x02b4  */
        /* JADX WARN: Code duplicated, block: B:106:0x02be  */
        /* JADX WARN: Code duplicated, block: B:107:0x02cb  */
        /* JADX WARN: Code duplicated, block: B:111:0x02d5 A[DONT_INVERT, PHI: r19
  0x02d5: PHI (r19v38 boolean) = (r19v37 boolean), (r19v39 boolean) binds: [B:101:0x02a5, B:110:0x02d3] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:112:0x02d7 A[LOOP:5: B:100:0x0297->B:112:0x02d7, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:113:0x02da  */
        /* JADX WARN: Code duplicated, block: B:11:0x004e  */
        /* JADX WARN: Code duplicated, block: B:123:0x0322 A[PHI: r1 r15 r19 r26 r38
  0x0322: PHI (r1v33 java.util.HashMap<androidx.compose.runtime.DerivedState<?>, java.lang.Object>) = 
  (r1v5 java.util.HashMap<androidx.compose.runtime.DerivedState<?>, java.lang.Object>)
  (r1v5 java.util.HashMap<androidx.compose.runtime.DerivedState<?>, java.lang.Object>)
  (r1v34 java.util.HashMap<androidx.compose.runtime.DerivedState<?>, java.lang.Object>)
 binds: [B:208:0x0565, B:212:0x0576, B:122:0x031b] A[DONT_GENERATE, DONT_INLINE]
  0x0322: PHI (r15v12 java.lang.String) = (r15v1 java.lang.String), (r15v1 java.lang.String), (r15v13 java.lang.String) binds: [B:208:0x0565, B:212:0x0576, B:122:0x031b] A[DONT_GENERATE, DONT_INLINE]
  0x0322: PHI (r19v31 boolean) = (r19v2 boolean), (r19v2 boolean), (r19v1 boolean) binds: [B:208:0x0565, B:212:0x0576, B:122:0x031b] A[DONT_GENERATE, DONT_INLINE]
  0x0322: PHI (r26v12 androidx.compose.runtime.collection.ScopeMap<androidx.compose.runtime.DerivedState<?>>) = 
  (r26v1 androidx.compose.runtime.collection.ScopeMap<androidx.compose.runtime.DerivedState<?>>)
  (r26v1 androidx.compose.runtime.collection.ScopeMap<androidx.compose.runtime.DerivedState<?>>)
  (r26v13 androidx.compose.runtime.collection.ScopeMap<androidx.compose.runtime.DerivedState<?>>)
 binds: [B:208:0x0565, B:212:0x0576, B:122:0x031b] A[DONT_GENERATE, DONT_INLINE]
  0x0322: PHI (r38v13 java.util.Iterator) = (r38v2 java.util.Iterator), (r38v2 java.util.Iterator), (r38v14 java.util.Iterator) binds: [B:208:0x0565, B:212:0x0576, B:122:0x031b] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:124:0x0330  */
        /* JADX WARN: Code duplicated, block: B:166:0x0429  */
        /* JADX WARN: Code duplicated, block: B:202:0x0541 A[DONT_INVERT, PHI: r19
  0x0541: PHI (r19v13 boolean) = (r19v12 boolean), (r19v14 boolean) binds: [B:192:0x0511, B:201:0x053f] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:203:0x0543 A[LOOP:17: B:191:0x0503->B:203:0x0543, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:206:0x0552  */
        /* JADX WARN: Code duplicated, block: B:209:0x0567  */
        /* JADX WARN: Code duplicated, block: B:211:0x056b  */
        /* JADX WARN: Code duplicated, block: B:213:0x0578  */
        /* JADX WARN: Code duplicated, block: B:216:0x058a  */
        /* JADX WARN: Code duplicated, block: B:218:0x0597  */
        /* JADX WARN: Code duplicated, block: B:220:0x05a1  */
        /* JADX WARN: Code duplicated, block: B:221:0x05af  */
        /* JADX WARN: Code duplicated, block: B:226:0x05bf  */
        /* JADX WARN: Code duplicated, block: B:228:0x05c7 A[LOOP:15: B:214:0x057a->B:228:0x05c7, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:229:0x05cb  */
        /* JADX WARN: Code duplicated, block: B:245:0x02df A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:246:0x02df A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:247:0x02df A[EDGE_INSN: B:247:0x02df->B:114:0x02df BREAK  A[LOOP:5: B:100:0x0297->B:112:0x02d7], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:248:0x02df A[EDGE_INSN: B:248:0x02df->B:114:0x02df BREAK  A[LOOP:5: B:100:0x0297->B:112:0x02d7], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:265:0x0278 A[EDGE_INSN: B:265:0x0278->B:93:0x0278 BREAK  A[LOOP:7: B:77:0x021b->B:89:0x025b], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:273:0x05dc A[EDGE_INSN: B:273:0x05dc->B:230:0x05dc BREAK  A[LOOP:15: B:214:0x057a->B:228:0x05c7], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:274:0x05dc A[EDGE_INSN: B:274:0x05dc->B:230:0x05dc BREAK  A[LOOP:15: B:214:0x057a->B:228:0x05c7], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:291:0x055b A[EDGE_INSN: B:291:0x055b->B:207:0x055b BREAK  A[LOOP:17: B:191:0x0503->B:203:0x0543], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:53:0x014b  */
        /* JADX WARN: Code duplicated, block: B:88:0x0259 A[DONT_INVERT, PHI: r19
  0x0259: PHI (r19v44 boolean) = (r19v43 boolean), (r19v45 boolean) binds: [B:78:0x0229, B:87:0x0257] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:89:0x025b A[LOOP:7: B:77:0x021b->B:89:0x025b, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:92:0x026a  */
        /* JADX WARN: Code duplicated, block: B:95:0x0284  */
        /* JADX WARN: Code duplicated, block: B:97:0x0288  */
        /* JADX WARN: Code duplicated, block: B:99:0x0295  */
        public final boolean recordInvalidation(java.util.Set<? extends java.lang.Object> changes) {
            boolean z;
            androidx.compose.runtime.collection.ScopeMap<androidx.compose.runtime.DerivedState<?>> scopeMap;
            java.util.Iterator it;
            java.lang.Object obj;
            java.util.HashMap<androidx.compose.runtime.DerivedState<?>, java.lang.Object> map;
            androidx.compose.runtime.collection.ScopeMap<androidx.compose.runtime.DerivedState<?>> scopeMap2;
            java.lang.String str;
            java.lang.Object obj2;
            java.lang.Object[] objArr;
            long[] jArr;
            int length;
            int i;
            long j;
            int i2;
            int i3;
            char c;
            java.lang.Object obj3;
            char c2;
            java.util.HashMap<androidx.compose.runtime.DerivedState<?>, java.lang.Object> map2;
            long[] jArr2;
            java.lang.Object[] objArr2;
            java.util.Iterator it2;
            java.lang.Object obj4;
            java.util.HashMap<androidx.compose.runtime.DerivedState<?>, java.lang.Object> map3;
            androidx.compose.runtime.collection.ScopeMap<androidx.compose.runtime.DerivedState<?>> scopeMap3;
            long[] jArr3;
            java.lang.Object[] objArr3;
            int i4;
            java.lang.String str2;
            long[] jArr4;
            char c3;
            int i5;
            androidx.compose.runtime.collection.ScopeMap<androidx.compose.runtime.DerivedState<?>> scopeMap4;
            androidx.compose.runtime.collection.ScopeMap<java.lang.Object> scopeMap5;
            java.lang.Object[] objArr4;
            java.lang.String str3;
            int i6;
            java.lang.Object obj5;
            java.lang.Object obj6;
            java.lang.Object[] objArr5;
            long[] jArr5;
            int length2;
            int i7;
            long j2;
            int i8;
            int i9;
            char c4;
            java.lang.Object obj7;
            char c5;
            long[] jArr6;
            java.lang.Object[] objArr6;
            androidx.compose.runtime.collection.ScopeMap<java.lang.Object> scopeMap6;
            java.lang.Object[] objArr7;
            java.lang.String str4;
            long[] jArr7;
            int i10;
            java.lang.Object obj8;
            java.lang.Object[] objArr8;
            char c6;
            androidx.compose.runtime.collection.ScopeMap<androidx.compose.runtime.DerivedState<?>> scopeMap7 = this.dependencyToDerivedStates;
            java.util.HashMap<androidx.compose.runtime.DerivedState<?>, java.lang.Object> map4 = this.recordedDerivedStateValues;
            androidx.compose.runtime.collection.ScopeMap<java.lang.Object> scopeMap8 = this.valueToScopes;
            androidx.collection.MutableScatterSet<java.lang.Object> mutableScatterSet = this.invalidated;
            java.lang.String str5 = "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>";
            char c7 = 7;
            int i11 = 2;
            int i12 = 0;
            if (changes instanceof androidx.compose.runtime.collection.IdentityArraySet) {
                androidx.compose.runtime.collection.IdentityArraySet identityArraySet = (androidx.compose.runtime.collection.IdentityArraySet) changes;
                java.lang.Object[] values = identityArraySet.getValues();
                int size = identityArraySet.size();
                int i13 = 0;
                z = false;
                while (i13 < size) {
                    java.lang.Object obj9 = values[i13];
                    kotlin.jvm.internal.Intrinsics.checkNotNull(obj9, "null cannot be cast to non-null type T of androidx.compose.runtime.collection.IdentityArraySet");
                    if (obj9 instanceof androidx.compose.runtime.snapshots.StateObjectImpl) {
                        androidx.compose.runtime.snapshots.ReaderKind.Companion companion = androidx.compose.runtime.snapshots.ReaderKind.INSTANCE;
                        if (((androidx.compose.runtime.snapshots.StateObjectImpl) obj9).m3108isReadInh_f27i8$runtime_release(androidx.compose.runtime.snapshots.ReaderKind.m3096constructorimpl(i11))) {
                            if (scopeMap7.contains(obj9) || (obj7 = scopeMap7.getMap().get(obj9)) == null) {
                                i5 = size;
                                scopeMap4 = scopeMap7;
                                scopeMap5 = scopeMap8;
                                objArr4 = values;
                                str3 = str5;
                                i6 = i13;
                                obj5 = obj9;
                            } else if (obj7 instanceof androidx.collection.MutableScatterSet) {
                                androidx.collection.MutableScatterSet mutableScatterSet2 = (androidx.collection.MutableScatterSet) obj7;
                                java.lang.Object[] objArr9 = mutableScatterSet2.elements;
                                long[] jArr8 = mutableScatterSet2.metadata;
                                int length3 = jArr8.length - i11;
                                if (length3 >= 0) {
                                    int i14 = length3;
                                    int i15 = 0;
                                    while (true) {
                                        long j3 = jArr8[i15];
                                        i5 = size;
                                        scopeMap4 = scopeMap7;
                                        if ((((~j3) << c7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i16 = 8 - ((~(i15 - i14)) >>> 31);
                                            int i17 = 0;
                                            while (i17 < i16) {
                                                if ((j3 & 255) < 128) {
                                                    androidx.compose.runtime.DerivedState<?> derivedState = (androidx.compose.runtime.DerivedState) objArr9[(i15 << 3) + i17];
                                                    kotlin.jvm.internal.Intrinsics.checkNotNull(derivedState, str5);
                                                    objArr7 = values;
                                                    java.lang.Object obj10 = map4.get(derivedState);
                                                    androidx.compose.runtime.SnapshotMutationPolicy<?> policy = derivedState.getPolicy();
                                                    if (policy == null) {
                                                        policy = androidx.compose.runtime.SnapshotStateKt.structuralEqualityPolicy();
                                                    }
                                                    jArr7 = jArr8;
                                                    objArr8 = objArr9;
                                                    if (policy.equivalent(derivedState.getCurrentRecord().getCurrentValue(), obj10)) {
                                                        scopeMap6 = scopeMap8;
                                                        str4 = str5;
                                                        i10 = i13;
                                                        obj8 = obj9;
                                                        this.statesToReread.add(derivedState);
                                                    } else {
                                                        java.lang.Object obj11 = scopeMap8.getMap().get(derivedState);
                                                        if (obj11 == null) {
                                                            scopeMap6 = scopeMap8;
                                                            str4 = str5;
                                                            i10 = i13;
                                                            obj8 = obj9;
                                                        } else if (obj11 instanceof androidx.collection.MutableScatterSet) {
                                                            androidx.collection.MutableScatterSet mutableScatterSet3 = (androidx.collection.MutableScatterSet) obj11;
                                                            java.lang.Object[] objArr10 = mutableScatterSet3.elements;
                                                            long[] jArr9 = mutableScatterSet3.metadata;
                                                            int length4 = jArr9.length - 2;
                                                            if (length4 >= 0) {
                                                                i10 = i13;
                                                                obj8 = obj9;
                                                                int i18 = 0;
                                                                while (true) {
                                                                    long j4 = jArr9[i18];
                                                                    long[] jArr10 = jArr9;
                                                                    str4 = str5;
                                                                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                        int i19 = 8 - ((~(i18 - length4)) >>> 31);
                                                                        int i20 = 0;
                                                                        while (i20 < i19) {
                                                                            if ((j4 & 255) < 128) {
                                                                                mutableScatterSet.add(objArr10[(i18 << 3) + i20]);
                                                                                c6 = '\b';
                                                                                z = true;
                                                                            } else {
                                                                                c6 = '\b';
                                                                            }
                                                                            j4 >>= c6;
                                                                            i20++;
                                                                            scopeMap8 = scopeMap8;
                                                                        }
                                                                        scopeMap6 = scopeMap8;
                                                                        if (i19 != 8) {
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        scopeMap6 = scopeMap8;
                                                                    }
                                                                    if (i18 == length4) {
                                                                        break;
                                                                    }
                                                                    i18++;
                                                                    str5 = str4;
                                                                    jArr9 = jArr10;
                                                                    scopeMap8 = scopeMap6;
                                                                }
                                                            } else {
                                                                scopeMap6 = scopeMap8;
                                                                str4 = str5;
                                                                i10 = i13;
                                                                obj8 = obj9;
                                                            }
                                                        } else {
                                                            scopeMap6 = scopeMap8;
                                                            str4 = str5;
                                                            i10 = i13;
                                                            obj8 = obj9;
                                                            mutableScatterSet.add(obj11);
                                                            z = true;
                                                        }
                                                    }
                                                } else {
                                                    scopeMap6 = scopeMap8;
                                                    objArr7 = values;
                                                    str4 = str5;
                                                    jArr7 = jArr8;
                                                    i10 = i13;
                                                    obj8 = obj9;
                                                    objArr8 = objArr9;
                                                }
                                                j3 >>= 8;
                                                i17++;
                                                values = objArr7;
                                                i13 = i10;
                                                jArr8 = jArr7;
                                                objArr9 = objArr8;
                                                obj9 = obj8;
                                                str5 = str4;
                                                scopeMap8 = scopeMap6;
                                            }
                                            scopeMap5 = scopeMap8;
                                            objArr4 = values;
                                            str3 = str5;
                                            jArr6 = jArr8;
                                            i6 = i13;
                                            obj5 = obj9;
                                            objArr6 = objArr9;
                                            if (i16 != 8) {
                                                break;
                                            }
                                        } else {
                                            scopeMap5 = scopeMap8;
                                            objArr4 = values;
                                            str3 = str5;
                                            jArr6 = jArr8;
                                            i6 = i13;
                                            obj5 = obj9;
                                            objArr6 = objArr9;
                                        }
                                        int i21 = i14;
                                        if (i15 == i21) {
                                            break;
                                        }
                                        i15++;
                                        i14 = i21;
                                        scopeMap7 = scopeMap4;
                                        size = i5;
                                        values = objArr4;
                                        i13 = i6;
                                        jArr8 = jArr6;
                                        objArr9 = objArr6;
                                        obj9 = obj5;
                                        str5 = str3;
                                        scopeMap8 = scopeMap5;
                                        c7 = 7;
                                    }
                                } else {
                                    i5 = size;
                                    scopeMap4 = scopeMap7;
                                    scopeMap5 = scopeMap8;
                                    objArr4 = values;
                                    str3 = str5;
                                    i6 = i13;
                                    obj5 = obj9;
                                }
                            } else {
                                i5 = size;
                                scopeMap4 = scopeMap7;
                                scopeMap5 = scopeMap8;
                                objArr4 = values;
                                str3 = str5;
                                i6 = i13;
                                obj5 = obj9;
                                androidx.compose.runtime.DerivedState<?> derivedState2 = (androidx.compose.runtime.DerivedState) obj7;
                                java.lang.Object obj12 = map4.get(derivedState2);
                                androidx.compose.runtime.SnapshotMutationPolicy<?> policy2 = derivedState2.getPolicy();
                                if (policy2 == null) {
                                    policy2 = androidx.compose.runtime.SnapshotStateKt.structuralEqualityPolicy();
                                }
                                if (policy2.equivalent(derivedState2.getCurrentRecord().getCurrentValue(), obj12)) {
                                    this.statesToReread.add(derivedState2);
                                } else {
                                    java.lang.Object obj13 = scopeMap5.getMap().get(derivedState2);
                                    if (obj13 != null) {
                                        if (obj13 instanceof androidx.collection.MutableScatterSet) {
                                            androidx.collection.MutableScatterSet mutableScatterSet4 = (androidx.collection.MutableScatterSet) obj13;
                                            java.lang.Object[] objArr11 = mutableScatterSet4.elements;
                                            long[] jArr11 = mutableScatterSet4.metadata;
                                            int length5 = jArr11.length - 2;
                                            if (length5 >= 0) {
                                                int i22 = 0;
                                                while (true) {
                                                    long j5 = jArr11[i22];
                                                    if ((((~j5) << 7) & j5 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                        if (i22 != length5) {
                                                            break;
                                                            break;
                                                        }
                                                        i22++;
                                                    } else {
                                                        int i23 = 8 - ((~(i22 - length5)) >>> 31);
                                                        for (int i24 = 0; i24 < i23; i24++) {
                                                            if ((j5 & 255) < 128) {
                                                                mutableScatterSet.add(objArr11[(i22 << 3) + i24]);
                                                                c5 = '\b';
                                                                z = true;
                                                            } else {
                                                                c5 = '\b';
                                                            }
                                                            j5 >>= c5;
                                                        }
                                                        if (i23 != 8) {
                                                            break;
                                                        }
                                                        if (i22 != length5) {
                                                            break;
                                                        }
                                                        i22++;
                                                    }
                                                }
                                            }
                                        } else {
                                            mutableScatterSet.add(obj13);
                                            z = true;
                                        }
                                    }
                                }
                            }
                            obj6 = scopeMap5.getMap().get(obj5);
                            if (obj6 == null) {
                                if (obj6 instanceof androidx.collection.MutableScatterSet) {
                                    androidx.collection.MutableScatterSet mutableScatterSet5 = (androidx.collection.MutableScatterSet) obj6;
                                    objArr5 = mutableScatterSet5.elements;
                                    jArr5 = mutableScatterSet5.metadata;
                                    length2 = jArr5.length - 2;
                                    if (length2 >= 0) {
                                        i7 = 0;
                                        while (true) {
                                            j2 = jArr5[i7];
                                            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                if (i7 != length2) {
                                                    break;
                                                    break;
                                                }
                                                i7++;
                                            } else {
                                                i8 = 8 - ((~(i7 - length2)) >>> 31);
                                                for (i9 = 0; i9 < i8; i9++) {
                                                    if ((j2 & 255) < 128) {
                                                        mutableScatterSet.add(objArr5[(i7 << 3) + i9]);
                                                        c4 = '\b';
                                                        z = true;
                                                    } else {
                                                        c4 = '\b';
                                                    }
                                                    j2 >>= c4;
                                                }
                                                if (i8 == 8) {
                                                    break;
                                                }
                                                if (i7 != length2) {
                                                    break;
                                                }
                                                i7++;
                                            }
                                        }
                                    }
                                } else {
                                    mutableScatterSet.add(obj6);
                                    z = true;
                                }
                            }
                        } else {
                            i5 = size;
                            scopeMap4 = scopeMap7;
                            scopeMap5 = scopeMap8;
                            objArr4 = values;
                            str3 = str5;
                            i6 = i13;
                        }
                    } else {
                        if (scopeMap7.contains(obj9)) {
                            i5 = size;
                            scopeMap4 = scopeMap7;
                            scopeMap5 = scopeMap8;
                            objArr4 = values;
                            str3 = str5;
                            i6 = i13;
                            obj5 = obj9;
                        } else {
                            i5 = size;
                            scopeMap4 = scopeMap7;
                            scopeMap5 = scopeMap8;
                            objArr4 = values;
                            str3 = str5;
                            i6 = i13;
                            obj5 = obj9;
                        }
                        obj6 = scopeMap5.getMap().get(obj5);
                        if (obj6 == null) {
                            if (obj6 instanceof androidx.collection.MutableScatterSet) {
                                androidx.collection.MutableScatterSet mutableScatterSet6 = (androidx.collection.MutableScatterSet) obj6;
                                objArr5 = mutableScatterSet6.elements;
                                jArr5 = mutableScatterSet6.metadata;
                                length2 = jArr5.length - 2;
                                if (length2 >= 0) {
                                    i7 = 0;
                                    while (true) {
                                        j2 = jArr5[i7];
                                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            if (i7 != length2) {
                                                break;
                                                break;
                                            }
                                            i7++;
                                        } else {
                                            i8 = 8 - ((~(i7 - length2)) >>> 31);
                                            while (i9 < i8) {
                                                if ((j2 & 255) < 128) {
                                                    mutableScatterSet.add(objArr5[(i7 << 3) + i9]);
                                                    c4 = '\b';
                                                    z = true;
                                                } else {
                                                    c4 = '\b';
                                                }
                                                j2 >>= c4;
                                            }
                                            if (i8 == 8) {
                                                break;
                                                break;
                                            }
                                            if (i7 != length2) {
                                                break;
                                                break;
                                            }
                                            i7++;
                                        }
                                    }
                                }
                            } else {
                                mutableScatterSet.add(obj6);
                                z = true;
                            }
                        }
                    }
                    i13 = i6 + 1;
                    scopeMap7 = scopeMap4;
                    size = i5;
                    values = objArr4;
                    str5 = str3;
                    scopeMap8 = scopeMap5;
                    c7 = 7;
                    i11 = 2;
                }
            } else {
                androidx.compose.runtime.collection.ScopeMap<androidx.compose.runtime.DerivedState<?>> scopeMap9 = scopeMap7;
                java.lang.String str6 = "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>";
                java.util.Iterator it3 = changes.iterator();
                z = false;
                while (it3.hasNext()) {
                    java.lang.Object next = it3.next();
                    if (next instanceof androidx.compose.runtime.snapshots.StateObjectImpl) {
                        androidx.compose.runtime.snapshots.ReaderKind.Companion companion2 = androidx.compose.runtime.snapshots.ReaderKind.INSTANCE;
                        if (((androidx.compose.runtime.snapshots.StateObjectImpl) next).m3108isReadInh_f27i8$runtime_release(androidx.compose.runtime.snapshots.ReaderKind.m3096constructorimpl(2))) {
                            scopeMap = scopeMap9;
                            if (scopeMap.contains(next) || (obj3 = scopeMap.getMap().get(next)) == null) {
                                it = it3;
                                obj = next;
                                map = map4;
                                scopeMap2 = scopeMap;
                                str = str6;
                            } else if (obj3 instanceof androidx.collection.MutableScatterSet) {
                                androidx.collection.MutableScatterSet mutableScatterSet7 = (androidx.collection.MutableScatterSet) obj3;
                                java.lang.Object[] objArr12 = mutableScatterSet7.elements;
                                long[] jArr12 = mutableScatterSet7.metadata;
                                int length6 = jArr12.length - 2;
                                if (length6 >= 0) {
                                    int i25 = 0;
                                    while (true) {
                                        long j6 = jArr12[i25];
                                        if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i26 = 8 - ((~(i25 - length6)) >>> 31);
                                            int i27 = 0;
                                            while (i27 < i26) {
                                                if ((j6 & 255) < 128) {
                                                    androidx.compose.runtime.DerivedState<?> derivedState3 = (androidx.compose.runtime.DerivedState) objArr12[(i25 << 3) + i27];
                                                    str2 = str6;
                                                    kotlin.jvm.internal.Intrinsics.checkNotNull(derivedState3, str2);
                                                    it2 = it3;
                                                    java.lang.Object obj14 = map4.get(derivedState3);
                                                    androidx.compose.runtime.SnapshotMutationPolicy<?> policy3 = derivedState3.getPolicy();
                                                    if (policy3 == null) {
                                                        policy3 = androidx.compose.runtime.SnapshotStateKt.structuralEqualityPolicy();
                                                    }
                                                    scopeMap3 = scopeMap;
                                                    jArr3 = jArr12;
                                                    if (policy3.equivalent(derivedState3.getCurrentRecord().getCurrentValue(), obj14)) {
                                                        obj4 = next;
                                                        map3 = map4;
                                                        objArr3 = objArr12;
                                                        i4 = length6;
                                                        this.statesToReread.add(derivedState3);
                                                    } else {
                                                        java.lang.Object obj15 = scopeMap8.getMap().get(derivedState3);
                                                        if (obj15 == null) {
                                                            obj4 = next;
                                                            map3 = map4;
                                                            objArr3 = objArr12;
                                                            i4 = length6;
                                                        } else if (obj15 instanceof androidx.collection.MutableScatterSet) {
                                                            androidx.collection.MutableScatterSet mutableScatterSet8 = (androidx.collection.MutableScatterSet) obj15;
                                                            java.lang.Object[] objArr13 = mutableScatterSet8.elements;
                                                            long[] jArr13 = mutableScatterSet8.metadata;
                                                            int length7 = jArr13.length - 2;
                                                            if (length7 >= 0) {
                                                                obj4 = next;
                                                                map3 = map4;
                                                                int i28 = 0;
                                                                while (true) {
                                                                    long j7 = jArr13[i28];
                                                                    objArr3 = objArr12;
                                                                    i4 = length6;
                                                                    if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                        int i29 = 8 - ((~(i28 - length7)) >>> 31);
                                                                        int i30 = 0;
                                                                        while (i30 < i29) {
                                                                            if ((j7 & 255) < 128) {
                                                                                mutableScatterSet.add(objArr13[(i28 << 3) + i30]);
                                                                                c3 = '\b';
                                                                                z = true;
                                                                            } else {
                                                                                c3 = '\b';
                                                                            }
                                                                            j7 >>= c3;
                                                                            i30++;
                                                                            jArr13 = jArr13;
                                                                        }
                                                                        jArr4 = jArr13;
                                                                        if (i29 != 8) {
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        jArr4 = jArr13;
                                                                    }
                                                                    if (i28 == length7) {
                                                                        break;
                                                                    }
                                                                    i28++;
                                                                    objArr12 = objArr3;
                                                                    length6 = i4;
                                                                    jArr13 = jArr4;
                                                                }
                                                            } else {
                                                                obj4 = next;
                                                                map3 = map4;
                                                                objArr3 = objArr12;
                                                                i4 = length6;
                                                            }
                                                        } else {
                                                            obj4 = next;
                                                            map3 = map4;
                                                            objArr3 = objArr12;
                                                            i4 = length6;
                                                            mutableScatterSet.add(obj15);
                                                            z = true;
                                                        }
                                                    }
                                                } else {
                                                    it2 = it3;
                                                    obj4 = next;
                                                    map3 = map4;
                                                    scopeMap3 = scopeMap;
                                                    jArr3 = jArr12;
                                                    objArr3 = objArr12;
                                                    i4 = length6;
                                                    str2 = str6;
                                                }
                                                j6 >>= 8;
                                                i27++;
                                                it3 = it2;
                                                str6 = str2;
                                                map4 = map3;
                                                scopeMap = scopeMap3;
                                                jArr12 = jArr3;
                                                next = obj4;
                                                objArr12 = objArr3;
                                                length6 = i4;
                                            }
                                            it = it3;
                                            obj = next;
                                            map2 = map4;
                                            scopeMap2 = scopeMap;
                                            jArr2 = jArr12;
                                            objArr2 = objArr12;
                                            int i31 = length6;
                                            str = str6;
                                            if (i26 != 8) {
                                                break;
                                            }
                                            length6 = i31;
                                        } else {
                                            it = it3;
                                            obj = next;
                                            map2 = map4;
                                            scopeMap2 = scopeMap;
                                            jArr2 = jArr12;
                                            objArr2 = objArr12;
                                            str = str6;
                                        }
                                        if (i25 == length6) {
                                            break;
                                        }
                                        i25++;
                                        it3 = it;
                                        str6 = str;
                                        map4 = map2;
                                        scopeMap = scopeMap2;
                                        jArr12 = jArr2;
                                        next = obj;
                                        objArr12 = objArr2;
                                    }
                                } else {
                                    it = it3;
                                    obj = next;
                                    map2 = map4;
                                    scopeMap2 = scopeMap;
                                    str = str6;
                                }
                                map = map2;
                            } else {
                                it = it3;
                                obj = next;
                                scopeMap2 = scopeMap;
                                str = str6;
                                androidx.compose.runtime.DerivedState<?> derivedState4 = (androidx.compose.runtime.DerivedState) obj3;
                                map = map4;
                                java.lang.Object obj16 = map.get(derivedState4);
                                androidx.compose.runtime.SnapshotMutationPolicy<?> policy4 = derivedState4.getPolicy();
                                if (policy4 == null) {
                                    policy4 = androidx.compose.runtime.SnapshotStateKt.structuralEqualityPolicy();
                                }
                                if (policy4.equivalent(derivedState4.getCurrentRecord().getCurrentValue(), obj16)) {
                                    this.statesToReread.add(derivedState4);
                                } else {
                                    java.lang.Object obj17 = scopeMap8.getMap().get(derivedState4);
                                    if (obj17 != null) {
                                        if (obj17 instanceof androidx.collection.MutableScatterSet) {
                                            androidx.collection.MutableScatterSet mutableScatterSet9 = (androidx.collection.MutableScatterSet) obj17;
                                            java.lang.Object[] objArr14 = mutableScatterSet9.elements;
                                            long[] jArr14 = mutableScatterSet9.metadata;
                                            int length8 = jArr14.length - 2;
                                            if (length8 >= 0) {
                                                int i32 = 0;
                                                while (true) {
                                                    long j8 = jArr14[i32];
                                                    if ((((~j8) << 7) & j8 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                        if (i32 != length8) {
                                                            break;
                                                            break;
                                                        }
                                                        i32++;
                                                    } else {
                                                        int i33 = 8 - ((~(i32 - length8)) >>> 31);
                                                        for (int i34 = 0; i34 < i33; i34++) {
                                                            if ((j8 & 255) < 128) {
                                                                mutableScatterSet.add(objArr14[(i32 << 3) + i34]);
                                                                c2 = '\b';
                                                                z = true;
                                                            } else {
                                                                c2 = '\b';
                                                            }
                                                            j8 >>= c2;
                                                        }
                                                        if (i33 != 8) {
                                                            break;
                                                        }
                                                        if (i32 != length8) {
                                                            break;
                                                        }
                                                        i32++;
                                                    }
                                                }
                                            }
                                        } else {
                                            mutableScatterSet.add(obj17);
                                            z = true;
                                        }
                                    }
                                }
                            }
                            obj2 = scopeMap8.getMap().get(obj);
                            if (obj2 == null) {
                                if (obj2 instanceof androidx.collection.MutableScatterSet) {
                                    androidx.collection.MutableScatterSet mutableScatterSet10 = (androidx.collection.MutableScatterSet) obj2;
                                    objArr = mutableScatterSet10.elements;
                                    jArr = mutableScatterSet10.metadata;
                                    length = jArr.length - 2;
                                    if (length >= 0) {
                                        i = 0;
                                        while (true) {
                                            j = jArr[i];
                                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                                i2 = 8 - ((~(i - length)) >>> 31);
                                                for (i3 = 0; i3 < i2; i3++) {
                                                    if ((j & 255) < 128) {
                                                        mutableScatterSet.add(objArr[(i << 3) + i3]);
                                                        c = '\b';
                                                        z = true;
                                                    } else {
                                                        c = '\b';
                                                    }
                                                    j >>= c;
                                                }
                                                if (i2 == 8) {
                                                    break;
                                                }
                                            }
                                            if (i != length) {
                                                break;
                                            }
                                            i++;
                                        }
                                    }
                                } else {
                                    mutableScatterSet.add(obj2);
                                    z = true;
                                }
                            }
                        } else {
                            it = it3;
                            map = map4;
                            scopeMap2 = scopeMap9;
                            str = str6;
                        }
                    } else {
                        scopeMap = scopeMap9;
                        if (scopeMap.contains(next)) {
                            it = it3;
                            obj = next;
                            map = map4;
                            scopeMap2 = scopeMap;
                            str = str6;
                        } else {
                            it = it3;
                            obj = next;
                            map = map4;
                            scopeMap2 = scopeMap;
                            str = str6;
                        }
                        obj2 = scopeMap8.getMap().get(obj);
                        if (obj2 == null) {
                            if (obj2 instanceof androidx.collection.MutableScatterSet) {
                                androidx.collection.MutableScatterSet mutableScatterSet11 = (androidx.collection.MutableScatterSet) obj2;
                                objArr = mutableScatterSet11.elements;
                                jArr = mutableScatterSet11.metadata;
                                length = jArr.length - 2;
                                if (length >= 0) {
                                    i = 0;
                                    while (true) {
                                        j = jArr[i];
                                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                            i2 = 8 - ((~(i - length)) >>> 31);
                                            while (i3 < i2) {
                                                if ((j & 255) < 128) {
                                                    mutableScatterSet.add(objArr[(i << 3) + i3]);
                                                    c = '\b';
                                                    z = true;
                                                } else {
                                                    c = '\b';
                                                }
                                                j >>= c;
                                            }
                                            if (i2 == 8) {
                                                break;
                                                break;
                                            }
                                        }
                                        if (i != length) {
                                            break;
                                            break;
                                        }
                                        i++;
                                    }
                                }
                            } else {
                                mutableScatterSet.add(obj2);
                                z = true;
                            }
                        }
                    }
                    map4 = map;
                    str6 = str;
                    scopeMap9 = scopeMap2;
                    it3 = it;
                }
            }
            if (this.statesToReread.isNotEmpty()) {
                androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.DerivedState<?>> mutableVector = this.statesToReread;
                int size2 = mutableVector.getSize();
                if (size2 > 0) {
                    androidx.compose.runtime.DerivedState<?>[] content = mutableVector.getContent();
                    while (true) {
                        rereadDerivedState(content[i12]);
                        int i35 = i12 + 1;
                        if (i35 >= size2) {
                            break;
                        }
                        i12 = i35;
                    }
                }
                this.statesToReread.clear();
            }
            return z;
        }
    }

    public final void clear(java.lang.Object scope) {
        synchronized (this.observedScopeMaps) {
            androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap> mutableVector = this.observedScopeMaps;
            int size = mutableVector.getSize();
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap observedScopeMap = mutableVector.getContent()[i2];
                observedScopeMap.clearScopeObservations(scope);
                if (!observedScopeMap.hasScopeObservations()) {
                    i++;
                } else if (i > 0) {
                    mutableVector.getContent()[i2 - i] = mutableVector.getContent()[i2];
                }
            }
            int i3 = size - i;
            kotlin.collections.ArraysKt.fill(mutableVector.getContent(), (java.lang.Object) null, i3, size);
            mutableVector.setSize(i3);
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    public final void clearIf(kotlin.jvm.functions.Function1<java.lang.Object, java.lang.Boolean> predicate) {
        synchronized (this.observedScopeMaps) {
            androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap> mutableVector = this.observedScopeMaps;
            int size = mutableVector.getSize();
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap observedScopeMap = mutableVector.getContent()[i2];
                observedScopeMap.removeScopeIf(predicate);
                if (!observedScopeMap.hasScopeObservations()) {
                    i++;
                } else if (i > 0) {
                    mutableVector.getContent()[i2 - i] = mutableVector.getContent()[i2];
                }
            }
            int i3 = size - i;
            kotlin.collections.ArraysKt.fill(mutableVector.getContent(), (java.lang.Object) null, i3, size);
            mutableVector.setSize(i3);
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    public final void clear() {
        synchronized (this.observedScopeMaps) {
            androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap> mutableVector = this.observedScopeMaps;
            int size = mutableVector.getSize();
            if (size > 0) {
                androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap[] content = mutableVector.getContent();
                int i = 0;
                do {
                    content[i].clear();
                    i++;
                } while (i < size);
            }
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    private final <T> androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap ensureMap(kotlin.jvm.functions.Function1<? super T, kotlin.Unit> onChanged) {
        androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap observedScopeMap;
        androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap> mutableVector = this.observedScopeMaps;
        int size = mutableVector.getSize();
        if (size <= 0) {
            observedScopeMap = null;
            break;
        }
        androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap[] content = mutableVector.getContent();
        int i = 0;
        while (true) {
            observedScopeMap = content[i];
            if (observedScopeMap.getOnChanged() == onChanged) {
                break;
            }
            i++;
            if (i >= size) {
                observedScopeMap = null;
                break;
            }
        }
        androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap observedScopeMap2 = observedScopeMap;
        if (observedScopeMap2 != null) {
            return observedScopeMap2;
        }
        kotlin.jvm.internal.Intrinsics.checkNotNull(onChanged, "null cannot be cast to non-null type kotlin.Function1<kotlin.Any, kotlin.Unit>");
        androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap observedScopeMap3 = new androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap((kotlin.jvm.functions.Function1) kotlin.jvm.internal.TypeIntrinsics.beforeCheckcastToFunctionOfArity(onChanged, 1));
        this.observedScopeMaps.add(observedScopeMap3);
        return observedScopeMap3;
    }
}
