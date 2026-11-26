package com.google.common.base;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.base.ElementTypesAreNonnullByDefault
public abstract class Converter<A, B> implements com.google.common.base.Function<A, B> {
    private final boolean handleNullAutomatically;

    @javax.annotation.CheckForNull
    @com.google.errorprone.annotations.concurrent.LazyInit
    private transient com.google.common.base.Converter<B, A> reverse;

    protected abstract A doBackward(B b);

    protected abstract B doForward(A a);

    protected Converter() {
        this(true);
    }

    Converter(boolean z) {
        this.handleNullAutomatically = z;
    }

    @javax.annotation.CheckForNull
    public final B convert(@javax.annotation.CheckForNull A a) {
        return correctedDoForward(a);
    }

    @javax.annotation.CheckForNull
    B correctedDoForward(@javax.annotation.CheckForNull A a) {
        if (!this.handleNullAutomatically) {
            return unsafeDoForward(a);
        }
        if (a == null) {
            return null;
        }
        return (B) com.google.common.base.Preconditions.checkNotNull(doForward(a));
    }

    @javax.annotation.CheckForNull
    A correctedDoBackward(@javax.annotation.CheckForNull B b) {
        if (!this.handleNullAutomatically) {
            return unsafeDoBackward(b);
        }
        if (b == null) {
            return null;
        }
        return (A) com.google.common.base.Preconditions.checkNotNull(doBackward(b));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @javax.annotation.CheckForNull
    private B unsafeDoForward(@javax.annotation.CheckForNull A a) {
        return (B) doForward(com.google.common.base.NullnessCasts.uncheckedCastNullableTToT(a));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @javax.annotation.CheckForNull
    private A unsafeDoBackward(@javax.annotation.CheckForNull B b) {
        return (A) doBackward(com.google.common.base.NullnessCasts.uncheckedCastNullableTToT(b));
    }

    public java.lang.Iterable<B> convertAll(final java.lang.Iterable<? extends A> iterable) {
        com.google.common.base.Preconditions.checkNotNull(iterable, "fromIterable");
        return new java.lang.Iterable<B>() { // from class: com.google.common.base.Converter.1
            @Override // java.lang.Iterable
            public java.util.Iterator<B> iterator() {
                return new java.util.Iterator<B>() { // from class: com.google.common.base.Converter.1.1
                    private final java.util.Iterator<? extends A> fromIterator;

                    {
                        this.fromIterator = iterable.iterator();
                    }

                    @Override // java.util.Iterator
                    public boolean hasNext() {
                        return this.fromIterator.hasNext();
                    }

                    @Override // java.util.Iterator
                    @javax.annotation.CheckForNull
                    public B next() {
                        return (B) com.google.common.base.Converter.this.convert(this.fromIterator.next());
                    }

                    @Override // java.util.Iterator
                    public void remove() {
                        this.fromIterator.remove();
                    }
                };
            }
        };
    }

    @com.google.errorprone.annotations.CheckReturnValue
    public com.google.common.base.Converter<B, A> reverse() {
        com.google.common.base.Converter<B, A> converter = this.reverse;
        if (converter != null) {
            return converter;
        }
        com.google.common.base.Converter.ReverseConverter reverseConverter = new com.google.common.base.Converter.ReverseConverter(this);
        this.reverse = reverseConverter;
        return reverseConverter;
    }

    private static final class ReverseConverter<A, B> extends com.google.common.base.Converter<B, A> implements java.io.Serializable {
        private static final long serialVersionUID = 0;
        final com.google.common.base.Converter<A, B> original;

        @Override // com.google.common.base.Converter
        public com.google.common.base.Converter<A, B> reverse() {
            return this.original;
        }

        ReverseConverter(com.google.common.base.Converter<A, B> converter) {
            this.original = converter;
        }

        @Override // com.google.common.base.Converter
        protected A doForward(B b) {
            throw new java.lang.AssertionError();
        }

        @Override // com.google.common.base.Converter
        protected B doBackward(A a) {
            throw new java.lang.AssertionError();
        }

        @Override // com.google.common.base.Converter
        @javax.annotation.CheckForNull
        A correctedDoForward(@javax.annotation.CheckForNull B b) {
            return this.original.correctedDoBackward(b);
        }

        @Override // com.google.common.base.Converter
        @javax.annotation.CheckForNull
        B correctedDoBackward(@javax.annotation.CheckForNull A a) {
            return this.original.correctedDoForward(a);
        }

        @Override // com.google.common.base.Converter, com.google.common.base.Function
        public boolean equals(@javax.annotation.CheckForNull java.lang.Object obj) {
            if (obj instanceof com.google.common.base.Converter.ReverseConverter) {
                return this.original.equals(((com.google.common.base.Converter.ReverseConverter) obj).original);
            }
            return false;
        }

        public int hashCode() {
            return ~this.original.hashCode();
        }

        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.original);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 10).append(strValueOf).append(".reverse()").toString();
        }
    }

    public final <C> com.google.common.base.Converter<A, C> andThen(com.google.common.base.Converter<B, C> converter) {
        return doAndThen(converter);
    }

    <C> com.google.common.base.Converter<A, C> doAndThen(com.google.common.base.Converter<B, C> converter) {
        return new com.google.common.base.Converter.ConverterComposition(this, (com.google.common.base.Converter) com.google.common.base.Preconditions.checkNotNull(converter));
    }

    private static final class ConverterComposition<A, B, C> extends com.google.common.base.Converter<A, C> implements java.io.Serializable {
        private static final long serialVersionUID = 0;
        final com.google.common.base.Converter<A, B> first;
        final com.google.common.base.Converter<B, C> second;

        ConverterComposition(com.google.common.base.Converter<A, B> converter, com.google.common.base.Converter<B, C> converter2) {
            this.first = converter;
            this.second = converter2;
        }

        @Override // com.google.common.base.Converter
        protected C doForward(A a) {
            throw new java.lang.AssertionError();
        }

        @Override // com.google.common.base.Converter
        protected A doBackward(C c) {
            throw new java.lang.AssertionError();
        }

        @Override // com.google.common.base.Converter
        @javax.annotation.CheckForNull
        C correctedDoForward(@javax.annotation.CheckForNull A a) {
            return (C) this.second.correctedDoForward(this.first.correctedDoForward(a));
        }

        @Override // com.google.common.base.Converter
        @javax.annotation.CheckForNull
        A correctedDoBackward(@javax.annotation.CheckForNull C c) {
            return (A) this.first.correctedDoBackward(this.second.correctedDoBackward(c));
        }

        @Override // com.google.common.base.Converter, com.google.common.base.Function
        public boolean equals(@javax.annotation.CheckForNull java.lang.Object obj) {
            if (!(obj instanceof com.google.common.base.Converter.ConverterComposition)) {
                return false;
            }
            com.google.common.base.Converter.ConverterComposition converterComposition = (com.google.common.base.Converter.ConverterComposition) obj;
            return this.first.equals(converterComposition.first) && this.second.equals(converterComposition.second);
        }

        public int hashCode() {
            return (this.first.hashCode() * 31) + this.second.hashCode();
        }

        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.first);
            java.lang.String strValueOf2 = java.lang.String.valueOf(this.second);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 10 + java.lang.String.valueOf(strValueOf2).length()).append(strValueOf).append(".andThen(").append(strValueOf2).append(")").toString();
        }
    }

    @Override // com.google.common.base.Function
    @javax.annotation.CheckForNull
    @java.lang.Deprecated
    public final B apply(@javax.annotation.CheckForNull A a) {
        return convert(a);
    }

    @Override // com.google.common.base.Function
    public boolean equals(@javax.annotation.CheckForNull java.lang.Object obj) {
        return super.equals(obj);
    }

    public static <A, B> com.google.common.base.Converter<A, B> from(com.google.common.base.Function<? super A, ? extends B> function, com.google.common.base.Function<? super B, ? extends A> function2) {
        return new com.google.common.base.Converter.FunctionBasedConverter(function, function2);
    }

    private static final class FunctionBasedConverter<A, B> extends com.google.common.base.Converter<A, B> implements java.io.Serializable {
        private final com.google.common.base.Function<? super B, ? extends A> backwardFunction;
        private final com.google.common.base.Function<? super A, ? extends B> forwardFunction;

        private FunctionBasedConverter(com.google.common.base.Function<? super A, ? extends B> function, com.google.common.base.Function<? super B, ? extends A> function2) {
            this.forwardFunction = (com.google.common.base.Function) com.google.common.base.Preconditions.checkNotNull(function);
            this.backwardFunction = (com.google.common.base.Function) com.google.common.base.Preconditions.checkNotNull(function2);
        }

        @Override // com.google.common.base.Converter
        protected B doForward(A a) {
            return this.forwardFunction.apply(a);
        }

        @Override // com.google.common.base.Converter
        protected A doBackward(B b) {
            return this.backwardFunction.apply(b);
        }

        @Override // com.google.common.base.Converter, com.google.common.base.Function
        public boolean equals(@javax.annotation.CheckForNull java.lang.Object obj) {
            if (!(obj instanceof com.google.common.base.Converter.FunctionBasedConverter)) {
                return false;
            }
            com.google.common.base.Converter.FunctionBasedConverter functionBasedConverter = (com.google.common.base.Converter.FunctionBasedConverter) obj;
            return this.forwardFunction.equals(functionBasedConverter.forwardFunction) && this.backwardFunction.equals(functionBasedConverter.backwardFunction);
        }

        public int hashCode() {
            return (this.forwardFunction.hashCode() * 31) + this.backwardFunction.hashCode();
        }

        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.forwardFunction);
            java.lang.String strValueOf2 = java.lang.String.valueOf(this.backwardFunction);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 18 + java.lang.String.valueOf(strValueOf2).length()).append("Converter.from(").append(strValueOf).append(", ").append(strValueOf2).append(")").toString();
        }
    }

    public static <T> com.google.common.base.Converter<T, T> identity() {
        return com.google.common.base.Converter.IdentityConverter.INSTANCE;
    }

    private static final class IdentityConverter<T> extends com.google.common.base.Converter<T, T> implements java.io.Serializable {
        static final com.google.common.base.Converter.IdentityConverter<?> INSTANCE = new com.google.common.base.Converter.IdentityConverter<>();
        private static final long serialVersionUID = 0;

        private java.lang.Object readResolve() {
            return INSTANCE;
        }

        @Override // com.google.common.base.Converter
        protected T doBackward(T t) {
            return t;
        }

        @Override // com.google.common.base.Converter
        protected T doForward(T t) {
            return t;
        }

        @Override // com.google.common.base.Converter
        public com.google.common.base.Converter.IdentityConverter<T> reverse() {
            return this;
        }

        public java.lang.String toString() {
            return "Converter.identity()";
        }

        private IdentityConverter() {
        }

        @Override // com.google.common.base.Converter
        <S> com.google.common.base.Converter<T, S> doAndThen(com.google.common.base.Converter<T, S> converter) {
            return (com.google.common.base.Converter) com.google.common.base.Preconditions.checkNotNull(converter, "otherConverter");
        }
    }
}
