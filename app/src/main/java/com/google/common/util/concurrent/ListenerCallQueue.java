package com.google.common.util.concurrent;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.util.concurrent.ElementTypesAreNonnullByDefault
final class ListenerCallQueue<L> {
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(com.google.common.util.concurrent.ListenerCallQueue.class.getName());
    private final java.util.List<com.google.common.util.concurrent.ListenerCallQueue.PerListenerQueue<L>> listeners = java.util.Collections.synchronizedList(new java.util.ArrayList());

    interface Event<L> {
        void call(L l);
    }

    ListenerCallQueue() {
    }

    public void addListener(L l, java.util.concurrent.Executor executor) {
        com.google.common.base.Preconditions.checkNotNull(l, "listener");
        com.google.common.base.Preconditions.checkNotNull(executor, "executor");
        this.listeners.add(new com.google.common.util.concurrent.ListenerCallQueue.PerListenerQueue<>(l, executor));
    }

    public void enqueue(com.google.common.util.concurrent.ListenerCallQueue.Event<L> event) {
        enqueueHelper(event, event);
    }

    public void enqueue(com.google.common.util.concurrent.ListenerCallQueue.Event<L> event, java.lang.String str) {
        enqueueHelper(event, str);
    }

    private void enqueueHelper(com.google.common.util.concurrent.ListenerCallQueue.Event<L> event, java.lang.Object obj) {
        com.google.common.base.Preconditions.checkNotNull(event, androidx.core.app.NotificationCompat.CATEGORY_EVENT);
        com.google.common.base.Preconditions.checkNotNull(obj, "label");
        synchronized (this.listeners) {
            java.util.Iterator<com.google.common.util.concurrent.ListenerCallQueue.PerListenerQueue<L>> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().add(event, obj);
            }
        }
    }

    public void dispatch() {
        for (int i = 0; i < this.listeners.size(); i++) {
            this.listeners.get(i).dispatch();
        }
    }

    private static final class PerListenerQueue<L> implements java.lang.Runnable {
        final java.util.concurrent.Executor executor;
        boolean isThreadScheduled;
        final L listener;
        final java.util.Queue<com.google.common.util.concurrent.ListenerCallQueue.Event<L>> waitQueue = com.google.common.collect.Queues.newArrayDeque();
        final java.util.Queue<java.lang.Object> labelQueue = com.google.common.collect.Queues.newArrayDeque();

        PerListenerQueue(L l, java.util.concurrent.Executor executor) {
            this.listener = (L) com.google.common.base.Preconditions.checkNotNull(l);
            this.executor = (java.util.concurrent.Executor) com.google.common.base.Preconditions.checkNotNull(executor);
        }

        synchronized void add(com.google.common.util.concurrent.ListenerCallQueue.Event<L> event, java.lang.Object obj) {
            this.waitQueue.add(event);
            this.labelQueue.add(obj);
        }

        void dispatch() {
            boolean z;
            synchronized (this) {
                if (this.isThreadScheduled) {
                    z = false;
                } else {
                    z = true;
                    this.isThreadScheduled = true;
                }
            }
            if (z) {
                try {
                    this.executor.execute(this);
                } catch (java.lang.RuntimeException e) {
                    synchronized (this) {
                        this.isThreadScheduled = false;
                        java.util.logging.Logger logger = com.google.common.util.concurrent.ListenerCallQueue.logger;
                        java.util.logging.Level level = java.util.logging.Level.SEVERE;
                        java.lang.String strValueOf = java.lang.String.valueOf(this.listener);
                        java.lang.String strValueOf2 = java.lang.String.valueOf(this.executor);
                        logger.log(level, new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 42 + java.lang.String.valueOf(strValueOf2).length()).append("Exception while running callbacks for ").append(strValueOf).append(" on ").append(strValueOf2).toString(), (java.lang.Throwable) e);
                        throw e;
                    }
                }
            }
        }

        /* JADX WARN: Bottom block not found for handler: all -> 0x0076 */
        /* JADX WARN: Code duplicated, block: B:27:0x007b  */
        /* JADX WARN: Code duplicated, block: B:37:0x007c A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0020, code lost:
        
            r2.call(r10.listener);
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0026, code lost:
        
            r2 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0027, code lost:
        
            r4 = com.google.common.util.concurrent.ListenerCallQueue.logger;
            r5 = java.util.logging.Level.SEVERE;
            r6 = java.lang.String.valueOf(r10.listener);
            r3 = java.lang.String.valueOf(r3);
            r4.log(r5, new java.lang.StringBuilder((java.lang.String.valueOf(r6).length() + 37) + java.lang.String.valueOf(r3).length()).append("Exception while executing callback: ").append(r6).append(" ").append(r3).toString(), (java.lang.Throwable) r2);
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() throws java.lang.Throwable {
            boolean z;
            java.lang.Throwable th;
            while (true) {
                boolean z2 = true;
                try {
                    synchronized (this) {
                        try {
                            com.google.common.base.Preconditions.checkState(this.isThreadScheduled);
                            com.google.common.util.concurrent.ListenerCallQueue.Event<L> eventPoll = this.waitQueue.poll();
                            java.lang.Object objPoll = this.labelQueue.poll();
                            if (eventPoll == null) {
                                this.isThreadScheduled = false;
                                try {
                                    return;
                                } catch (java.lang.Throwable th2) {
                                    th = th2;
                                    z = false;
                                }
                            }
                        } catch (java.lang.Throwable th3) {
                            z = true;
                            th = th3;
                        }
                        while (true) {
                        }
                    }
                    try {
                        throw th;
                    } catch (java.lang.Throwable th4) {
                        boolean z3 = z;
                        th = th4;
                        z2 = z3;
                        if (z2) {
                            synchronized (this) {
                                this.isThreadScheduled = false;
                            }
                        }
                        throw th;
                    }
                } catch (java.lang.Throwable th5) {
                    th = th5;
                    if (z2) {
                        synchronized (this) {
                            this.isThreadScheduled = false;
                        }
                    }
                    throw th;
                }
            }
        }
    }
}
