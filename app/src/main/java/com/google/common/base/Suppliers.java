package com.google.common.base;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.base.ElementTypesAreNonnullByDefault
public final class Suppliers {

    private interface SupplierFunction<T> extends com.google.common.base.Function<com.google.common.base.Supplier<T>, T> {
    }

    private Suppliers() {
    }

    public static <F, T> com.google.common.base.Supplier<T> compose(com.google.common.base.Function<? super F, T> function, com.google.common.base.Supplier<F> supplier) {
        return new com.google.common.base.Suppliers.SupplierComposition(function, supplier);
    }

    private static class SupplierComposition<F, T> implements com.google.common.base.Supplier<T>, java.io.Serializable {
        private static final long serialVersionUID = 0;
        final com.google.common.base.Function<? super F, T> function;
        final com.google.common.base.Supplier<F> supplier;

        SupplierComposition(com.google.common.base.Function<? super F, T> function, com.google.common.base.Supplier<F> supplier) {
            this.function = (com.google.common.base.Function) com.google.common.base.Preconditions.checkNotNull(function);
            this.supplier = (com.google.common.base.Supplier) com.google.common.base.Preconditions.checkNotNull(supplier);
        }

        @Override // com.google.common.base.Supplier
        @com.google.common.base.ParametricNullness
        public T get() {
            return this.function.apply(this.supplier.get());
        }

        public boolean equals(@javax.annotation.CheckForNull java.lang.Object obj) {
            if (!(obj instanceof com.google.common.base.Suppliers.SupplierComposition)) {
                return false;
            }
            com.google.common.base.Suppliers.SupplierComposition supplierComposition = (com.google.common.base.Suppliers.SupplierComposition) obj;
            return this.function.equals(supplierComposition.function) && this.supplier.equals(supplierComposition.supplier);
        }

