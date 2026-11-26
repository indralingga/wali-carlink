package com.google.common.util.concurrent;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.util.concurrent.ElementTypesAreNonnullByDefault
abstract class AbstractTransformFuture<I, O, F, T> extends com.google.common.util.concurrent.FluentFuture.TrustedFuture<O> implements java.lang.Runnable {

    @javax.annotation.CheckForNull
    F function;

    @javax.annotation.CheckForNull
    com.google.common.util.concurrent.ListenableFuture<? extends I> inputFuture;

    @com.google.common.util.concurrent.ParametricNullness
    abstract T doTransform(F f, @com.google.common.util.concurrent.ParametricNullness I i) throws java.lang.Exception;

    abstract void setResult(@com.google.common.util.concurrent.ParametricNullness T t);

    static <I, O> com.google.common.util.concurrent.ListenableFuture<O> create(com.google.common.util.concurrent.ListenableFuture<I> listenableFuture, com.google.common.util.concurrent.AsyncFunction<? super I, ? extends O> asyncFunction, java.util.concurrent.Executor executor) {
        com.google.common.base.Preconditions.checkNotNull(executor);
        com.google.common.util.concurrent.AbstractTransformFuture.AsyncTransformFuture asyncTransformFuture = new com.google.common.util.concurrent.AbstractTransformFuture.AsyncTransformFuture(listenableFuture, asyncFunction);
        listenableFuture.addListener(asyncTransformFuture, com.google.common.util.concurrent.MoreExecutors.rejectionPropagatingExecutor(executor, asyncTransformFuture));
        return asyncTransformFuture;
    }

    static <I, O> com.google.common.util.concurrent.ListenableFuture<O> create(com.google.common.util.concurrent.ListenableFuture<I> listenableFuture, com.google.common.base.Function<? super I, ? extends O> function, java.util.concurrent.Executor executor) {
        com.google.common.base.Preconditions.checkNotNull(function);
        com.google.common.util.concurrent.AbstractTransformFuture.TransformFuture transformFuture = new com.google.common.util.concurrent.AbstractTransformFuture.TransformFuture(listenableFuture, function);
        listenableFuture.addListener(transformFuture, com.google.common.util.concurrent.MoreExecutors.rejectionPropagatingExecutor(executor, transformFuture));
        return transformFuture;
    }

    AbstractTransformFuture(com.google.common.util.concurrent.ListenableFuture<? extends I> listenableFuture, F f) {
        this.inputFuture = (com.google.common.util.concurrent.ListenableFuture) com.google.common.base.Preconditions.checkNotNull(listenableFuture);
        this.function = (F) com.google.common.base.Preconditions.checkNotNull(f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        com.google.common.util.concurrent.ListenableFuture<? extends I> listenableFuture = this.inputFuture;
        F f = this.function;
        if ((isCancelled() | (listenableFuture == null)) || (f == null)) {
            return;
        }
        this.inputFuture = null;
        if (listenableFuture.isCancelled()) {
            setFuture(listenableFuture);
            return;
        }
        try {
            try {
                java.lang.Object objDoTransform = doTransform(f, com.google.common.util.concurrent.Futures.getDone(listenableFuture));
                this.function = null;
                setResult(objDoTransform);
            } catch (java.lang.Throwable th) {
                try {
                    setException(th);
                } finally {
                    this.function = null;
                }
            }
        } catch (java.lang.Error e) {
            setException(e);
        } catch (java.util.concurrent.CancellationException unused) {
            cancel(false);
        } catch (java.lang.RuntimeException e2) {
            setException(e2);
        } catch (java.util.concurrent.ExecutionException e3) {
            setException(e3.getCause());
        }
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    protected final void afterDone() {
        maybePropagateCancellationTo(this.inputFuture);
        this.inputFuture = null;
        this.function = null;
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    @javax.annotation.CheckForNull
    protected java.lang.String pendingToString() {
        java.lang.String string;
        com.google.common.util.concurrent.ListenableFuture<? extends I> listenableFuture = this.inputFuture;
        F f = this.function;
        java.lang.String strPendingToString = super.pendingToString();
        if (listenableFuture != null) {
            java.lang.String strValueOf = java.lang.String.valueOf(listenableFuture);
            string = new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 16).append("inputFuture=[").append(strValueOf).append("], ").toString();
        } else {
            string = "";
        }
        if (f != null) {
            java.lang.String strValueOf2 = java.lang.String.valueOf(f);
            return new java.lang.StringBuilder(java.lang.String.valueOf(string).length() + 11 + java.lang.String.valueOf(strValueOf2).length()).append(string).append("function=[").append(strValueOf2).append("]").toString();
        }
        if (strPendingToString == null) {
            return null;
        }
        java.lang.String strValueOf3 = java.lang.String.valueOf(string);
        java.lang.String strValueOf4 = java.lang.String.valueOf(strPendingToString);
        return strValueOf4.length() != 0 ? strValueOf3.concat(strValueOf4) : new java.lang.String(strValueOf3);
    }

    private static final class AsyncTransformFuture<I, O> extends com.google.common.util.concurrent.AbstractTransformFuture<I, O, com.google.common.util.concurrent.AsyncFunction<? super I, ? extends O>, com.google.common.util.concurrent.ListenableFuture<? extends O>> {
        AsyncTransformFuture(com.google.common.util.concurrent.ListenableFuture<? extends I> listenableFuture, com.google.common.util.concurrent.AsyncFunction<? super I, ? extends O> asyncFunction) {
            super(listenableFuture, asyncFunction);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.util.concurrent.AbstractTransformFuture
        public com.google.common.util.concurrent.ListenableFuture<? extends O> doTransform(com.google.common.util.concurrent.AsyncFunction<? super I, ? extends O> asyncFunction, @com.google.common.util.concurrent.ParametricNullness I i) throws java.lang.Exception {
            com.google.common.util.concurrent.ListenableFuture<? extends O> listenableFutureApply = asyncFunction.apply(i);
            com.google.common.base.Preconditions.checkNotNull(listenableFutureApply, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", asyncFunction);
            return listenableFutureApply;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.util.concurrent.AbstractTransformFuture
        public void setResult(com.google.common.util.concurrent.ListenableFuture<? extends O> listenableFuture) {
            setFuture(listenableFuture);
        }
    }

    private static final class TransformFuture<I, O> extends com.google.common.util.concurrent.AbstractTransformFuture<I, O, com.google.common.base.Function<? super I, ? extends O>, O> {
        TransformFuture(com.google.common.util.concurrent.ListenableFuture<? extends I> listenableFuture, com.google.common.base.Function<? super I, ? extends O> function) {
            super(listenableFuture, function);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.util.concurrent.AbstractTransformFuture
        @com.google.common.util.concurrent.ParametricNullness
        public O doTransform(com.google.common.base.Function<? super I, ? extends O> function, @com.google.common.util.concurrent.ParametricNullness I i) {
            return function.apply(i);
        }

        @Override // com.google.common.util.concurrent.AbstractTransformFuture
        void setResult(@com.google.common.util.concurrent.ParametricNullness O o) {
            set(o);
        }
    }
}
