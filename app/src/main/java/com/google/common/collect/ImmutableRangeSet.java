package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.collect.ElementTypesAreNonnullByDefault
public final class ImmutableRangeSet<C extends java.lang.Comparable> extends com.google.common.collect.AbstractRangeSet<C> implements java.io.Serializable {

    @javax.annotation.CheckForNull
    @com.google.errorprone.annotations.concurrent.LazyInit
    private transient com.google.common.collect.ImmutableRangeSet<C> complement;
    private final transient com.google.common.collect.ImmutableList<com.google.common.collect.Range<C>> ranges;
    private static final com.google.common.collect.ImmutableRangeSet<java.lang.Comparable<?>> EMPTY = new com.google.common.collect.ImmutableRangeSet<>(com.google.common.collect.ImmutableList.of());
    private static final com.google.common.collect.ImmutableRangeSet<java.lang.Comparable<?>> ALL = new com.google.common.collect.ImmutableRangeSet<>(com.google.common.collect.ImmutableList.of(com.google.common.collect.Range.all()));

    static <C extends java.lang.Comparable> com.google.common.collect.ImmutableRangeSet<C> all() {
        return ALL;
    }

    public static <C extends java.lang.Comparable> com.google.common.collect.ImmutableRangeSet<C> of() {
        return EMPTY;
    }

    @Override // com.google.common.collect.AbstractRangeSet, com.google.common.collect.RangeSet
    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    @Override // com.google.common.collect.AbstractRangeSet, com.google.common.collect.RangeSet
    public /* bridge */ /* synthetic */ boolean contains(java.lang.Comparable comparable) {
        return super.contains(comparable);
    }

    @Override // com.google.common.collect.AbstractRangeSet, com.google.common.collect.RangeSet
    public /* bridge */ /* synthetic */ boolean enclosesAll(com.google.common.collect.RangeSet rangeSet) {
        return super.enclosesAll(rangeSet);
    }

    @Override // com.google.common.collect.AbstractRangeSet, com.google.common.collect.RangeSet
    public /* bridge */ /* synthetic */ boolean enclosesAll(java.lang.Iterable iterable) {
        return super.enclosesAll(iterable);
    }

    @Override // com.google.common.collect.AbstractRangeSet, com.google.common.collect.RangeSet
    public /* bridge */ /* synthetic */ boolean equals(@javax.annotation.CheckForNull java.lang.Object obj) {
        return super.equals(obj);
    }

    public static <C extends java.lang.Comparable> com.google.common.collect.ImmutableRangeSet<C> of(com.google.common.collect.Range<C> range) {
        com.google.common.base.Preconditions.checkNotNull(range);
        if (range.isEmpty()) {
            return of();
        }
        if (range.equals(com.google.common.collect.Range.all())) {
            return all();
        }
        return new com.google.common.collect.ImmutableRangeSet<>(com.google.common.collect.ImmutableList.of(range));
    }

    public static <C extends java.lang.Comparable> com.google.common.collect.ImmutableRangeSet<C> copyOf(com.google.common.collect.RangeSet<C> rangeSet) {
        com.google.common.base.Preconditions.checkNotNull(rangeSet);
        if (rangeSet.isEmpty()) {
            return of();
        }
        if (rangeSet.encloses(com.google.common.collect.Range.all())) {
            return all();
        }
        if (rangeSet instanceof com.google.common.collect.ImmutableRangeSet) {
            com.google.common.collect.ImmutableRangeSet<C> immutableRangeSet = (com.google.common.collect.ImmutableRangeSet) rangeSet;
            if (!immutableRangeSet.isPartialView()) {
                return immutableRangeSet;
            }
        }
        return new com.google.common.collect.ImmutableRangeSet<>(com.google.common.collect.ImmutableList.copyOf((java.util.Collection) rangeSet.asRanges()));
    }

    public static <C extends java.lang.Comparable<?>> com.google.common.collect.ImmutableRangeSet<C> copyOf(java.lang.Iterable<com.google.common.collect.Range<C>> iterable) {
        return new com.google.common.collect.ImmutableRangeSet.Builder().addAll(iterable).build();
    }

