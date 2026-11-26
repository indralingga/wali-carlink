package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.collect.ElementTypesAreNonnullByDefault
public class TreeRangeSet<C extends java.lang.Comparable<?>> extends com.google.common.collect.AbstractRangeSet<C> implements java.io.Serializable {

    @javax.annotation.CheckForNull
    private transient java.util.Set<com.google.common.collect.Range<C>> asDescendingSetOfRanges;

    @javax.annotation.CheckForNull
    private transient java.util.Set<com.google.common.collect.Range<C>> asRanges;

    @javax.annotation.CheckForNull
    private transient com.google.common.collect.RangeSet<C> complement;
    final java.util.NavigableMap<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>> rangesByLowerBound;

    @Override // com.google.common.collect.AbstractRangeSet, com.google.common.collect.RangeSet
    public /* bridge */ /* synthetic */ void addAll(com.google.common.collect.RangeSet rangeSet) {
        super.addAll(rangeSet);
    }

    @Override // com.google.common.collect.AbstractRangeSet, com.google.common.collect.RangeSet
    public /* bridge */ /* synthetic */ void addAll(java.lang.Iterable iterable) {
        super.addAll(iterable);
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

    @Override // com.google.common.collect.AbstractRangeSet, com.google.common.collect.RangeSet
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // com.google.common.collect.AbstractRangeSet, com.google.common.collect.RangeSet
    public /* bridge */ /* synthetic */ void removeAll(com.google.common.collect.RangeSet rangeSet) {
        super.removeAll(rangeSet);
    }

    @Override // com.google.common.collect.AbstractRangeSet, com.google.common.collect.RangeSet
    public /* bridge */ /* synthetic */ void removeAll(java.lang.Iterable iterable) {
        super.removeAll(iterable);
    }

    public static <C extends java.lang.Comparable<?>> com.google.common.collect.TreeRangeSet<C> create() {
        return new com.google.common.collect.TreeRangeSet<>(new java.util.TreeMap());
    }

    public static <C extends java.lang.Comparable<?>> com.google.common.collect.TreeRangeSet<C> create(com.google.common.collect.RangeSet<C> rangeSet) {
        com.google.common.collect.TreeRangeSet<C> treeRangeSetCreate = create();
        treeRangeSetCreate.addAll(rangeSet);
        return treeRangeSetCreate;
    }

    public static <C extends java.lang.Comparable<?>> com.google.common.collect.TreeRangeSet<C> create(java.lang.Iterable<com.google.common.collect.Range<C>> iterable) {
        com.google.common.collect.TreeRangeSet<C> treeRangeSetCreate = create();
        treeRangeSetCreate.addAll(iterable);
        return treeRangeSetCreate;
    }

    private TreeRangeSet(java.util.NavigableMap<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>> navigableMap) {
        this.rangesByLowerBound = navigableMap;
    }

    @Override // com.google.common.collect.RangeSet
    public java.util.Set<com.google.common.collect.Range<C>> asRanges() {
        java.util.Set<com.google.common.collect.Range<C>> set = this.asRanges;
        if (set != null) {
            return set;
        }
        com.google.common.collect.TreeRangeSet.AsRanges asRanges = new com.google.common.collect.TreeRangeSet.AsRanges(this, this.rangesByLowerBound.values());
        this.asRanges = asRanges;
        return asRanges;
    }

    @Override // com.google.common.collect.RangeSet
    public java.util.Set<com.google.common.collect.Range<C>> asDescendingSetOfRanges() {
        java.util.Set<com.google.common.collect.Range<C>> set = this.asDescendingSetOfRanges;
        if (set != null) {
            return set;
        }
        com.google.common.collect.TreeRangeSet.AsRanges asRanges = new com.google.common.collect.TreeRangeSet.AsRanges(this, this.rangesByLowerBound.descendingMap().values());
        this.asDescendingSetOfRanges = asRanges;
        return asRanges;
    }

    final class AsRanges extends com.google.common.collect.ForwardingCollection<com.google.common.collect.Range<C>> implements java.util.Set<com.google.common.collect.Range<C>> {
        final java.util.Collection<com.google.common.collect.Range<C>> delegate;

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        public java.util.Collection<com.google.common.collect.Range<C>> delegate() {
            return this.delegate;
        }

        AsRanges(com.google.common.collect.TreeRangeSet treeRangeSet, java.util.Collection<com.google.common.collect.Range<C>> collection) {
            this.delegate = collection;
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return com.google.common.collect.Sets.hashCodeImpl(this);
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(@javax.annotation.CheckForNull java.lang.Object obj) {
            return com.google.common.collect.Sets.equalsImpl(this, obj);
        }
    }

    @Override // com.google.common.collect.AbstractRangeSet, com.google.common.collect.RangeSet
    @javax.annotation.CheckForNull
    public com.google.common.collect.Range<C> rangeContaining(C c) {
        com.google.common.base.Preconditions.checkNotNull(c);
        java.util.Map.Entry<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>> entryFloorEntry = this.rangesByLowerBound.floorEntry(com.google.common.collect.Cut.belowValue(c));
        if (entryFloorEntry == null || !entryFloorEntry.getValue().contains(c)) {
            return null;
        }
        return entryFloorEntry.getValue();
    }

    @Override // com.google.common.collect.AbstractRangeSet, com.google.common.collect.RangeSet
    public boolean intersects(com.google.common.collect.Range<C> range) {
        com.google.common.base.Preconditions.checkNotNull(range);
        java.util.Map.Entry<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>> entryCeilingEntry = this.rangesByLowerBound.ceilingEntry(range.lowerBound);
        if (entryCeilingEntry != null && entryCeilingEntry.getValue().isConnected(range) && !entryCeilingEntry.getValue().intersection(range).isEmpty()) {
            return true;
        }
        java.util.Map.Entry<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>> entryLowerEntry = this.rangesByLowerBound.lowerEntry(range.lowerBound);
        return (entryLowerEntry == null || !entryLowerEntry.getValue().isConnected(range) || entryLowerEntry.getValue().intersection(range).isEmpty()) ? false : true;
    }

    @Override // com.google.common.collect.AbstractRangeSet, com.google.common.collect.RangeSet
    public boolean encloses(com.google.common.collect.Range<C> range) {
        com.google.common.base.Preconditions.checkNotNull(range);
        java.util.Map.Entry<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>> entryFloorEntry = this.rangesByLowerBound.floorEntry(range.lowerBound);
        return entryFloorEntry != null && entryFloorEntry.getValue().encloses(range);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @javax.annotation.CheckForNull
    public com.google.common.collect.Range<C> rangeEnclosing(com.google.common.collect.Range<C> range) {
        com.google.common.base.Preconditions.checkNotNull(range);
        java.util.Map.Entry<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>> entryFloorEntry = this.rangesByLowerBound.floorEntry(range.lowerBound);
        if (entryFloorEntry == null || !entryFloorEntry.getValue().encloses(range)) {
            return null;
        }
        return entryFloorEntry.getValue();
    }

    @Override // com.google.common.collect.RangeSet
    public com.google.common.collect.Range<C> span() {
        java.util.Map.Entry<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>> entryFirstEntry = this.rangesByLowerBound.firstEntry();
        java.util.Map.Entry<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>> entryLastEntry = this.rangesByLowerBound.lastEntry();
        if (entryFirstEntry == null || entryLastEntry == null) {
            throw new java.util.NoSuchElementException();
        }
        return com.google.common.collect.Range.create(entryFirstEntry.getValue().lowerBound, entryLastEntry.getValue().upperBound);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.google.common.collect.AbstractRangeSet, com.google.common.collect.RangeSet
    public void add(com.google.common.collect.Range<C> range) {
        com.google.common.base.Preconditions.checkNotNull(range);
        if (range.isEmpty()) {
            return;
        }
        com.google.common.collect.Cut<C> cut = range.lowerBound;
        com.google.common.collect.Cut<C> cut2 = range.upperBound;
        java.util.Map.Entry<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>> entryLowerEntry = this.rangesByLowerBound.lowerEntry(cut);
        if (entryLowerEntry != null) {
            com.google.common.collect.Range<C> value = entryLowerEntry.getValue();
            if (value.upperBound.compareTo((com.google.common.collect.Cut) cut) >= 0) {
                if (value.upperBound.compareTo((com.google.common.collect.Cut) cut2) >= 0) {
                    cut2 = value.upperBound;
                }
                cut = value.lowerBound;
            }
        }
        java.util.Map.Entry<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>> entryFloorEntry = this.rangesByLowerBound.floorEntry(cut2);
        if (entryFloorEntry != null) {
            com.google.common.collect.Range<C> value2 = entryFloorEntry.getValue();
            if (value2.upperBound.compareTo((com.google.common.collect.Cut) cut2) >= 0) {
                cut2 = value2.upperBound;
            }
        }
        this.rangesByLowerBound.subMap(cut, cut2).clear();
        replaceRangeWithSameLowerBound(com.google.common.collect.Range.create(cut, cut2));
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
    @Override // com.google.common.collect.AbstractRangeSet, com.google.common.collect.RangeSet
    public void remove(com.google.common.collect.Range<C> range) {
        com.google.common.base.Preconditions.checkNotNull(range);
        if (range.isEmpty()) {
            return;
        }
        java.util.Map.Entry<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>> entryLowerEntry = this.rangesByLowerBound.lowerEntry(range.lowerBound);
        if (entryLowerEntry != null) {
            com.google.common.collect.Range<C> value = entryLowerEntry.getValue();
            if (value.upperBound.compareTo((com.google.common.collect.Cut) range.lowerBound) >= 0) {
                if (range.hasUpperBound() && value.upperBound.compareTo((com.google.common.collect.Cut) range.upperBound) >= 0) {
                    replaceRangeWithSameLowerBound(com.google.common.collect.Range.create(range.upperBound, value.upperBound));
                }
                replaceRangeWithSameLowerBound(com.google.common.collect.Range.create(value.lowerBound, range.lowerBound));
            }
        }
        java.util.Map.Entry<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>> entryFloorEntry = this.rangesByLowerBound.floorEntry(range.upperBound);
        if (entryFloorEntry != null) {
            com.google.common.collect.Range<C> value2 = entryFloorEntry.getValue();
            if (range.hasUpperBound() && value2.upperBound.compareTo((com.google.common.collect.Cut) range.upperBound) >= 0) {
                replaceRangeWithSameLowerBound(com.google.common.collect.Range.create(range.upperBound, value2.upperBound));
            }
        }
        this.rangesByLowerBound.subMap(range.lowerBound, range.upperBound).clear();
    }

    private void replaceRangeWithSameLowerBound(com.google.common.collect.Range<C> range) {
        if (range.isEmpty()) {
            this.rangesByLowerBound.remove(range.lowerBound);
        } else {
            this.rangesByLowerBound.put(range.lowerBound, range);
        }
    }

    @Override // com.google.common.collect.RangeSet
    public com.google.common.collect.RangeSet<C> complement() {
        com.google.common.collect.RangeSet<C> rangeSet = this.complement;
        if (rangeSet != null) {
            return rangeSet;
        }
        com.google.common.collect.TreeRangeSet.Complement complement = new com.google.common.collect.TreeRangeSet.Complement();
        this.complement = complement;
        return complement;
    }

    static final class RangesByUpperBound<C extends java.lang.Comparable<?>> extends com.google.common.collect.AbstractNavigableMap<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>> {
        private final java.util.NavigableMap<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>> rangesByLowerBound;
        private final com.google.common.collect.Range<com.google.common.collect.Cut<C>> upperBoundWindow;

        RangesByUpperBound(java.util.NavigableMap<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>> navigableMap) {
            this.rangesByLowerBound = navigableMap;
            this.upperBoundWindow = com.google.common.collect.Range.all();
        }

        private RangesByUpperBound(java.util.NavigableMap<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>> navigableMap, com.google.common.collect.Range<com.google.common.collect.Cut<C>> range) {
            this.rangesByLowerBound = navigableMap;
            this.upperBoundWindow = range;
        }

        private java.util.NavigableMap<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>> subMap(com.google.common.collect.Range<com.google.common.collect.Cut<C>> range) {
            if (range.isConnected(this.upperBoundWindow)) {
                return new com.google.common.collect.TreeRangeSet.RangesByUpperBound(this.rangesByLowerBound, range.intersection(this.upperBoundWindow));
            }
            return com.google.common.collect.ImmutableSortedMap.of();
        }

        @Override // java.util.NavigableMap
        public java.util.NavigableMap<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>> subMap(com.google.common.collect.Cut<C> cut, boolean z, com.google.common.collect.Cut<C> cut2, boolean z2) {
            return subMap(com.google.common.collect.Range.range(cut, com.google.common.collect.BoundType.forBoolean(z), cut2, com.google.common.collect.BoundType.forBoolean(z2)));
        }

        @Override // java.util.NavigableMap
        public java.util.NavigableMap<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>> headMap(com.google.common.collect.Cut<C> cut, boolean z) {
            return subMap(com.google.common.collect.Range.upTo(cut, com.google.common.collect.BoundType.forBoolean(z)));
        }

        @Override // java.util.NavigableMap
        public java.util.NavigableMap<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>> tailMap(com.google.common.collect.Cut<C> cut, boolean z) {
            return subMap(com.google.common.collect.Range.downTo(cut, com.google.common.collect.BoundType.forBoolean(z)));
        }

        @Override // java.util.SortedMap
        public java.util.Comparator<? super com.google.common.collect.Cut<C>> comparator() {
            return com.google.common.collect.Ordering.natural();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@javax.annotation.CheckForNull java.lang.Object obj) {
            return get(obj) != null;
        }

        @Override // com.google.common.collect.AbstractNavigableMap, java.util.AbstractMap, java.util.Map
        @javax.annotation.CheckForNull
        public com.google.common.collect.Range<C> get(@javax.annotation.CheckForNull java.lang.Object obj) {
            java.util.Map.Entry<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>> entryLowerEntry;
            if (obj instanceof com.google.common.collect.Cut) {
                try {
                    com.google.common.collect.Cut<C> cut = (com.google.common.collect.Cut) obj;
                    if (this.upperBoundWindow.contains(cut) && (entryLowerEntry = this.rangesByLowerBound.lowerEntry(cut)) != null && entryLowerEntry.getValue().upperBound.equals(cut)) {
                        return entryLowerEntry.getValue();
                    }
                } catch (java.lang.ClassCastException unused) {
                }
            }
            return null;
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
        @Override // com.google.common.collect.Maps.IteratorBasedAbstractMap
        java.util.Iterator<java.util.Map.Entry<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>>> entryIterator() {
            java.util.Map.Entry<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>> entryLowerEntry;
            final java.util.Iterator<com.google.common.collect.Range<C>> it;
            if (!this.upperBoundWindow.hasLowerBound() || (entryLowerEntry = this.rangesByLowerBound.lowerEntry((com.google.common.collect.Cut) this.upperBoundWindow.lowerEndpoint())) == null) {
                it = this.rangesByLowerBound.values().iterator();
            } else if (this.upperBoundWindow.lowerBound.isLessThan(entryLowerEntry.getValue().upperBound)) {
                it = this.rangesByLowerBound.tailMap(entryLowerEntry.getKey(), true).values().iterator();
            } else {
                it = this.rangesByLowerBound.tailMap((com.google.common.collect.Cut) this.upperBoundWindow.lowerEndpoint(), true).values().iterator();
            }
            return new com.google.common.collect.AbstractIterator<java.util.Map.Entry<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>>>() { // from class: com.google.common.collect.TreeRangeSet.RangesByUpperBound.1
                /* JADX INFO: Access modifiers changed from: protected */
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
                public java.util.Map.Entry<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>> computeNext() {
                    if (!it.hasNext()) {
                        return (java.util.Map.Entry) endOfData();
                    }
                    com.google.common.collect.Range range = (com.google.common.collect.Range) it.next();
                    if (com.google.common.collect.TreeRangeSet.RangesByUpperBound.this.upperBoundWindow.upperBound.isLessThan(range.upperBound)) {
                        return (java.util.Map.Entry) endOfData();
                    }
                    return com.google.common.collect.Maps.immutableEntry(range.upperBound, range);
                }
            };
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
        @Override // com.google.common.collect.AbstractNavigableMap
        java.util.Iterator<java.util.Map.Entry<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>>> descendingEntryIterator() {
            java.util.Collection<com.google.common.collect.Range<C>> collectionValues;
            if (this.upperBoundWindow.hasUpperBound()) {
                collectionValues = this.rangesByLowerBound.headMap((com.google.common.collect.Cut) this.upperBoundWindow.upperEndpoint(), false).descendingMap().values();
            } else {
                collectionValues = this.rangesByLowerBound.descendingMap().values();
            }
            final com.google.common.collect.PeekingIterator peekingIterator = com.google.common.collect.Iterators.peekingIterator(collectionValues.iterator());
            if (peekingIterator.hasNext() && this.upperBoundWindow.upperBound.isLessThan(((com.google.common.collect.Range) peekingIterator.peek()).upperBound)) {
                peekingIterator.next();
            }
            return new com.google.common.collect.AbstractIterator<java.util.Map.Entry<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>>>() { // from class: com.google.common.collect.TreeRangeSet.RangesByUpperBound.2
                /* JADX INFO: Access modifiers changed from: protected */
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
                public java.util.Map.Entry<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>> computeNext() {
                    if (!peekingIterator.hasNext()) {
                        return (java.util.Map.Entry) endOfData();
                    }
                    com.google.common.collect.Range range = (com.google.common.collect.Range) peekingIterator.next();
                    if (com.google.common.collect.TreeRangeSet.RangesByUpperBound.this.upperBoundWindow.lowerBound.isLessThan(range.upperBound)) {
                        return com.google.common.collect.Maps.immutableEntry(range.upperBound, range);
                    }
                    return (java.util.Map.Entry) endOfData();
                }
            };
        }

        @Override // com.google.common.collect.Maps.IteratorBasedAbstractMap, java.util.AbstractMap, java.util.Map
        public int size() {
            if (this.upperBoundWindow.equals(com.google.common.collect.Range.all())) {
                return this.rangesByLowerBound.size();
            }
            return com.google.common.collect.Iterators.size(entryIterator());
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            if (this.upperBoundWindow.equals(com.google.common.collect.Range.all())) {
                return this.rangesByLowerBound.isEmpty();
            }
            return !entryIterator().hasNext();
        }
    }

    private static final class ComplementRangesByLowerBound<C extends java.lang.Comparable<?>> extends com.google.common.collect.AbstractNavigableMap<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>> {
        private final com.google.common.collect.Range<com.google.common.collect.Cut<C>> complementLowerBoundWindow;
        private final java.util.NavigableMap<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>> positiveRangesByLowerBound;
        private final java.util.NavigableMap<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>> positiveRangesByUpperBound;

        ComplementRangesByLowerBound(java.util.NavigableMap<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>> navigableMap) {
            this(navigableMap, com.google.common.collect.Range.all());
        }

        private ComplementRangesByLowerBound(java.util.NavigableMap<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>> navigableMap, com.google.common.collect.Range<com.google.common.collect.Cut<C>> range) {
            this.positiveRangesByLowerBound = navigableMap;
            this.positiveRangesByUpperBound = new com.google.common.collect.TreeRangeSet.RangesByUpperBound(navigableMap);
            this.complementLowerBoundWindow = range;
        }

        private java.util.NavigableMap<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>> subMap(com.google.common.collect.Range<com.google.common.collect.Cut<C>> range) {
            if (!this.complementLowerBoundWindow.isConnected(range)) {
                return com.google.common.collect.ImmutableSortedMap.of();
            }
            return new com.google.common.collect.TreeRangeSet.ComplementRangesByLowerBound(this.positiveRangesByLowerBound, range.intersection(this.complementLowerBoundWindow));
        }

        @Override // java.util.NavigableMap
        public java.util.NavigableMap<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>> subMap(com.google.common.collect.Cut<C> cut, boolean z, com.google.common.collect.Cut<C> cut2, boolean z2) {
            return subMap(com.google.common.collect.Range.range(cut, com.google.common.collect.BoundType.forBoolean(z), cut2, com.google.common.collect.BoundType.forBoolean(z2)));
        }

        @Override // java.util.NavigableMap
        public java.util.NavigableMap<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>> headMap(com.google.common.collect.Cut<C> cut, boolean z) {
            return subMap(com.google.common.collect.Range.upTo(cut, com.google.common.collect.BoundType.forBoolean(z)));
        }

        @Override // java.util.NavigableMap
        public java.util.NavigableMap<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>> tailMap(com.google.common.collect.Cut<C> cut, boolean z) {
            return subMap(com.google.common.collect.Range.downTo(cut, com.google.common.collect.BoundType.forBoolean(z)));
        }

        @Override // java.util.SortedMap
        public java.util.Comparator<? super com.google.common.collect.Cut<C>> comparator() {
            return com.google.common.collect.Ordering.natural();
        }

        @Override // com.google.common.collect.Maps.IteratorBasedAbstractMap
        java.util.Iterator<java.util.Map.Entry<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>>> entryIterator() {
            java.util.Collection<com.google.common.collect.Range<C>> collectionValues;
            com.google.common.collect.Cut cutBelowAll;
            if (this.complementLowerBoundWindow.hasLowerBound()) {
                collectionValues = this.positiveRangesByUpperBound.tailMap((com.google.common.collect.Cut) this.complementLowerBoundWindow.lowerEndpoint(), this.complementLowerBoundWindow.lowerBoundType() == com.google.common.collect.BoundType.CLOSED).values();
            } else {
                collectionValues = this.positiveRangesByUpperBound.values();
            }
            com.google.common.collect.PeekingIterator peekingIterator = com.google.common.collect.Iterators.peekingIterator(collectionValues.iterator());
            if (this.complementLowerBoundWindow.contains(com.google.common.collect.Cut.belowAll()) && (!peekingIterator.hasNext() || ((com.google.common.collect.Range) peekingIterator.peek()).lowerBound != com.google.common.collect.Cut.belowAll())) {
                cutBelowAll = com.google.common.collect.Cut.belowAll();
            } else if (peekingIterator.hasNext()) {
                cutBelowAll = ((com.google.common.collect.Range) peekingIterator.next()).upperBound;
            } else {
                return com.google.common.collect.Iterators.emptyIterator();
            }
            return new com.google.common.collect.AbstractIterator<java.util.Map.Entry<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>>>(cutBelowAll, peekingIterator) { // from class: com.google.common.collect.TreeRangeSet.ComplementRangesByLowerBound.1
                com.google.common.collect.Cut<C> nextComplementRangeLowerBound;
                final /* synthetic */ com.google.common.collect.Cut val$firstComplementRangeLowerBound;
                final /* synthetic */ com.google.common.collect.PeekingIterator val$positiveItr;

                {
                    this.val$firstComplementRangeLowerBound = cutBelowAll;
                    this.val$positiveItr = peekingIterator;
                    this.nextComplementRangeLowerBound = cutBelowAll;
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.common.collect.AbstractIterator
                @javax.annotation.CheckForNull
                public java.util.Map.Entry<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>> computeNext() {
                    com.google.common.collect.Range rangeCreate;
                    if (com.google.common.collect.TreeRangeSet.ComplementRangesByLowerBound.this.complementLowerBoundWindow.upperBound.isLessThan(this.nextComplementRangeLowerBound) || this.nextComplementRangeLowerBound == com.google.common.collect.Cut.aboveAll()) {
                        return (java.util.Map.Entry) endOfData();
                    }
                    if (this.val$positiveItr.hasNext()) {
                        com.google.common.collect.Range range = (com.google.common.collect.Range) this.val$positiveItr.next();
                        rangeCreate = com.google.common.collect.Range.create(this.nextComplementRangeLowerBound, range.lowerBound);
                        this.nextComplementRangeLowerBound = range.upperBound;
                    } else {
                        rangeCreate = com.google.common.collect.Range.create(this.nextComplementRangeLowerBound, com.google.common.collect.Cut.aboveAll());
                        this.nextComplementRangeLowerBound = com.google.common.collect.Cut.aboveAll();
                    }
                    return com.google.common.collect.Maps.immutableEntry(rangeCreate.lowerBound, rangeCreate);
                }
            };
        }

        @Override // com.google.common.collect.AbstractNavigableMap
        java.util.Iterator<java.util.Map.Entry<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>>> descendingEntryIterator() {
            com.google.common.collect.Cut<C> cutAboveAll;
            com.google.common.collect.Cut<C> cutHigherKey;
            if (this.complementLowerBoundWindow.hasUpperBound()) {
                cutAboveAll = (com.google.common.collect.Cut) this.complementLowerBoundWindow.upperEndpoint();
            } else {
                cutAboveAll = com.google.common.collect.Cut.aboveAll();
            }
            com.google.common.collect.PeekingIterator peekingIterator = com.google.common.collect.Iterators.peekingIterator(this.positiveRangesByUpperBound.headMap(cutAboveAll, this.complementLowerBoundWindow.hasUpperBound() && this.complementLowerBoundWindow.upperBoundType() == com.google.common.collect.BoundType.CLOSED).descendingMap().values().iterator());
            if (peekingIterator.hasNext()) {
                if (((com.google.common.collect.Range) peekingIterator.peek()).upperBound == com.google.common.collect.Cut.aboveAll()) {
                    cutHigherKey = ((com.google.common.collect.Range) peekingIterator.next()).lowerBound;
                } else {
                    cutHigherKey = this.positiveRangesByLowerBound.higherKey(((com.google.common.collect.Range) peekingIterator.peek()).upperBound);
                }
            } else {
                if (!this.complementLowerBoundWindow.contains(com.google.common.collect.Cut.belowAll()) || this.positiveRangesByLowerBound.containsKey(com.google.common.collect.Cut.belowAll())) {
                    return com.google.common.collect.Iterators.emptyIterator();
                }
                cutHigherKey = this.positiveRangesByLowerBound.higherKey(com.google.common.collect.Cut.belowAll());
            }
            return new com.google.common.collect.AbstractIterator<java.util.Map.Entry<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>>>((com.google.common.collect.Cut) com.google.common.base.MoreObjects.firstNonNull(cutHigherKey, com.google.common.collect.Cut.aboveAll()), peekingIterator) { // from class: com.google.common.collect.TreeRangeSet.ComplementRangesByLowerBound.2
                com.google.common.collect.Cut<C> nextComplementRangeUpperBound;
                final /* synthetic */ com.google.common.collect.Cut val$firstComplementRangeUpperBound;
                final /* synthetic */ com.google.common.collect.PeekingIterator val$positiveItr;

                {
                    this.val$firstComplementRangeUpperBound = cut;
                    this.val$positiveItr = peekingIterator;
                    this.nextComplementRangeUpperBound = cut;
                }

                /* JADX INFO: Access modifiers changed from: protected */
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
                public java.util.Map.Entry<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>> computeNext() {
                    if (this.nextComplementRangeUpperBound == com.google.common.collect.Cut.belowAll()) {
                        return (java.util.Map.Entry) endOfData();
                    }
                    if (!this.val$positiveItr.hasNext()) {
                        if (com.google.common.collect.TreeRangeSet.ComplementRangesByLowerBound.this.complementLowerBoundWindow.lowerBound.isLessThan(com.google.common.collect.Cut.belowAll())) {
                            com.google.common.collect.Range rangeCreate = com.google.common.collect.Range.create(com.google.common.collect.Cut.belowAll(), this.nextComplementRangeUpperBound);
                            this.nextComplementRangeUpperBound = com.google.common.collect.Cut.belowAll();
                            return com.google.common.collect.Maps.immutableEntry(com.google.common.collect.Cut.belowAll(), rangeCreate);
                        }
                    } else {
                        com.google.common.collect.Range range = (com.google.common.collect.Range) this.val$positiveItr.next();
                        com.google.common.collect.Range rangeCreate2 = com.google.common.collect.Range.create(range.upperBound, this.nextComplementRangeUpperBound);
                        this.nextComplementRangeUpperBound = range.lowerBound;
                        if (com.google.common.collect.TreeRangeSet.ComplementRangesByLowerBound.this.complementLowerBoundWindow.lowerBound.isLessThan(rangeCreate2.lowerBound)) {
                            return com.google.common.collect.Maps.immutableEntry(rangeCreate2.lowerBound, rangeCreate2);
                        }
                    }
                    return (java.util.Map.Entry) endOfData();
                }
            };
        }

        @Override // com.google.common.collect.Maps.IteratorBasedAbstractMap, java.util.AbstractMap, java.util.Map
        public int size() {
            return com.google.common.collect.Iterators.size(entryIterator());
        }

        @Override // com.google.common.collect.AbstractNavigableMap, java.util.AbstractMap, java.util.Map
        @javax.annotation.CheckForNull
        public com.google.common.collect.Range<C> get(@javax.annotation.CheckForNull java.lang.Object obj) {
            if (obj instanceof com.google.common.collect.Cut) {
                try {
                    com.google.common.collect.Cut<C> cut = (com.google.common.collect.Cut) obj;
                    java.util.Map.Entry<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>> entryFirstEntry = tailMap((com.google.common.collect.Cut) cut, true).firstEntry();
                    if (entryFirstEntry != null && entryFirstEntry.getKey().equals(cut)) {
                        return entryFirstEntry.getValue();
                    }
                } catch (java.lang.ClassCastException unused) {
                }
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@javax.annotation.CheckForNull java.lang.Object obj) {
            return get(obj) != null;
        }
    }

    private final class Complement extends com.google.common.collect.TreeRangeSet<C> {
        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.RangeSet
        public com.google.common.collect.RangeSet<C> complement() {
            return com.google.common.collect.TreeRangeSet.this;
        }

        Complement() {
            super(new com.google.common.collect.TreeRangeSet.ComplementRangesByLowerBound(com.google.common.collect.TreeRangeSet.this.rangesByLowerBound));
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.AbstractRangeSet, com.google.common.collect.RangeSet
        public void add(com.google.common.collect.Range<C> range) {
            com.google.common.collect.TreeRangeSet.this.remove(range);
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.AbstractRangeSet, com.google.common.collect.RangeSet
        public void remove(com.google.common.collect.Range<C> range) {
            com.google.common.collect.TreeRangeSet.this.add(range);
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.AbstractRangeSet, com.google.common.collect.RangeSet
        public boolean contains(C c) {
            return !com.google.common.collect.TreeRangeSet.this.contains(c);
        }
    }

    private static final class SubRangeSetRangesByLowerBound<C extends java.lang.Comparable<?>> extends com.google.common.collect.AbstractNavigableMap<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>> {
        private final com.google.common.collect.Range<com.google.common.collect.Cut<C>> lowerBoundWindow;
        private final java.util.NavigableMap<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>> rangesByLowerBound;
        private final java.util.NavigableMap<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>> rangesByUpperBound;
        private final com.google.common.collect.Range<C> restriction;

        private SubRangeSetRangesByLowerBound(com.google.common.collect.Range<com.google.common.collect.Cut<C>> range, com.google.common.collect.Range<C> range2, java.util.NavigableMap<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>> navigableMap) {
            this.lowerBoundWindow = (com.google.common.collect.Range) com.google.common.base.Preconditions.checkNotNull(range);
            this.restriction = (com.google.common.collect.Range) com.google.common.base.Preconditions.checkNotNull(range2);
            this.rangesByLowerBound = (java.util.NavigableMap) com.google.common.base.Preconditions.checkNotNull(navigableMap);
            this.rangesByUpperBound = new com.google.common.collect.TreeRangeSet.RangesByUpperBound(navigableMap);
        }

        private java.util.NavigableMap<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>> subMap(com.google.common.collect.Range<com.google.common.collect.Cut<C>> range) {
            if (!range.isConnected(this.lowerBoundWindow)) {
                return com.google.common.collect.ImmutableSortedMap.of();
            }
            return new com.google.common.collect.TreeRangeSet.SubRangeSetRangesByLowerBound(this.lowerBoundWindow.intersection(range), this.restriction, this.rangesByLowerBound);
        }

        @Override // java.util.NavigableMap
        public java.util.NavigableMap<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>> subMap(com.google.common.collect.Cut<C> cut, boolean z, com.google.common.collect.Cut<C> cut2, boolean z2) {
            return subMap(com.google.common.collect.Range.range(cut, com.google.common.collect.BoundType.forBoolean(z), cut2, com.google.common.collect.BoundType.forBoolean(z2)));
        }

        @Override // java.util.NavigableMap
        public java.util.NavigableMap<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>> headMap(com.google.common.collect.Cut<C> cut, boolean z) {
            return subMap(com.google.common.collect.Range.upTo(cut, com.google.common.collect.BoundType.forBoolean(z)));
        }

        @Override // java.util.NavigableMap
        public java.util.NavigableMap<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>> tailMap(com.google.common.collect.Cut<C> cut, boolean z) {
            return subMap(com.google.common.collect.Range.downTo(cut, com.google.common.collect.BoundType.forBoolean(z)));
        }

        @Override // java.util.SortedMap
        public java.util.Comparator<? super com.google.common.collect.Cut<C>> comparator() {
            return com.google.common.collect.Ordering.natural();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@javax.annotation.CheckForNull java.lang.Object obj) {
            return get(obj) != null;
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
        @Override // com.google.common.collect.AbstractNavigableMap, java.util.AbstractMap, java.util.Map
        @javax.annotation.CheckForNull
        public com.google.common.collect.Range<C> get(@javax.annotation.CheckForNull java.lang.Object obj) {
            if (obj instanceof com.google.common.collect.Cut) {
                try {
                    com.google.common.collect.Cut<C> cut = (com.google.common.collect.Cut) obj;
                    if (this.lowerBoundWindow.contains(cut) && cut.compareTo((com.google.common.collect.Cut) this.restriction.lowerBound) >= 0 && cut.compareTo((com.google.common.collect.Cut) this.restriction.upperBound) < 0) {
                        if (cut.equals(this.restriction.lowerBound)) {
                            com.google.common.collect.Range range = (com.google.common.collect.Range) com.google.common.collect.Maps.valueOrNull(this.rangesByLowerBound.floorEntry(cut));
                            if (range != null && range.upperBound.compareTo((com.google.common.collect.Cut) this.restriction.lowerBound) > 0) {
                                return range.intersection(this.restriction);
                            }
                        } else {
                            com.google.common.collect.Range range2 = (com.google.common.collect.Range) this.rangesByLowerBound.get(cut);
                            if (range2 != null) {
                                return range2.intersection(this.restriction);
                            }
                        }
                    }
                } catch (java.lang.ClassCastException unused) {
                }
            }
            return null;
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
        @Override // com.google.common.collect.Maps.IteratorBasedAbstractMap
        java.util.Iterator<java.util.Map.Entry<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>>> entryIterator() {
            final java.util.Iterator<com.google.common.collect.Range<C>> it;
            if (this.restriction.isEmpty()) {
                return com.google.common.collect.Iterators.emptyIterator();
            }
            if (this.lowerBoundWindow.upperBound.isLessThan(this.restriction.lowerBound)) {
                return com.google.common.collect.Iterators.emptyIterator();
            }
            if (this.lowerBoundWindow.lowerBound.isLessThan(this.restriction.lowerBound)) {
                it = this.rangesByUpperBound.tailMap(this.restriction.lowerBound, false).values().iterator();
            } else {
                it = this.rangesByLowerBound.tailMap((com.google.common.collect.Cut) this.lowerBoundWindow.lowerBound.endpoint(), this.lowerBoundWindow.lowerBoundType() == com.google.common.collect.BoundType.CLOSED).values().iterator();
            }
            final com.google.common.collect.Cut cut = (com.google.common.collect.Cut) com.google.common.collect.Ordering.natural().min(this.lowerBoundWindow.upperBound, com.google.common.collect.Cut.belowValue(this.restriction.upperBound));
            return new com.google.common.collect.AbstractIterator<java.util.Map.Entry<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>>>() { // from class: com.google.common.collect.TreeRangeSet.SubRangeSetRangesByLowerBound.1
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.common.collect.AbstractIterator
                @javax.annotation.CheckForNull
                public java.util.Map.Entry<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>> computeNext() {
                    if (!it.hasNext()) {
                        return (java.util.Map.Entry) endOfData();
                    }
                    com.google.common.collect.Range range = (com.google.common.collect.Range) it.next();
                    if (!cut.isLessThan(range.lowerBound)) {
                        com.google.common.collect.Range rangeIntersection = range.intersection(com.google.common.collect.TreeRangeSet.SubRangeSetRangesByLowerBound.this.restriction);
                        return com.google.common.collect.Maps.immutableEntry(rangeIntersection.lowerBound, rangeIntersection);
                    }
                    return (java.util.Map.Entry) endOfData();
                }
            };
        }

        @Override // com.google.common.collect.AbstractNavigableMap
        java.util.Iterator<java.util.Map.Entry<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>>> descendingEntryIterator() {
            if (this.restriction.isEmpty()) {
                return com.google.common.collect.Iterators.emptyIterator();
            }
            com.google.common.collect.Cut cut = (com.google.common.collect.Cut) com.google.common.collect.Ordering.natural().min(this.lowerBoundWindow.upperBound, com.google.common.collect.Cut.belowValue(this.restriction.upperBound));
            final java.util.Iterator<com.google.common.collect.Range<C>> it = this.rangesByLowerBound.headMap((com.google.common.collect.Cut) cut.endpoint(), cut.typeAsUpperBound() == com.google.common.collect.BoundType.CLOSED).descendingMap().values().iterator();
            return new com.google.common.collect.AbstractIterator<java.util.Map.Entry<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>>>() { // from class: com.google.common.collect.TreeRangeSet.SubRangeSetRangesByLowerBound.2
                /* JADX INFO: Access modifiers changed from: protected */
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
                public java.util.Map.Entry<com.google.common.collect.Cut<C>, com.google.common.collect.Range<C>> computeNext() {
                    if (!it.hasNext()) {
                        return (java.util.Map.Entry) endOfData();
                    }
                    com.google.common.collect.Range range = (com.google.common.collect.Range) it.next();
                    if (com.google.common.collect.TreeRangeSet.SubRangeSetRangesByLowerBound.this.restriction.lowerBound.compareTo((com.google.common.collect.Cut) range.upperBound) < 0) {
                        com.google.common.collect.Range rangeIntersection = range.intersection(com.google.common.collect.TreeRangeSet.SubRangeSetRangesByLowerBound.this.restriction);
                        if (com.google.common.collect.TreeRangeSet.SubRangeSetRangesByLowerBound.this.lowerBoundWindow.contains(rangeIntersection.lowerBound)) {
                            return com.google.common.collect.Maps.immutableEntry(rangeIntersection.lowerBound, rangeIntersection);
                        }
                        return (java.util.Map.Entry) endOfData();
                    }
                    return (java.util.Map.Entry) endOfData();
                }
            };
        }

        @Override // com.google.common.collect.Maps.IteratorBasedAbstractMap, java.util.AbstractMap, java.util.Map
        public int size() {
            return com.google.common.collect.Iterators.size(entryIterator());
        }
    }

    @Override // com.google.common.collect.RangeSet
    public com.google.common.collect.RangeSet<C> subRangeSet(com.google.common.collect.Range<C> range) {
        return range.equals(com.google.common.collect.Range.all()) ? this : new com.google.common.collect.TreeRangeSet.SubRangeSet(range);
    }

    private final class SubRangeSet extends com.google.common.collect.TreeRangeSet<C> {
        private final com.google.common.collect.Range<C> restriction;

        /* JADX WARN: Illegal instructions before constructor call */
        SubRangeSet(com.google.common.collect.Range<C> range) {
            super(new com.google.common.collect.TreeRangeSet.SubRangeSetRangesByLowerBound(com.google.common.collect.Range.all(), range, com.google.common.collect.TreeRangeSet.this.rangesByLowerBound));
            this.restriction = range;
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.AbstractRangeSet, com.google.common.collect.RangeSet
        public boolean encloses(com.google.common.collect.Range<C> range) {
            com.google.common.collect.Range rangeRangeEnclosing;
            return (this.restriction.isEmpty() || !this.restriction.encloses(range) || (rangeRangeEnclosing = com.google.common.collect.TreeRangeSet.this.rangeEnclosing(range)) == null || rangeRangeEnclosing.intersection(this.restriction).isEmpty()) ? false : true;
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.AbstractRangeSet, com.google.common.collect.RangeSet
        @javax.annotation.CheckForNull
        public com.google.common.collect.Range<C> rangeContaining(C c) {
            com.google.common.collect.Range<C> rangeRangeContaining;
            if (this.restriction.contains(c) && (rangeRangeContaining = com.google.common.collect.TreeRangeSet.this.rangeContaining(c)) != null) {
                return rangeRangeContaining.intersection(this.restriction);
            }
            return null;
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.AbstractRangeSet, com.google.common.collect.RangeSet
        public void add(com.google.common.collect.Range<C> range) {
            com.google.common.base.Preconditions.checkArgument(this.restriction.encloses(range), "Cannot add range %s to subRangeSet(%s)", range, this.restriction);
            com.google.common.collect.TreeRangeSet.this.add(range);
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.AbstractRangeSet, com.google.common.collect.RangeSet
        public void remove(com.google.common.collect.Range<C> range) {
            if (range.isConnected(this.restriction)) {
                com.google.common.collect.TreeRangeSet.this.remove(range.intersection(this.restriction));
            }
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.AbstractRangeSet, com.google.common.collect.RangeSet
        public boolean contains(C c) {
            return this.restriction.contains(c) && com.google.common.collect.TreeRangeSet.this.contains(c);
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.AbstractRangeSet, com.google.common.collect.RangeSet
        public void clear() {
            com.google.common.collect.TreeRangeSet.this.remove(this.restriction);
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.RangeSet
        public com.google.common.collect.RangeSet<C> subRangeSet(com.google.common.collect.Range<C> range) {
            if (range.encloses(this.restriction)) {
                return this;
            }
            if (range.isConnected(this.restriction)) {
                return new com.google.common.collect.TreeRangeSet.SubRangeSet(this.restriction.intersection(range));
            }
            return com.google.common.collect.ImmutableRangeSet.of();
        }
    }
}
