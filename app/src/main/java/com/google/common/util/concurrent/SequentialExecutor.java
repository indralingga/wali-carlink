package com.google.common.util.concurrent;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.util.concurrent.ElementTypesAreNonnullByDefault
final class SequentialExecutor implements java.util.concurrent.Executor {
    private static final java.util.logging.Logger log = java.util.logging.Logger.getLogger(com.google.common.util.concurrent.SequentialExecutor.class.getName());
    private final java.util.concurrent.Executor executor;
    private final java.util.Deque<java.lang.Runnable> queue = new java.util.ArrayDeque();
    private com.google.common.util.concurrent.SequentialExecutor.WorkerRunningState workerRunningState = com.google.common.util.concurrent.SequentialExecutor.WorkerRunningState.IDLE;
    private long workerRunCount = 0;
    private final com.google.common.util.concurrent.SequentialExecutor.QueueWorker worker = new com.google.common.util.concurrent.SequentialExecutor.QueueWorker();

    enum WorkerRunningState {
        IDLE,
        QUEUING,
        QUEUED,
        RUNNING
    }

    static /* synthetic */ long access$308(com.google.common.util.concurrent.SequentialExecutor sequentialExecutor) {
        long j = sequentialExecutor.workerRunCount;
        sequentialExecutor.workerRunCount = 1 + j;
        return j;
    }

    SequentialExecutor(java.util.concurrent.Executor executor) {
        this.executor = (java.util.concurrent.Executor) com.google.common.base.Preconditions.checkNotNull(executor);
    }

    @Override // java.util.concurrent.Executor
    public void execute(final java.lang.Runnable runnable) {
        com.google.common.base.Preconditions.checkNotNull(runnable);
        synchronized (this.queue) {
            if (this.workerRunningState != com.google.common.util.concurrent.SequentialExecutor.WorkerRunningState.RUNNING && this.workerRunningState != com.google.common.util.concurrent.SequentialExecutor.WorkerRunningState.QUEUED) {
                long j = this.workerRunCount;
                java.lang.Runnable runnable2 = new java.lang.Runnable(this) { // from class: com.google.common.util.concurrent.SequentialExecutor.1
                    @Override // java.lang.Runnable
                    public void run() {
                        runnable.run();
                    }

                    public java.lang.String toString() {
                        return runnable.toString();
                    }
                };
                this.queue.add(runnable2);
                this.workerRunningState = com.google.common.util.concurrent.SequentialExecutor.WorkerRunningState.QUEUING;
                try {
                    this.executor.execute(this.worker);
                    if (this.workerRunningState != com.google.common.util.concurrent.SequentialExecutor.WorkerRunningState.QUEUING) {
                        return;
                    }
                    synchronized (this.queue) {
                        if (this.workerRunCount == j && this.workerRunningState == com.google.common.util.concurrent.SequentialExecutor.WorkerRunningState.QUEUING) {
                            this.workerRunningState = com.google.common.util.concurrent.SequentialExecutor.WorkerRunningState.QUEUED;
                        }
                    }
                    return;
                } catch (java.lang.Error | java.lang.RuntimeException e) {
                    synchronized (this.queue) {
                        boolean z = (this.workerRunningState == com.google.common.util.concurrent.SequentialExecutor.WorkerRunningState.IDLE || this.workerRunningState == com.google.common.util.concurrent.SequentialExecutor.WorkerRunningState.QUEUING) && this.queue.removeLastOccurrence(runnable2);
                        if (!(e instanceof java.util.concurrent.RejectedExecutionException) || z) {
                            throw e;
                        }
                    }
                    return;
                }
            }
            this.queue.add(runnable);
        }
    }

    private final class QueueWorker implements java.lang.Runnable {

        @javax.annotation.CheckForNull
        java.lang.Runnable task;

        private QueueWorker() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                workOnQueue();
            } catch (java.lang.Error e) {
                synchronized (com.google.common.util.concurrent.SequentialExecutor.this.queue) {
                    com.google.common.util.concurrent.SequentialExecutor.this.workerRunningState = com.google.common.util.concurrent.SequentialExecutor.WorkerRunningState.IDLE;
                    throw e;
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0045, code lost:
        
            if (r1 == false) goto L49;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0047, code lost:
        
            java.lang.Thread.currentThread().interrupt();
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x004e, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0054, code lost:
        
            r1 = r1 | java.lang.Thread.interrupted();
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0056, code lost:
        
            r9.task.run();
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x005e, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0060, code lost:
        
            r3 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0061, code lost:
        
            r4 = com.google.common.util.concurrent.SequentialExecutor.log;
            r5 = java.util.logging.Level.SEVERE;
            r6 = java.lang.String.valueOf(r9.task);
            r4.log(r5, new java.lang.StringBuilder(java.lang.String.valueOf(r6).length() + 35).append("Exception while executing runnable ").append(r6).toString(), (java.lang.Throwable) r3);
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x008e, code lost:
        
            r9.task = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0090, code lost:
        
            throw r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:?, code lost:
        
            return;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private void workOnQueue() {
            boolean z = false;
            boolean zInterrupted = false;
            while (true) {
                try {
                    synchronized (com.google.common.util.concurrent.SequentialExecutor.this.queue) {
                        if (!z) {
                            if (com.google.common.util.concurrent.SequentialExecutor.this.workerRunningState != com.google.common.util.concurrent.SequentialExecutor.WorkerRunningState.RUNNING) {
                                com.google.common.util.concurrent.SequentialExecutor.access$308(com.google.common.util.concurrent.SequentialExecutor.this);
                                com.google.common.util.concurrent.SequentialExecutor.this.workerRunningState = com.google.common.util.concurrent.SequentialExecutor.WorkerRunningState.RUNNING;
                                z = true;
                            }
                        }
                        java.lang.Runnable runnable = (java.lang.Runnable) com.google.common.util.concurrent.SequentialExecutor.this.queue.poll();
                        this.task = runnable;
                        if (runnable == null) {
                            com.google.common.util.concurrent.SequentialExecutor.this.workerRunningState = com.google.common.util.concurrent.SequentialExecutor.WorkerRunningState.IDLE;
                        }
                    }
                    if (zInterrupted) {
                        java.lang.Thread.currentThread().interrupt();
                        return;
                    }
                    return;
                    this.task = null;
                } catch (java.lang.Throwable th) {
                    if (zInterrupted) {
                        java.lang.Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            }
        }

        public java.lang.String toString() {
            java.lang.Runnable runnable = this.task;
            if (runnable == null) {
                java.lang.String strValueOf = java.lang.String.valueOf(com.google.common.util.concurrent.SequentialExecutor.this.workerRunningState);
                return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 32).append("SequentialExecutorWorker{state=").append(strValueOf).append("}").toString();
            }
            java.lang.String strValueOf2 = java.lang.String.valueOf(runnable);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf2).length() + 34).append("SequentialExecutorWorker{running=").append(strValueOf2).append("}").toString();
        }
    }

    public java.lang.String toString() {
        int iIdentityHashCode = java.lang.System.identityHashCode(this);
        java.lang.String strValueOf = java.lang.String.valueOf(this.executor);
        return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 32).append("SequentialExecutor@").append(iIdentityHashCode).append("{").append(strValueOf).append("}").toString();
    }
}