        public int hashCode() {
            return com.google.common.base.Objects.hashCode(this.function, this.supplier);
        }

        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.function);
            java.lang.String strValueOf2 = java.lang.String.valueOf(this.supplier);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 21 + java.lang.String.valueOf(strValueOf2).length()).append("Suppliers.compose(").append(strValueOf).append(", ").append(strValueOf2).append(")").toString();
        }
    }

    public static <T> com.google.common.base.Supplier<T> memoize(com.google.common.base.Supplier<T> supplier) {
        if ((supplier instanceof com.google.common.base.Suppliers.NonSerializableMemoizingSupplier) || (supplier instanceof com.google.common.base.Suppliers.MemoizingSupplier)) {
            return supplier;
        }
        if (supplier instanceof java.io.Serializable) {
            return new com.google.common.base.Suppliers.MemoizingSupplier(supplier);
        }
        return new com.google.common.base.Suppliers.NonSerializableMemoizingSupplier(supplier);
    }

    static class MemoizingSupplier<T> implements com.google.common.base.Supplier<T>, java.io.Serializable {
        private static final long serialVersionUID = 0;
        final com.google.common.base.Supplier<T> delegate;
        volatile transient boolean initialized;

        @javax.annotation.CheckForNull
        transient T value;

        MemoizingSupplier(com.google.common.base.Supplier<T> supplier) {
            this.delegate = (com.google.common.base.Supplier) com.google.common.base.Preconditions.checkNotNull(supplier);
        }

        @Override // com.google.common.base.Supplier
        @com.google.common.base.ParametricNullness
        public T get() {
            if (!this.initialized) {
                synchronized (this) {
                    if (!this.initialized) {
                        T t = this.delegate.get();
                        this.value = t;
                        this.initialized = true;
                        return t;
                    }
                }
            }
            return (T) com.google.common.base.NullnessCasts.uncheckedCastNullableTToT(this.value);
        }

        public java.lang.String toString() {
            java.lang.Object string;
            if (this.initialized) {
                java.lang.String strValueOf = java.lang.String.valueOf(this.value);
                string = new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 25).append("<supplier that returned ").append(strValueOf).append(">").toString();
            } else {
                string = this.delegate;
            }
            java.lang.String strValueOf2 = java.lang.String.valueOf(string);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf2).length() + 19).append("Suppliers.memoize(").append(strValueOf2).append(")").toString();
        }
    }

    static class NonSerializableMemoizingSupplier<T> implements com.google.common.base.Supplier<T> {

        @javax.annotation.CheckForNull
        volatile com.google.common.base.Supplier<T> delegate;
        volatile boolean initialized;

        @javax.annotation.CheckForNull
        T value;

        NonSerializableMemoizingSupplier(com.google.common.base.Supplier<T> supplier) {
            this.delegate = (com.google.common.base.Supplier) com.google.common.base.Preconditions.checkNotNull(supplier);
        }

        @Override // com.google.common.base.Supplier
        @com.google.common.base.ParametricNullness
        public T get() {
            if (!this.initialized) {
                synchronized (this) {
                    if (!this.initialized) {
                        T t = (T) ((com.google.common.base.Supplier) java.util.Objects.requireNonNull(this.delegate)).get();
                        this.value = t;
                        this.initialized = true;
                        this.delegate = null;
                        return t;
                    }
                }
            }
            return (T) com.google.common.base.NullnessCasts.uncheckedCastNullableTToT(this.value);
        }

        public java.lang.String toString() {
            java.lang.Object string = this.delegate;
            if (string == null) {
                java.lang.String strValueOf = java.lang.String.valueOf(this.value);
                string = new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 25).append("<supplier that returned ").append(strValueOf).append(">").toString();
            }
            java.lang.String strValueOf2 = java.lang.String.valueOf(string);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf2).length() + 19).append("Suppliers.memoize(").append(strValueOf2).append(")").toString();
        }
    }

    public static <T> com.google.common.base.Supplier<T> memoizeWithExpiration(com.google.common.base.Supplier<T> supplier, long j, java.util.concurrent.TimeUnit timeUnit) {
        return new com.google.common.base.Suppliers.ExpiringMemoizingSupplier(supplier, j, timeUnit);
    }

    static class ExpiringMemoizingSupplier<T> implements com.google.common.base.Supplier<T>, java.io.Serializable {
        private static final long serialVersionUID = 0;
        final com.google.common.base.Supplier<T> delegate;
        final long durationNanos;
        volatile transient long expirationNanos;

        @javax.annotation.CheckForNull
        volatile transient T value;

        ExpiringMemoizingSupplier(com.google.common.base.Supplier<T> supplier, long j, java.util.concurrent.TimeUnit timeUnit) {
            this.delegate = (com.google.common.base.Supplier) com.google.common.base.Preconditions.checkNotNull(supplier);
            this.durationNanos = timeUnit.toNanos(j);
            com.google.common.base.Preconditions.checkArgument(j > 0, "duration (%s %s) must be > 0", j, timeUnit);
        }

        @Override // com.google.common.base.Supplier
        @com.google.common.base.ParametricNullness
        public T get() {
            long j = this.expirationNanos;
            long jSystemNanoTime = com.google.common.base.Platform.systemNanoTime();
            if (j == 0 || jSystemNanoTime - j >= 0) {
                synchronized (this) {
                    if (j == this.expirationNanos) {
                        T t = this.delegate.get();
                        this.value = t;
                        long j2 = jSystemNanoTime + this.durationNanos;
                        if (j2 == 0) {
                            j2 = 1;
                        }
                        this.expirationNanos = j2;
                        return t;
                    }
                }
            }
            return (T) com.google.common.base.NullnessCasts.uncheckedCastNullableTToT(this.value);
        }

        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.delegate);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 62).append("Suppliers.memoizeWithExpiration(").append(strValueOf).append(", ").append(this.durationNanos).append(", NANOS)").toString();
        }
    }

    public static <T> com.google.common.base.Supplier<T> ofInstance(@com.google.common.base.ParametricNullness T t) {
        return new com.google.common.base.Suppliers.SupplierOfInstance(t);
    }

    private static class SupplierOfInstance<T> implements com.google.common.base.Supplier<T>, java.io.Serializable {
        private static final long serialVersionUID = 0;

        @com.google.common.base.ParametricNullness
        final T instance;

        @Override // com.google.common.base.Supplier
        @com.google.common.base.ParametricNullness
        public T get() {
            return this.instance;
        }

        SupplierOfInstance(@com.google.common.base.ParametricNullness T t) {
            this.instance = t;
        }

        public boolean equals(@javax.annotation.CheckForNull java.lang.Object obj) {
            if (obj instanceof com.google.common.base.Suppliers.SupplierOfInstance) {
                return com.google.common.base.Objects.equal(this.instance, ((com.google.common.base.Suppliers.SupplierOfInstance) obj).instance);
            }
            return false;
        }

        public int hashCode() {
            return com.google.common.base.Objects.hashCode(this.instance);
        }

        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.instance);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 22).append("Suppliers.ofInstance(").append(strValueOf).append(")").toString();
        }
    }

    public static <T> com.google.common.base.Supplier<T> synchronizedSupplier(com.google.common.base.Supplier<T> supplier) {
        return new com.google.common.base.Suppliers.ThreadSafeSupplier(supplier);
    }

    private static class ThreadSafeSupplier<T> implements com.google.common.base.Supplier<T>, java.io.Serializable {
        private static final long serialVersionUID = 0;
        final com.google.common.base.Supplier<T> delegate;

        ThreadSafeSupplier(com.google.common.base.Supplier<T> supplier) {
            this.delegate = (com.google.common.base.Supplier) com.google.common.base.Preconditions.checkNotNull(supplier);
        }

        @Override // com.google.common.base.Supplier
        @com.google.common.base.ParametricNullness
        public T get() {
            T t;
            synchronized (this.delegate) {
                t = this.delegate.get();
            }
            return t;
        }

        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.delegate);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 32).append("Suppliers.synchronizedSupplier(").append(strValueOf).append(")").toString();
        }
    }

    public static <T> com.google.common.base.Function<com.google.common.base.Supplier<T>, T> supplierFunction() {
        return com.google.common.base.Suppliers.SupplierFunctionImpl.INSTANCE;
    }

    private enum SupplierFunctionImpl implements com.google.common.base.Suppliers.SupplierFunction<java.lang.Object> {
        INSTANCE;

        @Override // java.lang.Enum
        public java.lang.String toString() {
            return "Suppliers.supplierFunction()";
        }

        @Override // com.google.common.base.Function
        @javax.annotation.CheckForNull
        public java.lang.Object apply(com.google.common.base.Supplier<java.lang.Object> supplier) {
            return supplier.get();
        }
    }
}
