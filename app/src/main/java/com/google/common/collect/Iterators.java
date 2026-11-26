package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.collect.ElementTypesAreNonnullByDefault
public final class Iterators {
    private Iterators() {
    }

    static <T> com.google.common.collect.UnmodifiableIterator<T> emptyIterator() {
        return emptyListIterator();
    }

    static <T> com.google.common.collect.UnmodifiableListIterator<T> emptyListIterator() {
        return (com.google.common.collect.UnmodifiableListIterator<T>) com.google.common.collect.Iterators.ArrayItr.EMPTY;
    }

    private enum EmptyModifiableIterator implements java.util.Iterator<java.lang.Object> {
        INSTANCE;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public java.lang.Object next() {
            throw new java.util.NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            com.google.common.collect.CollectPreconditions.checkRemove(false);
        }
    }

    static <T> java.util.Iterator<T> emptyModifiableIterator() {
        return com.google.common.collect.Iterators.EmptyModifiableIterator.INSTANCE;
    }

    public static <T> com.google.common.collect.UnmodifiableIterator<T> unmodifiableIterator(final java.util.Iterator<? extends T> it) {
        com.google.common.base.Preconditions.checkNotNull(it);
        if (it instanceof com.google.common.collect.UnmodifiableIterator) {
            return (com.google.common.collect.UnmodifiableIterator) it;
        }
        return new com.google.common.collect.UnmodifiableIterator<T>() { // from class: com.google.common.collect.Iterators.1
            @Override // java.util.Iterator
            public boolean hasNext() {
                return it.hasNext();
            }

            @Override // java.util.Iterator
            @com.google.common.collect.ParametricNullness
            public T next() {
                return (T) it.next();
            }
        };
    }

    @java.lang.Deprecated
    public static <T> com.google.common.collect.UnmodifiableIterator<T> unmodifiableIterator(com.google.common.collect.UnmodifiableIterator<T> unmodifiableIterator) {
        return (com.google.common.collect.UnmodifiableIterator) com.google.common.base.Preconditions.checkNotNull(unmodifiableIterator);
    }

    public static int size(java.util.Iterator<?> it) {
        long j = 0;
        while (it.hasNext()) {
            it.next();
            j++;
        }
        return com.google.common.primitives.Ints.saturatedCast(j);
    }

