package com.google.common.util.concurrent;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.util.concurrent.ElementTypesAreNonnullByDefault
public abstract class AbstractScheduledService implements com.google.common.util.concurrent.Service {
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(com.google.common.util.concurrent.AbstractScheduledService.class.getName());
    private final com.google.common.util.concurrent.AbstractService delegate = new com.google.common.util.concurrent.AbstractScheduledService.ServiceDelegate();

    interface Cancellable {
        void cancel(boolean z);

        boolean isCancelled();
    }

    protected abstract void runOneIteration() throws java.lang.Exception;

    protected abstract com.google.common.util.concurrent.AbstractScheduledService.Scheduler scheduler();

    protected void shutDown() throws java.lang.Exception {
    }

    protected void startUp() throws java.lang.Exception {
    }

    public static abstract class Scheduler {
        abstract com.google.common.util.concurrent.AbstractScheduledService.Cancellable schedule(com.google.common.util.concurrent.AbstractService abstractService, java.util.concurrent.ScheduledExecutorService scheduledExecutorService, java.lang.Runnable runnable);

        public static com.google.common.util.concurrent.AbstractScheduledService.Scheduler newFixedDelaySchedule(final long j, final long j2, final java.util.concurrent.TimeUnit timeUnit) {
            com.google.common.base.Preconditions.checkNotNull(timeUnit);
            com.google.common.base.Preconditions.checkArgument(j2 > 0, "delay must be > 0, found %s", j2);
            return new com.google.common.util.concurrent.AbstractScheduledService.Scheduler() { // from class: com.google.common.util.concurrent.AbstractScheduledService.Scheduler.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super();
                }

                @Override // com.google.common.util.concurrent.AbstractScheduledService.Scheduler
                public com.google.common.util.concurrent.AbstractScheduledService.Cancellable schedule(com.google.common.util.concurrent.AbstractService abstractService, java.util.concurrent.ScheduledExecutorService scheduledExecutorService, java.lang.Runnable runnable) {
                    return new com.google.common.util.concurrent.AbstractScheduledService.FutureAsCancellable(scheduledExecutorService.scheduleWithFixedDelay(runnable, j, j2, timeUnit));
                }
            };
        }

