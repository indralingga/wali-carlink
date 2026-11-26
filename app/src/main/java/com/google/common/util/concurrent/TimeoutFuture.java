package com.google.common.util.concurrent;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.util.concurrent.ElementTypesAreNonnullByDefault
final class TimeoutFuture<V> extends com.google.common.util.concurrent.FluentFuture.TrustedFuture<V> {

    @javax.annotation.CheckForNull
    private com.google.common.util.concurrent.ListenableFuture<V> delegateRef;

    @javax.annotation.CheckForNull
    private java.util.concurrent.ScheduledFuture<?> timer;

    static <V> com.google.common.util.concurrent.ListenableFuture<V> create(com.google.common.util.concurrent.ListenableFuture<V> listenableFuture, long j, java.util.concurrent.TimeUnit timeUnit, java.util.concurrent.ScheduledExecutorService scheduledExecutorService) {
        com.google.common.util.concurrent.TimeoutFuture timeoutFuture = new com.google.common.util.concurrent.TimeoutFuture(listenableFuture);
        com.google.common.util.concurrent.TimeoutFuture.Fire fire = new com.google.common.util.concurrent.TimeoutFuture.Fire(timeoutFuture);
        timeoutFuture.timer = scheduledExecutorService.schedule(fire, j, timeUnit);
        listenableFuture.addListener(fire, com.google.common.util.concurrent.MoreExecutors.directExecutor());
        return timeoutFuture;
    }

    private TimeoutFuture(com.google.common.util.concurrent.ListenableFuture<V> listenableFuture) {
        this.delegateRef = (com.google.common.util.concurrent.ListenableFuture) com.google.common.base.Preconditions.checkNotNull(listenableFuture);
    }

    private static final class Fire<V> implements java.lang.Runnable {

        @javax.annotation.CheckForNull
        com.google.common.util.concurrent.TimeoutFuture<V> timeoutFutureRef;

        Fire(com.google.common.util.concurrent.TimeoutFuture<V> timeoutFuture) {
            this.timeoutFutureRef = timeoutFuture;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.google.common.util.concurrent.ListenableFuture<? extends V> listenableFuture;
            com.google.common.util.concurrent.TimeoutFuture<V> timeoutFuture = this.timeoutFutureRef;
            if (timeoutFuture == null || (listenableFuture = ((com.google.common.util.concurrent.TimeoutFuture) timeoutFuture).delegateRef) == null) {
                return;
            }
            this.timeoutFutureRef = null;
            if (!listenableFuture.isDone()) {
                try {
                    java.util.concurrent.ScheduledFuture scheduledFuture = ((com.google.common.util.concurrent.TimeoutFuture) timeoutFuture).timer;
                    ((com.google.common.util.concurrent.TimeoutFuture) timeoutFuture).timer = null;
                    java.lang.String string = "Timed out";
                    if (scheduledFuture != null) {
                        try {
                            long jAbs = java.lang.Math.abs(scheduledFuture.getDelay(java.util.concurrent.TimeUnit.MILLISECONDS));
                            if (jAbs > 10) {
                                string = new java.lang.StringBuilder("Timed out".length() + 66).append("Timed out (timeout delayed by ").append(jAbs).append(" ms after scheduled time)").toString();
                            }
                        } catch (java.lang.Throwable th) {
                            timeoutFuture.setException(new com.google.common.util.concurrent.TimeoutFuture.TimeoutFutureException(string));
                            throw th;
                        }
                    }
                    java.lang.String strValueOf = java.lang.String.valueOf(string);
                    java.lang.String strValueOf2 = java.lang.String.valueOf(listenableFuture);
                    timeoutFuture.setException(new com.google.common.util.concurrent.TimeoutFuture.TimeoutFutureException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 2 + java.lang.String.valueOf(strValueOf2).length()).append(strValueOf).append(": ").append(strValueOf2).toString()));
                    listenableFuture.cancel(true);
                    return;
                } catch (java.lang.Throwable th2) {
                    listenableFuture.cancel(true);
                    throw th2;
                }
            }
            timeoutFuture.setFuture(listenableFuture);
        }
    }

    private static final class TimeoutFutureException extends java.util.concurrent.TimeoutException {
        private TimeoutFutureException(java.lang.String str) {
            super(str);
        }

        @Override // java.lang.Throwable
        public synchronized java.lang.Throwable fillInStackTrace() {
            setStackTrace(new java.lang.StackTraceElement[0]);
            return this;
        }
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    @javax.annotation.CheckForNull
    protected java.lang.String pendingToString() {
        com.google.common.util.concurrent.ListenableFuture<V> listenableFuture = this.delegateRef;
        java.util.concurrent.ScheduledFuture<?> scheduledFuture = this.timer;
        if (listenableFuture == null) {
            return null;
        }
        java.lang.String strValueOf = java.lang.String.valueOf(listenableFuture);
        java.lang.String string = new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 14).append("inputFuture=[").append(strValueOf).append("]").toString();
        if (scheduledFuture == null) {
            return string;
        }
        long delay = scheduledFuture.getDelay(java.util.concurrent.TimeUnit.MILLISECONDS);
        if (delay <= 0) {
            return string;
        }
        java.lang.String strValueOf2 = java.lang.String.valueOf(string);
        return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf2).length() + 43).append(strValueOf2).append(", remaining delay=[").append(delay).append(" ms]").toString();
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    protected void afterDone() {
        maybePropagateCancellationTo(this.delegateRef);
        java.util.concurrent.ScheduledFuture<?> scheduledFuture = this.timer;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.delegateRef = null;
        this.timer = null;
    }
}
