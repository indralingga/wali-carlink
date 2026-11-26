package com.google.common.util.concurrent;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.util.concurrent.ElementTypesAreNonnullByDefault
public final class ExecutionList {
    private static final java.util.logging.Logger log = java.util.logging.Logger.getLogger(com.google.common.util.concurrent.ExecutionList.class.getName());
    private boolean executed;

    @javax.annotation.CheckForNull
    private com.google.common.util.concurrent.ExecutionList.RunnableExecutorPair runnables;

    public void add(java.lang.Runnable runnable, java.util.concurrent.Executor executor) {
        com.google.common.base.Preconditions.checkNotNull(runnable, "Runnable was null.");
        com.google.common.base.Preconditions.checkNotNull(executor, "Executor was null.");
        synchronized (this) {
            if (!this.executed) {
                this.runnables = new com.google.common.util.concurrent.ExecutionList.RunnableExecutorPair(runnable, executor, this.runnables);
            } else {
                executeListener(runnable, executor);
            }
        }
    }

    public void execute() {
        synchronized (this) {
            if (this.executed) {
                return;
            }
            this.executed = true;
            com.google.common.util.concurrent.ExecutionList.RunnableExecutorPair runnableExecutorPair = this.runnables;
            com.google.common.util.concurrent.ExecutionList.RunnableExecutorPair runnableExecutorPair2 = null;
            this.runnables = null;
            while (runnableExecutorPair != null) {
                com.google.common.util.concurrent.ExecutionList.RunnableExecutorPair runnableExecutorPair3 = runnableExecutorPair.next;
                runnableExecutorPair.next = runnableExecutorPair2;
                runnableExecutorPair2 = runnableExecutorPair;
                runnableExecutorPair = runnableExecutorPair3;
            }
            while (runnableExecutorPair2 != null) {
                executeListener(runnableExecutorPair2.runnable, runnableExecutorPair2.executor);
                runnableExecutorPair2 = runnableExecutorPair2.next;
            }
        }
    }

    private static void executeListener(java.lang.Runnable runnable, java.util.concurrent.Executor executor) {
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

    private static final class RunnableExecutorPair {
        final java.util.concurrent.Executor executor;

        @javax.annotation.CheckForNull
        com.google.common.util.concurrent.ExecutionList.RunnableExecutorPair next;
        final java.lang.Runnable runnable;

        RunnableExecutorPair(java.lang.Runnable runnable, java.util.concurrent.Executor executor, @javax.annotation.CheckForNull com.google.common.util.concurrent.ExecutionList.RunnableExecutorPair runnableExecutorPair) {
            this.runnable = runnable;
            this.executor = executor;
            this.next = runnableExecutorPair;
        }
    }
}