        public static com.google.common.util.concurrent.AbstractScheduledService.Scheduler newFixedRateSchedule(final long j, final long j2, final java.util.concurrent.TimeUnit timeUnit) {
            com.google.common.base.Preconditions.checkNotNull(timeUnit);
            com.google.common.base.Preconditions.checkArgument(j2 > 0, "period must be > 0, found %s", j2);
            return new com.google.common.util.concurrent.AbstractScheduledService.Scheduler() { // from class: com.google.common.util.concurrent.AbstractScheduledService.Scheduler.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super();
                }

                @Override // com.google.common.util.concurrent.AbstractScheduledService.Scheduler
                public com.google.common.util.concurrent.AbstractScheduledService.Cancellable schedule(com.google.common.util.concurrent.AbstractService abstractService, java.util.concurrent.ScheduledExecutorService scheduledExecutorService, java.lang.Runnable runnable) {
                    return new com.google.common.util.concurrent.AbstractScheduledService.FutureAsCancellable(scheduledExecutorService.scheduleAtFixedRate(runnable, j, j2, timeUnit));
                }
            };
        }

        private Scheduler() {
        }
    }

    private final class ServiceDelegate extends com.google.common.util.concurrent.AbstractService {

        @javax.annotation.CheckForNull
        private volatile java.util.concurrent.ScheduledExecutorService executorService;
        private final java.util.concurrent.locks.ReentrantLock lock;

        @javax.annotation.CheckForNull
        private volatile com.google.common.util.concurrent.AbstractScheduledService.Cancellable runningTask;
        private final java.lang.Runnable task;

        private ServiceDelegate() {
            this.lock = new java.util.concurrent.locks.ReentrantLock();
            this.task = new com.google.common.util.concurrent.AbstractScheduledService.ServiceDelegate.Task();
        }

        class Task implements java.lang.Runnable {
            Task() {
            }

            @Override // java.lang.Runnable
            public void run() {
                com.google.common.util.concurrent.AbstractScheduledService.ServiceDelegate.this.lock.lock();
                try {
                    if (((com.google.common.util.concurrent.AbstractScheduledService.Cancellable) java.util.Objects.requireNonNull(com.google.common.util.concurrent.AbstractScheduledService.ServiceDelegate.this.runningTask)).isCancelled()) {
                        com.google.common.util.concurrent.AbstractScheduledService.ServiceDelegate.this.lock.unlock();
                        return;
                    }
                    com.google.common.util.concurrent.AbstractScheduledService.this.runOneIteration();
                } catch (java.lang.Throwable th) {
                    try {
                        try {
                            com.google.common.util.concurrent.AbstractScheduledService.this.shutDown();
                        } catch (java.lang.Exception e) {
                            com.google.common.util.concurrent.AbstractScheduledService.logger.log(java.util.logging.Level.WARNING, "Error while attempting to shut down the service after failure.", (java.lang.Throwable) e);
                        }
                        com.google.common.util.concurrent.AbstractScheduledService.ServiceDelegate.this.notifyFailed(th);
                        ((com.google.common.util.concurrent.AbstractScheduledService.Cancellable) java.util.Objects.requireNonNull(com.google.common.util.concurrent.AbstractScheduledService.ServiceDelegate.this.runningTask)).cancel(false);
                    } finally {
                        com.google.common.util.concurrent.AbstractScheduledService.ServiceDelegate.this.lock.unlock();
                    }
                }
            }
        }

        @Override // com.google.common.util.concurrent.AbstractService
        protected final void doStart() {
            this.executorService = com.google.common.util.concurrent.MoreExecutors.renamingDecorator(com.google.common.util.concurrent.AbstractScheduledService.this.executor(), new com.google.common.base.Supplier<java.lang.String>() { // from class: com.google.common.util.concurrent.AbstractScheduledService.ServiceDelegate.1
                @Override // com.google.common.base.Supplier
                public java.lang.String get() {
                    java.lang.String strServiceName = com.google.common.util.concurrent.AbstractScheduledService.this.serviceName();
                    java.lang.String strValueOf = java.lang.String.valueOf(com.google.common.util.concurrent.AbstractScheduledService.ServiceDelegate.this.state());
                    return new java.lang.StringBuilder(java.lang.String.valueOf(strServiceName).length() + 1 + java.lang.String.valueOf(strValueOf).length()).append(strServiceName).append(" ").append(strValueOf).toString();
                }
            });
            this.executorService.execute(new java.lang.Runnable() { // from class: com.google.common.util.concurrent.AbstractScheduledService.ServiceDelegate.2
                @Override // java.lang.Runnable
                public void run() {
                    com.google.common.util.concurrent.AbstractScheduledService.ServiceDelegate.this.lock.lock();
                    try {
                        com.google.common.util.concurrent.AbstractScheduledService.this.startUp();
                        com.google.common.util.concurrent.AbstractScheduledService.ServiceDelegate serviceDelegate = com.google.common.util.concurrent.AbstractScheduledService.ServiceDelegate.this;
                        serviceDelegate.runningTask = com.google.common.util.concurrent.AbstractScheduledService.this.scheduler().schedule(com.google.common.util.concurrent.AbstractScheduledService.this.delegate, com.google.common.util.concurrent.AbstractScheduledService.ServiceDelegate.this.executorService, com.google.common.util.concurrent.AbstractScheduledService.ServiceDelegate.this.task);
                        com.google.common.util.concurrent.AbstractScheduledService.ServiceDelegate.this.notifyStarted();
                    } catch (java.lang.Throwable th) {
                        try {
                            com.google.common.util.concurrent.AbstractScheduledService.ServiceDelegate.this.notifyFailed(th);
                            if (com.google.common.util.concurrent.AbstractScheduledService.ServiceDelegate.this.runningTask != null) {
                                com.google.common.util.concurrent.AbstractScheduledService.ServiceDelegate.this.runningTask.cancel(false);
                            }
                        } finally {
                            com.google.common.util.concurrent.AbstractScheduledService.ServiceDelegate.this.lock.unlock();
                        }
                    }
                }
            });
        }

        @Override // com.google.common.util.concurrent.AbstractService
        protected final void doStop() {
            java.util.Objects.requireNonNull(this.runningTask);
            java.util.Objects.requireNonNull(this.executorService);
            this.runningTask.cancel(false);
            this.executorService.execute(new java.lang.Runnable() { // from class: com.google.common.util.concurrent.AbstractScheduledService.ServiceDelegate.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        com.google.common.util.concurrent.AbstractScheduledService.ServiceDelegate.this.lock.lock();
                        try {
                            if (com.google.common.util.concurrent.AbstractScheduledService.ServiceDelegate.this.state() != com.google.common.util.concurrent.Service.State.STOPPING) {
                                com.google.common.util.concurrent.AbstractScheduledService.ServiceDelegate.this.lock.unlock();
                                return;
                            }
                            com.google.common.util.concurrent.AbstractScheduledService.this.shutDown();
                            com.google.common.util.concurrent.AbstractScheduledService.ServiceDelegate.this.lock.unlock();
                            com.google.common.util.concurrent.AbstractScheduledService.ServiceDelegate.this.notifyStopped();
                        } catch (java.lang.Throwable th) {
                            com.google.common.util.concurrent.AbstractScheduledService.ServiceDelegate.this.lock.unlock();
                            throw th;
                        }
                    } catch (java.lang.Throwable th2) {
                        com.google.common.util.concurrent.AbstractScheduledService.ServiceDelegate.this.notifyFailed(th2);
                    }
                }
            });
        }

        @Override // com.google.common.util.concurrent.AbstractService
        public java.lang.String toString() {
            return com.google.common.util.concurrent.AbstractScheduledService.this.toString();
        }
    }

    protected AbstractScheduledService() {
    }

    protected java.util.concurrent.ScheduledExecutorService executor() {
        final java.util.concurrent.ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = java.util.concurrent.Executors.newSingleThreadScheduledExecutor(new java.util.concurrent.ThreadFactory() { // from class: com.google.common.util.concurrent.AbstractScheduledService.1ThreadFactoryImpl
            @Override // java.util.concurrent.ThreadFactory
            public java.lang.Thread newThread(java.lang.Runnable runnable) {
                return com.google.common.util.concurrent.MoreExecutors.newThread(com.google.common.util.concurrent.AbstractScheduledService.this.serviceName(), runnable);
            }
        });
        addListener(new com.google.common.util.concurrent.Service.Listener(this) { // from class: com.google.common.util.concurrent.AbstractScheduledService.1
            @Override // com.google.common.util.concurrent.Service.Listener
            public void terminated(com.google.common.util.concurrent.Service.State state) {
                scheduledExecutorServiceNewSingleThreadScheduledExecutor.shutdown();
            }

            @Override // com.google.common.util.concurrent.Service.Listener
            public void failed(com.google.common.util.concurrent.Service.State state, java.lang.Throwable th) {
                scheduledExecutorServiceNewSingleThreadScheduledExecutor.shutdown();
            }
        }, com.google.common.util.concurrent.MoreExecutors.directExecutor());
        return scheduledExecutorServiceNewSingleThreadScheduledExecutor;
    }

    protected java.lang.String serviceName() {
        return getClass().getSimpleName();
    }

    public java.lang.String toString() {
        java.lang.String strServiceName = serviceName();
        java.lang.String strValueOf = java.lang.String.valueOf(state());
        return new java.lang.StringBuilder(java.lang.String.valueOf(strServiceName).length() + 3 + java.lang.String.valueOf(strValueOf).length()).append(strServiceName).append(" [").append(strValueOf).append("]").toString();
    }

    @Override // com.google.common.util.concurrent.Service
    public final boolean isRunning() {
        return this.delegate.isRunning();
    }

    @Override // com.google.common.util.concurrent.Service
    public final com.google.common.util.concurrent.Service.State state() {
        return this.delegate.state();
    }

    @Override // com.google.common.util.concurrent.Service
    public final void addListener(com.google.common.util.concurrent.Service.Listener listener, java.util.concurrent.Executor executor) {
        this.delegate.addListener(listener, executor);
    }

    @Override // com.google.common.util.concurrent.Service
    public final java.lang.Throwable failureCause() {
        return this.delegate.failureCause();
    }

    @Override // com.google.common.util.concurrent.Service
    public final com.google.common.util.concurrent.Service startAsync() {
        this.delegate.startAsync();
        return this;
    }

    @Override // com.google.common.util.concurrent.Service
    public final com.google.common.util.concurrent.Service stopAsync() {
        this.delegate.stopAsync();
        return this;
    }

    @Override // com.google.common.util.concurrent.Service
    public final void awaitRunning() {
        this.delegate.awaitRunning();
    }

    @Override // com.google.common.util.concurrent.Service
    public final void awaitRunning(long j, java.util.concurrent.TimeUnit timeUnit) throws java.util.concurrent.TimeoutException {
        this.delegate.awaitRunning(j, timeUnit);
    }

    @Override // com.google.common.util.concurrent.Service
    public final void awaitTerminated() {
        this.delegate.awaitTerminated();
    }

    @Override // com.google.common.util.concurrent.Service
    public final void awaitTerminated(long j, java.util.concurrent.TimeUnit timeUnit) throws java.util.concurrent.TimeoutException {
        this.delegate.awaitTerminated(j, timeUnit);
    }

    private static final class FutureAsCancellable implements com.google.common.util.concurrent.AbstractScheduledService.Cancellable {
        private final java.util.concurrent.Future<?> delegate;

        FutureAsCancellable(java.util.concurrent.Future<?> future) {
            this.delegate = future;
        }

        @Override // com.google.common.util.concurrent.AbstractScheduledService.Cancellable
        public void cancel(boolean z) {
            this.delegate.cancel(z);
        }

        @Override // com.google.common.util.concurrent.AbstractScheduledService.Cancellable
        public boolean isCancelled() {
            return this.delegate.isCancelled();
        }
    }

    public static abstract class CustomScheduler extends com.google.common.util.concurrent.AbstractScheduledService.Scheduler {
        protected abstract com.google.common.util.concurrent.AbstractScheduledService.CustomScheduler.Schedule getNextSchedule() throws java.lang.Exception;

        public CustomScheduler() {
            super();
        }

        private final class ReschedulableCallable implements java.util.concurrent.Callable<java.lang.Void> {

            @javax.annotation.CheckForNull
            private com.google.common.util.concurrent.AbstractScheduledService.CustomScheduler.SupplantableFuture cancellationDelegate;
            private final java.util.concurrent.ScheduledExecutorService executor;
            private final java.util.concurrent.locks.ReentrantLock lock = new java.util.concurrent.locks.ReentrantLock();
            private final com.google.common.util.concurrent.AbstractService service;
            private final java.lang.Runnable wrappedRunnable;

            ReschedulableCallable(com.google.common.util.concurrent.AbstractService abstractService, java.util.concurrent.ScheduledExecutorService scheduledExecutorService, java.lang.Runnable runnable) {
                this.wrappedRunnable = runnable;
                this.executor = scheduledExecutorService;
                this.service = abstractService;
            }

            @Override // java.util.concurrent.Callable
            @javax.annotation.CheckForNull
            public java.lang.Void call() throws java.lang.Exception {
                this.wrappedRunnable.run();
                reschedule();
                return null;
            }

            public com.google.common.util.concurrent.AbstractScheduledService.Cancellable reschedule() {
                com.google.common.util.concurrent.AbstractScheduledService.Cancellable futureAsCancellable;
                try {
                    com.google.common.util.concurrent.AbstractScheduledService.CustomScheduler.Schedule nextSchedule = com.google.common.util.concurrent.AbstractScheduledService.CustomScheduler.this.getNextSchedule();
                    this.lock.lock();
                    try {
                        futureAsCancellable = initializeOrUpdateCancellationDelegate(nextSchedule);
                        this.lock.unlock();
                        th = null;
                    } catch (java.lang.Throwable th) {
                        th = th;
                        try {
                            futureAsCancellable = new com.google.common.util.concurrent.AbstractScheduledService.FutureAsCancellable(com.google.common.util.concurrent.Futures.immediateCancelledFuture());
                            this.lock.unlock();
                        } catch (java.lang.Throwable th2) {
                            this.lock.unlock();
                            throw th2;
                        }
                    }
                    if (th != null) {
                        this.service.notifyFailed(th);
                    }
                    return futureAsCancellable;
                } catch (java.lang.Throwable th3) {
                    this.service.notifyFailed(th3);
                    return new com.google.common.util.concurrent.AbstractScheduledService.FutureAsCancellable(com.google.common.util.concurrent.Futures.immediateCancelledFuture());
                }
            }

            private com.google.common.util.concurrent.AbstractScheduledService.Cancellable initializeOrUpdateCancellationDelegate(com.google.common.util.concurrent.AbstractScheduledService.CustomScheduler.Schedule schedule) {
                com.google.common.util.concurrent.AbstractScheduledService.CustomScheduler.SupplantableFuture supplantableFuture = this.cancellationDelegate;
                if (supplantableFuture == null) {
                    com.google.common.util.concurrent.AbstractScheduledService.CustomScheduler.SupplantableFuture supplantableFuture2 = new com.google.common.util.concurrent.AbstractScheduledService.CustomScheduler.SupplantableFuture(this.lock, submitToExecutor(schedule));
                    this.cancellationDelegate = supplantableFuture2;
                    return supplantableFuture2;
                }
                if (!supplantableFuture.currentFuture.isCancelled()) {
                    this.cancellationDelegate.currentFuture = submitToExecutor(schedule);
                }
                return this.cancellationDelegate;
            }

            private java.util.concurrent.ScheduledFuture<java.lang.Void> submitToExecutor(com.google.common.util.concurrent.AbstractScheduledService.CustomScheduler.Schedule schedule) {
                return this.executor.schedule(this, schedule.delay, schedule.unit);
            }
        }

        private static final class SupplantableFuture implements com.google.common.util.concurrent.AbstractScheduledService.Cancellable {
            private java.util.concurrent.Future<java.lang.Void> currentFuture;
            private final java.util.concurrent.locks.ReentrantLock lock;

            SupplantableFuture(java.util.concurrent.locks.ReentrantLock reentrantLock, java.util.concurrent.Future<java.lang.Void> future) {
                this.lock = reentrantLock;
                this.currentFuture = future;
            }

            @Override // com.google.common.util.concurrent.AbstractScheduledService.Cancellable
            public void cancel(boolean z) {
                this.lock.lock();
                try {
                    this.currentFuture.cancel(z);
                } finally {
                    this.lock.unlock();
                }
            }

            @Override // com.google.common.util.concurrent.AbstractScheduledService.Cancellable
            public boolean isCancelled() {
                this.lock.lock();
                try {
                    return this.currentFuture.isCancelled();
                } finally {
                    this.lock.unlock();
                }
            }
        }

        @Override // com.google.common.util.concurrent.AbstractScheduledService.Scheduler
        final com.google.common.util.concurrent.AbstractScheduledService.Cancellable schedule(com.google.common.util.concurrent.AbstractService abstractService, java.util.concurrent.ScheduledExecutorService scheduledExecutorService, java.lang.Runnable runnable) {
            return new com.google.common.util.concurrent.AbstractScheduledService.CustomScheduler.ReschedulableCallable(abstractService, scheduledExecutorService, runnable).reschedule();
        }

        protected static final class Schedule {
            private final long delay;
            private final java.util.concurrent.TimeUnit unit;

            public Schedule(long j, java.util.concurrent.TimeUnit timeUnit) {
                this.delay = j;
                this.unit = (java.util.concurrent.TimeUnit) com.google.common.base.Preconditions.checkNotNull(timeUnit);
            }
        }
    }
}
