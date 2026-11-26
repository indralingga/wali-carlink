package com.google.common.util.concurrent;

/* JADX INFO: loaded from: classes2.dex */
@com.google.errorprone.annotations.DoNotMock("Use ClosingFuture.from(Futures.immediate*Future)")
@com.google.common.util.concurrent.ElementTypesAreNonnullByDefault
public final class ClosingFuture<V> {
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(com.google.common.util.concurrent.ClosingFuture.class.getName());
    private final com.google.common.util.concurrent.ClosingFuture.CloseableList closeables;
    private final com.google.common.util.concurrent.FluentFuture<V> future;
    private final java.util.concurrent.atomic.AtomicReference<com.google.common.util.concurrent.ClosingFuture.State> state;

    public interface AsyncClosingCallable<V> {
        com.google.common.util.concurrent.ClosingFuture<V> call(com.google.common.util.concurrent.ClosingFuture.DeferredCloser deferredCloser) throws java.lang.Exception;
    }

    public interface AsyncClosingFunction<T, U> {
        com.google.common.util.concurrent.ClosingFuture<U> apply(com.google.common.util.concurrent.ClosingFuture.DeferredCloser deferredCloser, @com.google.common.util.concurrent.ParametricNullness T t) throws java.lang.Exception;
    }

    public interface ClosingCallable<V> {
        @com.google.common.util.concurrent.ParametricNullness
        V call(com.google.common.util.concurrent.ClosingFuture.DeferredCloser deferredCloser) throws java.lang.Exception;
    }

    public interface ClosingFunction<T, U> {
        @com.google.common.util.concurrent.ParametricNullness
        U apply(com.google.common.util.concurrent.ClosingFuture.DeferredCloser deferredCloser, @com.google.common.util.concurrent.ParametricNullness T t) throws java.lang.Exception;
    }

    enum State {
        OPEN,
        SUBSUMED,
        WILL_CLOSE,
        CLOSING,
        CLOSED,
        WILL_CREATE_VALUE_AND_CLOSER
    }

    public interface ValueAndCloserConsumer<V> {
        void accept(com.google.common.util.concurrent.ClosingFuture.ValueAndCloser<V> valueAndCloser);
    }

    public static final class DeferredCloser {
        private final com.google.common.util.concurrent.ClosingFuture.CloseableList list;

        DeferredCloser(com.google.common.util.concurrent.ClosingFuture.CloseableList closeableList) {
            this.list = closeableList;
        }

        @com.google.common.util.concurrent.ParametricNullness
        public <C extends java.io.Closeable> C eventuallyClose(@com.google.common.util.concurrent.ParametricNullness C c, java.util.concurrent.Executor executor) {
            com.google.common.base.Preconditions.checkNotNull(executor);
            if (c != null) {
                this.list.add(c, executor);
            }
            return c;
        }
    }

    public static final class ValueAndCloser<V> {
        private final com.google.common.util.concurrent.ClosingFuture<? extends V> closingFuture;

        ValueAndCloser(com.google.common.util.concurrent.ClosingFuture<? extends V> closingFuture) {
            this.closingFuture = (com.google.common.util.concurrent.ClosingFuture) com.google.common.base.Preconditions.checkNotNull(closingFuture);
        }

        @com.google.common.util.concurrent.ParametricNullness
        public V get() throws java.util.concurrent.ExecutionException {
            return (V) com.google.common.util.concurrent.Futures.getDone(((com.google.common.util.concurrent.ClosingFuture) this.closingFuture).future);
        }

        public void closeAsync() {
            this.closingFuture.close();
        }
    }

    public static <V> com.google.common.util.concurrent.ClosingFuture<V> submit(com.google.common.util.concurrent.ClosingFuture.ClosingCallable<V> closingCallable, java.util.concurrent.Executor executor) {
        return new com.google.common.util.concurrent.ClosingFuture<>(closingCallable, executor);
    }

    public static <V> com.google.common.util.concurrent.ClosingFuture<V> submitAsync(com.google.common.util.concurrent.ClosingFuture.AsyncClosingCallable<V> asyncClosingCallable, java.util.concurrent.Executor executor) {
        return new com.google.common.util.concurrent.ClosingFuture<>(asyncClosingCallable, executor);
    }

    public static <V> com.google.common.util.concurrent.ClosingFuture<V> from(com.google.common.util.concurrent.ListenableFuture<V> listenableFuture) {
        return new com.google.common.util.concurrent.ClosingFuture<>(listenableFuture);
    }

    @java.lang.Deprecated
    public static <C extends java.io.Closeable> com.google.common.util.concurrent.ClosingFuture<C> eventuallyClosing(com.google.common.util.concurrent.ListenableFuture<C> listenableFuture, final java.util.concurrent.Executor executor) {
        com.google.common.base.Preconditions.checkNotNull(executor);
        com.google.common.util.concurrent.ClosingFuture<C> closingFuture = new com.google.common.util.concurrent.ClosingFuture<>(com.google.common.util.concurrent.Futures.nonCancellationPropagating(listenableFuture));
        com.google.common.util.concurrent.Futures.addCallback(listenableFuture, new com.google.common.util.concurrent.FutureCallback<java.io.Closeable>() { // from class: com.google.common.util.concurrent.ClosingFuture.1
            @Override // com.google.common.util.concurrent.FutureCallback
            public void onFailure(java.lang.Throwable th) {
            }

            @Override // com.google.common.util.concurrent.FutureCallback
            public void onSuccess(@javax.annotation.CheckForNull java.io.Closeable closeable) {
                com.google.common.util.concurrent.ClosingFuture.this.closeables.closer.eventuallyClose(closeable, executor);
            }
        }, com.google.common.util.concurrent.MoreExecutors.directExecutor());
        return closingFuture;
    }

    public static com.google.common.util.concurrent.ClosingFuture.Combiner whenAllComplete(java.lang.Iterable<? extends com.google.common.util.concurrent.ClosingFuture<?>> iterable) {
        return new com.google.common.util.concurrent.ClosingFuture.Combiner(false, iterable);
    }

    public static com.google.common.util.concurrent.ClosingFuture.Combiner whenAllComplete(com.google.common.util.concurrent.ClosingFuture<?> closingFuture, com.google.common.util.concurrent.ClosingFuture<?>... closingFutureArr) {
        return whenAllComplete(com.google.common.collect.Lists.asList(closingFuture, closingFutureArr));
    }

    public static com.google.common.util.concurrent.ClosingFuture.Combiner whenAllSucceed(java.lang.Iterable<? extends com.google.common.util.concurrent.ClosingFuture<?>> iterable) {
        return new com.google.common.util.concurrent.ClosingFuture.Combiner(true, iterable);
    }

    public static <V1, V2> com.google.common.util.concurrent.ClosingFuture.Combiner2<V1, V2> whenAllSucceed(com.google.common.util.concurrent.ClosingFuture<V1> closingFuture, com.google.common.util.concurrent.ClosingFuture<V2> closingFuture2) {
        return new com.google.common.util.concurrent.ClosingFuture.Combiner2<>(closingFuture2);
    }

