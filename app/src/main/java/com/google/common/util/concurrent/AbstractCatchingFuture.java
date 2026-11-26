package com.google.common.util.concurrent;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.util.concurrent.ElementTypesAreNonnullByDefault
abstract class AbstractCatchingFuture<V, X extends java.lang.Throwable, F, T> extends com.google.common.util.concurrent.FluentFuture.TrustedFuture<V> implements java.lang.Runnable {

    @javax.annotation.CheckForNull
    java.lang.Class<X> exceptionType;

    @javax.annotation.CheckForNull
    F fallback;

    @javax.annotation.CheckForNull
    com.google.common.util.concurrent.ListenableFuture<? extends V> inputFuture;

    @com.google.common.util.concurrent.ParametricNullness
    abstract T doFallback(F f, X x) throws java.lang.Exception;

    abstract void setResult(@com.google.common.util.concurrent.ParametricNullness T t);

    static <V, X extends java.lang.Throwable> com.google.common.util.concurrent.ListenableFuture<V> create(com.google.common.util.concurrent.ListenableFuture<? extends V> listenableFuture, java.lang.Class<X> cls, com.google.common.base.Function<? super X, ? extends V> function, java.util.concurrent.Executor executor) {
        com.google.common.util.concurrent.AbstractCatchingFuture.CatchingFuture catchingFuture = new com.google.common.util.concurrent.AbstractCatchingFuture.CatchingFuture(listenableFuture, cls, function);
        listenableFuture.addListener(catchingFuture, com.google.common.util.concurrent.MoreExecutors.rejectionPropagatingExecutor(executor, catchingFuture));
        return catchingFuture;
    }

    static <X extends java.lang.Throwable, V> com.google.common.util.concurrent.ListenableFuture<V> create(com.google.common.util.concurrent.ListenableFuture<? extends V> listenableFuture, java.lang.Class<X> cls, com.google.common.util.concurrent.AsyncFunction<? super X, ? extends V> asyncFunction, java.util.concurrent.Executor executor) {
        com.google.common.util.concurrent.AbstractCatchingFuture.AsyncCatchingFuture asyncCatchingFuture = new com.google.common.util.concurrent.AbstractCatchingFuture.AsyncCatchingFuture(listenableFuture, cls, asyncFunction);
        listenableFuture.addListener(asyncCatchingFuture, com.google.common.util.concurrent.MoreExecutors.rejectionPropagatingExecutor(executor, asyncCatchingFuture));
        return asyncCatchingFuture;
    }

