package com.google.common.io;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.io.ElementTypesAreNonnullByDefault
public final class Closer implements java.io.Closeable {
    private static final com.google.common.io.Closer.Suppressor SUPPRESSOR;
    private final java.util.Deque<java.io.Closeable> stack = new java.util.ArrayDeque(4);
    final com.google.common.io.Closer.Suppressor suppressor;

    @javax.annotation.CheckForNull
    private java.lang.Throwable thrown;

    interface Suppressor {
        void suppress(java.io.Closeable closeable, java.lang.Throwable th, java.lang.Throwable th2);
    }

    static {
        com.google.common.io.Closer.Suppressor suppressorTryCreate = com.google.common.io.Closer.SuppressingSuppressor.tryCreate();
        if (suppressorTryCreate == null) {
            suppressorTryCreate = com.google.common.io.Closer.LoggingSuppressor.INSTANCE;
        }
        SUPPRESSOR = suppressorTryCreate;
    }

    public static com.google.common.io.Closer create() {
        return new com.google.common.io.Closer(SUPPRESSOR);
    }

    Closer(com.google.common.io.Closer.Suppressor suppressor) {
        this.suppressor = (com.google.common.io.Closer.Suppressor) com.google.common.base.Preconditions.checkNotNull(suppressor);
    }

    @com.google.common.io.ParametricNullness
    public <C extends java.io.Closeable> C register(@com.google.common.io.ParametricNullness C c) {
        if (c != null) {
            this.stack.addFirst(c);
        }
        return c;
    }

    public java.lang.RuntimeException rethrow(java.lang.Throwable th) throws java.lang.Throwable {
        com.google.common.base.Preconditions.checkNotNull(th);
        this.thrown = th;
        com.google.common.base.Throwables.propagateIfPossible(th, java.io.IOException.class);
        throw new java.lang.RuntimeException(th);
    }

    public <X extends java.lang.Exception> java.lang.RuntimeException rethrow(java.lang.Throwable th, java.lang.Class<X> cls) throws java.lang.Exception {
        com.google.common.base.Preconditions.checkNotNull(th);
        this.thrown = th;
        com.google.common.base.Throwables.propagateIfPossible(th, java.io.IOException.class);
        com.google.common.base.Throwables.propagateIfPossible(th, cls);
        throw new java.lang.RuntimeException(th);
    }

    public <X1 extends java.lang.Exception, X2 extends java.lang.Exception> java.lang.RuntimeException rethrow(java.lang.Throwable th, java.lang.Class<X1> cls, java.lang.Class<X2> cls2) throws java.lang.Exception {
        com.google.common.base.Preconditions.checkNotNull(th);
        this.thrown = th;
        com.google.common.base.Throwables.propagateIfPossible(th, java.io.IOException.class);
        com.google.common.base.Throwables.propagateIfPossible(th, cls, cls2);
        throw new java.lang.RuntimeException(th);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.lang.Throwable {
        java.lang.Throwable th = this.thrown;
        while (!this.stack.isEmpty()) {
            java.io.Closeable closeableRemoveFirst = this.stack.removeFirst();
            try {
                closeableRemoveFirst.close();
            } catch (java.lang.Throwable th2) {
                if (th == null) {
                    th = th2;
                } else {
                    this.suppressor.suppress(closeableRemoveFirst, th, th2);
                }
            }
        }
        if (this.thrown != null || th == null) {
            return;
        }
        com.google.common.base.Throwables.propagateIfPossible(th, java.io.IOException.class);
        throw new java.lang.AssertionError(th);
    }

    static final class LoggingSuppressor implements com.google.common.io.Closer.Suppressor {
        static final com.google.common.io.Closer.LoggingSuppressor INSTANCE = new com.google.common.io.Closer.LoggingSuppressor();

        LoggingSuppressor() {
        }

        @Override // com.google.common.io.Closer.Suppressor
        public void suppress(java.io.Closeable closeable, java.lang.Throwable th, java.lang.Throwable th2) {
            java.util.logging.Logger logger = com.google.common.io.Closeables.logger;
            java.util.logging.Level level = java.util.logging.Level.WARNING;
            java.lang.String strValueOf = java.lang.String.valueOf(closeable);
            logger.log(level, new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 42).append("Suppressing exception thrown when closing ").append(strValueOf).toString(), th2);
        }
    }

    static final class SuppressingSuppressor implements com.google.common.io.Closer.Suppressor {
        private final java.lang.reflect.Method addSuppressed;

        @javax.annotation.CheckForNull
        static com.google.common.io.Closer.SuppressingSuppressor tryCreate() {
            try {
                return new com.google.common.io.Closer.SuppressingSuppressor(java.lang.Throwable.class.getMethod("addSuppressed", java.lang.Throwable.class));
            } catch (java.lang.Throwable unused) {
                return null;
            }
        }

        private SuppressingSuppressor(java.lang.reflect.Method method) {
            this.addSuppressed = method;
        }

        @Override // com.google.common.io.Closer.Suppressor
        public void suppress(java.io.Closeable closeable, java.lang.Throwable th, java.lang.Throwable th2) {
            if (th == th2) {
                return;
            }
            try {
                this.addSuppressed.invoke(th, th2);
            } catch (java.lang.Throwable unused) {
                com.google.common.io.Closer.LoggingSuppressor.INSTANCE.suppress(closeable, th, th2);
            }
        }
    }
}
