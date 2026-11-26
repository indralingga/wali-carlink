package com.google.common.util.concurrent;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.util.concurrent.ElementTypesAreNonnullByDefault
public abstract class AbstractFuture<V> extends com.google.common.util.concurrent.internal.InternalFutureFailureAccess implements com.google.common.util.concurrent.ListenableFuture<V> {
    private static final com.google.common.util.concurrent.AbstractFuture.AtomicHelper ATOMIC_HELPER;
    static final boolean GENERATE_CANCELLATION_CAUSES;
    private static final java.lang.Object NULL;
    private static final long SPIN_THRESHOLD_NANOS = 1000;
    private static final java.util.logging.Logger log;

    @javax.annotation.CheckForNull
    private volatile com.google.common.util.concurrent.AbstractFuture.Listener listeners;

    @javax.annotation.CheckForNull
    private volatile java.lang.Object value;

    @javax.annotation.CheckForNull
    private volatile com.google.common.util.concurrent.AbstractFuture.Waiter waiters;

    interface Trusted<V> extends com.google.common.util.concurrent.ListenableFuture<V> {
    }

    protected void afterDone() {
    }

    protected void interruptTask() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.logging.Logger] */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.google.common.util.concurrent.AbstractFuture$1] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v5 */
    static {
        boolean z;
        com.google.common.util.concurrent.AbstractFuture.AtomicHelper synchronizedHelper;
        try {
            z = java.lang.Boolean.parseBoolean(java.lang.System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (java.lang.SecurityException unused) {
            z = false;
        }
        GENERATE_CANCELLATION_CAUSES = z;
        log = java.util.logging.Logger.getLogger(com.google.common.util.concurrent.AbstractFuture.class.getName());
        ?? r1 = 0;
        r1 = 0;
        try {
            synchronizedHelper = new com.google.common.util.concurrent.AbstractFuture.UnsafeAtomicHelper();
            th = null;
        } catch (java.lang.Throwable th) {
            th = th;
            try {
                synchronizedHelper = new com.google.common.util.concurrent.AbstractFuture.SafeAtomicHelper(java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(com.google.common.util.concurrent.AbstractFuture.Waiter.class, java.lang.Thread.class, "thread"), java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(com.google.common.util.concurrent.AbstractFuture.Waiter.class, com.google.common.util.concurrent.AbstractFuture.Waiter.class, "next"), java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(com.google.common.util.concurrent.AbstractFuture.class, com.google.common.util.concurrent.AbstractFuture.Waiter.class, "waiters"), java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(com.google.common.util.concurrent.AbstractFuture.class, com.google.common.util.concurrent.AbstractFuture.Listener.class, "listeners"), java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(com.google.common.util.concurrent.AbstractFuture.class, java.lang.Object.class, "value"));
            } catch (java.lang.Throwable th2) {
                synchronizedHelper = new com.google.common.util.concurrent.AbstractFuture.SynchronizedHelper();
                r1 = th2;
            }
        }
        ATOMIC_HELPER = synchronizedHelper;
        if (r1 != 0) {
            ?? r0 = log;
            r0.log(java.util.logging.Level.SEVERE, "UnsafeAtomicHelper is broken!", th);
            r0.log(java.util.logging.Level.SEVERE, "SafeAtomicHelper is broken!", r1);
        }
        NULL = new java.lang.Object();
    }

    static abstract class TrustedFuture<V> extends com.google.common.util.concurrent.AbstractFuture<V> implements com.google.common.util.concurrent.AbstractFuture.Trusted<V> {
        TrustedFuture() {
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        @com.google.common.util.concurrent.ParametricNullness
        public final V get() throws java.util.concurrent.ExecutionException, java.lang.InterruptedException {
            return (V) super.get();
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        @com.google.common.util.concurrent.ParametricNullness
        public final V get(long j, java.util.concurrent.TimeUnit timeUnit) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException, java.util.concurrent.TimeoutException {
            return (V) super.get(j, timeUnit);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public final boolean isDone() {
            return super.isDone();
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public final boolean isCancelled() {
            return super.isCancelled();
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, com.google.common.util.concurrent.ListenableFuture
        public final void addListener(java.lang.Runnable runnable, java.util.concurrent.Executor executor) {
            super.addListener(runnable, executor);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public final boolean cancel(boolean z) {
            return super.cancel(z);
        }
    }

    private static final class Waiter {
        static final com.google.common.util.concurrent.AbstractFuture.Waiter TOMBSTONE = new com.google.common.util.concurrent.AbstractFuture.Waiter(false);

        @javax.annotation.CheckForNull
        volatile com.google.common.util.concurrent.AbstractFuture.Waiter next;

        @javax.annotation.CheckForNull
        volatile java.lang.Thread thread;

        Waiter(boolean z) {
        }

        Waiter() {
            com.google.common.util.concurrent.AbstractFuture.ATOMIC_HELPER.putThread(this, java.lang.Thread.currentThread());
        }

        void setNext(@javax.annotation.CheckForNull com.google.common.util.concurrent.AbstractFuture.Waiter waiter) {
            com.google.common.util.concurrent.AbstractFuture.ATOMIC_HELPER.putNext(this, waiter);
        }

        void unpark() {
            java.lang.Thread thread = this.thread;
            if (thread != null) {
                this.thread = null;
                java.util.concurrent.locks.LockSupport.unpark(thread);
            }
        }
    }

    private void removeWaiter(com.google.common.util.concurrent.AbstractFuture.Waiter waiter) {
        waiter.thread = null;
        while (true) {
            com.google.common.util.concurrent.AbstractFuture.Waiter waiter2 = this.waiters;
            if (waiter2 == com.google.common.util.concurrent.AbstractFuture.Waiter.TOMBSTONE) {
                return;
            }
            com.google.common.util.concurrent.AbstractFuture.Waiter waiter3 = null;
            while (waiter2 != null) {
                com.google.common.util.concurrent.AbstractFuture.Waiter waiter4 = waiter2.next;
                if (waiter2.thread != null) {
                    waiter3 = waiter2;
                } else if (waiter3 != null) {
                    waiter3.next = waiter4;
                    if (waiter3.thread == null) {
                    }
                } else if (!ATOMIC_HELPER.casWaiters(this, waiter2, waiter4)) {
                }
                waiter2 = waiter4;
            }
            return;
        }
    }

    private static final class Listener {
        static final com.google.common.util.concurrent.AbstractFuture.Listener TOMBSTONE = new com.google.common.util.concurrent.AbstractFuture.Listener();

        @javax.annotation.CheckForNull
        final java.util.concurrent.Executor executor;

        @javax.annotation.CheckForNull
        com.google.common.util.concurrent.AbstractFuture.Listener next;

        @javax.annotation.CheckForNull
        final java.lang.Runnable task;

        Listener(java.lang.Runnable runnable, java.util.concurrent.Executor executor) {
            this.task = runnable;
            this.executor = executor;
        }

        Listener() {
            this.task = null;
            this.executor = null;
        }
    }

    private static final class Failure {
        static final com.google.common.util.concurrent.AbstractFuture.Failure FALLBACK_INSTANCE = new com.google.common.util.concurrent.AbstractFuture.Failure(new java.lang.Throwable("Failure occurred while trying to finish a future.") { // from class: com.google.common.util.concurrent.AbstractFuture.Failure.1
            @Override // java.lang.Throwable
            public synchronized java.lang.Throwable fillInStackTrace() {
                return this;
            }
        });
        final java.lang.Throwable exception;

        Failure(java.lang.Throwable th) {
            this.exception = (java.lang.Throwable) com.google.common.base.Preconditions.checkNotNull(th);
        }
    }

    private static final class Cancellation {

        @javax.annotation.CheckForNull
        static final com.google.common.util.concurrent.AbstractFuture.Cancellation CAUSELESS_CANCELLED;

        @javax.annotation.CheckForNull
        static final com.google.common.util.concurrent.AbstractFuture.Cancellation CAUSELESS_INTERRUPTED;

        @javax.annotation.CheckForNull
        final java.lang.Throwable cause;
        final boolean wasInterrupted;

        static {
            if (com.google.common.util.concurrent.AbstractFuture.GENERATE_CANCELLATION_CAUSES) {
                CAUSELESS_CANCELLED = null;
                CAUSELESS_INTERRUPTED = null;
            } else {
                CAUSELESS_CANCELLED = new com.google.common.util.concurrent.AbstractFuture.Cancellation(false, null);
                CAUSELESS_INTERRUPTED = new com.google.common.util.concurrent.AbstractFuture.Cancellation(true, null);
            }
        }

        Cancellation(boolean z, @javax.annotation.CheckForNull java.lang.Throwable th) {
            this.wasInterrupted = z;
            this.cause = th;
        }
    }

    private static final class SetFuture<V> implements java.lang.Runnable {
        final com.google.common.util.concurrent.ListenableFuture<? extends V> future;
        final com.google.common.util.concurrent.AbstractFuture<V> owner;

        SetFuture(com.google.common.util.concurrent.AbstractFuture<V> abstractFuture, com.google.common.util.concurrent.ListenableFuture<? extends V> listenableFuture) {
            this.owner = abstractFuture;
            this.future = listenableFuture;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((com.google.common.util.concurrent.AbstractFuture) this.owner).value != this) {
                return;
            }
            if (com.google.common.util.concurrent.AbstractFuture.ATOMIC_HELPER.casValue(this.owner, this, com.google.common.util.concurrent.AbstractFuture.getFutureValue(this.future))) {
                com.google.common.util.concurrent.AbstractFuture.complete(this.owner);
            }
        }
    }

    protected AbstractFuture() {
    }

    @Override // java.util.concurrent.Future
    @com.google.common.util.concurrent.ParametricNullness
    public V get(long j, java.util.concurrent.TimeUnit timeUnit) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException, java.util.concurrent.TimeoutException {
        long nanos = timeUnit.toNanos(j);
        if (java.lang.Thread.interrupted()) {
            throw new java.lang.InterruptedException();
        }
        java.lang.Object obj = this.value;
        if ((obj != null) & (!(obj instanceof com.google.common.util.concurrent.AbstractFuture.SetFuture))) {
            return getDoneValue(obj);
        }
        long jNanoTime = nanos > 0 ? java.lang.System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            com.google.common.util.concurrent.AbstractFuture.Waiter waiter = this.waiters;
            if (waiter != com.google.common.util.concurrent.AbstractFuture.Waiter.TOMBSTONE) {
                com.google.common.util.concurrent.AbstractFuture.Waiter waiter2 = new com.google.common.util.concurrent.AbstractFuture.Waiter();
                while (true) {
                    waiter2.setNext(waiter);
                    if (ATOMIC_HELPER.casWaiters(this, waiter, waiter2)) {
                        do {
                            com.google.common.util.concurrent.OverflowAvoidingLockSupport.parkNanos(this, nanos);
                            if (java.lang.Thread.interrupted()) {
                                removeWaiter(waiter2);
                                throw new java.lang.InterruptedException();
                            }
                            java.lang.Object obj2 = this.value;
                            if ((obj2 != null) & (!(obj2 instanceof com.google.common.util.concurrent.AbstractFuture.SetFuture))) {
                                return getDoneValue(obj2);
                            }
                            nanos = jNanoTime - java.lang.System.nanoTime();
                        } while (nanos >= 1000);
                        removeWaiter(waiter2);
                        break;
                    }
                    waiter = this.waiters;
                    if (waiter == com.google.common.util.concurrent.AbstractFuture.Waiter.TOMBSTONE) {
                    }
                }
            }
            return getDoneValue(java.util.Objects.requireNonNull(this.value));
        }
        while (nanos > 0) {
            java.lang.Object obj3 = this.value;
            if ((obj3 != null) & (!(obj3 instanceof com.google.common.util.concurrent.AbstractFuture.SetFuture))) {
                return getDoneValue(obj3);
            }
            if (java.lang.Thread.interrupted()) {
                throw new java.lang.InterruptedException();
            }
            nanos = jNanoTime - java.lang.System.nanoTime();
        }
        java.lang.String string = toString();
        java.lang.String lowerCase = timeUnit.toString().toLowerCase(java.util.Locale.ROOT);
        java.lang.String lowerCase2 = timeUnit.toString().toLowerCase(java.util.Locale.ROOT);
        java.lang.String string2 = new java.lang.StringBuilder(java.lang.String.valueOf(lowerCase2).length() + 28).append("Waited ").append(j).append(" ").append(lowerCase2).toString();
        if (nanos + 1000 < 0) {
            java.lang.String strConcat = java.lang.String.valueOf(string2).concat(" (plus ");
            long j2 = -nanos;
            long jConvert = timeUnit.convert(j2, java.util.concurrent.TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(jConvert);
            boolean z = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                java.lang.String strValueOf = java.lang.String.valueOf(strConcat);
                java.lang.String string3 = new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 21 + java.lang.String.valueOf(lowerCase).length()).append(strValueOf).append(jConvert).append(" ").append(lowerCase).toString();
                if (z) {
                    string3 = java.lang.String.valueOf(string3).concat(",");
                }
                strConcat = java.lang.String.valueOf(string3).concat(" ");
            }
            if (z) {
                java.lang.String strValueOf2 = java.lang.String.valueOf(strConcat);
                strConcat = new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf2).length() + 33).append(strValueOf2).append(nanos2).append(" nanoseconds ").toString();
            }
            string2 = java.lang.String.valueOf(strConcat).concat("delay)");
        }
        if (isDone()) {
            throw new java.util.concurrent.TimeoutException(java.lang.String.valueOf(string2).concat(" but future completed as timeout expired"));
        }
        throw new java.util.concurrent.TimeoutException(new java.lang.StringBuilder(java.lang.String.valueOf(string2).length() + 5 + java.lang.String.valueOf(string).length()).append(string2).append(" for ").append(string).toString());
    }

    @Override // java.util.concurrent.Future
    @com.google.common.util.concurrent.ParametricNullness
    public V get() throws java.util.concurrent.ExecutionException, java.lang.InterruptedException {
        java.lang.Object obj;
        if (java.lang.Thread.interrupted()) {
            throw new java.lang.InterruptedException();
        }
        java.lang.Object obj2 = this.value;
        if ((obj2 != null) & (!(obj2 instanceof com.google.common.util.concurrent.AbstractFuture.SetFuture))) {
            return getDoneValue(obj2);
        }
        com.google.common.util.concurrent.AbstractFuture.Waiter waiter = this.waiters;
        if (waiter != com.google.common.util.concurrent.AbstractFuture.Waiter.TOMBSTONE) {
            com.google.common.util.concurrent.AbstractFuture.Waiter waiter2 = new com.google.common.util.concurrent.AbstractFuture.Waiter();
            do {
                waiter2.setNext(waiter);
                if (ATOMIC_HELPER.casWaiters(this, waiter, waiter2)) {
                    do {
                        java.util.concurrent.locks.LockSupport.park(this);
                        if (java.lang.Thread.interrupted()) {
                            removeWaiter(waiter2);
                            throw new java.lang.InterruptedException();
                        }
                        obj = this.value;
                    } while (!((obj != null) & (!(obj instanceof com.google.common.util.concurrent.AbstractFuture.SetFuture))));
                    return getDoneValue(obj);
                }
                waiter = this.waiters;
            } while (waiter != com.google.common.util.concurrent.AbstractFuture.Waiter.TOMBSTONE);
        }
        return getDoneValue(java.util.Objects.requireNonNull(this.value));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @com.google.common.util.concurrent.ParametricNullness
    private V getDoneValue(java.lang.Object obj) throws java.util.concurrent.ExecutionException {
        if (obj instanceof com.google.common.util.concurrent.AbstractFuture.Cancellation) {
            throw cancellationExceptionWithCause("Task was cancelled.", ((com.google.common.util.concurrent.AbstractFuture.Cancellation) obj).cause);
        }
        if (obj instanceof com.google.common.util.concurrent.AbstractFuture.Failure) {
            throw new java.util.concurrent.ExecutionException(((com.google.common.util.concurrent.AbstractFuture.Failure) obj).exception);
        }
        return obj == NULL ? (V) com.google.common.util.concurrent.NullnessCasts.uncheckedNull() : obj;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        java.lang.Object obj = this.value;
        return (!(obj instanceof com.google.common.util.concurrent.AbstractFuture.SetFuture)) & (obj != null);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.value instanceof com.google.common.util.concurrent.AbstractFuture.Cancellation;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        com.google.common.util.concurrent.AbstractFuture.Cancellation cancellation;
        java.lang.Object objRequireNonNull;
        java.lang.Object obj = this.value;
        if (!(obj == null) && !(obj instanceof com.google.common.util.concurrent.AbstractFuture.SetFuture)) {
            return false;
        }
        if (GENERATE_CANCELLATION_CAUSES) {
            objRequireNonNull = new com.google.common.util.concurrent.AbstractFuture.Cancellation(z, new java.util.concurrent.CancellationException("Future.cancel() was called."));
        } else {
            if (z) {
                cancellation = com.google.common.util.concurrent.AbstractFuture.Cancellation.CAUSELESS_INTERRUPTED;
            } else {
                cancellation = com.google.common.util.concurrent.AbstractFuture.Cancellation.CAUSELESS_CANCELLED;
            }
            objRequireNonNull = java.util.Objects.requireNonNull(cancellation);
        }
        com.google.common.util.concurrent.AbstractFuture<V> abstractFuture = this;
        boolean z2 = false;
        while (true) {
            if (ATOMIC_HELPER.casValue(abstractFuture, obj, objRequireNonNull)) {
                if (z) {
                    abstractFuture.interruptTask();
                }
                complete(abstractFuture);
                if (!(obj instanceof com.google.common.util.concurrent.AbstractFuture.SetFuture)) {
                    return true;
                }
                com.google.common.util.concurrent.ListenableFuture<? extends V> listenableFuture = ((com.google.common.util.concurrent.AbstractFuture.SetFuture) obj).future;
                if (listenableFuture instanceof com.google.common.util.concurrent.AbstractFuture.Trusted) {
                    abstractFuture = (com.google.common.util.concurrent.AbstractFuture) listenableFuture;
                    obj = abstractFuture.value;
                    if (!(obj == null) && !(obj instanceof com.google.common.util.concurrent.AbstractFuture.SetFuture)) {
                        return true;
                    }
                    z2 = true;
                } else {
                    listenableFuture.cancel(z);
                    return true;
                }
            } else {
                obj = abstractFuture.value;
                if (!(obj instanceof com.google.common.util.concurrent.AbstractFuture.SetFuture)) {
                    return z2;
                }
            }
        }
    }

    protected final boolean wasInterrupted() {
        java.lang.Object obj = this.value;
        return (obj instanceof com.google.common.util.concurrent.AbstractFuture.Cancellation) && ((com.google.common.util.concurrent.AbstractFuture.Cancellation) obj).wasInterrupted;
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public void addListener(java.lang.Runnable runnable, java.util.concurrent.Executor executor) {
        com.google.common.util.concurrent.AbstractFuture.Listener listener;
        com.google.common.base.Preconditions.checkNotNull(runnable, "Runnable was null.");
        com.google.common.base.Preconditions.checkNotNull(executor, "Executor was null.");
        if (!isDone() && (listener = this.listeners) != com.google.common.util.concurrent.AbstractFuture.Listener.TOMBSTONE) {
            com.google.common.util.concurrent.AbstractFuture.Listener listener2 = new com.google.common.util.concurrent.AbstractFuture.Listener(runnable, executor);
            do {
                listener2.next = listener;
                if (ATOMIC_HELPER.casListeners(this, listener, listener2)) {
                    return;
                } else {
                    listener = this.listeners;
                }
            } while (listener != com.google.common.util.concurrent.AbstractFuture.Listener.TOMBSTONE);
        }
        executeListener(runnable, executor);
    }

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
    protected boolean set(@com.google.common.util.concurrent.ParametricNullness V v) {
        if (v == null) {
            v = (V) NULL;
        }
        if (!ATOMIC_HELPER.casValue(this, null, v)) {
            return false;
        }
        complete(this);
        return true;
    }

    protected boolean setException(java.lang.Throwable th) {
        if (!ATOMIC_HELPER.casValue(this, null, new com.google.common.util.concurrent.AbstractFuture.Failure((java.lang.Throwable) com.google.common.base.Preconditions.checkNotNull(th)))) {
            return false;
        }
        complete(this);
        return true;
    }

    protected boolean setFuture(com.google.common.util.concurrent.ListenableFuture<? extends V> listenableFuture) {
        com.google.common.util.concurrent.AbstractFuture.Failure failure;
        com.google.common.base.Preconditions.checkNotNull(listenableFuture);
        java.lang.Object obj = this.value;
        if (obj == null) {
            if (listenableFuture.isDone()) {
                if (!ATOMIC_HELPER.casValue(this, null, getFutureValue(listenableFuture))) {
                    return false;
                }
                complete(this);
                return true;
            }
            com.google.common.util.concurrent.AbstractFuture.SetFuture setFuture = new com.google.common.util.concurrent.AbstractFuture.SetFuture(this, listenableFuture);
            if (ATOMIC_HELPER.casValue(this, null, setFuture)) {
                try {
                    listenableFuture.addListener(setFuture, com.google.common.util.concurrent.DirectExecutor.INSTANCE);
                } catch (java.lang.Throwable th) {
                    try {
                        failure = new com.google.common.util.concurrent.AbstractFuture.Failure(th);
                    } catch (java.lang.Throwable unused) {
                        failure = com.google.common.util.concurrent.AbstractFuture.Failure.FALLBACK_INSTANCE;
                    }
                    ATOMIC_HELPER.casValue(this, setFuture, failure);
                }
                return true;
            }
            obj = this.value;
        }
        if (obj instanceof com.google.common.util.concurrent.AbstractFuture.Cancellation) {
            listenableFuture.cancel(((com.google.common.util.concurrent.AbstractFuture.Cancellation) obj).wasInterrupted);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static java.lang.Object getFutureValue(com.google.common.util.concurrent.ListenableFuture<?> listenableFuture) {
        java.lang.Throwable thTryInternalFastPathGetFailure;
        if (listenableFuture instanceof com.google.common.util.concurrent.AbstractFuture.Trusted) {
            java.lang.Object cancellation = ((com.google.common.util.concurrent.AbstractFuture) listenableFuture).value;
            if (cancellation instanceof com.google.common.util.concurrent.AbstractFuture.Cancellation) {
                com.google.common.util.concurrent.AbstractFuture.Cancellation cancellation2 = (com.google.common.util.concurrent.AbstractFuture.Cancellation) cancellation;
                if (cancellation2.wasInterrupted) {
                    cancellation = cancellation2.cause != null ? new com.google.common.util.concurrent.AbstractFuture.Cancellation(false, cancellation2.cause) : com.google.common.util.concurrent.AbstractFuture.Cancellation.CAUSELESS_CANCELLED;
                }
            }
            return java.util.Objects.requireNonNull(cancellation);
        }
        if ((listenableFuture instanceof com.google.common.util.concurrent.internal.InternalFutureFailureAccess) && (thTryInternalFastPathGetFailure = com.google.common.util.concurrent.internal.InternalFutures.tryInternalFastPathGetFailure((com.google.common.util.concurrent.internal.InternalFutureFailureAccess) listenableFuture)) != null) {
            return new com.google.common.util.concurrent.AbstractFuture.Failure(thTryInternalFastPathGetFailure);
        }
        boolean zIsCancelled = listenableFuture.isCancelled();
        if ((!GENERATE_CANCELLATION_CAUSES) & zIsCancelled) {
            return java.util.Objects.requireNonNull(com.google.common.util.concurrent.AbstractFuture.Cancellation.CAUSELESS_CANCELLED);
        }
        try {
            java.lang.Object uninterruptibly = getUninterruptibly(listenableFuture);
            if (!zIsCancelled) {
                return uninterruptibly == null ? NULL : uninterruptibly;
            }
            java.lang.String strValueOf = java.lang.String.valueOf(listenableFuture);
            return new com.google.common.util.concurrent.AbstractFuture.Cancellation(false, new java.lang.IllegalArgumentException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 84).append("get() did not throw CancellationException, despite reporting isCancelled() == true: ").append(strValueOf).toString()));
        } catch (java.util.concurrent.CancellationException e) {
            if (!zIsCancelled) {
                java.lang.String strValueOf2 = java.lang.String.valueOf(listenableFuture);
                return new com.google.common.util.concurrent.AbstractFuture.Failure(new java.lang.IllegalArgumentException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf2).length() + 77).append("get() threw CancellationException, despite reporting isCancelled() == false: ").append(strValueOf2).toString(), e));
            }
            return new com.google.common.util.concurrent.AbstractFuture.Cancellation(false, e);
        } catch (java.util.concurrent.ExecutionException e2) {
            if (zIsCancelled) {
                java.lang.String strValueOf3 = java.lang.String.valueOf(listenableFuture);
                return new com.google.common.util.concurrent.AbstractFuture.Cancellation(false, new java.lang.IllegalArgumentException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf3).length() + 84).append("get() did not throw CancellationException, despite reporting isCancelled() == true: ").append(strValueOf3).toString(), e2));
            }
            return new com.google.common.util.concurrent.AbstractFuture.Failure(e2.getCause());
        } catch (java.lang.Throwable th) {
            return new com.google.common.util.concurrent.AbstractFuture.Failure(th);
        }
    }

    @com.google.common.util.concurrent.ParametricNullness
    private static <V> V getUninterruptibly(java.util.concurrent.Future<V> future) throws java.util.concurrent.ExecutionException {
        V v;
        boolean z = false;
        while (true) {
            try {
                v = future.get();
                break;
            } catch (java.lang.InterruptedException unused) {
                z = true;
            } catch (java.lang.Throwable th) {
                if (z) {
                    java.lang.Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            java.lang.Thread.currentThread().interrupt();
        }
        return v;
    }

    /* JADX INFO: Access modifiers changed from: private */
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
    public static void complete(com.google.common.util.concurrent.AbstractFuture<?> abstractFuture) {
        com.google.common.util.concurrent.AbstractFuture.Listener listener = null;
        while (true) {
            abstractFuture.releaseWaiters();
            abstractFuture.afterDone();
            com.google.common.util.concurrent.AbstractFuture.Listener listenerClearListeners = abstractFuture.clearListeners(listener);
            while (listenerClearListeners != null) {
                listener = listenerClearListeners.next;
                java.lang.Runnable runnable = (java.lang.Runnable) java.util.Objects.requireNonNull(listenerClearListeners.task);
                if (runnable instanceof com.google.common.util.concurrent.AbstractFuture.SetFuture) {
                    com.google.common.util.concurrent.AbstractFuture.SetFuture setFuture = (com.google.common.util.concurrent.AbstractFuture.SetFuture) runnable;
                    abstractFuture = setFuture.owner;
                    if (((com.google.common.util.concurrent.AbstractFuture) abstractFuture).value == setFuture) {
                        if (ATOMIC_HELPER.casValue(abstractFuture, setFuture, getFutureValue(setFuture.future))) {
                        }
                    } else {
                        continue;
                    }
                } else {
                    executeListener(runnable, (java.util.concurrent.Executor) java.util.Objects.requireNonNull(listenerClearListeners.executor));
                }
                listenerClearListeners = listener;
            }
            return;
        }
    }

    @Override // com.google.common.util.concurrent.internal.InternalFutureFailureAccess
    @javax.annotation.CheckForNull
    protected final java.lang.Throwable tryInternalFastPathGetFailure() {
        if (!(this instanceof com.google.common.util.concurrent.AbstractFuture.Trusted)) {
            return null;
        }
        java.lang.Object obj = this.value;
        if (obj instanceof com.google.common.util.concurrent.AbstractFuture.Failure) {
            return ((com.google.common.util.concurrent.AbstractFuture.Failure) obj).exception;
        }
        return null;
    }

    final void maybePropagateCancellationTo(@javax.annotation.CheckForNull java.util.concurrent.Future<?> future) {
        if ((future != null) && isCancelled()) {
            future.cancel(wasInterrupted());
        }
    }

    private void releaseWaiters() {
        for (com.google.common.util.concurrent.AbstractFuture.Waiter waiterGasWaiters = ATOMIC_HELPER.gasWaiters(this, com.google.common.util.concurrent.AbstractFuture.Waiter.TOMBSTONE); waiterGasWaiters != null; waiterGasWaiters = waiterGasWaiters.next) {
            waiterGasWaiters.unpark();
        }
    }

    @javax.annotation.CheckForNull
    private com.google.common.util.concurrent.AbstractFuture.Listener clearListeners(@javax.annotation.CheckForNull com.google.common.util.concurrent.AbstractFuture.Listener listener) {
        com.google.common.util.concurrent.AbstractFuture.Listener listener2 = listener;
        com.google.common.util.concurrent.AbstractFuture.Listener listenerGasListeners = ATOMIC_HELPER.gasListeners(this, com.google.common.util.concurrent.AbstractFuture.Listener.TOMBSTONE);
        while (listenerGasListeners != null) {
            com.google.common.util.concurrent.AbstractFuture.Listener listener3 = listenerGasListeners.next;
            listenerGasListeners.next = listener2;
            listener2 = listenerGasListeners;
            listenerGasListeners = listener3;
        }
        return listener2;
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@').append(java.lang.Integer.toHexString(java.lang.System.identityHashCode(this))).append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            addDoneString(sb);
        } else {
            addPendingString(sb);
        }
        return sb.append("]").toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @javax.annotation.CheckForNull
    protected java.lang.String pendingToString() {
        if (!(this instanceof java.util.concurrent.ScheduledFuture)) {
            return null;
        }
        return new java.lang.StringBuilder(41).append("remaining delay=[").append(((java.util.concurrent.ScheduledFuture) this).getDelay(java.util.concurrent.TimeUnit.MILLISECONDS)).append(" ms]").toString();
    }

    private void addPendingString(java.lang.StringBuilder sb) {
        java.lang.String string;
        int length = sb.length();
        sb.append("PENDING");
        java.lang.Object obj = this.value;
        if (obj instanceof com.google.common.util.concurrent.AbstractFuture.SetFuture) {
            sb.append(", setFuture=[");
            appendUserObject(sb, ((com.google.common.util.concurrent.AbstractFuture.SetFuture) obj).future);
            sb.append("]");
        } else {
            try {
                string = com.google.common.base.Strings.emptyToNull(pendingToString());
            } catch (java.lang.RuntimeException | java.lang.StackOverflowError e) {
                java.lang.String strValueOf = java.lang.String.valueOf(e.getClass());
                string = new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 38).append("Exception thrown from implementation: ").append(strValueOf).toString();
            }
            if (string != null) {
                sb.append(", info=[").append(string).append("]");
            }
        }
        if (isDone()) {
            sb.delete(length, sb.length());
            addDoneString(sb);
        }
    }

    private void addDoneString(java.lang.StringBuilder sb) {
        try {
            java.lang.Object uninterruptibly = getUninterruptibly(this);
            sb.append("SUCCESS, result=[");
            appendResultObject(sb, uninterruptibly);
            sb.append("]");
        } catch (java.util.concurrent.CancellationException unused) {
            sb.append("CANCELLED");
        } catch (java.lang.RuntimeException e) {
            sb.append("UNKNOWN, cause=[").append(e.getClass()).append(" thrown from get()]");
        } catch (java.util.concurrent.ExecutionException e2) {
            sb.append("FAILURE, cause=[").append(e2.getCause()).append("]");
        }
    }

    private void appendResultObject(java.lang.StringBuilder sb, @javax.annotation.CheckForNull java.lang.Object obj) {
        if (obj == null) {
            sb.append("null");
        } else if (obj == this) {
            sb.append("this future");
        } else {
            sb.append(obj.getClass().getName()).append("@").append(java.lang.Integer.toHexString(java.lang.System.identityHashCode(obj)));
        }
    }

    private void appendUserObject(java.lang.StringBuilder sb, @javax.annotation.CheckForNull java.lang.Object obj) {
        try {
            if (obj == this) {
                sb.append("this future");
            } else {
                sb.append(obj);
            }
        } catch (java.lang.RuntimeException | java.lang.StackOverflowError e) {
            sb.append("Exception thrown from implementation: ").append(e.getClass());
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

    private static abstract class AtomicHelper {
        abstract boolean casListeners(com.google.common.util.concurrent.AbstractFuture<?> abstractFuture, @javax.annotation.CheckForNull com.google.common.util.concurrent.AbstractFuture.Listener listener, com.google.common.util.concurrent.AbstractFuture.Listener listener2);

        abstract boolean casValue(com.google.common.util.concurrent.AbstractFuture<?> abstractFuture, @javax.annotation.CheckForNull java.lang.Object obj, java.lang.Object obj2);

        abstract boolean casWaiters(com.google.common.util.concurrent.AbstractFuture<?> abstractFuture, @javax.annotation.CheckForNull com.google.common.util.concurrent.AbstractFuture.Waiter waiter, @javax.annotation.CheckForNull com.google.common.util.concurrent.AbstractFuture.Waiter waiter2);

        abstract com.google.common.util.concurrent.AbstractFuture.Listener gasListeners(com.google.common.util.concurrent.AbstractFuture<?> abstractFuture, com.google.common.util.concurrent.AbstractFuture.Listener listener);

        abstract com.google.common.util.concurrent.AbstractFuture.Waiter gasWaiters(com.google.common.util.concurrent.AbstractFuture<?> abstractFuture, com.google.common.util.concurrent.AbstractFuture.Waiter waiter);

        abstract void putNext(com.google.common.util.concurrent.AbstractFuture.Waiter waiter, @javax.annotation.CheckForNull com.google.common.util.concurrent.AbstractFuture.Waiter waiter2);

        abstract void putThread(com.google.common.util.concurrent.AbstractFuture.Waiter waiter, java.lang.Thread thread);

        private AtomicHelper() {
        }
    }

    private static final class UnsafeAtomicHelper extends com.google.common.util.concurrent.AbstractFuture.AtomicHelper {
        static final long LISTENERS_OFFSET;
        static final sun.misc.Unsafe UNSAFE;
        static final long VALUE_OFFSET;
        static final long WAITERS_OFFSET;
        static final long WAITER_NEXT_OFFSET;
        static final long WAITER_THREAD_OFFSET;

        private UnsafeAtomicHelper() {
            super();
        }

        static {
            sun.misc.Unsafe unsafe;
            try {
                try {
                    unsafe = sun.misc.Unsafe.getUnsafe();
                } catch (java.security.PrivilegedActionException e) {
                    throw new java.lang.RuntimeException("Could not initialize intrinsics", e.getCause());
                }
            } catch (java.lang.SecurityException unused) {
                unsafe = (sun.misc.Unsafe) java.security.AccessController.doPrivileged(new java.security.PrivilegedExceptionAction<sun.misc.Unsafe>() { // from class: com.google.common.util.concurrent.AbstractFuture.UnsafeAtomicHelper.1
                    @Override // java.security.PrivilegedExceptionAction
                    public sun.misc.Unsafe run() throws java.lang.Exception {
                        for (java.lang.reflect.Field field : sun.misc.Unsafe.class.getDeclaredFields()) {
                            field.setAccessible(true);
                            java.lang.Object obj = field.get(null);
                            if (sun.misc.Unsafe.class.isInstance(obj)) {
                                return (sun.misc.Unsafe) sun.misc.Unsafe.class.cast(obj);
                            }
                        }
                        throw new java.lang.NoSuchFieldError("the Unsafe");
                    }
                });
            }
            try {
                WAITERS_OFFSET = unsafe.objectFieldOffset(com.google.common.util.concurrent.AbstractFuture.class.getDeclaredField("waiters"));
                LISTENERS_OFFSET = unsafe.objectFieldOffset(com.google.common.util.concurrent.AbstractFuture.class.getDeclaredField("listeners"));
                VALUE_OFFSET = unsafe.objectFieldOffset(com.google.common.util.concurrent.AbstractFuture.class.getDeclaredField("value"));
                WAITER_THREAD_OFFSET = unsafe.objectFieldOffset(com.google.common.util.concurrent.AbstractFuture.Waiter.class.getDeclaredField("thread"));
                WAITER_NEXT_OFFSET = unsafe.objectFieldOffset(com.google.common.util.concurrent.AbstractFuture.Waiter.class.getDeclaredField("next"));
                UNSAFE = unsafe;
            } catch (java.lang.Exception e2) {
                com.google.common.base.Throwables.throwIfUnchecked(e2);
                throw new java.lang.RuntimeException(e2);
            }
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        void putThread(com.google.common.util.concurrent.AbstractFuture.Waiter waiter, java.lang.Thread thread) {
            UNSAFE.putObject(waiter, WAITER_THREAD_OFFSET, thread);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        void putNext(com.google.common.util.concurrent.AbstractFuture.Waiter waiter, @javax.annotation.CheckForNull com.google.common.util.concurrent.AbstractFuture.Waiter waiter2) {
            UNSAFE.putObject(waiter, WAITER_NEXT_OFFSET, waiter2);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        boolean casWaiters(com.google.common.util.concurrent.AbstractFuture<?> abstractFuture, @javax.annotation.CheckForNull com.google.common.util.concurrent.AbstractFuture.Waiter waiter, @javax.annotation.CheckForNull com.google.common.util.concurrent.AbstractFuture.Waiter waiter2) {
            return com.google.common.util.concurrent.Striped$SmallLazyStriped$$ExternalSyntheticBackportWithForwarding0.m(UNSAFE, abstractFuture, WAITERS_OFFSET, waiter, waiter2);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        boolean casListeners(com.google.common.util.concurrent.AbstractFuture<?> abstractFuture, @javax.annotation.CheckForNull com.google.common.util.concurrent.AbstractFuture.Listener listener, com.google.common.util.concurrent.AbstractFuture.Listener listener2) {
            return com.google.common.util.concurrent.Striped$SmallLazyStriped$$ExternalSyntheticBackportWithForwarding0.m(UNSAFE, abstractFuture, LISTENERS_OFFSET, listener, listener2);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        com.google.common.util.concurrent.AbstractFuture.Listener gasListeners(com.google.common.util.concurrent.AbstractFuture<?> abstractFuture, com.google.common.util.concurrent.AbstractFuture.Listener listener) {
            com.google.common.util.concurrent.AbstractFuture.Listener listener2;
            do {
                listener2 = ((com.google.common.util.concurrent.AbstractFuture) abstractFuture).listeners;
                if (listener == listener2) {
                    return listener2;
                }
            } while (!casListeners(abstractFuture, listener2, listener));
            return listener2;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        com.google.common.util.concurrent.AbstractFuture.Waiter gasWaiters(com.google.common.util.concurrent.AbstractFuture<?> abstractFuture, com.google.common.util.concurrent.AbstractFuture.Waiter waiter) {
            com.google.common.util.concurrent.AbstractFuture.Waiter waiter2;
            do {
                waiter2 = ((com.google.common.util.concurrent.AbstractFuture) abstractFuture).waiters;
                if (waiter == waiter2) {
                    return waiter2;
                }
            } while (!casWaiters(abstractFuture, waiter2, waiter));
            return waiter2;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        boolean casValue(com.google.common.util.concurrent.AbstractFuture<?> abstractFuture, @javax.annotation.CheckForNull java.lang.Object obj, java.lang.Object obj2) {
            return com.google.common.util.concurrent.Striped$SmallLazyStriped$$ExternalSyntheticBackportWithForwarding0.m(UNSAFE, abstractFuture, VALUE_OFFSET, obj, obj2);
        }
    }

    private static final class SafeAtomicHelper extends com.google.common.util.concurrent.AbstractFuture.AtomicHelper {
        final java.util.concurrent.atomic.AtomicReferenceFieldUpdater<com.google.common.util.concurrent.AbstractFuture, com.google.common.util.concurrent.AbstractFuture.Listener> listenersUpdater;
        final java.util.concurrent.atomic.AtomicReferenceFieldUpdater<com.google.common.util.concurrent.AbstractFuture, java.lang.Object> valueUpdater;
        final java.util.concurrent.atomic.AtomicReferenceFieldUpdater<com.google.common.util.concurrent.AbstractFuture.Waiter, com.google.common.util.concurrent.AbstractFuture.Waiter> waiterNextUpdater;
        final java.util.concurrent.atomic.AtomicReferenceFieldUpdater<com.google.common.util.concurrent.AbstractFuture.Waiter, java.lang.Thread> waiterThreadUpdater;
        final java.util.concurrent.atomic.AtomicReferenceFieldUpdater<com.google.common.util.concurrent.AbstractFuture, com.google.common.util.concurrent.AbstractFuture.Waiter> waitersUpdater;

        SafeAtomicHelper(java.util.concurrent.atomic.AtomicReferenceFieldUpdater<com.google.common.util.concurrent.AbstractFuture.Waiter, java.lang.Thread> atomicReferenceFieldUpdater, java.util.concurrent.atomic.AtomicReferenceFieldUpdater<com.google.common.util.concurrent.AbstractFuture.Waiter, com.google.common.util.concurrent.AbstractFuture.Waiter> atomicReferenceFieldUpdater2, java.util.concurrent.atomic.AtomicReferenceFieldUpdater<com.google.common.util.concurrent.AbstractFuture, com.google.common.util.concurrent.AbstractFuture.Waiter> atomicReferenceFieldUpdater3, java.util.concurrent.atomic.AtomicReferenceFieldUpdater<com.google.common.util.concurrent.AbstractFuture, com.google.common.util.concurrent.AbstractFuture.Listener> atomicReferenceFieldUpdater4, java.util.concurrent.atomic.AtomicReferenceFieldUpdater<com.google.common.util.concurrent.AbstractFuture, java.lang.Object> atomicReferenceFieldUpdater5) {
            super();
            this.waiterThreadUpdater = atomicReferenceFieldUpdater;
            this.waiterNextUpdater = atomicReferenceFieldUpdater2;
            this.waitersUpdater = atomicReferenceFieldUpdater3;
            this.listenersUpdater = atomicReferenceFieldUpdater4;
            this.valueUpdater = atomicReferenceFieldUpdater5;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        void putThread(com.google.common.util.concurrent.AbstractFuture.Waiter waiter, java.lang.Thread thread) {
            this.waiterThreadUpdater.lazySet(waiter, thread);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        void putNext(com.google.common.util.concurrent.AbstractFuture.Waiter waiter, @javax.annotation.CheckForNull com.google.common.util.concurrent.AbstractFuture.Waiter waiter2) {
            this.waiterNextUpdater.lazySet(waiter, waiter2);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        boolean casWaiters(com.google.common.util.concurrent.AbstractFuture<?> abstractFuture, @javax.annotation.CheckForNull com.google.common.util.concurrent.AbstractFuture.Waiter waiter, @javax.annotation.CheckForNull com.google.common.util.concurrent.AbstractFuture.Waiter waiter2) {
            return androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.m(this.waitersUpdater, abstractFuture, waiter, waiter2);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        boolean casListeners(com.google.common.util.concurrent.AbstractFuture<?> abstractFuture, @javax.annotation.CheckForNull com.google.common.util.concurrent.AbstractFuture.Listener listener, com.google.common.util.concurrent.AbstractFuture.Listener listener2) {
            return androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.m(this.listenersUpdater, abstractFuture, listener, listener2);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        com.google.common.util.concurrent.AbstractFuture.Listener gasListeners(com.google.common.util.concurrent.AbstractFuture<?> abstractFuture, com.google.common.util.concurrent.AbstractFuture.Listener listener) {
            return this.listenersUpdater.getAndSet(abstractFuture, listener);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        com.google.common.util.concurrent.AbstractFuture.Waiter gasWaiters(com.google.common.util.concurrent.AbstractFuture<?> abstractFuture, com.google.common.util.concurrent.AbstractFuture.Waiter waiter) {
            return this.waitersUpdater.getAndSet(abstractFuture, waiter);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        boolean casValue(com.google.common.util.concurrent.AbstractFuture<?> abstractFuture, @javax.annotation.CheckForNull java.lang.Object obj, java.lang.Object obj2) {
            return androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.m(this.valueUpdater, abstractFuture, obj, obj2);
        }
    }

    private static final class SynchronizedHelper extends com.google.common.util.concurrent.AbstractFuture.AtomicHelper {
        private SynchronizedHelper() {
            super();
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        void putThread(com.google.common.util.concurrent.AbstractFuture.Waiter waiter, java.lang.Thread thread) {
            waiter.thread = thread;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        void putNext(com.google.common.util.concurrent.AbstractFuture.Waiter waiter, @javax.annotation.CheckForNull com.google.common.util.concurrent.AbstractFuture.Waiter waiter2) {
            waiter.next = waiter2;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        boolean casWaiters(com.google.common.util.concurrent.AbstractFuture<?> abstractFuture, @javax.annotation.CheckForNull com.google.common.util.concurrent.AbstractFuture.Waiter waiter, @javax.annotation.CheckForNull com.google.common.util.concurrent.AbstractFuture.Waiter waiter2) {
            synchronized (abstractFuture) {
                if (((com.google.common.util.concurrent.AbstractFuture) abstractFuture).waiters != waiter) {
                    return false;
                }
                ((com.google.common.util.concurrent.AbstractFuture) abstractFuture).waiters = waiter2;
                return true;
            }
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        boolean casListeners(com.google.common.util.concurrent.AbstractFuture<?> abstractFuture, @javax.annotation.CheckForNull com.google.common.util.concurrent.AbstractFuture.Listener listener, com.google.common.util.concurrent.AbstractFuture.Listener listener2) {
            synchronized (abstractFuture) {
                if (((com.google.common.util.concurrent.AbstractFuture) abstractFuture).listeners != listener) {
                    return false;
                }
                ((com.google.common.util.concurrent.AbstractFuture) abstractFuture).listeners = listener2;
                return true;
            }
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        com.google.common.util.concurrent.AbstractFuture.Listener gasListeners(com.google.common.util.concurrent.AbstractFuture<?> abstractFuture, com.google.common.util.concurrent.AbstractFuture.Listener listener) {
            com.google.common.util.concurrent.AbstractFuture.Listener listener2;
            synchronized (abstractFuture) {
                listener2 = ((com.google.common.util.concurrent.AbstractFuture) abstractFuture).listeners;
                if (listener2 != listener) {
                    ((com.google.common.util.concurrent.AbstractFuture) abstractFuture).listeners = listener;
                }
            }
            return listener2;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        com.google.common.util.concurrent.AbstractFuture.Waiter gasWaiters(com.google.common.util.concurrent.AbstractFuture<?> abstractFuture, com.google.common.util.concurrent.AbstractFuture.Waiter waiter) {
            com.google.common.util.concurrent.AbstractFuture.Waiter waiter2;
            synchronized (abstractFuture) {
                waiter2 = ((com.google.common.util.concurrent.AbstractFuture) abstractFuture).waiters;
                if (waiter2 != waiter) {
                    ((com.google.common.util.concurrent.AbstractFuture) abstractFuture).waiters = waiter;
                }
            }
            return waiter2;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        boolean casValue(com.google.common.util.concurrent.AbstractFuture<?> abstractFuture, @javax.annotation.CheckForNull java.lang.Object obj, java.lang.Object obj2) {
            synchronized (abstractFuture) {
                if (((com.google.common.util.concurrent.AbstractFuture) abstractFuture).value != obj) {
                    return false;
                }
                ((com.google.common.util.concurrent.AbstractFuture) abstractFuture).value = obj2;
                return true;
            }
        }
    }

    private static java.util.concurrent.CancellationException cancellationExceptionWithCause(java.lang.String str, @javax.annotation.CheckForNull java.lang.Throwable th) {
        java.util.concurrent.CancellationException cancellationException = new java.util.concurrent.CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }
}