    public static <V1, V2, V3> com.google.common.util.concurrent.ClosingFuture.Combiner3<V1, V2, V3> whenAllSucceed(com.google.common.util.concurrent.ClosingFuture<V1> closingFuture, com.google.common.util.concurrent.ClosingFuture<V2> closingFuture2, com.google.common.util.concurrent.ClosingFuture<V3> closingFuture3) {
        return new com.google.common.util.concurrent.ClosingFuture.Combiner3<>(closingFuture2, closingFuture3);
    }

    public static <V1, V2, V3, V4> com.google.common.util.concurrent.ClosingFuture.Combiner4<V1, V2, V3, V4> whenAllSucceed(com.google.common.util.concurrent.ClosingFuture<V1> closingFuture, com.google.common.util.concurrent.ClosingFuture<V2> closingFuture2, com.google.common.util.concurrent.ClosingFuture<V3> closingFuture3, com.google.common.util.concurrent.ClosingFuture<V4> closingFuture4) {
        return new com.google.common.util.concurrent.ClosingFuture.Combiner4<>(closingFuture2, closingFuture3, closingFuture4);
    }

    public static <V1, V2, V3, V4, V5> com.google.common.util.concurrent.ClosingFuture.Combiner5<V1, V2, V3, V4, V5> whenAllSucceed(com.google.common.util.concurrent.ClosingFuture<V1> closingFuture, com.google.common.util.concurrent.ClosingFuture<V2> closingFuture2, com.google.common.util.concurrent.ClosingFuture<V3> closingFuture3, com.google.common.util.concurrent.ClosingFuture<V4> closingFuture4, com.google.common.util.concurrent.ClosingFuture<V5> closingFuture5) {
        return new com.google.common.util.concurrent.ClosingFuture.Combiner5<>(closingFuture2, closingFuture3, closingFuture4, closingFuture5);
    }

    public static com.google.common.util.concurrent.ClosingFuture.Combiner whenAllSucceed(com.google.common.util.concurrent.ClosingFuture<?> closingFuture, com.google.common.util.concurrent.ClosingFuture<?> closingFuture2, com.google.common.util.concurrent.ClosingFuture<?> closingFuture3, com.google.common.util.concurrent.ClosingFuture<?> closingFuture4, com.google.common.util.concurrent.ClosingFuture<?> closingFuture5, com.google.common.util.concurrent.ClosingFuture<?> closingFuture6, com.google.common.util.concurrent.ClosingFuture<?>... closingFutureArr) {
        return whenAllSucceed(com.google.common.collect.FluentIterable.of(closingFuture, closingFuture2, closingFuture3, closingFuture4, closingFuture5, closingFuture6).append(closingFutureArr));
    }

    private ClosingFuture(com.google.common.util.concurrent.ListenableFuture<V> listenableFuture) {
        this.state = new java.util.concurrent.atomic.AtomicReference<>(com.google.common.util.concurrent.ClosingFuture.State.OPEN);
        this.closeables = new com.google.common.util.concurrent.ClosingFuture.CloseableList();
        this.future = com.google.common.util.concurrent.FluentFuture.from(listenableFuture);
    }

    private ClosingFuture(final com.google.common.util.concurrent.ClosingFuture.ClosingCallable<V> closingCallable, java.util.concurrent.Executor executor) {
        this.state = new java.util.concurrent.atomic.AtomicReference<>(com.google.common.util.concurrent.ClosingFuture.State.OPEN);
        this.closeables = new com.google.common.util.concurrent.ClosingFuture.CloseableList();
        com.google.common.base.Preconditions.checkNotNull(closingCallable);
        com.google.common.util.concurrent.TrustedListenableFutureTask trustedListenableFutureTaskCreate = com.google.common.util.concurrent.TrustedListenableFutureTask.create(new java.util.concurrent.Callable<V>() { // from class: com.google.common.util.concurrent.ClosingFuture.2
            @Override // java.util.concurrent.Callable
            @com.google.common.util.concurrent.ParametricNullness
            public V call() throws java.lang.Exception {
                return (V) closingCallable.call(com.google.common.util.concurrent.ClosingFuture.this.closeables.closer);
            }

            public java.lang.String toString() {
                return closingCallable.toString();
            }
        });
        executor.execute(trustedListenableFutureTaskCreate);
        this.future = trustedListenableFutureTaskCreate;
    }

    private ClosingFuture(final com.google.common.util.concurrent.ClosingFuture.AsyncClosingCallable<V> asyncClosingCallable, java.util.concurrent.Executor executor) {
        this.state = new java.util.concurrent.atomic.AtomicReference<>(com.google.common.util.concurrent.ClosingFuture.State.OPEN);
        this.closeables = new com.google.common.util.concurrent.ClosingFuture.CloseableList();
        com.google.common.base.Preconditions.checkNotNull(asyncClosingCallable);
        com.google.common.util.concurrent.TrustedListenableFutureTask trustedListenableFutureTaskCreate = com.google.common.util.concurrent.TrustedListenableFutureTask.create(new com.google.common.util.concurrent.AsyncCallable<V>() { // from class: com.google.common.util.concurrent.ClosingFuture.3
            @Override // com.google.common.util.concurrent.AsyncCallable
            public com.google.common.util.concurrent.ListenableFuture<V> call() throws java.lang.Exception {
                com.google.common.util.concurrent.ClosingFuture.CloseableList closeableList = new com.google.common.util.concurrent.ClosingFuture.CloseableList();
                try {
                    com.google.common.util.concurrent.ClosingFuture<V> closingFutureCall = asyncClosingCallable.call(closeableList.closer);
                    closingFutureCall.becomeSubsumedInto(com.google.common.util.concurrent.ClosingFuture.this.closeables);
                    return ((com.google.common.util.concurrent.ClosingFuture) closingFutureCall).future;
                } finally {
                    com.google.common.util.concurrent.ClosingFuture.this.closeables.add(closeableList, com.google.common.util.concurrent.MoreExecutors.directExecutor());
                }
            }

            public java.lang.String toString() {
                return asyncClosingCallable.toString();
            }
        });
        executor.execute(trustedListenableFutureTaskCreate);
        this.future = trustedListenableFutureTaskCreate;
    }

    public com.google.common.util.concurrent.ListenableFuture<?> statusFuture() {
        return com.google.common.util.concurrent.Futures.nonCancellationPropagating(this.future.transform(com.google.common.base.Functions.constant(null), com.google.common.util.concurrent.MoreExecutors.directExecutor()));
    }

    public <U> com.google.common.util.concurrent.ClosingFuture<U> transform(final com.google.common.util.concurrent.ClosingFuture.ClosingFunction<? super V, U> closingFunction, java.util.concurrent.Executor executor) {
        com.google.common.base.Preconditions.checkNotNull(closingFunction);
        return derive(this.future.transformAsync(new com.google.common.util.concurrent.AsyncFunction<V, U>() { // from class: com.google.common.util.concurrent.ClosingFuture.4
            @Override // com.google.common.util.concurrent.AsyncFunction
            public com.google.common.util.concurrent.ListenableFuture<U> apply(V v) throws java.lang.Exception {
                return com.google.common.util.concurrent.ClosingFuture.this.closeables.applyClosingFunction(closingFunction, v);
            }

            public java.lang.String toString() {
                return closingFunction.toString();
            }
        }, executor));
    }

