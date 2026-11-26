package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.collect.ElementTypesAreNonnullByDefault
public abstract class ImmutableSet<E> extends com.google.common.collect.ImmutableCollection<E> implements java.util.Set<E> {
    private static final int CUTOFF = 751619276;
    private static final double DESIRED_LOAD_FACTOR = 0.7d;
    static final int MAX_TABLE_SIZE = 1073741824;

    @javax.annotation.CheckForNull
    @com.google.errorprone.annotations.concurrent.LazyInit
    private transient com.google.common.collect.ImmutableList<E> asList;

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean shouldTrim(int i, int i2) {
        return i < (i2 >> 1) + (i2 >> 2);
    }

    boolean isHashCodeFast() {
        return false;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet, com.google.common.collect.SortedIterable
    public abstract com.google.common.collect.UnmodifiableIterator<E> iterator();

    public static <E> com.google.common.collect.ImmutableSet<E> of() {
        return com.google.common.collect.RegularImmutableSet.EMPTY;
    }

    public static <E> com.google.common.collect.ImmutableSet<E> of(E e) {
        return new com.google.common.collect.SingletonImmutableSet(e);
    }

    public static <E> com.google.common.collect.ImmutableSet<E> of(E e, E e2) {
        return construct(2, e, e2);
    }

    public static <E> com.google.common.collect.ImmutableSet<E> of(E e, E e2, E e3) {
        return construct(3, e, e2, e3);
    }

    public static <E> com.google.common.collect.ImmutableSet<E> of(E e, E e2, E e3, E e4) {
        return construct(4, e, e2, e3, e4);
    }

    public static <E> com.google.common.collect.ImmutableSet<E> of(E e, E e2, E e3, E e4, E e5) {
        return construct(5, e, e2, e3, e4, e5);
    }

    @java.lang.SafeVarargs
    public static <E> com.google.common.collect.ImmutableSet<E> of(E e, E e2, E e3, E e4, E e5, E e6, E... eArr) {
        com.google.common.base.Preconditions.checkArgument(eArr.length <= 2147483641, "the total number of elements must fit in an int");
        int length = eArr.length + 6;
        java.lang.Object[] objArr = new java.lang.Object[length];
        objArr[0] = e;
        objArr[1] = e2;
        objArr[2] = e3;
        objArr[3] = e4;
        objArr[4] = e5;
        objArr[5] = e6;
        java.lang.System.arraycopy(eArr, 0, objArr, 6, eArr.length);
        return construct(length, objArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> com.google.common.collect.ImmutableSet<E> construct(int i, java.lang.Object... objArr) {
        if (i == 0) {
            return of();
        }
        if (i == 1) {
            return of(java.util.Objects.requireNonNull(objArr[0]));
        }
        int iChooseTableSize = chooseTableSize(i);
        java.lang.Object[] objArr2 = new java.lang.Object[iChooseTableSize];
        int i2 = iChooseTableSize - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            java.lang.Object objCheckElementNotNull = com.google.common.collect.ObjectArrays.checkElementNotNull(objArr[i5], i5);
            int iHashCode = objCheckElementNotNull.hashCode();
            int iSmear = com.google.common.collect.Hashing.smear(iHashCode);
            while (true) {
                int i6 = iSmear & i2;
                java.lang.Object obj = objArr2[i6];
                if (obj == null) {
                    objArr[i4] = objCheckElementNotNull;
                    objArr2[i6] = objCheckElementNotNull;
                    i3 += iHashCode;
                    i4++;
                    break;
                }
                if (obj.equals(objCheckElementNotNull)) {
                    break;
                }
                iSmear++;
            }
        }
        java.util.Arrays.fill(objArr, i4, i, (java.lang.Object) null);
        if (i4 == 1) {
            return new com.google.common.collect.SingletonImmutableSet(java.util.Objects.requireNonNull(objArr[0]));
        }
        if (chooseTableSize(i4) < iChooseTableSize / 2) {
            return construct(i4, objArr);
        }
        if (shouldTrim(i4, objArr.length)) {
            objArr = java.util.Arrays.copyOf(objArr, i4);
        }
        return new com.google.common.collect.RegularImmutableSet(objArr, i3, objArr2, i2, i4);
    }

    static int chooseTableSize(int i) {
        int iMax = java.lang.Math.max(i, 2);
        if (iMax < CUTOFF) {
            int iHighestOneBit = java.lang.Integer.highestOneBit(iMax - 1) << 1;
            while (((double) iHighestOneBit) * DESIRED_LOAD_FACTOR < iMax) {
                iHighestOneBit <<= 1;
            }
            return iHighestOneBit;
        }
        com.google.common.base.Preconditions.checkArgument(iMax < 1073741824, "collection too large");
        return 1073741824;
    }

    public static <E> com.google.common.collect.ImmutableSet<E> copyOf(java.util.Collection<? extends E> collection) {
        if ((collection instanceof com.google.common.collect.ImmutableSet) && !(collection instanceof java.util.SortedSet)) {
            com.google.common.collect.ImmutableSet<E> immutableSet = (com.google.common.collect.ImmutableSet) collection;
            if (!immutableSet.isPartialView()) {
                return immutableSet;
            }
        }
        java.lang.Object[] array = collection.toArray();
        return construct(array.length, array);
    }

    public static <E> com.google.common.collect.ImmutableSet<E> copyOf(java.lang.Iterable<? extends E> iterable) {
        if (iterable instanceof java.util.Collection) {
            return copyOf((java.util.Collection) iterable);
        }
        return copyOf(iterable.iterator());
    }

    public static <E> com.google.common.collect.ImmutableSet<E> copyOf(java.util.Iterator<? extends E> it) {
        if (!it.hasNext()) {
            return of();
        }
        E next = it.next();
        if (!it.hasNext()) {
            return of((java.lang.Object) next);
        }
        return new com.google.common.collect.ImmutableSet.Builder().add((java.lang.Object) next).addAll((java.util.Iterator) it).build();
    }

    public static <E> com.google.common.collect.ImmutableSet<E> copyOf(E[] eArr) {
        int length = eArr.length;
        if (length == 0) {
            return of();
        }
        if (length == 1) {
            return of((java.lang.Object) eArr[0]);
        }
        return construct(eArr.length, (java.lang.Object[]) eArr.clone());
    }

    ImmutableSet() {
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(@javax.annotation.CheckForNull java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof com.google.common.collect.ImmutableSet) && isHashCodeFast() && ((com.google.common.collect.ImmutableSet) obj).isHashCodeFast() && hashCode() != obj.hashCode()) {
            return false;
        }
        return com.google.common.collect.Sets.equalsImpl(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return com.google.common.collect.Sets.hashCodeImpl(this);
    }

    @Override // com.google.common.collect.ImmutableCollection
    public com.google.common.collect.ImmutableList<E> asList() {
        com.google.common.collect.ImmutableList<E> immutableList = this.asList;
        if (immutableList != null) {
            return immutableList;
        }
        com.google.common.collect.ImmutableList<E> immutableListCreateAsList = createAsList();
        this.asList = immutableListCreateAsList;
        return immutableListCreateAsList;
    }

    com.google.common.collect.ImmutableList<E> createAsList() {
        return com.google.common.collect.ImmutableList.asImmutableList(toArray());
    }

    private static class SerializedForm implements java.io.Serializable {
        private static final long serialVersionUID = 0;
        final java.lang.Object[] elements;

        SerializedForm(java.lang.Object[] objArr) {
            this.elements = objArr;
        }

        java.lang.Object readResolve() {
            return com.google.common.collect.ImmutableSet.copyOf(this.elements);
        }
    }

    @Override // com.google.common.collect.ImmutableCollection
    java.lang.Object writeReplace() {
        return new com.google.common.collect.ImmutableSet.SerializedForm(toArray());
    }

    public static <E> com.google.common.collect.ImmutableSet.Builder<E> builder() {
        return new com.google.common.collect.ImmutableSet.Builder<>();
    }

    public static <E> com.google.common.collect.ImmutableSet.Builder<E> builderWithExpectedSize(int i) {
        com.google.common.collect.CollectPreconditions.checkNonnegative(i, "expectedSize");
        return new com.google.common.collect.ImmutableSet.Builder<>(i);
    }

    public static class Builder<E> extends com.google.common.collect.ImmutableCollection.ArrayBasedBuilder<E> {
        private int hashCode;

        @javax.annotation.CheckForNull
        java.lang.Object[] hashTable;

        public Builder() {
            super(4);
        }

        Builder(int i) {
            super(i);
            this.hashTable = new java.lang.Object[com.google.common.collect.ImmutableSet.chooseTableSize(i)];
        }

        @Override // com.google.common.collect.ImmutableCollection.ArrayBasedBuilder, com.google.common.collect.ImmutableCollection.Builder
        public com.google.common.collect.ImmutableSet.Builder<E> add(E e) {
            com.google.common.base.Preconditions.checkNotNull(e);
            if (this.hashTable != null && com.google.common.collect.ImmutableSet.chooseTableSize(this.size) <= this.hashTable.length) {
                addDeduping(e);
                return this;
            }
            this.hashTable = null;
            super.add((java.lang.Object) e);
            return this;
        }

        @Override // com.google.common.collect.ImmutableCollection.ArrayBasedBuilder, com.google.common.collect.ImmutableCollection.Builder
        public com.google.common.collect.ImmutableSet.Builder<E> add(E... eArr) {
            if (this.hashTable != null) {
                for (E e : eArr) {
                    add((java.lang.Object) e);
                }
            } else {
                super.add((java.lang.Object[]) eArr);
            }
            return this;
        }

        private void addDeduping(E e) {
            java.util.Objects.requireNonNull(this.hashTable);
            int length = this.hashTable.length - 1;
            int iHashCode = e.hashCode();
            int iSmear = com.google.common.collect.Hashing.smear(iHashCode);
            while (true) {
                int i = iSmear & length;
                java.lang.Object[] objArr = this.hashTable;
                java.lang.Object obj = objArr[i];
                if (obj == null) {
                    objArr[i] = e;
                    this.hashCode += iHashCode;
                    super.add((java.lang.Object) e);
                    return;
                } else if (obj.equals(e)) {
                    return;
                } else {
                    iSmear = i + 1;
                }
            }
        }

        @Override // com.google.common.collect.ImmutableCollection.ArrayBasedBuilder, com.google.common.collect.ImmutableCollection.Builder
        public com.google.common.collect.ImmutableSet.Builder<E> addAll(java.lang.Iterable<? extends E> iterable) {
            com.google.common.base.Preconditions.checkNotNull(iterable);
            if (this.hashTable != null) {
                java.util.Iterator<? extends E> it = iterable.iterator();
                while (it.hasNext()) {
                    add((java.lang.Object) it.next());
                }
            } else {
                super.addAll((java.lang.Iterable) iterable);
            }
            return this;
        }

        @Override // com.google.common.collect.ImmutableCollection.Builder
        public com.google.common.collect.ImmutableSet.Builder<E> addAll(java.util.Iterator<? extends E> it) {
            com.google.common.base.Preconditions.checkNotNull(it);
            while (it.hasNext()) {
                add((java.lang.Object) it.next());
            }
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        com.google.common.collect.ImmutableSet.Builder<E> combine(com.google.common.collect.ImmutableSet.Builder<E> builder) {
            if (this.hashTable != null) {
                for (int i = 0; i < builder.size; i++) {
                    add(java.util.Objects.requireNonNull(builder.contents[i]));
                }
            } else {
                addAll(builder.contents, builder.size);
            }
            return this;
        }

        @Override // com.google.common.collect.ImmutableCollection.Builder
        public com.google.common.collect.ImmutableSet<E> build() {
            com.google.common.collect.ImmutableSet<E> immutableSetConstruct;
            int i = this.size;
            if (i == 0) {
                return com.google.common.collect.ImmutableSet.of();
            }
            if (i == 1) {
                return com.google.common.collect.ImmutableSet.of(java.util.Objects.requireNonNull(this.contents[0]));
            }
            if (this.hashTable == null || com.google.common.collect.ImmutableSet.chooseTableSize(this.size) != this.hashTable.length) {
                immutableSetConstruct = com.google.common.collect.ImmutableSet.construct(this.size, this.contents);
                this.size = immutableSetConstruct.size();
            } else {
                java.lang.Object[] objArrCopyOf = com.google.common.collect.ImmutableSet.shouldTrim(this.size, this.contents.length) ? java.util.Arrays.copyOf(this.contents, this.size) : this.contents;
                int i2 = this.hashCode;
                java.lang.Object[] objArr = this.hashTable;
                immutableSetConstruct = new com.google.common.collect.RegularImmutableSet<>(objArrCopyOf, i2, objArr, objArr.length - 1, this.size);
            }
            this.forceCopy = true;
            this.hashTable = null;
            return immutableSetConstruct;
        }
    }
}