    AbstractCatchingFuture(com.google.common.util.concurrent.ListenableFuture<? extends V> listenableFuture, java.lang.Class<X> cls, F f) {
        this.inputFuture = (com.google.common.util.concurrent.ListenableFuture) com.google.common.base.Preconditions.checkNotNull(listenableFuture);
        this.exceptionType = (java.lang.Class) com.google.common.base.Preconditions.checkNotNull(cls);
        this.fallback = (F) com.google.common.base.Preconditions.checkNotNull(f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [F, java.lang.Class<X extends java.lang.Throwable>] */
    @Override // java.lang.Runnable
    public final void run() {
        java.lang.Object done;
        com.google.common.util.concurrent.ListenableFuture<? extends V> listenableFuture = this.inputFuture;
        java.lang.Class<X> cls = this.exceptionType;
        F f = this.fallback;
        if (((f == null) || ((listenableFuture == null) | (cls == null))) || isCancelled()) {
            return;
        }
        ?? r3 = (java.lang.Class<X>) null;
        this.inputFuture = null;
        try {
            th = listenableFuture instanceof com.google.common.util.concurrent.internal.InternalFutureFailureAccess ? com.google.common.util.concurrent.internal.InternalFutures.tryInternalFastPathGetFailure((com.google.common.util.concurrent.internal.InternalFutureFailureAccess) listenableFuture) : null;
            done = th == null ? com.google.common.util.concurrent.Futures.getDone(listenableFuture) : null;
        } catch (java.util.concurrent.ExecutionException e) {
            java.lang.Throwable cause = e.getCause();
            if (cause == null) {
                java.lang.String strValueOf = java.lang.String.valueOf(listenableFuture.getClass());
                java.lang.String strValueOf2 = java.lang.String.valueOf(e.getClass());
                cause = new java.lang.NullPointerException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 35 + java.lang.String.valueOf(strValueOf2).length()).append("Future type ").append(strValueOf).append(" threw ").append(strValueOf2).append(" without a cause").toString());
            }
            th = cause;
        } catch (java.lang.Throwable th) {
            th = th;
        }
        if (th == null) {
            set(com.google.common.util.concurrent.NullnessCasts.uncheckedCastNullableTToT(done));
            return;
        }
        if (!com.google.common.util.concurrent.Platform.isInstanceOfThrowableClass(th, cls)) {
            setFuture(listenableFuture);
            return;
        }
        try {
            java.lang.Object objDoFallback = doFallback(f, th);
            this.exceptionType = null;
            this.fallback = null;
            setResult(objDoFallback);
        } catch (java.lang.Throwable th2) {
            try {
                setException(th2);
            } finally {
                this.exceptionType = null;
                this.fallback = null;
            }
        }
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    @javax.annotation.CheckForNull
    protected java.lang.String pendingToString() {
        java.lang.String string;
        com.google.common.util.concurrent.ListenableFuture<? extends V> listenableFuture = this.inputFuture;
        java.lang.Class<X> cls = this.exceptionType;
        F f = this.fallback;
        java.lang.String strPendingToString = super.pendingToString();
        if (listenableFuture != null) {
            java.lang.String strValueOf = java.lang.String.valueOf(listenableFuture);
            string = new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 16).append("inputFuture=[").append(strValueOf).append("], ").toString();
        } else {
            string = "";
        }
        if (cls != null && f != null) {
            java.lang.String strValueOf2 = java.lang.String.valueOf(cls);
            java.lang.String strValueOf3 = java.lang.String.valueOf(f);
            return new java.lang.StringBuilder(java.lang.String.valueOf(string).length() + 29 + java.lang.String.valueOf(strValueOf2).length() + java.lang.String.valueOf(strValueOf3).length()).append(string).append("exceptionType=[").append(strValueOf2).append("], fallback=[").append(strValueOf3).append("]").toString();
        }
        if (strPendingToString == null) {
            return null;
        }
        java.lang.String strValueOf4 = java.lang.String.valueOf(string);
        java.lang.String strValueOf5 = java.lang.String.valueOf(strPendingToString);
        return strValueOf5.length() != 0 ? strValueOf4.concat(strValueOf5) : new java.lang.String(strValueOf4);
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    protected final void afterDone() {
        maybePropagateCancellationTo(this.inputFuture);
        this.inputFuture = null;
        this.exceptionType = null;
        this.fallback = null;
    }

    private static final class AsyncCatchingFuture<V, X extends java.lang.Throwable> extends com.google.common.util.concurrent.AbstractCatchingFuture<V, X, com.google.common.util.concurrent.AsyncFunction<? super X, ? extends V>, com.google.common.util.concurrent.ListenableFuture<? extends V>> {
        AsyncCatchingFuture(com.google.common.util.concurrent.ListenableFuture<? extends V> listenableFuture, java.lang.Class<X> cls, com.google.common.util.concurrent.AsyncFunction<? super X, ? extends V> asyncFunction) {
            super(listenableFuture, cls, asyncFunction);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.util.concurrent.AbstractCatchingFuture
        public com.google.common.util.concurrent.ListenableFuture<? extends V> doFallback(com.google.common.util.concurrent.AsyncFunction<? super X, ? extends V> asyncFunction, X x) throws java.lang.Exception {
            com.google.common.util.concurrent.ListenableFuture<? extends V> listenableFutureApply = asyncFunction.apply(x);
            com.google.common.base.Preconditions.checkNotNull(listenableFutureApply, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", asyncFunction);
            return listenableFutureApply;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.util.concurrent.AbstractCatchingFuture
        public void setResult(com.google.common.util.concurrent.ListenableFuture<? extends V> listenableFuture) {
            setFuture(listenableFuture);
        }
    }

    private static final class CatchingFuture<V, X extends java.lang.Throwable> extends com.google.common.util.concurrent.AbstractCatchingFuture<V, X, com.google.common.base.Function<? super X, ? extends V>, V> {
        CatchingFuture(com.google.common.util.concurrent.ListenableFuture<? extends V> listenableFuture, java.lang.Class<X> cls, com.google.common.base.Function<? super X, ? extends V> function) {
            super(listenableFuture, cls, function);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.util.concurrent.AbstractCatchingFuture
        @com.google.common.util.concurrent.ParametricNullness
        public V doFallback(com.google.common.base.Function<? super X, ? extends V> function, X x) throws java.lang.Exception {
            return function.apply(x);
        }

        @Override // com.google.common.util.concurrent.AbstractCatchingFuture
        void setResult(@com.google.common.util.concurrent.ParametricNullness V v) {
            set(v);
        }
    }
}