    public <U> com.google.common.util.concurrent.ClosingFuture<U> transformAsync(final com.google.common.util.concurrent.ClosingFuture.AsyncClosingFunction<? super V, U> asyncClosingFunction, java.util.concurrent.Executor executor) {
        com.google.common.base.Preconditions.checkNotNull(asyncClosingFunction);
        return derive(this.future.transformAsync(new com.google.common.util.concurrent.AsyncFunction<V, U>() { // from class: com.google.common.util.concurrent.ClosingFuture.5
            @Override // com.google.common.util.concurrent.AsyncFunction
            public com.google.common.util.concurrent.ListenableFuture<U> apply(V v) throws java.lang.Exception {
                return com.google.common.util.concurrent.ClosingFuture.this.closeables.applyAsyncClosingFunction(asyncClosingFunction, v);
            }

            public java.lang.String toString() {
                return asyncClosingFunction.toString();
            }
        }, executor));
    }

    public static <V, U> com.google.common.util.concurrent.ClosingFuture.AsyncClosingFunction<V, U> withoutCloser(final com.google.common.util.concurrent.AsyncFunction<V, U> asyncFunction) {
        com.google.common.base.Preconditions.checkNotNull(asyncFunction);
        return new com.google.common.util.concurrent.ClosingFuture.AsyncClosingFunction<V, U>() { // from class: com.google.common.util.concurrent.ClosingFuture.6
            @Override // com.google.common.util.concurrent.ClosingFuture.AsyncClosingFunction
            public com.google.common.util.concurrent.ClosingFuture<U> apply(com.google.common.util.concurrent.ClosingFuture.DeferredCloser deferredCloser, V v) throws java.lang.Exception {
                return com.google.common.util.concurrent.ClosingFuture.from(asyncFunction.apply(v));
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <X extends java.lang.Throwable> com.google.common.util.concurrent.ClosingFuture<V> catching(java.lang.Class<X> cls, com.google.common.util.concurrent.ClosingFuture.ClosingFunction<? super X, ? extends V> closingFunction, java.util.concurrent.Executor executor) {
        return catchingMoreGeneric(cls, closingFunction, executor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private <X extends java.lang.Throwable, W extends V> com.google.common.util.concurrent.ClosingFuture<V> catchingMoreGeneric(java.lang.Class<X> cls, final com.google.common.util.concurrent.ClosingFuture.ClosingFunction<? super X, W> closingFunction, java.util.concurrent.Executor executor) {
        com.google.common.base.Preconditions.checkNotNull(closingFunction);
        return (com.google.common.util.concurrent.ClosingFuture<V>) derive(this.future.catchingAsync(cls, new com.google.common.util.concurrent.AsyncFunction<X, W>() { // from class: com.google.common.util.concurrent.ClosingFuture.7
            /* JADX WARN: Incorrect types in method signature: (TX;)Lcom/google/common/util/concurrent/ListenableFuture<TW;>; */
            @Override // com.google.common.util.concurrent.AsyncFunction
            public com.google.common.util.concurrent.ListenableFuture apply(java.lang.Throwable th) throws java.lang.Exception {
                return com.google.common.util.concurrent.ClosingFuture.this.closeables.applyClosingFunction(closingFunction, th);
            }

            public java.lang.String toString() {
                return closingFunction.toString();
            }
        }, executor));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <X extends java.lang.Throwable> com.google.common.util.concurrent.ClosingFuture<V> catchingAsync(java.lang.Class<X> cls, com.google.common.util.concurrent.ClosingFuture.AsyncClosingFunction<? super X, ? extends V> asyncClosingFunction, java.util.concurrent.Executor executor) {
        return catchingAsyncMoreGeneric(cls, asyncClosingFunction, executor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private <X extends java.lang.Throwable, W extends V> com.google.common.util.concurrent.ClosingFuture<V> catchingAsyncMoreGeneric(java.lang.Class<X> cls, final com.google.common.util.concurrent.ClosingFuture.AsyncClosingFunction<? super X, W> asyncClosingFunction, java.util.concurrent.Executor executor) {
        com.google.common.base.Preconditions.checkNotNull(asyncClosingFunction);
        return (com.google.common.util.concurrent.ClosingFuture<V>) derive(this.future.catchingAsync(cls, new com.google.common.util.concurrent.AsyncFunction<X, W>() { // from class: com.google.common.util.concurrent.ClosingFuture.8
            /* JADX WARN: Incorrect types in method signature: (TX;)Lcom/google/common/util/concurrent/ListenableFuture<TW;>; */
            @Override // com.google.common.util.concurrent.AsyncFunction
            public com.google.common.util.concurrent.ListenableFuture apply(java.lang.Throwable th) throws java.lang.Exception {
                return com.google.common.util.concurrent.ClosingFuture.this.closeables.applyAsyncClosingFunction(asyncClosingFunction, th);
            }

            public java.lang.String toString() {
                return asyncClosingFunction.toString();
            }
        }, executor));
    }

    public com.google.common.util.concurrent.FluentFuture<V> finishToFuture() {
        if (compareAndUpdateState(com.google.common.util.concurrent.ClosingFuture.State.OPEN, com.google.common.util.concurrent.ClosingFuture.State.WILL_CLOSE)) {
            logger.log(java.util.logging.Level.FINER, "will close {0}", this);
            this.future.addListener(new java.lang.Runnable() { // from class: com.google.common.util.concurrent.ClosingFuture.9
                @Override // java.lang.Runnable
                public void run() {
                    com.google.common.util.concurrent.ClosingFuture.this.checkAndUpdateState(com.google.common.util.concurrent.ClosingFuture.State.WILL_CLOSE, com.google.common.util.concurrent.ClosingFuture.State.CLOSING);
                    com.google.common.util.concurrent.ClosingFuture.this.close();
                    com.google.common.util.concurrent.ClosingFuture.this.checkAndUpdateState(com.google.common.util.concurrent.ClosingFuture.State.CLOSING, com.google.common.util.concurrent.ClosingFuture.State.CLOSED);
                }
            }, com.google.common.util.concurrent.MoreExecutors.directExecutor());
        } else {
            switch (com.google.common.util.concurrent.ClosingFuture.AnonymousClass12.$SwitchMap$com$google$common$util$concurrent$ClosingFuture$State[this.state.get().ordinal()]) {
                case 1:
                    throw new java.lang.IllegalStateException("Cannot call finishToFuture() after deriving another step");
                case 2:
                    throw new java.lang.IllegalStateException("Cannot call finishToFuture() after calling finishToValueAndCloser()");
                case 3:
                case 4:
                case 5:
                    throw new java.lang.IllegalStateException("Cannot call finishToFuture() twice");
                case 6:
                    throw new java.lang.AssertionError();
            }
        }
        return this.future;
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.ClosingFuture$12, reason: invalid class name */
    static /* synthetic */ class AnonymousClass12 {
        static final /* synthetic */ int[] $SwitchMap$com$google$common$util$concurrent$ClosingFuture$State;

        static {
            int[] iArr = new int[com.google.common.util.concurrent.ClosingFuture.State.values().length];
            $SwitchMap$com$google$common$util$concurrent$ClosingFuture$State = iArr;
            try {
                iArr[com.google.common.util.concurrent.ClosingFuture.State.SUBSUMED.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$common$util$concurrent$ClosingFuture$State[com.google.common.util.concurrent.ClosingFuture.State.WILL_CREATE_VALUE_AND_CLOSER.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$common$util$concurrent$ClosingFuture$State[com.google.common.util.concurrent.ClosingFuture.State.WILL_CLOSE.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$common$util$concurrent$ClosingFuture$State[com.google.common.util.concurrent.ClosingFuture.State.CLOSING.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$common$util$concurrent$ClosingFuture$State[com.google.common.util.concurrent.ClosingFuture.State.CLOSED.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$common$util$concurrent$ClosingFuture$State[com.google.common.util.concurrent.ClosingFuture.State.OPEN.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
        }
    }

    public void finishToValueAndCloser(final com.google.common.util.concurrent.ClosingFuture.ValueAndCloserConsumer<? super V> valueAndCloserConsumer, java.util.concurrent.Executor executor) {
        com.google.common.base.Preconditions.checkNotNull(valueAndCloserConsumer);
        if (!compareAndUpdateState(com.google.common.util.concurrent.ClosingFuture.State.OPEN, com.google.common.util.concurrent.ClosingFuture.State.WILL_CREATE_VALUE_AND_CLOSER)) {
            int i = com.google.common.util.concurrent.ClosingFuture.AnonymousClass12.$SwitchMap$com$google$common$util$concurrent$ClosingFuture$State[this.state.get().ordinal()];
            if (i == 1) {
                throw new java.lang.IllegalStateException("Cannot call finishToValueAndCloser() after deriving another step");
            }
            if (i == 2) {
                throw new java.lang.IllegalStateException("Cannot call finishToValueAndCloser() twice");
            }
            if (i == 3 || i == 4 || i == 5) {
                throw new java.lang.IllegalStateException("Cannot call finishToValueAndCloser() after calling finishToFuture()");
            }
            throw new java.lang.AssertionError(this.state);
        }
        this.future.addListener(new java.lang.Runnable() { // from class: com.google.common.util.concurrent.ClosingFuture.10
            @Override // java.lang.Runnable
            public void run() {
                com.google.common.util.concurrent.ClosingFuture.provideValueAndCloser(valueAndCloserConsumer, com.google.common.util.concurrent.ClosingFuture.this);
            }
        }, executor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <C, V extends C> void provideValueAndCloser(com.google.common.util.concurrent.ClosingFuture.ValueAndCloserConsumer<C> valueAndCloserConsumer, com.google.common.util.concurrent.ClosingFuture<V> closingFuture) {
        valueAndCloserConsumer.accept(new com.google.common.util.concurrent.ClosingFuture.ValueAndCloser<>(closingFuture));
    }

    public boolean cancel(boolean z) {
        logger.log(java.util.logging.Level.FINER, "cancelling {0}", this);
        boolean zCancel = this.future.cancel(z);
        if (zCancel) {
            close();
        }
        return zCancel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void close() {
        logger.log(java.util.logging.Level.FINER, "closing {0}", this);
        this.closeables.close();
    }

    private <U> com.google.common.util.concurrent.ClosingFuture<U> derive(com.google.common.util.concurrent.FluentFuture<U> fluentFuture) {
        com.google.common.util.concurrent.ClosingFuture<U> closingFuture = new com.google.common.util.concurrent.ClosingFuture<>(fluentFuture);
        becomeSubsumedInto(closingFuture.closeables);
        return closingFuture;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void becomeSubsumedInto(com.google.common.util.concurrent.ClosingFuture.CloseableList closeableList) {
        checkAndUpdateState(com.google.common.util.concurrent.ClosingFuture.State.OPEN, com.google.common.util.concurrent.ClosingFuture.State.SUBSUMED);
        closeableList.add(this.closeables, com.google.common.util.concurrent.MoreExecutors.directExecutor());
    }

    public static final class Peeker {
        private volatile boolean beingCalled;
        private final com.google.common.collect.ImmutableList<com.google.common.util.concurrent.ClosingFuture<?>> futures;

        private Peeker(com.google.common.collect.ImmutableList<com.google.common.util.concurrent.ClosingFuture<?>> immutableList) {
            this.futures = (com.google.common.collect.ImmutableList) com.google.common.base.Preconditions.checkNotNull(immutableList);
        }

        @com.google.common.util.concurrent.ParametricNullness
        public final <D> D getDone(com.google.common.util.concurrent.ClosingFuture<D> closingFuture) throws java.util.concurrent.ExecutionException {
            com.google.common.base.Preconditions.checkState(this.beingCalled);
            com.google.common.base.Preconditions.checkArgument(this.futures.contains(closingFuture));
            return (D) com.google.common.util.concurrent.Futures.getDone(((com.google.common.util.concurrent.ClosingFuture) closingFuture).future);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @com.google.common.util.concurrent.ParametricNullness
        public <V> V call(com.google.common.util.concurrent.ClosingFuture.Combiner.CombiningCallable<V> combiningCallable, com.google.common.util.concurrent.ClosingFuture.CloseableList closeableList) throws java.lang.Exception {
            this.beingCalled = true;
            com.google.common.util.concurrent.ClosingFuture.CloseableList closeableList2 = new com.google.common.util.concurrent.ClosingFuture.CloseableList();
            try {
                return combiningCallable.call(closeableList2.closer, this);
            } finally {
                closeableList.add(closeableList2, com.google.common.util.concurrent.MoreExecutors.directExecutor());
                this.beingCalled = false;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public <V> com.google.common.util.concurrent.FluentFuture<V> callAsync(com.google.common.util.concurrent.ClosingFuture.Combiner.AsyncCombiningCallable<V> asyncCombiningCallable, com.google.common.util.concurrent.ClosingFuture.CloseableList closeableList) throws java.lang.Exception {
            this.beingCalled = true;
            com.google.common.util.concurrent.ClosingFuture.CloseableList closeableList2 = new com.google.common.util.concurrent.ClosingFuture.CloseableList();
            try {
                com.google.common.util.concurrent.ClosingFuture<V> closingFutureCall = asyncCombiningCallable.call(closeableList2.closer, this);
                closingFutureCall.becomeSubsumedInto(closeableList);
                return ((com.google.common.util.concurrent.ClosingFuture) closingFutureCall).future;
            } finally {
                closeableList.add(closeableList2, com.google.common.util.concurrent.MoreExecutors.directExecutor());
                this.beingCalled = false;
            }
        }
    }

    @com.google.errorprone.annotations.DoNotMock("Use ClosingFuture.whenAllSucceed() or .whenAllComplete() instead.")
    public static class Combiner {
        private static final com.google.common.base.Function<com.google.common.util.concurrent.ClosingFuture<?>, com.google.common.util.concurrent.FluentFuture<?>> INNER_FUTURE = new com.google.common.base.Function<com.google.common.util.concurrent.ClosingFuture<?>, com.google.common.util.concurrent.FluentFuture<?>>() { // from class: com.google.common.util.concurrent.ClosingFuture.Combiner.3
            @Override // com.google.common.base.Function
            public com.google.common.util.concurrent.FluentFuture<?> apply(com.google.common.util.concurrent.ClosingFuture<?> closingFuture) {
                return ((com.google.common.util.concurrent.ClosingFuture) closingFuture).future;
            }
        };
        private final boolean allMustSucceed;
        private final com.google.common.util.concurrent.ClosingFuture.CloseableList closeables;
        protected final com.google.common.collect.ImmutableList<com.google.common.util.concurrent.ClosingFuture<?>> inputs;

        public interface AsyncCombiningCallable<V> {
            com.google.common.util.concurrent.ClosingFuture<V> call(com.google.common.util.concurrent.ClosingFuture.DeferredCloser deferredCloser, com.google.common.util.concurrent.ClosingFuture.Peeker peeker) throws java.lang.Exception;
        }

        public interface CombiningCallable<V> {
            @com.google.common.util.concurrent.ParametricNullness
            V call(com.google.common.util.concurrent.ClosingFuture.DeferredCloser deferredCloser, com.google.common.util.concurrent.ClosingFuture.Peeker peeker) throws java.lang.Exception;
        }

        private Combiner(boolean z, java.lang.Iterable<? extends com.google.common.util.concurrent.ClosingFuture<?>> iterable) {
            this.closeables = new com.google.common.util.concurrent.ClosingFuture.CloseableList();
            this.allMustSucceed = z;
            this.inputs = com.google.common.collect.ImmutableList.copyOf(iterable);
            java.util.Iterator<? extends com.google.common.util.concurrent.ClosingFuture<?>> it = iterable.iterator();
            while (it.hasNext()) {
                it.next().becomeSubsumedInto(this.closeables);
            }
        }

        public <V> com.google.common.util.concurrent.ClosingFuture<V> call(final com.google.common.util.concurrent.ClosingFuture.Combiner.CombiningCallable<V> combiningCallable, java.util.concurrent.Executor executor) {
            com.google.common.util.concurrent.ClosingFuture<V> closingFuture = new com.google.common.util.concurrent.ClosingFuture<>(futureCombiner().call(new java.util.concurrent.Callable<V>() { // from class: com.google.common.util.concurrent.ClosingFuture.Combiner.1
                @Override // java.util.concurrent.Callable
                @com.google.common.util.concurrent.ParametricNullness
                public V call() throws java.lang.Exception {
                    return (V) new com.google.common.util.concurrent.ClosingFuture.Peeker(com.google.common.util.concurrent.ClosingFuture.Combiner.this.inputs).call(combiningCallable, com.google.common.util.concurrent.ClosingFuture.Combiner.this.closeables);
                }

                public java.lang.String toString() {
                    return combiningCallable.toString();
                }
            }, executor));
            ((com.google.common.util.concurrent.ClosingFuture) closingFuture).closeables.add(this.closeables, com.google.common.util.concurrent.MoreExecutors.directExecutor());
            return closingFuture;
        }

        public <V> com.google.common.util.concurrent.ClosingFuture<V> callAsync(final com.google.common.util.concurrent.ClosingFuture.Combiner.AsyncCombiningCallable<V> asyncCombiningCallable, java.util.concurrent.Executor executor) {
            com.google.common.util.concurrent.ClosingFuture<V> closingFuture = new com.google.common.util.concurrent.ClosingFuture<>(futureCombiner().callAsync(new com.google.common.util.concurrent.AsyncCallable<V>() { // from class: com.google.common.util.concurrent.ClosingFuture.Combiner.2
                @Override // com.google.common.util.concurrent.AsyncCallable
                public com.google.common.util.concurrent.ListenableFuture<V> call() throws java.lang.Exception {
                    return new com.google.common.util.concurrent.ClosingFuture.Peeker(com.google.common.util.concurrent.ClosingFuture.Combiner.this.inputs).callAsync(asyncCombiningCallable, com.google.common.util.concurrent.ClosingFuture.Combiner.this.closeables);
                }

                public java.lang.String toString() {
                    return asyncCombiningCallable.toString();
                }
            }, executor));
            ((com.google.common.util.concurrent.ClosingFuture) closingFuture).closeables.add(this.closeables, com.google.common.util.concurrent.MoreExecutors.directExecutor());
            return closingFuture;
        }

        private com.google.common.util.concurrent.Futures.FutureCombiner<java.lang.Object> futureCombiner() {
            if (this.allMustSucceed) {
                return com.google.common.util.concurrent.Futures.whenAllSucceed(inputFutures());
            }
            return com.google.common.util.concurrent.Futures.whenAllComplete(inputFutures());
        }

        private com.google.common.collect.ImmutableList<com.google.common.util.concurrent.FluentFuture<?>> inputFutures() {
            return com.google.common.collect.FluentIterable.from(this.inputs).transform(INNER_FUTURE).toList();
        }
    }

    public static final class Combiner2<V1, V2> extends com.google.common.util.concurrent.ClosingFuture.Combiner {
        private final com.google.common.util.concurrent.ClosingFuture<V1> future1;
        private final com.google.common.util.concurrent.ClosingFuture<V2> future2;

        public interface AsyncClosingFunction2<V1, V2, U> {
            com.google.common.util.concurrent.ClosingFuture<U> apply(com.google.common.util.concurrent.ClosingFuture.DeferredCloser deferredCloser, @com.google.common.util.concurrent.ParametricNullness V1 v1, @com.google.common.util.concurrent.ParametricNullness V2 v2) throws java.lang.Exception;
        }

        public interface ClosingFunction2<V1, V2, U> {
            @com.google.common.util.concurrent.ParametricNullness
            U apply(com.google.common.util.concurrent.ClosingFuture.DeferredCloser deferredCloser, @com.google.common.util.concurrent.ParametricNullness V1 v1, @com.google.common.util.concurrent.ParametricNullness V2 v2) throws java.lang.Exception;
        }

        private Combiner2(com.google.common.util.concurrent.ClosingFuture<V1> closingFuture, com.google.common.util.concurrent.ClosingFuture<V2> closingFuture2) {
            super(true, com.google.common.collect.ImmutableList.of((com.google.common.util.concurrent.ClosingFuture<V2>) closingFuture, closingFuture2));
            this.future1 = closingFuture;
            this.future2 = closingFuture2;
        }

        public <U> com.google.common.util.concurrent.ClosingFuture<U> call(final com.google.common.util.concurrent.ClosingFuture.Combiner2.ClosingFunction2<V1, V2, U> closingFunction2, java.util.concurrent.Executor executor) {
            return call(new com.google.common.util.concurrent.ClosingFuture.Combiner.CombiningCallable<U>() { // from class: com.google.common.util.concurrent.ClosingFuture.Combiner2.1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.google.common.util.concurrent.ClosingFuture.Combiner.CombiningCallable
                @com.google.common.util.concurrent.ParametricNullness
                public U call(com.google.common.util.concurrent.ClosingFuture.DeferredCloser deferredCloser, com.google.common.util.concurrent.ClosingFuture.Peeker peeker) throws java.lang.Exception {
                    return (U) closingFunction2.apply(deferredCloser, peeker.getDone(com.google.common.util.concurrent.ClosingFuture.Combiner2.this.future1), peeker.getDone(com.google.common.util.concurrent.ClosingFuture.Combiner2.this.future2));
                }

                public java.lang.String toString() {
                    return closingFunction2.toString();
                }
            }, executor);
        }

        public <U> com.google.common.util.concurrent.ClosingFuture<U> callAsync(final com.google.common.util.concurrent.ClosingFuture.Combiner2.AsyncClosingFunction2<V1, V2, U> asyncClosingFunction2, java.util.concurrent.Executor executor) {
            return callAsync(new com.google.common.util.concurrent.ClosingFuture.Combiner.AsyncCombiningCallable<U>() { // from class: com.google.common.util.concurrent.ClosingFuture.Combiner2.2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.google.common.util.concurrent.ClosingFuture.Combiner.AsyncCombiningCallable
                public com.google.common.util.concurrent.ClosingFuture<U> call(com.google.common.util.concurrent.ClosingFuture.DeferredCloser deferredCloser, com.google.common.util.concurrent.ClosingFuture.Peeker peeker) throws java.lang.Exception {
                    return asyncClosingFunction2.apply(deferredCloser, peeker.getDone(com.google.common.util.concurrent.ClosingFuture.Combiner2.this.future1), peeker.getDone(com.google.common.util.concurrent.ClosingFuture.Combiner2.this.future2));
                }

                public java.lang.String toString() {
                    return asyncClosingFunction2.toString();
                }
            }, executor);
        }
    }

    public static final class Combiner3<V1, V2, V3> extends com.google.common.util.concurrent.ClosingFuture.Combiner {
        private final com.google.common.util.concurrent.ClosingFuture<V1> future1;
        private final com.google.common.util.concurrent.ClosingFuture<V2> future2;
        private final com.google.common.util.concurrent.ClosingFuture<V3> future3;

        public interface AsyncClosingFunction3<V1, V2, V3, U> {
            com.google.common.util.concurrent.ClosingFuture<U> apply(com.google.common.util.concurrent.ClosingFuture.DeferredCloser deferredCloser, @com.google.common.util.concurrent.ParametricNullness V1 v1, @com.google.common.util.concurrent.ParametricNullness V2 v2, @com.google.common.util.concurrent.ParametricNullness V3 v3) throws java.lang.Exception;
        }

        public interface ClosingFunction3<V1, V2, V3, U> {
            @com.google.common.util.concurrent.ParametricNullness
            U apply(com.google.common.util.concurrent.ClosingFuture.DeferredCloser deferredCloser, @com.google.common.util.concurrent.ParametricNullness V1 v1, @com.google.common.util.concurrent.ParametricNullness V2 v2, @com.google.common.util.concurrent.ParametricNullness V3 v3) throws java.lang.Exception;
        }

        private Combiner3(com.google.common.util.concurrent.ClosingFuture<V1> closingFuture, com.google.common.util.concurrent.ClosingFuture<V2> closingFuture2, com.google.common.util.concurrent.ClosingFuture<V3> closingFuture3) {
            super(true, com.google.common.collect.ImmutableList.of((com.google.common.util.concurrent.ClosingFuture<V3>) closingFuture, (com.google.common.util.concurrent.ClosingFuture<V3>) closingFuture2, closingFuture3));
            this.future1 = closingFuture;
            this.future2 = closingFuture2;
            this.future3 = closingFuture3;
        }

        public <U> com.google.common.util.concurrent.ClosingFuture<U> call(final com.google.common.util.concurrent.ClosingFuture.Combiner3.ClosingFunction3<V1, V2, V3, U> closingFunction3, java.util.concurrent.Executor executor) {
            return call(new com.google.common.util.concurrent.ClosingFuture.Combiner.CombiningCallable<U>() { // from class: com.google.common.util.concurrent.ClosingFuture.Combiner3.1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.google.common.util.concurrent.ClosingFuture.Combiner.CombiningCallable
                @com.google.common.util.concurrent.ParametricNullness
                public U call(com.google.common.util.concurrent.ClosingFuture.DeferredCloser deferredCloser, com.google.common.util.concurrent.ClosingFuture.Peeker peeker) throws java.lang.Exception {
                    return (U) closingFunction3.apply(deferredCloser, peeker.getDone(com.google.common.util.concurrent.ClosingFuture.Combiner3.this.future1), peeker.getDone(com.google.common.util.concurrent.ClosingFuture.Combiner3.this.future2), peeker.getDone(com.google.common.util.concurrent.ClosingFuture.Combiner3.this.future3));
                }

                public java.lang.String toString() {
                    return closingFunction3.toString();
                }
            }, executor);
        }

        public <U> com.google.common.util.concurrent.ClosingFuture<U> callAsync(final com.google.common.util.concurrent.ClosingFuture.Combiner3.AsyncClosingFunction3<V1, V2, V3, U> asyncClosingFunction3, java.util.concurrent.Executor executor) {
            return callAsync(new com.google.common.util.concurrent.ClosingFuture.Combiner.AsyncCombiningCallable<U>() { // from class: com.google.common.util.concurrent.ClosingFuture.Combiner3.2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.google.common.util.concurrent.ClosingFuture.Combiner.AsyncCombiningCallable
                public com.google.common.util.concurrent.ClosingFuture<U> call(com.google.common.util.concurrent.ClosingFuture.DeferredCloser deferredCloser, com.google.common.util.concurrent.ClosingFuture.Peeker peeker) throws java.lang.Exception {
                    return asyncClosingFunction3.apply(deferredCloser, peeker.getDone(com.google.common.util.concurrent.ClosingFuture.Combiner3.this.future1), peeker.getDone(com.google.common.util.concurrent.ClosingFuture.Combiner3.this.future2), peeker.getDone(com.google.common.util.concurrent.ClosingFuture.Combiner3.this.future3));
                }

                public java.lang.String toString() {
                    return asyncClosingFunction3.toString();
                }
            }, executor);
        }
    }

    public static final class Combiner4<V1, V2, V3, V4> extends com.google.common.util.concurrent.ClosingFuture.Combiner {
        private final com.google.common.util.concurrent.ClosingFuture<V1> future1;
        private final com.google.common.util.concurrent.ClosingFuture<V2> future2;
        private final com.google.common.util.concurrent.ClosingFuture<V3> future3;
        private final com.google.common.util.concurrent.ClosingFuture<V4> future4;

        public interface AsyncClosingFunction4<V1, V2, V3, V4, U> {
            com.google.common.util.concurrent.ClosingFuture<U> apply(com.google.common.util.concurrent.ClosingFuture.DeferredCloser deferredCloser, @com.google.common.util.concurrent.ParametricNullness V1 v1, @com.google.common.util.concurrent.ParametricNullness V2 v2, @com.google.common.util.concurrent.ParametricNullness V3 v3, @com.google.common.util.concurrent.ParametricNullness V4 v4) throws java.lang.Exception;
        }

        public interface ClosingFunction4<V1, V2, V3, V4, U> {
            @com.google.common.util.concurrent.ParametricNullness
            U apply(com.google.common.util.concurrent.ClosingFuture.DeferredCloser deferredCloser, @com.google.common.util.concurrent.ParametricNullness V1 v1, @com.google.common.util.concurrent.ParametricNullness V2 v2, @com.google.common.util.concurrent.ParametricNullness V3 v3, @com.google.common.util.concurrent.ParametricNullness V4 v4) throws java.lang.Exception;
        }

        private Combiner4(com.google.common.util.concurrent.ClosingFuture<V1> closingFuture, com.google.common.util.concurrent.ClosingFuture<V2> closingFuture2, com.google.common.util.concurrent.ClosingFuture<V3> closingFuture3, com.google.common.util.concurrent.ClosingFuture<V4> closingFuture4) {
            super(true, com.google.common.collect.ImmutableList.of((com.google.common.util.concurrent.ClosingFuture<V4>) closingFuture, (com.google.common.util.concurrent.ClosingFuture<V4>) closingFuture2, (com.google.common.util.concurrent.ClosingFuture<V4>) closingFuture3, closingFuture4));
            this.future1 = closingFuture;
            this.future2 = closingFuture2;
            this.future3 = closingFuture3;
            this.future4 = closingFuture4;
        }

        public <U> com.google.common.util.concurrent.ClosingFuture<U> call(final com.google.common.util.concurrent.ClosingFuture.Combiner4.ClosingFunction4<V1, V2, V3, V4, U> closingFunction4, java.util.concurrent.Executor executor) {
            return call(new com.google.common.util.concurrent.ClosingFuture.Combiner.CombiningCallable<U>() { // from class: com.google.common.util.concurrent.ClosingFuture.Combiner4.1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.google.common.util.concurrent.ClosingFuture.Combiner.CombiningCallable
                @com.google.common.util.concurrent.ParametricNullness
                public U call(com.google.common.util.concurrent.ClosingFuture.DeferredCloser deferredCloser, com.google.common.util.concurrent.ClosingFuture.Peeker peeker) throws java.lang.Exception {
                    return (U) closingFunction4.apply(deferredCloser, peeker.getDone(com.google.common.util.concurrent.ClosingFuture.Combiner4.this.future1), peeker.getDone(com.google.common.util.concurrent.ClosingFuture.Combiner4.this.future2), peeker.getDone(com.google.common.util.concurrent.ClosingFuture.Combiner4.this.future3), peeker.getDone(com.google.common.util.concurrent.ClosingFuture.Combiner4.this.future4));
                }

                public java.lang.String toString() {
                    return closingFunction4.toString();
                }
            }, executor);
        }

        public <U> com.google.common.util.concurrent.ClosingFuture<U> callAsync(final com.google.common.util.concurrent.ClosingFuture.Combiner4.AsyncClosingFunction4<V1, V2, V3, V4, U> asyncClosingFunction4, java.util.concurrent.Executor executor) {
            return callAsync(new com.google.common.util.concurrent.ClosingFuture.Combiner.AsyncCombiningCallable<U>() { // from class: com.google.common.util.concurrent.ClosingFuture.Combiner4.2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.google.common.util.concurrent.ClosingFuture.Combiner.AsyncCombiningCallable
                public com.google.common.util.concurrent.ClosingFuture<U> call(com.google.common.util.concurrent.ClosingFuture.DeferredCloser deferredCloser, com.google.common.util.concurrent.ClosingFuture.Peeker peeker) throws java.lang.Exception {
                    return asyncClosingFunction4.apply(deferredCloser, peeker.getDone(com.google.common.util.concurrent.ClosingFuture.Combiner4.this.future1), peeker.getDone(com.google.common.util.concurrent.ClosingFuture.Combiner4.this.future2), peeker.getDone(com.google.common.util.concurrent.ClosingFuture.Combiner4.this.future3), peeker.getDone(com.google.common.util.concurrent.ClosingFuture.Combiner4.this.future4));
                }

                public java.lang.String toString() {
                    return asyncClosingFunction4.toString();
                }
            }, executor);
        }
    }

    public static final class Combiner5<V1, V2, V3, V4, V5> extends com.google.common.util.concurrent.ClosingFuture.Combiner {
        private final com.google.common.util.concurrent.ClosingFuture<V1> future1;
        private final com.google.common.util.concurrent.ClosingFuture<V2> future2;
        private final com.google.common.util.concurrent.ClosingFuture<V3> future3;
        private final com.google.common.util.concurrent.ClosingFuture<V4> future4;
        private final com.google.common.util.concurrent.ClosingFuture<V5> future5;

        public interface AsyncClosingFunction5<V1, V2, V3, V4, V5, U> {
            com.google.common.util.concurrent.ClosingFuture<U> apply(com.google.common.util.concurrent.ClosingFuture.DeferredCloser deferredCloser, @com.google.common.util.concurrent.ParametricNullness V1 v1, @com.google.common.util.concurrent.ParametricNullness V2 v2, @com.google.common.util.concurrent.ParametricNullness V3 v3, @com.google.common.util.concurrent.ParametricNullness V4 v4, @com.google.common.util.concurrent.ParametricNullness V5 v5) throws java.lang.Exception;
        }

        public interface ClosingFunction5<V1, V2, V3, V4, V5, U> {
            @com.google.common.util.concurrent.ParametricNullness
            U apply(com.google.common.util.concurrent.ClosingFuture.DeferredCloser deferredCloser, @com.google.common.util.concurrent.ParametricNullness V1 v1, @com.google.common.util.concurrent.ParametricNullness V2 v2, @com.google.common.util.concurrent.ParametricNullness V3 v3, @com.google.common.util.concurrent.ParametricNullness V4 v4, @com.google.common.util.concurrent.ParametricNullness V5 v5) throws java.lang.Exception;
        }

        private Combiner5(com.google.common.util.concurrent.ClosingFuture<V1> closingFuture, com.google.common.util.concurrent.ClosingFuture<V2> closingFuture2, com.google.common.util.concurrent.ClosingFuture<V3> closingFuture3, com.google.common.util.concurrent.ClosingFuture<V4> closingFuture4, com.google.common.util.concurrent.ClosingFuture<V5> closingFuture5) {
            super(true, com.google.common.collect.ImmutableList.of((com.google.common.util.concurrent.ClosingFuture<V5>) closingFuture, (com.google.common.util.concurrent.ClosingFuture<V5>) closingFuture2, (com.google.common.util.concurrent.ClosingFuture<V5>) closingFuture3, (com.google.common.util.concurrent.ClosingFuture<V5>) closingFuture4, closingFuture5));
            this.future1 = closingFuture;
            this.future2 = closingFuture2;
            this.future3 = closingFuture3;
            this.future4 = closingFuture4;
            this.future5 = closingFuture5;
        }

        public <U> com.google.common.util.concurrent.ClosingFuture<U> call(final com.google.common.util.concurrent.ClosingFuture.Combiner5.ClosingFunction5<V1, V2, V3, V4, V5, U> closingFunction5, java.util.concurrent.Executor executor) {
            return call(new com.google.common.util.concurrent.ClosingFuture.Combiner.CombiningCallable<U>() { // from class: com.google.common.util.concurrent.ClosingFuture.Combiner5.1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.google.common.util.concurrent.ClosingFuture.Combiner.CombiningCallable
                @com.google.common.util.concurrent.ParametricNullness
                public U call(com.google.common.util.concurrent.ClosingFuture.DeferredCloser deferredCloser, com.google.common.util.concurrent.ClosingFuture.Peeker peeker) throws java.lang.Exception {
                    return (U) closingFunction5.apply(deferredCloser, peeker.getDone(com.google.common.util.concurrent.ClosingFuture.Combiner5.this.future1), peeker.getDone(com.google.common.util.concurrent.ClosingFuture.Combiner5.this.future2), peeker.getDone(com.google.common.util.concurrent.ClosingFuture.Combiner5.this.future3), peeker.getDone(com.google.common.util.concurrent.ClosingFuture.Combiner5.this.future4), peeker.getDone(com.google.common.util.concurrent.ClosingFuture.Combiner5.this.future5));
                }

                public java.lang.String toString() {
                    return closingFunction5.toString();
                }
            }, executor);
        }

        public <U> com.google.common.util.concurrent.ClosingFuture<U> callAsync(final com.google.common.util.concurrent.ClosingFuture.Combiner5.AsyncClosingFunction5<V1, V2, V3, V4, V5, U> asyncClosingFunction5, java.util.concurrent.Executor executor) {
            return callAsync(new com.google.common.util.concurrent.ClosingFuture.Combiner.AsyncCombiningCallable<U>() { // from class: com.google.common.util.concurrent.ClosingFuture.Combiner5.2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.google.common.util.concurrent.ClosingFuture.Combiner.AsyncCombiningCallable
                public com.google.common.util.concurrent.ClosingFuture<U> call(com.google.common.util.concurrent.ClosingFuture.DeferredCloser deferredCloser, com.google.common.util.concurrent.ClosingFuture.Peeker peeker) throws java.lang.Exception {
                    return asyncClosingFunction5.apply(deferredCloser, peeker.getDone(com.google.common.util.concurrent.ClosingFuture.Combiner5.this.future1), peeker.getDone(com.google.common.util.concurrent.ClosingFuture.Combiner5.this.future2), peeker.getDone(com.google.common.util.concurrent.ClosingFuture.Combiner5.this.future3), peeker.getDone(com.google.common.util.concurrent.ClosingFuture.Combiner5.this.future4), peeker.getDone(com.google.common.util.concurrent.ClosingFuture.Combiner5.this.future5));
                }

                public java.lang.String toString() {
                    return asyncClosingFunction5.toString();
                }
            }, executor);
        }
    }

    public java.lang.String toString() {
        return com.google.common.base.MoreObjects.toStringHelper(this).add("state", this.state.get()).addValue(this.future).toString();
    }

    protected void finalize() {
        if (this.state.get().equals(com.google.common.util.concurrent.ClosingFuture.State.OPEN)) {
            logger.log(java.util.logging.Level.SEVERE, "Uh oh! An open ClosingFuture has leaked and will close: {0}", this);
            finishToFuture();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void closeQuietly(@javax.annotation.CheckForNull final java.io.Closeable closeable, java.util.concurrent.Executor executor) {
        if (closeable == null) {
            return;
        }
        try {
            executor.execute(new java.lang.Runnable() { // from class: com.google.common.util.concurrent.ClosingFuture.11
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        closeable.close();
                    } catch (java.io.IOException | java.lang.RuntimeException e) {
                        com.google.common.util.concurrent.ClosingFuture.logger.log(java.util.logging.Level.WARNING, "thrown by close()", e);
                    }
                }
            });
        } catch (java.util.concurrent.RejectedExecutionException e) {
            java.util.logging.Logger logger2 = logger;
            if (logger2.isLoggable(java.util.logging.Level.WARNING)) {
                logger2.log(java.util.logging.Level.WARNING, java.lang.String.format("while submitting close to %s; will close inline", executor), (java.lang.Throwable) e);
            }
            closeQuietly(closeable, com.google.common.util.concurrent.MoreExecutors.directExecutor());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkAndUpdateState(com.google.common.util.concurrent.ClosingFuture.State state, com.google.common.util.concurrent.ClosingFuture.State state2) {
        com.google.common.base.Preconditions.checkState(compareAndUpdateState(state, state2), "Expected state to be %s, but it was %s", state, state2);
    }

    private boolean compareAndUpdateState(com.google.common.util.concurrent.ClosingFuture.State state, com.google.common.util.concurrent.ClosingFuture.State state2) {
        return androidx.compose.animation.core.MutatorMutex$$ExternalSyntheticBackportWithForwarding0.m(this.state, state, state2);
    }

    private static final class CloseableList extends java.util.IdentityHashMap<java.io.Closeable, java.util.concurrent.Executor> implements java.io.Closeable {
        private volatile boolean closed;
        private final com.google.common.util.concurrent.ClosingFuture.DeferredCloser closer;

        @javax.annotation.CheckForNull
        private volatile java.util.concurrent.CountDownLatch whenClosed;

        private CloseableList() {
            this.closer = new com.google.common.util.concurrent.ClosingFuture.DeferredCloser(this);
        }

        /* JADX WARN: Multi-variable type inference failed */
        <V, U> com.google.common.util.concurrent.ListenableFuture<U> applyClosingFunction(com.google.common.util.concurrent.ClosingFuture.ClosingFunction<? super V, U> closingFunction, @com.google.common.util.concurrent.ParametricNullness V v) throws java.lang.Exception {
            com.google.common.util.concurrent.ClosingFuture.CloseableList closeableList = new com.google.common.util.concurrent.ClosingFuture.CloseableList();
            try {
                return com.google.common.util.concurrent.Futures.immediateFuture(closingFunction.apply(closeableList.closer, v));
            } finally {
                add(closeableList, com.google.common.util.concurrent.MoreExecutors.directExecutor());
            }
        }

        <V, U> com.google.common.util.concurrent.FluentFuture<U> applyAsyncClosingFunction(com.google.common.util.concurrent.ClosingFuture.AsyncClosingFunction<V, U> asyncClosingFunction, @com.google.common.util.concurrent.ParametricNullness V v) throws java.lang.Exception {
            com.google.common.util.concurrent.ClosingFuture.CloseableList closeableList = new com.google.common.util.concurrent.ClosingFuture.CloseableList();
            try {
                com.google.common.util.concurrent.ClosingFuture<U> closingFutureApply = asyncClosingFunction.apply(closeableList.closer, v);
                closingFutureApply.becomeSubsumedInto(closeableList);
                return ((com.google.common.util.concurrent.ClosingFuture) closingFutureApply).future;
            } finally {
                add(closeableList, com.google.common.util.concurrent.MoreExecutors.directExecutor());
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.closed) {
                return;
            }
            synchronized (this) {
                if (this.closed) {
                    return;
                }
                this.closed = true;
                for (java.util.Map.Entry<java.io.Closeable, java.util.concurrent.Executor> entry : entrySet()) {
                    com.google.common.util.concurrent.ClosingFuture.closeQuietly(entry.getKey(), entry.getValue());
                }
                clear();
                if (this.whenClosed != null) {
                    this.whenClosed.countDown();
                }
            }
        }

        void add(@javax.annotation.CheckForNull java.io.Closeable closeable, java.util.concurrent.Executor executor) {
            com.google.common.base.Preconditions.checkNotNull(executor);
            if (closeable == null) {
                return;
            }
            synchronized (this) {
                if (this.closed) {
                    com.google.common.util.concurrent.ClosingFuture.closeQuietly(closeable, executor);
                } else {
                    put(closeable, executor);
                }
            }
        }

        java.util.concurrent.CountDownLatch whenClosedCountDown() {
            if (this.closed) {
                return new java.util.concurrent.CountDownLatch(0);
            }
            synchronized (this) {
                if (this.closed) {
                    return new java.util.concurrent.CountDownLatch(0);
                }
                com.google.common.base.Preconditions.checkState(this.whenClosed == null);
                java.util.concurrent.CountDownLatch countDownLatch = new java.util.concurrent.CountDownLatch(1);
                this.whenClosed = countDownLatch;
                return countDownLatch;
            }
        }
    }

    java.util.concurrent.CountDownLatch whenClosedCountDown() {
        return this.closeables.whenClosedCountDown();
    }
}