    public static boolean contains(java.util.Iterator<?> it, @javax.annotation.CheckForNull java.lang.Object obj) {
        if (obj == null) {
            while (it.hasNext()) {
                if (it.next() == null) {
                    return true;
                }
            }
            return false;
        }
        while (it.hasNext()) {
            if (obj.equals(it.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean removeAll(java.util.Iterator<?> it, java.util.Collection<?> collection) {
        com.google.common.base.Preconditions.checkNotNull(collection);
        boolean z = false;
        while (it.hasNext()) {
            if (collection.contains(it.next())) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    public static <T> boolean removeIf(java.util.Iterator<T> it, com.google.common.base.Predicate<? super T> predicate) {
        com.google.common.base.Preconditions.checkNotNull(predicate);
        boolean z = false;
        while (it.hasNext()) {
            if (predicate.apply(it.next())) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    public static boolean retainAll(java.util.Iterator<?> it, java.util.Collection<?> collection) {
        com.google.common.base.Preconditions.checkNotNull(collection);
        boolean z = false;
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    public static boolean elementsEqual(java.util.Iterator<?> it, java.util.Iterator<?> it2) {
        while (it.hasNext()) {
            if (!it2.hasNext() || !com.google.common.base.Objects.equal(it.next(), it2.next())) {
                return false;
            }
        }
        return !it2.hasNext();
    }

    public static java.lang.String toString(java.util.Iterator<?> it) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder("[");
        boolean z = true;
        while (it.hasNext()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(it.next());
            z = false;
        }
        return sb.append(']').toString();
    }

    @com.google.common.collect.ParametricNullness
    public static <T> T getOnlyElement(java.util.Iterator<T> it) {
        T next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        java.lang.StringBuilder sbAppend = new java.lang.StringBuilder("expected one element but was: <").append(next);
        for (int i = 0; i < 4 && it.hasNext(); i++) {
            sbAppend.append(", ").append(it.next());
        }
        if (it.hasNext()) {
            sbAppend.append(", ...");
        }
        sbAppend.append(kotlin.text.Typography.greater);
        throw new java.lang.IllegalArgumentException(sbAppend.toString());
    }

    @com.google.common.collect.ParametricNullness
    public static <T> T getOnlyElement(java.util.Iterator<? extends T> it, @com.google.common.collect.ParametricNullness T t) {
        return it.hasNext() ? (T) getOnlyElement(it) : t;
    }

    public static <T> T[] toArray(java.util.Iterator<? extends T> it, java.lang.Class<T> cls) {
        return (T[]) com.google.common.collect.Iterables.toArray(com.google.common.collect.Lists.newArrayList(it), cls);
    }

    public static <T> boolean addAll(java.util.Collection<T> collection, java.util.Iterator<? extends T> it) {
        com.google.common.base.Preconditions.checkNotNull(collection);
        com.google.common.base.Preconditions.checkNotNull(it);
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= collection.add(it.next());
        }
        return zAdd;
    }

    public static int frequency(java.util.Iterator<?> it, @javax.annotation.CheckForNull java.lang.Object obj) {
        int i = 0;
        while (contains(it, obj)) {
            i++;
        }
        return i;
    }

    public static <T> java.util.Iterator<T> cycle(final java.lang.Iterable<T> iterable) {
        com.google.common.base.Preconditions.checkNotNull(iterable);
        return new java.util.Iterator<T>() { // from class: com.google.common.collect.Iterators.2
            java.util.Iterator<T> iterator = com.google.common.collect.Iterators.emptyModifiableIterator();

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.iterator.hasNext() || iterable.iterator().hasNext();
            }

            @Override // java.util.Iterator
            @com.google.common.collect.ParametricNullness
            public T next() {
                if (!this.iterator.hasNext()) {
                    java.util.Iterator<T> it = iterable.iterator();
                    this.iterator = it;
                    if (!it.hasNext()) {
                        throw new java.util.NoSuchElementException();
                    }
                }
                return this.iterator.next();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.iterator.remove();
            }
        };
    }

    @java.lang.SafeVarargs
    public static <T> java.util.Iterator<T> cycle(T... tArr) {
        return cycle(com.google.common.collect.Lists.newArrayList(tArr));
    }

    private static <I extends java.util.Iterator<?>> java.util.Iterator<I> consumingForArray(final I... iArr) {
        return new com.google.common.collect.UnmodifiableIterator<I>() { // from class: com.google.common.collect.Iterators.3
            int index = 0;

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.index < iArr.length;
            }

            /* JADX WARN: Incorrect return type in method signature: ()TI; */
            @Override // java.util.Iterator
            public java.util.Iterator next() {
                if (!hasNext()) {
                    throw new java.util.NoSuchElementException();
                }
                java.util.Iterator it = (java.util.Iterator) java.util.Objects.requireNonNull(iArr[this.index]);
                java.util.Iterator[] itArr = iArr;
                int i = this.index;
                itArr[i] = null;
                this.index = i + 1;
                return it;
            }
        };
    }

    public static <T> java.util.Iterator<T> concat(java.util.Iterator<? extends T> it, java.util.Iterator<? extends T> it2) {
        com.google.common.base.Preconditions.checkNotNull(it);
        com.google.common.base.Preconditions.checkNotNull(it2);
        return concat(consumingForArray(it, it2));
    }

    public static <T> java.util.Iterator<T> concat(java.util.Iterator<? extends T> it, java.util.Iterator<? extends T> it2, java.util.Iterator<? extends T> it3) {
        com.google.common.base.Preconditions.checkNotNull(it);
        com.google.common.base.Preconditions.checkNotNull(it2);
        com.google.common.base.Preconditions.checkNotNull(it3);
        return concat(consumingForArray(it, it2, it3));
    }

    public static <T> java.util.Iterator<T> concat(java.util.Iterator<? extends T> it, java.util.Iterator<? extends T> it2, java.util.Iterator<? extends T> it3, java.util.Iterator<? extends T> it4) {
        com.google.common.base.Preconditions.checkNotNull(it);
        com.google.common.base.Preconditions.checkNotNull(it2);
        com.google.common.base.Preconditions.checkNotNull(it3);
        com.google.common.base.Preconditions.checkNotNull(it4);
        return concat(consumingForArray(it, it2, it3, it4));
    }

    public static <T> java.util.Iterator<T> concat(java.util.Iterator<? extends T>... itArr) {
        return concatNoDefensiveCopy((java.util.Iterator[]) java.util.Arrays.copyOf(itArr, itArr.length));
    }

    public static <T> java.util.Iterator<T> concat(java.util.Iterator<? extends java.util.Iterator<? extends T>> it) {
        return new com.google.common.collect.Iterators.ConcatenatedIterator(it);
    }

    static <T> java.util.Iterator<T> concatNoDefensiveCopy(java.util.Iterator<? extends T>... itArr) {
        for (java.util.Iterator it : (java.util.Iterator[]) com.google.common.base.Preconditions.checkNotNull(itArr)) {
            com.google.common.base.Preconditions.checkNotNull(it);
        }
        return concat(consumingForArray(itArr));
    }

    public static <T> com.google.common.collect.UnmodifiableIterator<java.util.List<T>> partition(java.util.Iterator<T> it, int i) {
        return partitionImpl(it, i, false);
    }

    public static <T> com.google.common.collect.UnmodifiableIterator<java.util.List<T>> paddedPartition(java.util.Iterator<T> it, int i) {
        return partitionImpl(it, i, true);
    }

    private static <T> com.google.common.collect.UnmodifiableIterator<java.util.List<T>> partitionImpl(final java.util.Iterator<T> it, final int i, final boolean z) {
        com.google.common.base.Preconditions.checkNotNull(it);
        com.google.common.base.Preconditions.checkArgument(i > 0);
        return new com.google.common.collect.UnmodifiableIterator<java.util.List<T>>() { // from class: com.google.common.collect.Iterators.4
            @Override // java.util.Iterator
            public boolean hasNext() {
                return it.hasNext();
            }

            @Override // java.util.Iterator
            public java.util.List<T> next() {
                if (!hasNext()) {
                    throw new java.util.NoSuchElementException();
                }
                java.lang.Object[] objArr = new java.lang.Object[i];
                int i2 = 0;
                while (i2 < i && it.hasNext()) {
                    objArr[i2] = it.next();
                    i2++;
                }
                for (int i3 = i2; i3 < i; i3++) {
                    objArr[i3] = null;
                }
                java.util.List<T> listUnmodifiableList = java.util.Collections.unmodifiableList(java.util.Arrays.asList(objArr));
                return (z || i2 == i) ? listUnmodifiableList : listUnmodifiableList.subList(0, i2);
            }
        };
    }

    public static <T> com.google.common.collect.UnmodifiableIterator<T> filter(final java.util.Iterator<T> it, final com.google.common.base.Predicate<? super T> predicate) {
        com.google.common.base.Preconditions.checkNotNull(it);
        com.google.common.base.Preconditions.checkNotNull(predicate);
        return new com.google.common.collect.AbstractIterator<T>() { // from class: com.google.common.collect.Iterators.5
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
            @Override // com.google.common.collect.AbstractIterator
            @javax.annotation.CheckForNull
            protected T computeNext() {
                while (it.hasNext()) {
                    T t = (T) it.next();
                    if (predicate.apply(t)) {
                        return t;
                    }
                }
                return endOfData();
            }
        };
    }

    public static <T> com.google.common.collect.UnmodifiableIterator<T> filter(java.util.Iterator<?> it, java.lang.Class<T> cls) {
        return filter(it, com.google.common.base.Predicates.instanceOf(cls));
    }

    public static <T> boolean any(java.util.Iterator<T> it, com.google.common.base.Predicate<? super T> predicate) {
        return indexOf(it, predicate) != -1;
    }

    public static <T> boolean all(java.util.Iterator<T> it, com.google.common.base.Predicate<? super T> predicate) {
        com.google.common.base.Preconditions.checkNotNull(predicate);
        while (it.hasNext()) {
            if (!predicate.apply(it.next())) {
                return false;
            }
        }
        return true;
    }

    @com.google.common.collect.ParametricNullness
    public static <T> T find(java.util.Iterator<T> it, com.google.common.base.Predicate<? super T> predicate) {
        com.google.common.base.Preconditions.checkNotNull(it);
        com.google.common.base.Preconditions.checkNotNull(predicate);
        while (it.hasNext()) {
            T next = it.next();
            if (predicate.apply(next)) {
                return next;
            }
        }
        throw new java.util.NoSuchElementException();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
    @javax.annotation.CheckForNull
    public static <T> T find(java.util.Iterator<? extends T> it, com.google.common.base.Predicate<? super T> predicate, @javax.annotation.CheckForNull T t) {
        com.google.common.base.Preconditions.checkNotNull(it);
        com.google.common.base.Preconditions.checkNotNull(predicate);
        while (it.hasNext()) {
            T next = it.next();
            if (predicate.apply(next)) {
                return next;
            }
        }
        return t;
    }

    public static <T> com.google.common.base.Optional<T> tryFind(java.util.Iterator<T> it, com.google.common.base.Predicate<? super T> predicate) {
        com.google.common.base.Preconditions.checkNotNull(it);
        com.google.common.base.Preconditions.checkNotNull(predicate);
        while (it.hasNext()) {
            T next = it.next();
            if (predicate.apply(next)) {
                return com.google.common.base.Optional.of(next);
            }
        }
        return com.google.common.base.Optional.absent();
    }

    public static <T> int indexOf(java.util.Iterator<T> it, com.google.common.base.Predicate<? super T> predicate) {
        com.google.common.base.Preconditions.checkNotNull(predicate, "predicate");
        int i = 0;
        while (it.hasNext()) {
            if (predicate.apply(it.next())) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static <F, T> java.util.Iterator<T> transform(java.util.Iterator<F> it, final com.google.common.base.Function<? super F, ? extends T> function) {
        com.google.common.base.Preconditions.checkNotNull(function);
        return new com.google.common.collect.TransformedIterator<F, T>(it) { // from class: com.google.common.collect.Iterators.6
            @Override // com.google.common.collect.TransformedIterator
            @com.google.common.collect.ParametricNullness
            T transform(@com.google.common.collect.ParametricNullness F f) {
                return (T) function.apply(f);
            }
        };
    }

    @com.google.common.collect.ParametricNullness
    public static <T> T get(java.util.Iterator<T> it, int i) {
        checkNonnegative(i);
        int iAdvance = advance(it, i);
        if (!it.hasNext()) {
            throw new java.lang.IndexOutOfBoundsException(new java.lang.StringBuilder(91).append("position (").append(i).append(") must be less than the number of elements that remained (").append(iAdvance).append(")").toString());
        }
        return it.next();
    }

    @com.google.common.collect.ParametricNullness
    public static <T> T get(java.util.Iterator<? extends T> it, int i, @com.google.common.collect.ParametricNullness T t) {
        checkNonnegative(i);
        advance(it, i);
        return (T) getNext(it, t);
    }

    static void checkNonnegative(int i) {
        if (i < 0) {
            throw new java.lang.IndexOutOfBoundsException(new java.lang.StringBuilder(43).append("position (").append(i).append(") must not be negative").toString());
        }
    }

    @com.google.common.collect.ParametricNullness
    public static <T> T getNext(java.util.Iterator<? extends T> it, @com.google.common.collect.ParametricNullness T t) {
        return it.hasNext() ? it.next() : t;
    }

    @com.google.common.collect.ParametricNullness
    public static <T> T getLast(java.util.Iterator<T> it) {
        T next;
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    @com.google.common.collect.ParametricNullness
    public static <T> T getLast(java.util.Iterator<? extends T> it, @com.google.common.collect.ParametricNullness T t) {
        return it.hasNext() ? (T) getLast(it) : t;
    }

    public static int advance(java.util.Iterator<?> it, int i) {
        com.google.common.base.Preconditions.checkNotNull(it);
        int i2 = 0;
        com.google.common.base.Preconditions.checkArgument(i >= 0, "numberToAdvance must be nonnegative");
        while (i2 < i && it.hasNext()) {
            it.next();
            i2++;
        }
        return i2;
    }

    public static <T> java.util.Iterator<T> limit(final java.util.Iterator<T> it, final int i) {
        com.google.common.base.Preconditions.checkNotNull(it);
        com.google.common.base.Preconditions.checkArgument(i >= 0, "limit is negative");
        return new java.util.Iterator<T>() { // from class: com.google.common.collect.Iterators.7
            private int count;

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.count < i && it.hasNext();
            }

            @Override // java.util.Iterator
            @com.google.common.collect.ParametricNullness
            public T next() {
                if (!hasNext()) {
                    throw new java.util.NoSuchElementException();
                }
                this.count++;
                return (T) it.next();
            }

            @Override // java.util.Iterator
            public void remove() {
                it.remove();
            }
        };
    }

    public static <T> java.util.Iterator<T> consumingIterator(final java.util.Iterator<T> it) {
        com.google.common.base.Preconditions.checkNotNull(it);
        return new com.google.common.collect.UnmodifiableIterator<T>() { // from class: com.google.common.collect.Iterators.8
            public java.lang.String toString() {
                return "Iterators.consumingIterator(...)";
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return it.hasNext();
            }

            @Override // java.util.Iterator
            @com.google.common.collect.ParametricNullness
            public T next() {
                T t = (T) it.next();
                it.remove();
                return t;
            }
        };
    }

    @javax.annotation.CheckForNull
    static <T> T pollNext(java.util.Iterator<T> it) {
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        it.remove();
        return next;
    }

    static void clear(java.util.Iterator<?> it) {
        com.google.common.base.Preconditions.checkNotNull(it);
        while (it.hasNext()) {
            it.next();
            it.remove();
        }
    }

    @java.lang.SafeVarargs
    public static <T> com.google.common.collect.UnmodifiableIterator<T> forArray(T... tArr) {
        return forArray(tArr, 0, tArr.length, 0);
    }

    static <T> com.google.common.collect.UnmodifiableListIterator<T> forArray(T[] tArr, int i, int i2, int i3) {
        com.google.common.base.Preconditions.checkArgument(i2 >= 0);
        com.google.common.base.Preconditions.checkPositionIndexes(i, i + i2, tArr.length);
        com.google.common.base.Preconditions.checkPositionIndex(i3, i2);
        if (i2 == 0) {
            return emptyListIterator();
        }
        return new com.google.common.collect.Iterators.ArrayItr(tArr, i, i2, i3);
    }

    private static final class ArrayItr<T> extends com.google.common.collect.AbstractIndexedListIterator<T> {
        static final com.google.common.collect.UnmodifiableListIterator<java.lang.Object> EMPTY = new com.google.common.collect.Iterators.ArrayItr(new java.lang.Object[0], 0, 0, 0);
        private final T[] array;
        private final int offset;

        ArrayItr(T[] tArr, int i, int i2, int i3) {
            super(i2, i3);
            this.array = tArr;
            this.offset = i;
        }

        @Override // com.google.common.collect.AbstractIndexedListIterator
        @com.google.common.collect.ParametricNullness
        protected T get(int i) {
            return this.array[this.offset + i];
        }
    }

    public static <T> com.google.common.collect.UnmodifiableIterator<T> singletonIterator(@com.google.common.collect.ParametricNullness final T t) {
        return new com.google.common.collect.UnmodifiableIterator<T>() { // from class: com.google.common.collect.Iterators.9
            boolean done;

            @Override // java.util.Iterator
            public boolean hasNext() {
                return !this.done;
            }

            @Override // java.util.Iterator
            @com.google.common.collect.ParametricNullness
            public T next() {
                if (this.done) {
                    throw new java.util.NoSuchElementException();
                }
                this.done = true;
                return (T) t;
            }
        };
    }

    public static <T> com.google.common.collect.UnmodifiableIterator<T> forEnumeration(final java.util.Enumeration<T> enumeration) {
        com.google.common.base.Preconditions.checkNotNull(enumeration);
        return new com.google.common.collect.UnmodifiableIterator<T>() { // from class: com.google.common.collect.Iterators.10
            @Override // java.util.Iterator
            public boolean hasNext() {
                return enumeration.hasMoreElements();
            }

            @Override // java.util.Iterator
            @com.google.common.collect.ParametricNullness
            public T next() {
                return (T) enumeration.nextElement();
            }
        };
    }

    public static <T> java.util.Enumeration<T> asEnumeration(final java.util.Iterator<T> it) {
        com.google.common.base.Preconditions.checkNotNull(it);
        return new java.util.Enumeration<T>() { // from class: com.google.common.collect.Iterators.11
            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                return it.hasNext();
            }

            @Override // java.util.Enumeration
            @com.google.common.collect.ParametricNullness
            public T nextElement() {
                return (T) it.next();
            }
        };
    }

    private static class PeekingImpl<E> implements com.google.common.collect.PeekingIterator<E> {
        private boolean hasPeeked;
        private final java.util.Iterator<? extends E> iterator;

        @javax.annotation.CheckForNull
        private E peekedElement;

        public PeekingImpl(java.util.Iterator<? extends E> it) {
            this.iterator = (java.util.Iterator) com.google.common.base.Preconditions.checkNotNull(it);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.hasPeeked || this.iterator.hasNext();
        }

        @Override // com.google.common.collect.PeekingIterator, java.util.Iterator
        @com.google.common.collect.ParametricNullness
        public E next() {
            if (!this.hasPeeked) {
                return this.iterator.next();
            }
            E e = (E) com.google.common.collect.NullnessCasts.uncheckedCastNullableTToT(this.peekedElement);
            this.hasPeeked = false;
            this.peekedElement = null;
            return e;
        }

        @Override // com.google.common.collect.PeekingIterator, java.util.Iterator
        public void remove() {
            com.google.common.base.Preconditions.checkState(!this.hasPeeked, "Can't remove after you've peeked at next");
            this.iterator.remove();
        }

        @Override // com.google.common.collect.PeekingIterator
        @com.google.common.collect.ParametricNullness
        public E peek() {
            if (!this.hasPeeked) {
                this.peekedElement = this.iterator.next();
                this.hasPeeked = true;
            }
            return (E) com.google.common.collect.NullnessCasts.uncheckedCastNullableTToT(this.peekedElement);
        }
    }

    public static <T> com.google.common.collect.PeekingIterator<T> peekingIterator(java.util.Iterator<? extends T> it) {
        if (it instanceof com.google.common.collect.Iterators.PeekingImpl) {
            return (com.google.common.collect.Iterators.PeekingImpl) it;
        }
        return new com.google.common.collect.Iterators.PeekingImpl(it);
    }

    @java.lang.Deprecated
    public static <T> com.google.common.collect.PeekingIterator<T> peekingIterator(com.google.common.collect.PeekingIterator<T> peekingIterator) {
        return (com.google.common.collect.PeekingIterator) com.google.common.base.Preconditions.checkNotNull(peekingIterator);
    }

    public static <T> com.google.common.collect.UnmodifiableIterator<T> mergeSorted(java.lang.Iterable<? extends java.util.Iterator<? extends T>> iterable, java.util.Comparator<? super T> comparator) {
        com.google.common.base.Preconditions.checkNotNull(iterable, "iterators");
        com.google.common.base.Preconditions.checkNotNull(comparator, "comparator");
        return new com.google.common.collect.Iterators.MergingIterator(iterable, comparator);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class MergingIterator<T> extends com.google.common.collect.UnmodifiableIterator<T> {
        final java.util.Queue<com.google.common.collect.PeekingIterator<T>> queue;

        public MergingIterator(java.lang.Iterable<? extends java.util.Iterator<? extends T>> iterable, final java.util.Comparator<? super T> comparator) {
            this.queue = new java.util.PriorityQueue(2, new java.util.Comparator() { // from class: com.google.common.collect.Iterators$MergingIterator$$ExternalSyntheticLambda0
                @Override // java.util.Comparator
                public final int compare(java.lang.Object obj, java.lang.Object obj2) {
                    return comparator.compare(((com.google.common.collect.PeekingIterator) obj).peek(), ((com.google.common.collect.PeekingIterator) obj2).peek());
                }
            });
            for (java.util.Iterator<? extends T> it : iterable) {
                if (it.hasNext()) {
                    this.queue.add(com.google.common.collect.Iterators.peekingIterator(it));
                }
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.queue.isEmpty();
        }

        @Override // java.util.Iterator
        @com.google.common.collect.ParametricNullness
        public T next() {
            com.google.common.collect.PeekingIterator<T> peekingIteratorRemove = this.queue.remove();
            T next = peekingIteratorRemove.next();
            if (peekingIteratorRemove.hasNext()) {
                this.queue.add(peekingIteratorRemove);
            }
            return next;
        }
    }

    private static class ConcatenatedIterator<T> implements java.util.Iterator<T> {
        private java.util.Iterator<? extends T> iterator = com.google.common.collect.Iterators.emptyIterator();

        @javax.annotation.CheckForNull
        private java.util.Deque<java.util.Iterator<? extends java.util.Iterator<? extends T>>> metaIterators;

        @javax.annotation.CheckForNull
        private java.util.Iterator<? extends T> toRemove;

        @javax.annotation.CheckForNull
        private java.util.Iterator<? extends java.util.Iterator<? extends T>> topMetaIterator;

        ConcatenatedIterator(java.util.Iterator<? extends java.util.Iterator<? extends T>> it) {
            this.topMetaIterator = (java.util.Iterator) com.google.common.base.Preconditions.checkNotNull(it);
        }

        @javax.annotation.CheckForNull
        private java.util.Iterator<? extends java.util.Iterator<? extends T>> getTopMetaIterator() {
            while (true) {
                java.util.Iterator<? extends java.util.Iterator<? extends T>> it = this.topMetaIterator;
                if (it != null && it.hasNext()) {
                    return this.topMetaIterator;
                }
                java.util.Deque<java.util.Iterator<? extends java.util.Iterator<? extends T>>> deque = this.metaIterators;
                if (deque == null || deque.isEmpty()) {
                    return null;
                }
                this.topMetaIterator = this.metaIterators.removeFirst();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            while (!((java.util.Iterator) com.google.common.base.Preconditions.checkNotNull(this.iterator)).hasNext()) {
                java.util.Iterator<? extends java.util.Iterator<? extends T>> topMetaIterator = getTopMetaIterator();
                this.topMetaIterator = topMetaIterator;
                if (topMetaIterator == null) {
                    return false;
                }
                java.util.Iterator<? extends T> next = topMetaIterator.next();
                this.iterator = next;
                if (next instanceof com.google.common.collect.Iterators.ConcatenatedIterator) {
                    com.google.common.collect.Iterators.ConcatenatedIterator concatenatedIterator = (com.google.common.collect.Iterators.ConcatenatedIterator) next;
                    this.iterator = concatenatedIterator.iterator;
                    if (this.metaIterators == null) {
                        this.metaIterators = new java.util.ArrayDeque();
                    }
                    this.metaIterators.addFirst(this.topMetaIterator);
                    if (concatenatedIterator.metaIterators != null) {
                        while (!concatenatedIterator.metaIterators.isEmpty()) {
                            this.metaIterators.addFirst(concatenatedIterator.metaIterators.removeLast());
                        }
                    }
                    this.topMetaIterator = concatenatedIterator.topMetaIterator;
                }
            }
            return true;
        }

        @Override // java.util.Iterator
        @com.google.common.collect.ParametricNullness
        public T next() {
            if (hasNext()) {
                java.util.Iterator<? extends T> it = this.iterator;
                this.toRemove = it;
                return it.next();
            }
            throw new java.util.NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            java.util.Iterator<? extends T> it = this.toRemove;
            if (it == null) {
                throw new java.lang.IllegalStateException("no calls to next() since the last call to remove()");
            }
            it.remove();
            this.toRemove = null;
        }
    }

    static <T> java.util.ListIterator<T> cast(java.util.Iterator<T> it) {
        return (java.util.ListIterator) it;
    }
}
