package com.google.common.util.concurrent;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.util.concurrent.ElementTypesAreNonnullByDefault
class ImmediateFuture<V> implements com.google.common.util.concurrent.ListenableFuture<V> {
    static final com.google.common.util.concurrent.ListenableFuture<?> NULL = new com.google.common.util.concurrent.ImmediateFuture(null);
    private static final java.util.logging.Logger log = java.util.logging.Logger.getLogger(com.google.common.util.concurrent.ImmediateFuture.class.getName());

    @com.google.common.util.concurrent.ParametricNullness
    private final V value;

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return false;
    }

    @Override // java.util.concurrent.Future
    @com.google.common.util.concurrent.ParametricNullness
    public V get() {
        return this.value;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return true;
    }

    ImmediateFuture(@com.google.common.util.concurrent.ParametricNullness V v) {
        this.value = v;
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public void addListener(java.lang.Runnable runnable, java.util.concurrent.Executor executor) {
        com.google.common.base.Preconditions.checkNotNull(runnable, "Runnable was null.");
        com.google.common.base.Preconditions.checkNotNull(executor, "Executor was null.");
        try {
            executor.execute(runnable);
        } catch (java.lang.RuntimeException e) {
            java.util.logging.Logger logger = log;
            java.util.logging.Level level = java.util.logging.Level.SEVERE;
            java.lang.String strValueOf = java.lang.String.valueOf(runnable);
            java.lang.String strValueOf2 = java.lang.String.valueOf(executor);
            logger.log(level, new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 57 + java.lang.String.valueOf(strValueOf2).length()).append("RuntimeException while executing runnable ").append(strValueOf).append(" with executor ").append(strValueOf2).toString(), (java.lang.Throwable) e);
        }
    }

    @Override // java.util.concurrent.Future
    @com.google.common.util.concurrent.ParametricNullness
    public V get(long j, java.util.concurrent.TimeUnit timeUnit) throws java.util.concurrent.ExecutionException {
        com.google.common.base.Preconditions.checkNotNull(timeUnit);
        return get();
    }

    public java.lang.String toString() {
        java.lang.String string = super.toString();
        java.lang.String strValueOf = java.lang.String.valueOf(this.value);
        return new java.lang.StringBuilder(java.lang.String.valueOf(string).length() + 27 + java.lang.String.valueOf(strValueOf).length()).append(string).append("[status=SUCCESS, result=[").append(strValueOf).append("]]").toString();
    }

    static final class ImmediateFailedFuture<V> extends com.google.common.util.concurrent.AbstractFuture.TrustedFuture<V> {
        ImmediateFailedFuture(java.lang.Throwable th) {
            setException(th);
        }
    }

    static final class ImmediateCancelledFuture<V> extends com.google.common.util.concurrent.AbstractFuture.TrustedFuture<V> {
        static final com.google.common.util.concurrent.ImmediateFuture.ImmediateCancelledFuture<java.lang.Object> INSTANCE;

        static {
            INSTANCE = com.google.common.util.concurrent.AbstractFuture.GENERATE_CANCELLATION_CAUSES ? null : new com.google.common.util.concurrent.ImmediateFuture.ImmediateCancelledFuture<>();
        }

        ImmediateCancelledFuture() {
            cancel(false);
        }
    }
}
