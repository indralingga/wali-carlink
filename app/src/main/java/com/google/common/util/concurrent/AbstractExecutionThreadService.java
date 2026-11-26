package com.google.common.util.concurrent;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.util.concurrent.ElementTypesAreNonnullByDefault
public abstract class AbstractExecutionThreadService implements com.google.common.util.concurrent.Service {
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(com.google.common.util.concurrent.AbstractExecutionThreadService.class.getName());
    private final com.google.common.util.concurrent.Service delegate = new com.google.common.util.concurrent.AbstractService() { // from class: com.google.common.util.concurrent.AbstractExecutionThreadService.1
        @Override // com.google.common.util.concurrent.AbstractService
        protected final void doStart() {
            com.google.common.util.concurrent.MoreExecutors.renamingDecorator(com.google.common.util.concurrent.AbstractExecutionThreadService.this.executor(), new com.google.common.base.Supplier<java.lang.String>() { // from class: com.google.common.util.concurrent.AbstractExecutionThreadService.1.1
                @Override // com.google.common.base.Supplier
                public java.lang.String get() {
                    return com.google.common.util.concurrent.AbstractExecutionThreadService.this.serviceName();
                }
            }).execute(new java.lang.Runnable() { // from class: com.google.common.util.concurrent.AbstractExecutionThreadService.1.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        com.google.common.util.concurrent.AbstractExecutionThreadService.this.startUp();
                        notifyStarted();
                        if (isRunning()) {
                            try {
                                com.google.common.util.concurrent.AbstractExecutionThreadService.this.run();
                            } catch (java.lang.Throwable th) {
                                try {
                                    com.google.common.util.concurrent.AbstractExecutionThreadService.this.shutDown();
                                } catch (java.lang.Exception e) {
                                    com.google.common.util.concurrent.AbstractExecutionThreadService.logger.log(java.util.logging.Level.WARNING, "Error while attempting to shut down the service after failure.", (java.lang.Throwable) e);
                                }
                                notifyFailed(th);
                                return;
                            }
                        }
                        com.google.common.util.concurrent.AbstractExecutionThreadService.this.shutDown();
                        notifyStopped();
                    } catch (java.lang.Throwable th2) {
                        notifyFailed(th2);
                    }
                }
            });
        }

        @Override // com.google.common.util.concurrent.AbstractService
        protected void doStop() {
            com.google.common.util.concurrent.AbstractExecutionThreadService.this.triggerShutdown();
        }

        @Override // com.google.common.util.concurrent.AbstractService
        public java.lang.String toString() {
            return com.google.common.util.concurrent.AbstractExecutionThreadService.this.toString();
        }
    };

    protected abstract void run() throws java.lang.Exception;

    protected void shutDown() throws java.lang.Exception {
    }

    protected void startUp() throws java.lang.Exception {
    }

    protected void triggerShutdown() {
    }

    protected AbstractExecutionThreadService() {
    }

    protected java.util.concurrent.Executor executor() {
        return new java.util.concurrent.Executor() { // from class: com.google.common.util.concurrent.AbstractExecutionThreadService.2
            @Override // java.util.concurrent.Executor
            public void execute(java.lang.Runnable runnable) {
                com.google.common.util.concurrent.MoreExecutors.newThread(com.google.common.util.concurrent.AbstractExecutionThreadService.this.serviceName(), runnable).start();
            }
        };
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

    protected java.lang.String serviceName() {
        return getClass().getSimpleName();
    }
}