    public static <C extends java.lang.Comparable<?>> com.google.common.collect.ImmutableRangeSet<C> unionOf(java.lang.Iterable<com.google.common.collect.Range<C>> iterable) {
        return copyOf(com.google.common.collect.TreeRangeSet.create(iterable));
    }

    ImmutableRangeSet(com.google.common.collect.ImmutableList<com.google.common.collect.Range<C>> immutableList) {
        this.ranges = immutableList;
    }

    private ImmutableRangeSet(com.google.common.collect.ImmutableList<com.google.common.collect.Range<C>> immutableList, com.google.common.collect.ImmutableRangeSet<C> immutableRangeSet) {
        this.ranges = immutableList;
        this.complement = immutableRangeSet;
    }

    @Override // com.google.common.collect.AbstractRangeSet, com.google.common.collect.RangeSet
    public boolean intersects(com.google.common.collect.Range<C> range) {
        int iBinarySearch = com.google.common.collect.SortedLists.binarySearch(this.ranges, com.google.common.collect.Range.lowerBoundFn(), range.lowerBound, com.google.common.collect.Ordering.natural(), com.google.common.collect.SortedLists.KeyPresentBehavior.ANY_PRESENT, com.google.common.collect.SortedLists.KeyAbsentBehavior.NEXT_HIGHER);
        if (iBinarySearch < this.ranges.size() && this.ranges.get(iBinarySearch).isConnected(range) && !this.ranges.get(iBinarySearch).intersection(range).isEmpty()) {
            return true;
        }
        if (iBinarySearch > 0) {
            int i = iBinarySearch - 1;
            if (this.ranges.get(i).isConnected(range) && !this.ranges.get(i).intersection(range).isEmpty()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.common.collect.AbstractRangeSet, com.google.common.collect.RangeSet
    public boolean encloses(com.google.common.collect.Range<C> range) {
        int iBinarySearch = com.google.common.collect.SortedLists.binarySearch(this.ranges, com.google.common.collect.Range.lowerBoundFn(), range.lowerBound, com.google.common.collect.Ordering.natural(), com.google.common.collect.SortedLists.KeyPresentBehavior.ANY_PRESENT, com.google.common.collect.SortedLists.KeyAbsentBehavior.NEXT_LOWER);
        return iBinarySearch != -1 && this.ranges.get(iBinarySearch).encloses(range);
    }

    @Override // com.google.common.collect.AbstractRangeSet, com.google.common.collect.RangeSet
    @javax.annotation.CheckForNull
    public com.google.common.collect.Range<C> rangeContaining(C c) {
        int iBinarySearch = com.google.common.collect.SortedLists.binarySearch(this.ranges, com.google.common.collect.Range.lowerBoundFn(), com.google.common.collect.Cut.belowValue(c), com.google.common.collect.Ordering.natural(), com.google.common.collect.SortedLists.KeyPresentBehavior.ANY_PRESENT, com.google.common.collect.SortedLists.KeyAbsentBehavior.NEXT_LOWER);
        if (iBinarySearch == -1) {
            return null;
        }
        com.google.common.collect.Range<C> range = this.ranges.get(iBinarySearch);
        if (range.contains(c)) {
            return range;
        }
        return null;
    }

    @Override // com.google.common.collect.RangeSet
    public com.google.common.collect.Range<C> span() {
        if (this.ranges.isEmpty()) {
            throw new java.util.NoSuchElementException();
        }
        com.google.common.collect.Cut<C> cut = this.ranges.get(0).lowerBound;
        com.google.common.collect.ImmutableList<com.google.common.collect.Range<C>> immutableList = this.ranges;
        return com.google.common.collect.Range.create(cut, immutableList.get(immutableList.size() - 1).upperBound);
    }

    @Override // com.google.common.collect.AbstractRangeSet, com.google.common.collect.RangeSet
    public boolean isEmpty() {
        return this.ranges.isEmpty();
    }

    @Override // com.google.common.collect.AbstractRangeSet, com.google.common.collect.RangeSet
    @java.lang.Deprecated
    public void add(com.google.common.collect.Range<C> range) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // com.google.common.collect.AbstractRangeSet, com.google.common.collect.RangeSet
    @java.lang.Deprecated
    public void addAll(com.google.common.collect.RangeSet<C> rangeSet) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // com.google.common.collect.AbstractRangeSet, com.google.common.collect.RangeSet
    @java.lang.Deprecated
    public void addAll(java.lang.Iterable<com.google.common.collect.Range<C>> iterable) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // com.google.common.collect.AbstractRangeSet, com.google.common.collect.RangeSet
    @java.lang.Deprecated
    public void remove(com.google.common.collect.Range<C> range) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // com.google.common.collect.AbstractRangeSet, com.google.common.collect.RangeSet
    @java.lang.Deprecated
    public void removeAll(com.google.common.collect.RangeSet<C> rangeSet) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // com.google.common.collect.AbstractRangeSet, com.google.common.collect.RangeSet
    @java.lang.Deprecated
    public void removeAll(java.lang.Iterable<com.google.common.collect.Range<C>> iterable) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // com.google.common.collect.RangeSet
    public com.google.common.collect.ImmutableSet<com.google.common.collect.Range<C>> asRanges() {
        if (this.ranges.isEmpty()) {
            return com.google.common.collect.ImmutableSet.of();
        }
        return new com.google.common.collect.RegularImmutableSortedSet(this.ranges, com.google.common.collect.Range.rangeLexOrdering());
    }

    @Override // com.google.common.collect.RangeSet
    public com.google.common.collect.ImmutableSet<com.google.common.collect.Range<C>> asDescendingSetOfRanges() {
        if (this.ranges.isEmpty()) {
            return com.google.common.collect.ImmutableSet.of();
        }
        return new com.google.common.collect.RegularImmutableSortedSet(this.ranges.reverse(), com.google.common.collect.Range.rangeLexOrdering().reverse());
    }

    private final class ComplementRanges extends com.google.common.collect.ImmutableList<com.google.common.collect.Range<C>> {
        private final boolean positiveBoundedAbove;
        private final boolean positiveBoundedBelow;
        private final int size;

        @Override // com.google.common.collect.ImmutableCollection
        boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.size;
        }

        /* JADX WARN: Multi-variable type inference failed */
        ComplementRanges() {
            boolean zHasLowerBound = ((com.google.common.collect.Range) com.google.common.collect.ImmutableRangeSet.this.ranges.get(0)).hasLowerBound();
            this.positiveBoundedBelow = zHasLowerBound;
            boolean zHasUpperBound = ((com.google.common.collect.Range) com.google.common.collect.Iterables.getLast(com.google.common.collect.ImmutableRangeSet.this.ranges)).hasUpperBound();
            this.positiveBoundedAbove = zHasUpperBound;
            int size = com.google.common.collect.ImmutableRangeSet.this.ranges.size();
            size = zHasLowerBound ? size : size - 1;
            this.size = zHasUpperBound ? size + 1 : size;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.List
        public com.google.common.collect.Range<C> get(int i) {
            com.google.common.collect.Cut<C> cutBelowAll;
            com.google.common.collect.Cut<C> cutAboveAll;
            com.google.common.base.Preconditions.checkElementIndex(i, this.size);
            if (!this.positiveBoundedBelow) {
                cutBelowAll = ((com.google.common.collect.Range) com.google.common.collect.ImmutableRangeSet.this.ranges.get(i)).upperBound;
            } else {
                cutBelowAll = i == 0 ? com.google.common.collect.Cut.belowAll() : ((com.google.common.collect.Range) com.google.common.collect.ImmutableRangeSet.this.ranges.get(i - 1)).upperBound;
            }
            if (!this.positiveBoundedAbove || i != this.size - 1) {
                cutAboveAll = ((com.google.common.collect.Range) com.google.common.collect.ImmutableRangeSet.this.ranges.get(i + (!this.positiveBoundedBelow ? 1 : 0))).lowerBound;
            } else {
                cutAboveAll = com.google.common.collect.Cut.aboveAll();
            }
            return com.google.common.collect.Range.create(cutBelowAll, cutAboveAll);
        }
    }

    @Override // com.google.common.collect.RangeSet
    public com.google.common.collect.ImmutableRangeSet<C> complement() {
        com.google.common.collect.ImmutableRangeSet<C> immutableRangeSet = this.complement;
        if (immutableRangeSet != null) {
            return immutableRangeSet;
        }
        if (this.ranges.isEmpty()) {
            com.google.common.collect.ImmutableRangeSet<C> immutableRangeSetAll = all();
            this.complement = immutableRangeSetAll;
            return immutableRangeSetAll;
        }
        if (this.ranges.size() == 1 && this.ranges.get(0).equals(com.google.common.collect.Range.all())) {
            com.google.common.collect.ImmutableRangeSet<C> immutableRangeSetOf = of();
            this.complement = immutableRangeSetOf;
            return immutableRangeSetOf;
        }
        com.google.common.collect.ImmutableRangeSet<C> immutableRangeSet2 = new com.google.common.collect.ImmutableRangeSet<>(new com.google.common.collect.ImmutableRangeSet.ComplementRanges(), this);
        this.complement = immutableRangeSet2;
        return immutableRangeSet2;
    }

    public com.google.common.collect.ImmutableRangeSet<C> union(com.google.common.collect.RangeSet<C> rangeSet) {
        return unionOf(com.google.common.collect.Iterables.concat(asRanges(), rangeSet.asRanges()));
    }

    public com.google.common.collect.ImmutableRangeSet<C> intersection(com.google.common.collect.RangeSet<C> rangeSet) {
        com.google.common.collect.TreeRangeSet treeRangeSetCreate = com.google.common.collect.TreeRangeSet.create(this);
        treeRangeSetCreate.removeAll(rangeSet.complement());
        return copyOf(treeRangeSetCreate);
    }

    public com.google.common.collect.ImmutableRangeSet<C> difference(com.google.common.collect.RangeSet<C> rangeSet) {
        com.google.common.collect.TreeRangeSet treeRangeSetCreate = com.google.common.collect.TreeRangeSet.create(this);
        treeRangeSetCreate.removeAll(rangeSet);
        return copyOf(treeRangeSetCreate);
    }

    private com.google.common.collect.ImmutableList<com.google.common.collect.Range<C>> intersectRanges(final com.google.common.collect.Range<C> range) {
        int size;
        if (this.ranges.isEmpty() || range.isEmpty()) {
            return com.google.common.collect.ImmutableList.of();
        }
        if (range.encloses(span())) {
            return this.ranges;
        }
        final int iBinarySearch = range.hasLowerBound() ? com.google.common.collect.SortedLists.binarySearch(this.ranges, (com.google.common.base.Function<? super E, com.google.common.collect.Cut<C>>) com.google.common.collect.Range.upperBoundFn(), range.lowerBound, com.google.common.collect.SortedLists.KeyPresentBehavior.FIRST_AFTER, com.google.common.collect.SortedLists.KeyAbsentBehavior.NEXT_HIGHER) : 0;
        if (range.hasUpperBound()) {
            size = com.google.common.collect.SortedLists.binarySearch(this.ranges, (com.google.common.base.Function<? super E, com.google.common.collect.Cut<C>>) com.google.common.collect.Range.lowerBoundFn(), range.upperBound, com.google.common.collect.SortedLists.KeyPresentBehavior.FIRST_PRESENT, com.google.common.collect.SortedLists.KeyAbsentBehavior.NEXT_HIGHER);
        } else {
            size = this.ranges.size();
        }
        final int i = size - iBinarySearch;
        if (i == 0) {
            return com.google.common.collect.ImmutableList.of();
        }
        return (com.google.common.collect.ImmutableList<com.google.common.collect.Range<C>>) new com.google.common.collect.ImmutableList<com.google.common.collect.Range<C>>() { // from class: com.google.common.collect.ImmutableRangeSet.1
            @Override // com.google.common.collect.ImmutableCollection
            boolean isPartialView() {
                return true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return i;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.List
            public com.google.common.collect.Range<C> get(int i2) {
                com.google.common.base.Preconditions.checkElementIndex(i2, i);
                return (i2 == 0 || i2 == i + (-1)) ? ((com.google.common.collect.Range) com.google.common.collect.ImmutableRangeSet.this.ranges.get(i2 + iBinarySearch)).intersection(range) : (com.google.common.collect.Range) com.google.common.collect.ImmutableRangeSet.this.ranges.get(i2 + iBinarySearch);
            }
        };
    }

    @Override // com.google.common.collect.RangeSet
    public com.google.common.collect.ImmutableRangeSet<C> subRangeSet(com.google.common.collect.Range<C> range) {
        if (!isEmpty()) {
            com.google.common.collect.Range<C> rangeSpan = span();
            if (range.encloses(rangeSpan)) {
                return this;
            }
            if (range.isConnected(rangeSpan)) {
                return new com.google.common.collect.ImmutableRangeSet<>(intersectRanges(range));
            }
        }
        return of();
    }

    public com.google.common.collect.ImmutableSortedSet<C> asSet(com.google.common.collect.DiscreteDomain<C> discreteDomain) {
        com.google.common.base.Preconditions.checkNotNull(discreteDomain);
        if (isEmpty()) {
            return com.google.common.collect.ImmutableSortedSet.of();
        }
        com.google.common.collect.Range<C> rangeCanonical = span().canonical(discreteDomain);
        if (!rangeCanonical.hasLowerBound()) {
            throw new java.lang.IllegalArgumentException("Neither the DiscreteDomain nor this range set are bounded below");
        }
        if (!rangeCanonical.hasUpperBound()) {
            try {
                discreteDomain.maxValue();
            } catch (java.util.NoSuchElementException unused) {
                throw new java.lang.IllegalArgumentException("Neither the DiscreteDomain nor this range set are bounded above");
            }
        }
        return new com.google.common.collect.ImmutableRangeSet.AsSet(discreteDomain);
    }

    private final class AsSet extends com.google.common.collect.ImmutableSortedSet<C> {
        private final com.google.common.collect.DiscreteDomain<C> domain;

        @javax.annotation.CheckForNull
        private transient java.lang.Integer size;

        AsSet(com.google.common.collect.DiscreteDomain<C> discreteDomain) {
            super(com.google.common.collect.Ordering.natural());
            this.domain = discreteDomain;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            java.lang.Integer numValueOf = this.size;
            if (numValueOf == null) {
                com.google.common.collect.UnmodifiableIterator it = com.google.common.collect.ImmutableRangeSet.this.ranges.iterator();
                long size = 0;
                while (it.hasNext()) {
                    size += (long) com.google.common.collect.ContiguousSet.create((com.google.common.collect.Range) it.next(), this.domain).size();
                    if (size >= 2147483647L) {
                        break;
                    }
                }
                numValueOf = java.lang.Integer.valueOf(com.google.common.primitives.Ints.saturatedCast(size));
                this.size = numValueOf;
            }
            return numValueOf.intValue();
        }

        @Override // com.google.common.collect.ImmutableSortedSet, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet, com.google.common.collect.SortedIterable
        public com.google.common.collect.UnmodifiableIterator<C> iterator() {
            return new com.google.common.collect.AbstractIterator<C>() { // from class: com.google.common.collect.ImmutableRangeSet.AsSet.1
                java.util.Iterator<C> elemItr = com.google.common.collect.Iterators.emptyIterator();
                final java.util.Iterator<com.google.common.collect.Range<C>> rangeItr;

                {
                    this.rangeItr = com.google.common.collect.ImmutableRangeSet.this.ranges.iterator();
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.common.collect.AbstractIterator
                @javax.annotation.CheckForNull
                public C computeNext() {
                    while (!this.elemItr.hasNext()) {
                        if (this.rangeItr.hasNext()) {
                            this.elemItr = com.google.common.collect.ContiguousSet.create(this.rangeItr.next(), com.google.common.collect.ImmutableRangeSet.AsSet.this.domain).iterator();
                        } else {
                            return (C) endOfData();
                        }
                    }
                    return this.elemItr.next();
                }
            };
        }

        @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
        public com.google.common.collect.UnmodifiableIterator<C> descendingIterator() {
            return new com.google.common.collect.AbstractIterator<C>() { // from class: com.google.common.collect.ImmutableRangeSet.AsSet.2
                java.util.Iterator<C> elemItr = com.google.common.collect.Iterators.emptyIterator();
                final java.util.Iterator<com.google.common.collect.Range<C>> rangeItr;

                {
                    this.rangeItr = com.google.common.collect.ImmutableRangeSet.this.ranges.reverse().iterator();
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.common.collect.AbstractIterator
                @javax.annotation.CheckForNull
                public C computeNext() {
                    while (!this.elemItr.hasNext()) {
                        if (this.rangeItr.hasNext()) {
                            this.elemItr = com.google.common.collect.ContiguousSet.create(this.rangeItr.next(), com.google.common.collect.ImmutableRangeSet.AsSet.this.domain).descendingIterator();
                        } else {
                            return (C) endOfData();
                        }
                    }
                    return this.elemItr.next();
                }
            };
        }

        com.google.common.collect.ImmutableSortedSet<C> subSet(com.google.common.collect.Range<C> range) {
            return com.google.common.collect.ImmutableRangeSet.this.subRangeSet((com.google.common.collect.Range) range).asSet(this.domain);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.ImmutableSortedSet
        public com.google.common.collect.ImmutableSortedSet<C> headSetImpl(C c, boolean z) {
            return subSet(com.google.common.collect.Range.upTo(c, com.google.common.collect.BoundType.forBoolean(z)));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.ImmutableSortedSet
        public com.google.common.collect.ImmutableSortedSet<C> subSetImpl(C c, boolean z, C c2, boolean z2) {
            if (!z && !z2 && com.google.common.collect.Range.compareOrThrow(c, c2) == 0) {
                return com.google.common.collect.ImmutableSortedSet.of();
            }
            return subSet(com.google.common.collect.Range.range(c, com.google.common.collect.BoundType.forBoolean(z), c2, com.google.common.collect.BoundType.forBoolean(z2)));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.ImmutableSortedSet
        public com.google.common.collect.ImmutableSortedSet<C> tailSetImpl(C c, boolean z) {
            return subSet(com.google.common.collect.Range.downTo(c, com.google.common.collect.BoundType.forBoolean(z)));
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@javax.annotation.CheckForNull java.lang.Object obj) {
            if (obj == null) {
                return false;
            }
            try {
                return com.google.common.collect.ImmutableRangeSet.this.contains((java.lang.Comparable) obj);
            } catch (java.lang.ClassCastException unused) {
                return false;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.ImmutableSortedSet
        int indexOf(@javax.annotation.CheckForNull java.lang.Object obj) {
            if (!contains(obj)) {
                return -1;
            }
            java.lang.Comparable comparable = (java.lang.Comparable) java.util.Objects.requireNonNull(obj);
            com.google.common.collect.UnmodifiableIterator it = com.google.common.collect.ImmutableRangeSet.this.ranges.iterator();
            long size = 0;
            while (it.hasNext()) {
                com.google.common.collect.Range range = (com.google.common.collect.Range) it.next();
                if (range.contains(comparable)) {
                    return com.google.common.primitives.Ints.saturatedCast(size + ((long) com.google.common.collect.ContiguousSet.create(range, this.domain).indexOf(comparable)));
                }
                size += (long) com.google.common.collect.ContiguousSet.create(range, this.domain).size();
            }
            throw new java.lang.AssertionError("impossible");
        }

        @Override // com.google.common.collect.ImmutableSortedSet
        com.google.common.collect.ImmutableSortedSet<C> createDescendingSet() {
            return new com.google.common.collect.DescendingImmutableSortedSet(this);
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean isPartialView() {
            return com.google.common.collect.ImmutableRangeSet.this.ranges.isPartialView();
        }

        @Override // java.util.AbstractCollection
        public java.lang.String toString() {
            return com.google.common.collect.ImmutableRangeSet.this.ranges.toString();
        }

        @Override // com.google.common.collect.ImmutableSortedSet, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
        java.lang.Object writeReplace() {
            return new com.google.common.collect.ImmutableRangeSet.AsSetSerializedForm(com.google.common.collect.ImmutableRangeSet.this.ranges, this.domain);
        }
    }

    private static class AsSetSerializedForm<C extends java.lang.Comparable> implements java.io.Serializable {
        private final com.google.common.collect.DiscreteDomain<C> domain;
        private final com.google.common.collect.ImmutableList<com.google.common.collect.Range<C>> ranges;

        AsSetSerializedForm(com.google.common.collect.ImmutableList<com.google.common.collect.Range<C>> immutableList, com.google.common.collect.DiscreteDomain<C> discreteDomain) {
            this.ranges = immutableList;
            this.domain = discreteDomain;
        }

        java.lang.Object readResolve() {
            return new com.google.common.collect.ImmutableRangeSet(this.ranges).asSet(this.domain);
        }
    }

    boolean isPartialView() {
        return this.ranges.isPartialView();
    }

    public static <C extends java.lang.Comparable<?>> com.google.common.collect.ImmutableRangeSet.Builder<C> builder() {
        return new com.google.common.collect.ImmutableRangeSet.Builder<>();
    }

    public static class Builder<C extends java.lang.Comparable<?>> {
        private final java.util.List<com.google.common.collect.Range<C>> ranges = com.google.common.collect.Lists.newArrayList();

        public com.google.common.collect.ImmutableRangeSet.Builder<C> add(com.google.common.collect.Range<C> range) {
            com.google.common.base.Preconditions.checkArgument(!range.isEmpty(), "range must not be empty, but was %s", range);
            this.ranges.add(range);
            return this;
        }

        public com.google.common.collect.ImmutableRangeSet.Builder<C> addAll(com.google.common.collect.RangeSet<C> rangeSet) {
            return addAll(rangeSet.asRanges());
        }

        public com.google.common.collect.ImmutableRangeSet.Builder<C> addAll(java.lang.Iterable<com.google.common.collect.Range<C>> iterable) {
            java.util.Iterator<com.google.common.collect.Range<C>> it = iterable.iterator();
            while (it.hasNext()) {
                add(it.next());
            }
            return this;
        }

        com.google.common.collect.ImmutableRangeSet.Builder<C> combine(com.google.common.collect.ImmutableRangeSet.Builder<C> builder) {
            addAll(builder.ranges);
            return this;
        }

        public com.google.common.collect.ImmutableRangeSet<C> build() {
            com.google.common.collect.ImmutableList.Builder builder = new com.google.common.collect.ImmutableList.Builder(this.ranges.size());
            java.util.Collections.sort(this.ranges, com.google.common.collect.Range.rangeLexOrdering());
            com.google.common.collect.PeekingIterator peekingIterator = com.google.common.collect.Iterators.peekingIterator(this.ranges.iterator());
            while (peekingIterator.hasNext()) {
                com.google.common.collect.Range rangeSpan = (com.google.common.collect.Range) peekingIterator.next();
                while (peekingIterator.hasNext()) {
                    com.google.common.collect.Range<C> range = (com.google.common.collect.Range) peekingIterator.peek();
                    if (!rangeSpan.isConnected(range)) {
                        break;
                    }
                    com.google.common.base.Preconditions.checkArgument(rangeSpan.intersection(range).isEmpty(), "Overlapping ranges not permitted but found %s overlapping %s", rangeSpan, range);
                    rangeSpan = rangeSpan.span((com.google.common.collect.Range) peekingIterator.next());
                }
                builder.add(rangeSpan);
            }
            com.google.common.collect.ImmutableList immutableListBuild = builder.build();
            if (immutableListBuild.isEmpty()) {
                return com.google.common.collect.ImmutableRangeSet.of();
            }
            if (immutableListBuild.size() == 1 && ((com.google.common.collect.Range) com.google.common.collect.Iterables.getOnlyElement(immutableListBuild)).equals(com.google.common.collect.Range.all())) {
                return com.google.common.collect.ImmutableRangeSet.all();
            }
            return new com.google.common.collect.ImmutableRangeSet<>(immutableListBuild);
        }
    }

    private static final class SerializedForm<C extends java.lang.Comparable> implements java.io.Serializable {
        private final com.google.common.collect.ImmutableList<com.google.common.collect.Range<C>> ranges;

        SerializedForm(com.google.common.collect.ImmutableList<com.google.common.collect.Range<C>> immutableList) {
            this.ranges = immutableList;
        }

        java.lang.Object readResolve() {
            if (this.ranges.isEmpty()) {
                return com.google.common.collect.ImmutableRangeSet.of();
            }
            if (this.ranges.equals(com.google.common.collect.ImmutableList.of(com.google.common.collect.Range.all()))) {
                return com.google.common.collect.ImmutableRangeSet.all();
            }
            return new com.google.common.collect.ImmutableRangeSet(this.ranges);
        }
    }

    java.lang.Object writeReplace() {
        return new com.google.common.collect.ImmutableRangeSet.SerializedForm(this.ranges);
    }
}
