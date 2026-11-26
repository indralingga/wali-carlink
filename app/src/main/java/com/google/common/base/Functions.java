package com.google.common.base;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.base.ElementTypesAreNonnullByDefault
public final class Functions {

    private enum IdentityFunction implements com.google.common.base.Function<java.lang.Object, java.lang.Object> {
        INSTANCE;

        @Override // com.google.common.base.Function
        @javax.annotation.CheckForNull
        public java.lang.Object apply(@javax.annotation.CheckForNull java.lang.Object obj) {
            return obj;
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
            return "Functions.identity()";
        }
    }

    private Functions() {
    }

    public static com.google.common.base.Function<java.lang.Object, java.lang.String> toStringFunction() {
        return com.google.common.base.Functions.ToStringFunction.INSTANCE;
    }

    private enum ToStringFunction implements com.google.common.base.Function<java.lang.Object, java.lang.String> {
        INSTANCE;

        @Override // java.lang.Enum
        public java.lang.String toString() {
            return "Functions.toStringFunction()";
        }

        @Override // com.google.common.base.Function
        public java.lang.String apply(java.lang.Object obj) {
            com.google.common.base.Preconditions.checkNotNull(obj);
            return obj.toString();
        }
    }

    public static <E> com.google.common.base.Function<E, E> identity() {
        return com.google.common.base.Functions.IdentityFunction.INSTANCE;
    }

    public static <K, V> com.google.common.base.Function<K, V> forMap(java.util.Map<K, V> map) {
        return new com.google.common.base.Functions.FunctionForMapNoDefault(map);
    }

    public static <K, V> com.google.common.base.Function<K, V> forMap(java.util.Map<K, ? extends V> map, @com.google.common.base.ParametricNullness V v) {
        return new com.google.common.base.Functions.ForMapWithDefault(map, v);
    }

    private static class FunctionForMapNoDefault<K, V> implements com.google.common.base.Function<K, V>, java.io.Serializable {
        private static final long serialVersionUID = 0;
        final java.util.Map<K, V> map;

        FunctionForMapNoDefault(java.util.Map<K, V> map) {
            this.map = (java.util.Map) com.google.common.base.Preconditions.checkNotNull(map);
        }

        @Override // com.google.common.base.Function
        @com.google.common.base.ParametricNullness
        public V apply(@com.google.common.base.ParametricNullness K k) {
            V v = this.map.get(k);
            com.google.common.base.Preconditions.checkArgument(v != null || this.map.containsKey(k), "Key '%s' not present in map", k);
            return (V) com.google.common.base.NullnessCasts.uncheckedCastNullableTToT(v);
        }

        @Override // com.google.common.base.Function
        public boolean equals(@javax.annotation.CheckForNull java.lang.Object obj) {
            if (obj instanceof com.google.common.base.Functions.FunctionForMapNoDefault) {
                return this.map.equals(((com.google.common.base.Functions.FunctionForMapNoDefault) obj).map);
            }
            return false;
        }

