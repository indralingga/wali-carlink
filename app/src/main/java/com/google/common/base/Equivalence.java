package com.google.common.base;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.base.ElementTypesAreNonnullByDefault
public abstract class Equivalence<T> {
    protected abstract boolean doEquivalent(T t, T t2);

    protected abstract int doHash(T t);

    protected Equivalence() {
    }

    public final boolean equivalent(@javax.annotation.CheckForNull T t, @javax.annotation.CheckForNull T t2) {
        if (t == t2) {
            return true;
        }
        if (t == null || t2 == null) {
            return false;
        }
        return doEquivalent(t, t2);
    }

    public final int hash(@javax.annotation.CheckForNull T t) {
        if (t == null) {
            return 0;
        }
        return doHash(t);
    }

    public final <F> com.google.common.base.Equivalence<F> onResultOf(com.google.common.base.Function<? super F, ? extends T> function) {
        return new com.google.common.base.FunctionalEquivalence(function, this);
    }

    public final <S extends T> com.google.common.base.Equivalence.Wrapper<S> wrap(@com.google.common.base.ParametricNullness S s) {
        return new com.google.common.base.Equivalence.Wrapper<>(s);
    }

    public static final class Wrapper<T> implements java.io.Serializable {
        private static final long serialVersionUID = 0;
        private final com.google.common.base.Equivalence<? super T> equivalence;

        @com.google.common.base.ParametricNullness
        private final T reference;

        @com.google.common.base.ParametricNullness
        public T get() {
            return this.reference;
        }

        private Wrapper(com.google.common.base.Equivalence<? super T> equivalence, @com.google.common.base.ParametricNullness T t) {
            this.equivalence = (com.google.common.base.Equivalence) com.google.common.base.Preconditions.checkNotNull(equivalence);
            this.reference = t;
        }

        public boolean equals(@javax.annotation.CheckForNull java.lang.Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof com.google.common.base.Equivalence.Wrapper)) {
                return false;
            }
            com.google.common.base.Equivalence.Wrapper wrapper = (com.google.common.base.Equivalence.Wrapper) obj;
            if (this.equivalence.equals(wrapper.equivalence)) {
                return this.equivalence.equivalent(this.reference, wrapper.reference);
            }
            return false;
        }

        public int hashCode() {
            return this.equivalence.hash(this.reference);
        }

        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.equivalence);
            java.lang.String strValueOf2 = java.lang.String.valueOf(this.reference);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 7 + java.lang.String.valueOf(strValueOf2).length()).append(strValueOf).append(".wrap(").append(strValueOf2).append(")").toString();
        }
    }

    public final <S extends T> com.google.common.base.Equivalence<java.lang.Iterable<S>> pairwise() {
        return new com.google.common.base.PairwiseEquivalence(this);
    }

    public final com.google.common.base.Predicate<T> equivalentTo(@javax.annotation.CheckForNull T t) {
        return new com.google.common.base.Equivalence.EquivalentToPredicate(this, t);
    }

    private static final class EquivalentToPredicate<T> implements com.google.common.base.Predicate<T>, java.io.Serializable {
        private static final long serialVersionUID = 0;
        private final com.google.common.base.Equivalence<T> equivalence;

        @javax.annotation.CheckForNull
        private final T target;

        EquivalentToPredicate(com.google.common.base.Equivalence<T> equivalence, @javax.annotation.CheckForNull T t) {
            this.equivalence = (com.google.common.base.Equivalence) com.google.common.base.Preconditions.checkNotNull(equivalence);
            this.target = t;
        }

        @Override // com.google.common.base.Predicate
        public boolean apply(@javax.annotation.CheckForNull T t) {
            return this.equivalence.equivalent(t, this.target);
        }

        @Override // com.google.common.base.Predicate
        public boolean equals(@javax.annotation.CheckForNull java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof com.google.common.base.Equivalence.EquivalentToPredicate)) {
                return false;
            }
            com.google.common.base.Equivalence.EquivalentToPredicate equivalentToPredicate = (com.google.common.base.Equivalence.EquivalentToPredicate) obj;
            return this.equivalence.equals(equivalentToPredicate.equivalence) && com.google.common.base.Objects.equal(this.target, equivalentToPredicate.target);
        }

        public int hashCode() {
            return com.google.common.base.Objects.hashCode(this.equivalence, this.target);
        }

        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.equivalence);
            java.lang.String strValueOf2 = java.lang.String.valueOf(this.target);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 15 + java.lang.String.valueOf(strValueOf2).length()).append(strValueOf).append(".equivalentTo(").append(strValueOf2).append(")").toString();
        }
    }

    public static com.google.common.base.Equivalence<java.lang.Object> equals() {
        return com.google.common.base.Equivalence.Equals.INSTANCE;
    }

    public static com.google.common.base.Equivalence<java.lang.Object> identity() {
        return com.google.common.base.Equivalence.Identity.INSTANCE;
    }

    static final class Equals extends com.google.common.base.Equivalence<java.lang.Object> implements java.io.Serializable {
        static final com.google.common.base.Equivalence.Equals INSTANCE = new com.google.common.base.Equivalence.Equals();
        private static final long serialVersionUID = 1;

        private java.lang.Object readResolve() {
            return INSTANCE;
        }

        Equals() {
        }

        @Override // com.google.common.base.Equivalence
        protected boolean doEquivalent(java.lang.Object obj, java.lang.Object obj2) {
            return obj.equals(obj2);
        }

        @Override // com.google.common.base.Equivalence
        protected int doHash(java.lang.Object obj) {
            return obj.hashCode();
        }
    }

    static final class Identity extends com.google.common.base.Equivalence<java.lang.Object> implements java.io.Serializable {
        static final com.google.common.base.Equivalence.Identity INSTANCE = new com.google.common.base.Equivalence.Identity();
        private static final long serialVersionUID = 1;

        private java.lang.Object readResolve() {
            return INSTANCE;
        }

        @Override // com.google.common.base.Equivalence
        protected boolean doEquivalent(java.lang.Object obj, java.lang.Object obj2) {
            return false;
        }

        Identity() {
        }

        @Override // com.google.common.base.Equivalence
        protected int doHash(java.lang.Object obj) {
            return java.lang.System.identityHashCode(obj);
        }
    }
}