        public int hashCode() {
            return this.map.hashCode();
        }

        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.map);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 18).append("Functions.forMap(").append(strValueOf).append(")").toString();
        }
    }

    private static class ForMapWithDefault<K, V> implements com.google.common.base.Function<K, V>, java.io.Serializable {
        private static final long serialVersionUID = 0;

        @com.google.common.base.ParametricNullness
        final V defaultValue;
        final java.util.Map<K, ? extends V> map;

        ForMapWithDefault(java.util.Map<K, ? extends V> map, @com.google.common.base.ParametricNullness V v) {
            this.map = (java.util.Map) com.google.common.base.Preconditions.checkNotNull(map);
            this.defaultValue = v;
        }

        @Override // com.google.common.base.Function
        @com.google.common.base.ParametricNullness
        public V apply(@com.google.common.base.ParametricNullness K k) {
            V v = this.map.get(k);
            return (v != null || this.map.containsKey(k)) ? (V) com.google.common.base.NullnessCasts.uncheckedCastNullableTToT(v) : this.defaultValue;
        }

        @Override // com.google.common.base.Function
        public boolean equals(@javax.annotation.CheckForNull java.lang.Object obj) {
            if (!(obj instanceof com.google.common.base.Functions.ForMapWithDefault)) {
                return false;
            }
            com.google.common.base.Functions.ForMapWithDefault forMapWithDefault = (com.google.common.base.Functions.ForMapWithDefault) obj;
            return this.map.equals(forMapWithDefault.map) && com.google.common.base.Objects.equal(this.defaultValue, forMapWithDefault.defaultValue);
        }

        public int hashCode() {
            return com.google.common.base.Objects.hashCode(this.map, this.defaultValue);
        }

        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.map);
            java.lang.String strValueOf2 = java.lang.String.valueOf(this.defaultValue);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 33 + java.lang.String.valueOf(strValueOf2).length()).append("Functions.forMap(").append(strValueOf).append(", defaultValue=").append(strValueOf2).append(")").toString();
        }
    }

    public static <A, B, C> com.google.common.base.Function<A, C> compose(com.google.common.base.Function<B, C> function, com.google.common.base.Function<A, ? extends B> function2) {
        return new com.google.common.base.Functions.FunctionComposition(function, function2);
    }

    private static class FunctionComposition<A, B, C> implements com.google.common.base.Function<A, C>, java.io.Serializable {
        private static final long serialVersionUID = 0;
        private final com.google.common.base.Function<A, ? extends B> f;
        private final com.google.common.base.Function<B, C> g;

        public FunctionComposition(com.google.common.base.Function<B, C> function, com.google.common.base.Function<A, ? extends B> function2) {
            this.g = (com.google.common.base.Function) com.google.common.base.Preconditions.checkNotNull(function);
            this.f = (com.google.common.base.Function) com.google.common.base.Preconditions.checkNotNull(function2);
        }

        @Override // com.google.common.base.Function
        @com.google.common.base.ParametricNullness
        public C apply(@com.google.common.base.ParametricNullness A a) {
            return (C) this.g.apply(this.f.apply(a));
        }

        @Override // com.google.common.base.Function
        public boolean equals(@javax.annotation.CheckForNull java.lang.Object obj) {
            if (!(obj instanceof com.google.common.base.Functions.FunctionComposition)) {
                return false;
            }
            com.google.common.base.Functions.FunctionComposition functionComposition = (com.google.common.base.Functions.FunctionComposition) obj;
            return this.f.equals(functionComposition.f) && this.g.equals(functionComposition.g);
        }

        public int hashCode() {
            return this.f.hashCode() ^ this.g.hashCode();
        }

        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.g);
            java.lang.String strValueOf2 = java.lang.String.valueOf(this.f);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 2 + java.lang.String.valueOf(strValueOf2).length()).append(strValueOf).append("(").append(strValueOf2).append(")").toString();
        }
    }

    public static <T> com.google.common.base.Function<T, java.lang.Boolean> forPredicate(com.google.common.base.Predicate<T> predicate) {
        return new com.google.common.base.Functions.PredicateFunction(predicate);
    }

    private static class PredicateFunction<T> implements com.google.common.base.Function<T, java.lang.Boolean>, java.io.Serializable {
        private static final long serialVersionUID = 0;
        private final com.google.common.base.Predicate<T> predicate;

        private PredicateFunction(com.google.common.base.Predicate<T> predicate) {
            this.predicate = (com.google.common.base.Predicate) com.google.common.base.Preconditions.checkNotNull(predicate);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.common.base.Function
        public java.lang.Boolean apply(@com.google.common.base.ParametricNullness T t) {
            return java.lang.Boolean.valueOf(this.predicate.apply(t));
        }

        @Override // com.google.common.base.Function
        public boolean equals(@javax.annotation.CheckForNull java.lang.Object obj) {
            if (obj instanceof com.google.common.base.Functions.PredicateFunction) {
                return this.predicate.equals(((com.google.common.base.Functions.PredicateFunction) obj).predicate);
            }
            return false;
        }

        public int hashCode() {
            return this.predicate.hashCode();
        }

        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.predicate);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 24).append("Functions.forPredicate(").append(strValueOf).append(")").toString();
        }
    }

    public static <E> com.google.common.base.Function<java.lang.Object, E> constant(@com.google.common.base.ParametricNullness E e) {
        return new com.google.common.base.Functions.ConstantFunction(e);
    }

    private static class ConstantFunction<E> implements com.google.common.base.Function<java.lang.Object, E>, java.io.Serializable {
        private static final long serialVersionUID = 0;

        @com.google.common.base.ParametricNullness
        private final E value;

        @Override // com.google.common.base.Function
        @com.google.common.base.ParametricNullness
        public E apply(@javax.annotation.CheckForNull java.lang.Object obj) {
            return this.value;
        }

        public ConstantFunction(@com.google.common.base.ParametricNullness E e) {
            this.value = e;
        }

        @Override // com.google.common.base.Function
        public boolean equals(@javax.annotation.CheckForNull java.lang.Object obj) {
            if (obj instanceof com.google.common.base.Functions.ConstantFunction) {
                return com.google.common.base.Objects.equal(this.value, ((com.google.common.base.Functions.ConstantFunction) obj).value);
            }
            return false;
        }

        public int hashCode() {
            E e = this.value;
            if (e == null) {
                return 0;
            }
            return e.hashCode();
        }

        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.value);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 20).append("Functions.constant(").append(strValueOf).append(")").toString();
        }
    }

    public static <F, T> com.google.common.base.Function<F, T> forSupplier(com.google.common.base.Supplier<T> supplier) {
        return new com.google.common.base.Functions.SupplierFunction(supplier);
    }

    private static class SupplierFunction<F, T> implements com.google.common.base.Function<F, T>, java.io.Serializable {
        private static final long serialVersionUID = 0;
        private final com.google.common.base.Supplier<T> supplier;

        private SupplierFunction(com.google.common.base.Supplier<T> supplier) {
            this.supplier = (com.google.common.base.Supplier) com.google.common.base.Preconditions.checkNotNull(supplier);
        }

        @Override // com.google.common.base.Function
        @com.google.common.base.ParametricNullness
        public T apply(@com.google.common.base.ParametricNullness F f) {
            return this.supplier.get();
        }

        @Override // com.google.common.base.Function
        public boolean equals(@javax.annotation.CheckForNull java.lang.Object obj) {
            if (obj instanceof com.google.common.base.Functions.SupplierFunction) {
                return this.supplier.equals(((com.google.common.base.Functions.SupplierFunction) obj).supplier);
            }
            return false;
        }

        public int hashCode() {
            return this.supplier.hashCode();
        }

        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.supplier);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 23).append("Functions.forSupplier(").append(strValueOf).append(")").toString();
        }
    }
}
