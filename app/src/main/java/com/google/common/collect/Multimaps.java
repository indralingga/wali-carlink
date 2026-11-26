package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.collect.ElementTypesAreNonnullByDefault
public final class Multimaps {
    private Multimaps() {
    }

    public static <K, V> com.google.common.collect.Multimap<K, V> newMultimap(java.util.Map<K, java.util.Collection<V>> map, com.google.common.base.Supplier<? extends java.util.Collection<V>> supplier) {
        return new com.google.common.collect.Multimaps.CustomMultimap(map, supplier);
    }

    private static class CustomMultimap<K, V> extends com.google.common.collect.AbstractMapBasedMultimap<K, V> {
        private static final long serialVersionUID = 0;
        transient com.google.common.base.Supplier<? extends java.util.Collection<V>> factory;

        CustomMultimap(java.util.Map<K, java.util.Collection<V>> map, com.google.common.base.Supplier<? extends java.util.Collection<V>> supplier) {
            super(map);
            this.factory = (com.google.common.base.Supplier) com.google.common.base.Preconditions.checkNotNull(supplier);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractMultimap
        java.util.Set<K> createKeySet() {
            return createMaybeNavigableKeySet();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractMultimap
        java.util.Map<K, java.util.Collection<V>> createAsMap() {
            return createMaybeNavigableAsMap();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap
        protected java.util.Collection<V> createCollection() {
            return this.factory.get();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap
        <E> java.util.Collection<E> unmodifiableCollectionSubclass(java.util.Collection<E> collection) {
            if (collection instanceof java.util.NavigableSet) {
                return com.google.common.collect.Sets.unmodifiableNavigableSet((java.util.NavigableSet) collection);
            }
            if (collection instanceof java.util.SortedSet) {
                return java.util.Collections.unmodifiableSortedSet((java.util.SortedSet) collection);
            }
            if (collection instanceof java.util.Set) {
                return java.util.Collections.unmodifiableSet((java.util.Set) collection);
            }
            if (collection instanceof java.util.List) {
                return java.util.Collections.unmodifiableList((java.util.List) collection);
            }
            return java.util.Collections.unmodifiableCollection(collection);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap
        java.util.Collection<V> wrapCollection(@com.google.common.collect.ParametricNullness K k, java.util.Collection<V> collection) {
            if (collection instanceof java.util.List) {
                return wrapList(k, (java.util.List) collection, null);
            }
            if (collection instanceof java.util.NavigableSet) {
                return new com.google.common.collect.AbstractMapBasedMultimap.WrappedNavigableSet(k, (java.util.NavigableSet) collection, null);
            }
            if (collection instanceof java.util.SortedSet) {
                return new com.google.common.collect.AbstractMapBasedMultimap.WrappedSortedSet(k, (java.util.SortedSet) collection, null);
            }
            if (collection instanceof java.util.Set) {
                return new com.google.common.collect.AbstractMapBasedMultimap.WrappedSet(k, (java.util.Set) collection);
            }
            return new com.google.common.collect.AbstractMapBasedMultimap.WrappedCollection(k, collection, null);
        }

        private void writeObject(java.io.ObjectOutputStream objectOutputStream) throws java.io.IOException {
            objectOutputStream.defaultWriteObject();
            objectOutputStream.writeObject(this.factory);
            objectOutputStream.writeObject(backingMap());
        }

        private void readObject(java.io.ObjectInputStream objectInputStream) throws java.lang.ClassNotFoundException, java.io.IOException {
            objectInputStream.defaultReadObject();
            this.factory = (com.google.common.base.Supplier) objectInputStream.readObject();
            setMap((java.util.Map) objectInputStream.readObject());
        }
    }

    public static <K, V> com.google.common.collect.ListMultimap<K, V> newListMultimap(java.util.Map<K, java.util.Collection<V>> map, com.google.common.base.Supplier<? extends java.util.List<V>> supplier) {
        return new com.google.common.collect.Multimaps.CustomListMultimap(map, supplier);
    }

    private static class CustomListMultimap<K, V> extends com.google.common.collect.AbstractListMultimap<K, V> {
        private static final long serialVersionUID = 0;
        transient com.google.common.base.Supplier<? extends java.util.List<V>> factory;

        CustomListMultimap(java.util.Map<K, java.util.Collection<V>> map, com.google.common.base.Supplier<? extends java.util.List<V>> supplier) {
            super(map);
            this.factory = (com.google.common.base.Supplier) com.google.common.base.Preconditions.checkNotNull(supplier);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractMultimap
        java.util.Set<K> createKeySet() {
            return createMaybeNavigableKeySet();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractMultimap
        java.util.Map<K, java.util.Collection<V>> createAsMap() {
            return createMaybeNavigableAsMap();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.AbstractListMultimap, com.google.common.collect.AbstractMapBasedMultimap
        public java.util.List<V> createCollection() {
            return this.factory.get();
        }

        private void writeObject(java.io.ObjectOutputStream objectOutputStream) throws java.io.IOException {
            objectOutputStream.defaultWriteObject();
            objectOutputStream.writeObject(this.factory);
            objectOutputStream.writeObject(backingMap());
        }

        private void readObject(java.io.ObjectInputStream objectInputStream) throws java.lang.ClassNotFoundException, java.io.IOException {
            objectInputStream.defaultReadObject();
            this.factory = (com.google.common.base.Supplier) objectInputStream.readObject();
            setMap((java.util.Map) objectInputStream.readObject());
        }
    }

    public static <K, V> com.google.common.collect.SetMultimap<K, V> newSetMultimap(java.util.Map<K, java.util.Collection<V>> map, com.google.common.base.Supplier<? extends java.util.Set<V>> supplier) {
        return new com.google.common.collect.Multimaps.CustomSetMultimap(map, supplier);
    }

    private static class CustomSetMultimap<K, V> extends com.google.common.collect.AbstractSetMultimap<K, V> {
        private static final long serialVersionUID = 0;
        transient com.google.common.base.Supplier<? extends java.util.Set<V>> factory;

        CustomSetMultimap(java.util.Map<K, java.util.Collection<V>> map, com.google.common.base.Supplier<? extends java.util.Set<V>> supplier) {
            super(map);
            this.factory = (com.google.common.base.Supplier) com.google.common.base.Preconditions.checkNotNull(supplier);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractMultimap
        java.util.Set<K> createKeySet() {
            return createMaybeNavigableKeySet();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractMultimap
        java.util.Map<K, java.util.Collection<V>> createAsMap() {
            return createMaybeNavigableAsMap();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
        public java.util.Set<V> createCollection() {
            return this.factory.get();
        }

        @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
        <E> java.util.Collection<E> unmodifiableCollectionSubclass(java.util.Collection<E> collection) {
            if (collection instanceof java.util.NavigableSet) {
                return com.google.common.collect.Sets.unmodifiableNavigableSet((java.util.NavigableSet) collection);
            }
            if (collection instanceof java.util.SortedSet) {
                return java.util.Collections.unmodifiableSortedSet((java.util.SortedSet) collection);
            }
            return java.util.Collections.unmodifiableSet((java.util.Set) collection);
        }

        @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
        java.util.Collection<V> wrapCollection(@com.google.common.collect.ParametricNullness K k, java.util.Collection<V> collection) {
            if (collection instanceof java.util.NavigableSet) {
                return new com.google.common.collect.AbstractMapBasedMultimap.WrappedNavigableSet(k, (java.util.NavigableSet) collection, null);
            }
            if (collection instanceof java.util.SortedSet) {
                return new com.google.common.collect.AbstractMapBasedMultimap.WrappedSortedSet(k, (java.util.SortedSet) collection, null);
            }
            return new com.google.common.collect.AbstractMapBasedMultimap.WrappedSet(k, (java.util.Set) collection);
        }

        private void writeObject(java.io.ObjectOutputStream objectOutputStream) throws java.io.IOException {
            objectOutputStream.defaultWriteObject();
            objectOutputStream.writeObject(this.factory);
            objectOutputStream.writeObject(backingMap());
        }

        private void readObject(java.io.ObjectInputStream objectInputStream) throws java.lang.ClassNotFoundException, java.io.IOException {
            objectInputStream.defaultReadObject();
            this.factory = (com.google.common.base.Supplier) objectInputStream.readObject();
            setMap((java.util.Map) objectInputStream.readObject());
        }
    }

    public static <K, V> com.google.common.collect.SortedSetMultimap<K, V> newSortedSetMultimap(java.util.Map<K, java.util.Collection<V>> map, com.google.common.base.Supplier<? extends java.util.SortedSet<V>> supplier) {
        return new com.google.common.collect.Multimaps.CustomSortedSetMultimap(map, supplier);
    }

    private static class CustomSortedSetMultimap<K, V> extends com.google.common.collect.AbstractSortedSetMultimap<K, V> {
        private static final long serialVersionUID = 0;
        transient com.google.common.base.Supplier<? extends java.util.SortedSet<V>> factory;

        @javax.annotation.CheckForNull
        transient java.util.Comparator<? super V> valueComparator;

        @Override // com.google.common.collect.SortedSetMultimap
        @javax.annotation.CheckForNull
        public java.util.Comparator<? super V> valueComparator() {
            return this.valueComparator;
        }

        CustomSortedSetMultimap(java.util.Map<K, java.util.Collection<V>> map, com.google.common.base.Supplier<? extends java.util.SortedSet<V>> supplier) {
            super(map);
            this.factory = (com.google.common.base.Supplier) com.google.common.base.Preconditions.checkNotNull(supplier);
            this.valueComparator = supplier.get().comparator();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractMultimap
        java.util.Set<K> createKeySet() {
            return createMaybeNavigableKeySet();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractMultimap
        java.util.Map<K, java.util.Collection<V>> createAsMap() {
            return createMaybeNavigableAsMap();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.AbstractSortedSetMultimap, com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
        public java.util.SortedSet<V> createCollection() {
            return this.factory.get();
        }

        private void writeObject(java.io.ObjectOutputStream objectOutputStream) throws java.io.IOException {
            objectOutputStream.defaultWriteObject();
            objectOutputStream.writeObject(this.factory);
            objectOutputStream.writeObject(backingMap());
        }

        private void readObject(java.io.ObjectInputStream objectInputStream) throws java.lang.ClassNotFoundException, java.io.IOException {
            objectInputStream.defaultReadObject();
            com.google.common.base.Supplier<? extends java.util.SortedSet<V>> supplier = (com.google.common.base.Supplier) objectInputStream.readObject();
            this.factory = supplier;
            this.valueComparator = supplier.get().comparator();
            setMap((java.util.Map) objectInputStream.readObject());
        }
    }

    public static <K, V, M extends com.google.common.collect.Multimap<K, V>> M invertFrom(com.google.common.collect.Multimap<? extends V, ? extends K> multimap, M m) {
        com.google.common.base.Preconditions.checkNotNull(m);
        for (java.util.Map.Entry<? extends V, ? extends K> entry : multimap.entries()) {
            m.put(entry.getValue(), entry.getKey());
        }
        return m;
    }

    public static <K, V> com.google.common.collect.Multimap<K, V> synchronizedMultimap(com.google.common.collect.Multimap<K, V> multimap) {
        return com.google.common.collect.Synchronized.multimap(multimap, null);
    }

    public static <K, V> com.google.common.collect.Multimap<K, V> unmodifiableMultimap(com.google.common.collect.Multimap<K, V> multimap) {
        return ((multimap instanceof com.google.common.collect.Multimaps.UnmodifiableMultimap) || (multimap instanceof com.google.common.collect.ImmutableMultimap)) ? multimap : new com.google.common.collect.Multimaps.UnmodifiableMultimap(multimap);
    }

    @java.lang.Deprecated
    public static <K, V> com.google.common.collect.Multimap<K, V> unmodifiableMultimap(com.google.common.collect.ImmutableMultimap<K, V> immutableMultimap) {
        return (com.google.common.collect.Multimap) com.google.common.base.Preconditions.checkNotNull(immutableMultimap);
    }

    private static class UnmodifiableMultimap<K, V> extends com.google.common.collect.ForwardingMultimap<K, V> implements java.io.Serializable {
        private static final long serialVersionUID = 0;
        final com.google.common.collect.Multimap<K, V> delegate;

        @javax.annotation.CheckForNull
        @com.google.errorprone.annotations.concurrent.LazyInit
        transient java.util.Collection<java.util.Map.Entry<K, V>> entries;

        @javax.annotation.CheckForNull
        @com.google.errorprone.annotations.concurrent.LazyInit
        transient java.util.Set<K> keySet;

        @javax.annotation.CheckForNull
        @com.google.errorprone.annotations.concurrent.LazyInit
        transient com.google.common.collect.Multiset<K> keys;

        @javax.annotation.CheckForNull
        @com.google.errorprone.annotations.concurrent.LazyInit
        transient java.util.Map<K, java.util.Collection<V>> map;

        @javax.annotation.CheckForNull
        @com.google.errorprone.annotations.concurrent.LazyInit
        transient java.util.Collection<V> values;

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.ForwardingMultimap, com.google.common.collect.ForwardingObject
        public com.google.common.collect.Multimap<K, V> delegate() {
            return this.delegate;
        }

        UnmodifiableMultimap(com.google.common.collect.Multimap<K, V> multimap) {
            this.delegate = (com.google.common.collect.Multimap) com.google.common.base.Preconditions.checkNotNull(multimap);
        }

        @Override // com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public void clear() {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        public java.util.Map<K, java.util.Collection<V>> asMap() {
            java.util.Map<K, java.util.Collection<V>> map = this.map;
            if (map != null) {
                return map;
            }
            java.util.Map<K, java.util.Collection<V>> mapUnmodifiableMap = java.util.Collections.unmodifiableMap(com.google.common.collect.Maps.transformValues(this.delegate.asMap(), new com.google.common.base.Function<java.util.Collection<V>, java.util.Collection<V>>(this) { // from class: com.google.common.collect.Multimaps.UnmodifiableMultimap.1
                @Override // com.google.common.base.Function
                public java.util.Collection<V> apply(java.util.Collection<V> collection) {
                    return com.google.common.collect.Multimaps.unmodifiableValueCollection(collection);
                }
            }));
            this.map = mapUnmodifiableMap;
            return mapUnmodifiableMap;
        }

        @Override // com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public java.util.Collection<java.util.Map.Entry<K, V>> entries() {
            java.util.Collection<java.util.Map.Entry<K, V>> collection = this.entries;
            if (collection != null) {
                return collection;
            }
            java.util.Collection<java.util.Map.Entry<K, V>> collectionUnmodifiableEntries = com.google.common.collect.Multimaps.unmodifiableEntries(this.delegate.entries());
            this.entries = collectionUnmodifiableEntries;
            return collectionUnmodifiableEntries;
        }

        @Override // com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        public java.util.Collection<V> get(@com.google.common.collect.ParametricNullness K k) {
            return com.google.common.collect.Multimaps.unmodifiableValueCollection(this.delegate.get(k));
        }

        @Override // com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public com.google.common.collect.Multiset<K> keys() {
            com.google.common.collect.Multiset<K> multiset = this.keys;
            if (multiset != null) {
                return multiset;
            }
            com.google.common.collect.Multiset<K> multisetUnmodifiableMultiset = com.google.common.collect.Multisets.unmodifiableMultiset(this.delegate.keys());
            this.keys = multisetUnmodifiableMultiset;
            return multisetUnmodifiableMultiset;
        }

        @Override // com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public java.util.Set<K> keySet() {
            java.util.Set<K> set = this.keySet;
            if (set != null) {
                return set;
            }
            java.util.Set<K> setUnmodifiableSet = java.util.Collections.unmodifiableSet(this.delegate.keySet());
            this.keySet = setUnmodifiableSet;
            return setUnmodifiableSet;
        }

        @Override // com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public boolean put(@com.google.common.collect.ParametricNullness K k, @com.google.common.collect.ParametricNullness V v) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public boolean putAll(@com.google.common.collect.ParametricNullness K k, java.lang.Iterable<? extends V> iterable) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public boolean putAll(com.google.common.collect.Multimap<? extends K, ? extends V> multimap) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public boolean remove(@javax.annotation.CheckForNull java.lang.Object obj, @javax.annotation.CheckForNull java.lang.Object obj2) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        public java.util.Collection<V> removeAll(@javax.annotation.CheckForNull java.lang.Object obj) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        public java.util.Collection<V> replaceValues(@com.google.common.collect.ParametricNullness K k, java.lang.Iterable<? extends V> iterable) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public java.util.Collection<V> values() {
            java.util.Collection<V> collection = this.values;
            if (collection != null) {
                return collection;
            }
            java.util.Collection<V> collectionUnmodifiableCollection = java.util.Collections.unmodifiableCollection(this.delegate.values());
            this.values = collectionUnmodifiableCollection;
            return collectionUnmodifiableCollection;
        }
    }

    private static class UnmodifiableListMultimap<K, V> extends com.google.common.collect.Multimaps.UnmodifiableMultimap<K, V> implements com.google.common.collect.ListMultimap<K, V> {
        private static final long serialVersionUID = 0;

        UnmodifiableListMultimap(com.google.common.collect.ListMultimap<K, V> listMultimap) {
            super(listMultimap);
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.ForwardingObject
        public com.google.common.collect.ListMultimap<K, V> delegate() {
            return (com.google.common.collect.ListMultimap) super.delegate();
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        public java.util.List<V> get(@com.google.common.collect.ParametricNullness K k) {
            return java.util.Collections.unmodifiableList(delegate().get((java.lang.Object) k));
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        public java.util.List<V> removeAll(@javax.annotation.CheckForNull java.lang.Object obj) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        public java.util.List<V> replaceValues(@com.google.common.collect.ParametricNullness K k, java.lang.Iterable<? extends V> iterable) {
            throw new java.lang.UnsupportedOperationException();
        }
    }

    private static class UnmodifiableSetMultimap<K, V> extends com.google.common.collect.Multimaps.UnmodifiableMultimap<K, V> implements com.google.common.collect.SetMultimap<K, V> {
        private static final long serialVersionUID = 0;

        UnmodifiableSetMultimap(com.google.common.collect.SetMultimap<K, V> setMultimap) {
            super(setMultimap);
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.ForwardingObject
        public com.google.common.collect.SetMultimap<K, V> delegate() {
            return (com.google.common.collect.SetMultimap) super.delegate();
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        public java.util.Set<V> get(@com.google.common.collect.ParametricNullness K k) {
            return java.util.Collections.unmodifiableSet(delegate().get((java.lang.Object) k));
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public java.util.Set<java.util.Map.Entry<K, V>> entries() {
            return com.google.common.collect.Maps.unmodifiableEntrySet(delegate().entries());
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        public java.util.Set<V> removeAll(@javax.annotation.CheckForNull java.lang.Object obj) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        public java.util.Set<V> replaceValues(@com.google.common.collect.ParametricNullness K k, java.lang.Iterable<? extends V> iterable) {
            throw new java.lang.UnsupportedOperationException();
        }
    }

    private static class UnmodifiableSortedSetMultimap<K, V> extends com.google.common.collect.Multimaps.UnmodifiableSetMultimap<K, V> implements com.google.common.collect.SortedSetMultimap<K, V> {
        private static final long serialVersionUID = 0;

        UnmodifiableSortedSetMultimap(com.google.common.collect.SortedSetMultimap<K, V> sortedSetMultimap) {
            super(sortedSetMultimap);
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableSetMultimap, com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.ForwardingObject
        public com.google.common.collect.SortedSetMultimap<K, V> delegate() {
            return (com.google.common.collect.SortedSetMultimap) super.delegate();
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableSetMultimap, com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        public java.util.SortedSet<V> get(@com.google.common.collect.ParametricNullness K k) {
            return java.util.Collections.unmodifiableSortedSet(delegate().get((java.lang.Object) k));
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableSetMultimap, com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        public java.util.SortedSet<V> removeAll(@javax.annotation.CheckForNull java.lang.Object obj) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableSetMultimap, com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        public java.util.SortedSet<V> replaceValues(@com.google.common.collect.ParametricNullness K k, java.lang.Iterable<? extends V> iterable) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.collect.SortedSetMultimap
        @javax.annotation.CheckForNull
        public java.util.Comparator<? super V> valueComparator() {
            return delegate().valueComparator();
        }
    }

    public static <K, V> com.google.common.collect.SetMultimap<K, V> synchronizedSetMultimap(com.google.common.collect.SetMultimap<K, V> setMultimap) {
        return com.google.common.collect.Synchronized.setMultimap(setMultimap, null);
    }

    public static <K, V> com.google.common.collect.SetMultimap<K, V> unmodifiableSetMultimap(com.google.common.collect.SetMultimap<K, V> setMultimap) {
        return ((setMultimap instanceof com.google.common.collect.Multimaps.UnmodifiableSetMultimap) || (setMultimap instanceof com.google.common.collect.ImmutableSetMultimap)) ? setMultimap : new com.google.common.collect.Multimaps.UnmodifiableSetMultimap(setMultimap);
    }

    @java.lang.Deprecated
    public static <K, V> com.google.common.collect.SetMultimap<K, V> unmodifiableSetMultimap(com.google.common.collect.ImmutableSetMultimap<K, V> immutableSetMultimap) {
        return (com.google.common.collect.SetMultimap) com.google.common.base.Preconditions.checkNotNull(immutableSetMultimap);
    }

    public static <K, V> com.google.common.collect.SortedSetMultimap<K, V> synchronizedSortedSetMultimap(com.google.common.collect.SortedSetMultimap<K, V> sortedSetMultimap) {
        return com.google.common.collect.Synchronized.sortedSetMultimap(sortedSetMultimap, null);
    }

    public static <K, V> com.google.common.collect.SortedSetMultimap<K, V> unmodifiableSortedSetMultimap(com.google.common.collect.SortedSetMultimap<K, V> sortedSetMultimap) {
        return sortedSetMultimap instanceof com.google.common.collect.Multimaps.UnmodifiableSortedSetMultimap ? sortedSetMultimap : new com.google.common.collect.Multimaps.UnmodifiableSortedSetMultimap(sortedSetMultimap);
    }

    public static <K, V> com.google.common.collect.ListMultimap<K, V> synchronizedListMultimap(com.google.common.collect.ListMultimap<K, V> listMultimap) {
        return com.google.common.collect.Synchronized.listMultimap(listMultimap, null);
    }

    public static <K, V> com.google.common.collect.ListMultimap<K, V> unmodifiableListMultimap(com.google.common.collect.ListMultimap<K, V> listMultimap) {
        return ((listMultimap instanceof com.google.common.collect.Multimaps.UnmodifiableListMultimap) || (listMultimap instanceof com.google.common.collect.ImmutableListMultimap)) ? listMultimap : new com.google.common.collect.Multimaps.UnmodifiableListMultimap(listMultimap);
    }

    @java.lang.Deprecated
    public static <K, V> com.google.common.collect.ListMultimap<K, V> unmodifiableListMultimap(com.google.common.collect.ImmutableListMultimap<K, V> immutableListMultimap) {
        return (com.google.common.collect.ListMultimap) com.google.common.base.Preconditions.checkNotNull(immutableListMultimap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <V> java.util.Collection<V> unmodifiableValueCollection(java.util.Collection<V> collection) {
        if (collection instanceof java.util.SortedSet) {
            return java.util.Collections.unmodifiableSortedSet((java.util.SortedSet) collection);
        }
        if (collection instanceof java.util.Set) {
            return java.util.Collections.unmodifiableSet((java.util.Set) collection);
        }
        if (collection instanceof java.util.List) {
            return java.util.Collections.unmodifiableList((java.util.List) collection);
        }
        return java.util.Collections.unmodifiableCollection(collection);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <K, V> java.util.Collection<java.util.Map.Entry<K, V>> unmodifiableEntries(java.util.Collection<java.util.Map.Entry<K, V>> collection) {
        if (collection instanceof java.util.Set) {
            return com.google.common.collect.Maps.unmodifiableEntrySet((java.util.Set) collection);
        }
        return new com.google.common.collect.Maps.UnmodifiableEntries(java.util.Collections.unmodifiableCollection(collection));
    }

    public static <K, V> java.util.Map<K, java.util.List<V>> asMap(com.google.common.collect.ListMultimap<K, V> listMultimap) {
        return listMultimap.asMap();
    }

    public static <K, V> java.util.Map<K, java.util.Set<V>> asMap(com.google.common.collect.SetMultimap<K, V> setMultimap) {
        return setMultimap.asMap();
    }

    public static <K, V> java.util.Map<K, java.util.SortedSet<V>> asMap(com.google.common.collect.SortedSetMultimap<K, V> sortedSetMultimap) {
        return sortedSetMultimap.asMap();
    }

    public static <K, V> java.util.Map<K, java.util.Collection<V>> asMap(com.google.common.collect.Multimap<K, V> multimap) {
        return multimap.asMap();
    }

    public static <K, V> com.google.common.collect.SetMultimap<K, V> forMap(java.util.Map<K, V> map) {
        return new com.google.common.collect.Multimaps.MapMultimap(map);
    }

    private static class MapMultimap<K, V> extends com.google.common.collect.AbstractMultimap<K, V> implements com.google.common.collect.SetMultimap<K, V>, java.io.Serializable {
        private static final long serialVersionUID = 7845222491160860175L;
        final java.util.Map<K, V> map;

        MapMultimap(java.util.Map<K, V> map) {
            this.map = (java.util.Map) com.google.common.base.Preconditions.checkNotNull(map);
        }

        @Override // com.google.common.collect.Multimap
        public int size() {
            return this.map.size();
        }

        @Override // com.google.common.collect.Multimap
        public boolean containsKey(@javax.annotation.CheckForNull java.lang.Object obj) {
            return this.map.containsKey(obj);
        }

        @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
        public boolean containsValue(@javax.annotation.CheckForNull java.lang.Object obj) {
            return this.map.containsValue(obj);
        }

        @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
        public boolean containsEntry(@javax.annotation.CheckForNull java.lang.Object obj, @javax.annotation.CheckForNull java.lang.Object obj2) {
            return this.map.entrySet().contains(com.google.common.collect.Maps.immutableEntry(obj, obj2));
        }

        @Override // com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        public java.util.Set<V> get(@com.google.common.collect.ParametricNullness final K k) {
            return new com.google.common.collect.Sets.ImprovedAbstractSet<V>() { // from class: com.google.common.collect.Multimaps.MapMultimap.1
                @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
                public java.util.Iterator<V> iterator() {
                    return new java.util.Iterator<V>() { // from class: com.google.common.collect.Multimaps.MapMultimap.1.1
                        int i;

                        @Override // java.util.Iterator
                        public boolean hasNext() {
                            return this.i == 0 && com.google.common.collect.Multimaps.MapMultimap.this.map.containsKey(k);
                        }

                        @Override // java.util.Iterator
                        @com.google.common.collect.ParametricNullness
                        public V next() {
                            if (!hasNext()) {
                                throw new java.util.NoSuchElementException();
                            }
                            this.i++;
                            return (V) com.google.common.collect.NullnessCasts.uncheckedCastNullableTToT(com.google.common.collect.Multimaps.MapMultimap.this.map.get(k));
                        }

                        @Override // java.util.Iterator
                        public void remove() {
                            com.google.common.collect.CollectPreconditions.checkRemove(this.i == 1);
                            this.i = -1;
                            com.google.common.collect.Multimaps.MapMultimap.this.map.remove(k);
                        }
                    };
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
                public int size() {
                    return com.google.common.collect.Multimaps.MapMultimap.this.map.containsKey(k) ? 1 : 0;
                }
            };
        }

        @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
        public boolean put(@com.google.common.collect.ParametricNullness K k, @com.google.common.collect.ParametricNullness V v) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
        public boolean putAll(@com.google.common.collect.ParametricNullness K k, java.lang.Iterable<? extends V> iterable) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
        public boolean putAll(com.google.common.collect.Multimap<? extends K, ? extends V> multimap) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        public java.util.Set<V> replaceValues(@com.google.common.collect.ParametricNullness K k, java.lang.Iterable<? extends V> iterable) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
        public boolean remove(@javax.annotation.CheckForNull java.lang.Object obj, @javax.annotation.CheckForNull java.lang.Object obj2) {
            return this.map.entrySet().remove(com.google.common.collect.Maps.immutableEntry(obj, obj2));
        }

        @Override // com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        public java.util.Set<V> removeAll(@javax.annotation.CheckForNull java.lang.Object obj) {
            java.util.HashSet hashSet = new java.util.HashSet(2);
            if (!this.map.containsKey(obj)) {
                return hashSet;
            }
            hashSet.add(this.map.remove(obj));
            return hashSet;
        }

        @Override // com.google.common.collect.Multimap
        public void clear() {
            this.map.clear();
        }

        @Override // com.google.common.collect.AbstractMultimap
        java.util.Set<K> createKeySet() {
            return this.map.keySet();
        }

        @Override // com.google.common.collect.AbstractMultimap
        java.util.Collection<V> createValues() {
            return this.map.values();
        }

        @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
        public java.util.Set<java.util.Map.Entry<K, V>> entries() {
            return this.map.entrySet();
        }

        @Override // com.google.common.collect.AbstractMultimap
        java.util.Collection<java.util.Map.Entry<K, V>> createEntries() {
            throw new java.lang.AssertionError("unreachable");
        }

        @Override // com.google.common.collect.AbstractMultimap
        com.google.common.collect.Multiset<K> createKeys() {
            return new com.google.common.collect.Multimaps.Keys(this);
        }

        @Override // com.google.common.collect.AbstractMultimap
        java.util.Iterator<java.util.Map.Entry<K, V>> entryIterator() {
            return this.map.entrySet().iterator();
        }

        @Override // com.google.common.collect.AbstractMultimap
        java.util.Map<K, java.util.Collection<V>> createAsMap() {
            return new com.google.common.collect.Multimaps.AsMap(this);
        }

        @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
        public int hashCode() {
            return this.map.hashCode();
        }
    }

    public static <K, V1, V2> com.google.common.collect.Multimap<K, V2> transformValues(com.google.common.collect.Multimap<K, V1> multimap, com.google.common.base.Function<? super V1, V2> function) {
        com.google.common.base.Preconditions.checkNotNull(function);
        return transformEntries(multimap, com.google.common.collect.Maps.asEntryTransformer(function));
    }

    public static <K, V1, V2> com.google.common.collect.ListMultimap<K, V2> transformValues(com.google.common.collect.ListMultimap<K, V1> listMultimap, com.google.common.base.Function<? super V1, V2> function) {
        com.google.common.base.Preconditions.checkNotNull(function);
        return transformEntries((com.google.common.collect.ListMultimap) listMultimap, com.google.common.collect.Maps.asEntryTransformer(function));
    }

    public static <K, V1, V2> com.google.common.collect.Multimap<K, V2> transformEntries(com.google.common.collect.Multimap<K, V1> multimap, com.google.common.collect.Maps.EntryTransformer<? super K, ? super V1, V2> entryTransformer) {
        return new com.google.common.collect.Multimaps.TransformedEntriesMultimap(multimap, entryTransformer);
    }

    public static <K, V1, V2> com.google.common.collect.ListMultimap<K, V2> transformEntries(com.google.common.collect.ListMultimap<K, V1> listMultimap, com.google.common.collect.Maps.EntryTransformer<? super K, ? super V1, V2> entryTransformer) {
        return new com.google.common.collect.Multimaps.TransformedEntriesListMultimap(listMultimap, entryTransformer);
    }

    private static class TransformedEntriesMultimap<K, V1, V2> extends com.google.common.collect.AbstractMultimap<K, V2> {
        final com.google.common.collect.Multimap<K, V1> fromMultimap;
        final com.google.common.collect.Maps.EntryTransformer<? super K, ? super V1, V2> transformer;

        TransformedEntriesMultimap(com.google.common.collect.Multimap<K, V1> multimap, com.google.common.collect.Maps.EntryTransformer<? super K, ? super V1, V2> entryTransformer) {
            this.fromMultimap = (com.google.common.collect.Multimap) com.google.common.base.Preconditions.checkNotNull(multimap);
            this.transformer = (com.google.common.collect.Maps.EntryTransformer) com.google.common.base.Preconditions.checkNotNull(entryTransformer);
        }

        java.util.Collection<V2> transform(@com.google.common.collect.ParametricNullness K k, java.util.Collection<V1> collection) {
            com.google.common.base.Function functionAsValueToValueFunction = com.google.common.collect.Maps.asValueToValueFunction(this.transformer, k);
            if (collection instanceof java.util.List) {
                return com.google.common.collect.Lists.transform((java.util.List) collection, functionAsValueToValueFunction);
            }
            return com.google.common.collect.Collections2.transform(collection, functionAsValueToValueFunction);
        }

        @Override // com.google.common.collect.AbstractMultimap
        java.util.Map<K, java.util.Collection<V2>> createAsMap() {
            return com.google.common.collect.Maps.transformEntries(this.fromMultimap.asMap(), new com.google.common.collect.Maps.EntryTransformer<K, java.util.Collection<V1>, java.util.Collection<V2>>() { // from class: com.google.common.collect.Multimaps.TransformedEntriesMultimap.1
                @Override // com.google.common.collect.Maps.EntryTransformer
                public java.util.Collection<V2> transformEntry(@com.google.common.collect.ParametricNullness K k, java.util.Collection<V1> collection) {
                    return com.google.common.collect.Multimaps.TransformedEntriesMultimap.this.transform(k, collection);
                }
            });
        }

        @Override // com.google.common.collect.Multimap
        public void clear() {
            this.fromMultimap.clear();
        }

        @Override // com.google.common.collect.Multimap
        public boolean containsKey(@javax.annotation.CheckForNull java.lang.Object obj) {
            return this.fromMultimap.containsKey(obj);
        }

        @Override // com.google.common.collect.AbstractMultimap
        java.util.Collection<java.util.Map.Entry<K, V2>> createEntries() {
            return new com.google.common.collect.AbstractMultimap.Entries();
        }

        @Override // com.google.common.collect.AbstractMultimap
        java.util.Iterator<java.util.Map.Entry<K, V2>> entryIterator() {
            return com.google.common.collect.Iterators.transform(this.fromMultimap.entries().iterator(), com.google.common.collect.Maps.asEntryToEntryFunction(this.transformer));
        }

        @Override // com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        public java.util.Collection<V2> get(@com.google.common.collect.ParametricNullness K k) {
            return transform(k, this.fromMultimap.get(k));
        }

        @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
        public boolean isEmpty() {
            return this.fromMultimap.isEmpty();
        }

        @Override // com.google.common.collect.AbstractMultimap
        java.util.Set<K> createKeySet() {
            return this.fromMultimap.keySet();
        }

        @Override // com.google.common.collect.AbstractMultimap
        com.google.common.collect.Multiset<K> createKeys() {
            return this.fromMultimap.keys();
        }

        @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
        public boolean put(@com.google.common.collect.ParametricNullness K k, @com.google.common.collect.ParametricNullness V2 v2) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
        public boolean putAll(@com.google.common.collect.ParametricNullness K k, java.lang.Iterable<? extends V2> iterable) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
        public boolean putAll(com.google.common.collect.Multimap<? extends K, ? extends V2> multimap) {
            throw new java.lang.UnsupportedOperationException();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
        public boolean remove(@javax.annotation.CheckForNull java.lang.Object obj, @javax.annotation.CheckForNull java.lang.Object obj2) {
            return get(obj).remove(obj2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        public java.util.Collection<V2> removeAll(@javax.annotation.CheckForNull java.lang.Object obj) {
            return transform(obj, this.fromMultimap.removeAll(obj));
        }

        @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        public java.util.Collection<V2> replaceValues(@com.google.common.collect.ParametricNullness K k, java.lang.Iterable<? extends V2> iterable) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.collect.Multimap
        public int size() {
            return this.fromMultimap.size();
        }

        @Override // com.google.common.collect.AbstractMultimap
        java.util.Collection<V2> createValues() {
            return com.google.common.collect.Collections2.transform(this.fromMultimap.entries(), com.google.common.collect.Maps.asEntryToValueFunction(this.transformer));
        }
    }

    private static final class TransformedEntriesListMultimap<K, V1, V2> extends com.google.common.collect.Multimaps.TransformedEntriesMultimap<K, V1, V2> implements com.google.common.collect.ListMultimap<K, V2> {
        TransformedEntriesListMultimap(com.google.common.collect.ListMultimap<K, V1> listMultimap, com.google.common.collect.Maps.EntryTransformer<? super K, ? super V1, V2> entryTransformer) {
            super(listMultimap, entryTransformer);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.Multimaps.TransformedEntriesMultimap
        public java.util.List<V2> transform(@com.google.common.collect.ParametricNullness K k, java.util.Collection<V1> collection) {
            return com.google.common.collect.Lists.transform((java.util.List) collection, com.google.common.collect.Maps.asValueToValueFunction(this.transformer, k));
        }

        @Override // com.google.common.collect.Multimaps.TransformedEntriesMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        public java.util.List<V2> get(@com.google.common.collect.ParametricNullness K k) {
            return transform((java.lang.Object) k, (java.util.Collection) this.fromMultimap.get(k));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Multimaps.TransformedEntriesMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        public java.util.List<V2> removeAll(@javax.annotation.CheckForNull java.lang.Object obj) {
            return transform(obj, (java.util.Collection) this.fromMultimap.removeAll(obj));
        }

        @Override // com.google.common.collect.Multimaps.TransformedEntriesMultimap, com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        public java.util.List<V2> replaceValues(@com.google.common.collect.ParametricNullness K k, java.lang.Iterable<? extends V2> iterable) {
            throw new java.lang.UnsupportedOperationException();
        }
    }

    public static <K, V> com.google.common.collect.ImmutableListMultimap<K, V> index(java.lang.Iterable<V> iterable, com.google.common.base.Function<? super V, K> function) {
        return index(iterable.iterator(), function);
    }

    public static <K, V> com.google.common.collect.ImmutableListMultimap<K, V> index(java.util.Iterator<V> it, com.google.common.base.Function<? super V, K> function) {
        com.google.common.base.Preconditions.checkNotNull(function);
        com.google.common.collect.ImmutableListMultimap.Builder builder = com.google.common.collect.ImmutableListMultimap.builder();
        while (it.hasNext()) {
            V next = it.next();
            com.google.common.base.Preconditions.checkNotNull(next, it);
            builder.put((java.lang.Object) function.apply(next), (java.lang.Object) next);
        }
        return builder.build();
    }

    static class Keys<K, V> extends com.google.common.collect.AbstractMultiset<K> {
        final com.google.common.collect.Multimap<K, V> multimap;

        Keys(com.google.common.collect.Multimap<K, V> multimap) {
            this.multimap = multimap;
        }

        @Override // com.google.common.collect.AbstractMultiset
        java.util.Iterator<com.google.common.collect.Multiset.Entry<K>> entryIterator() {
            return new com.google.common.collect.TransformedIterator<java.util.Map.Entry<K, java.util.Collection<V>>, com.google.common.collect.Multiset.Entry<K>>(this, this.multimap.asMap().entrySet().iterator()) { // from class: com.google.common.collect.Multimaps.Keys.1
                /* JADX INFO: Access modifiers changed from: package-private */
                @Override // com.google.common.collect.TransformedIterator
                public com.google.common.collect.Multiset.Entry<K> transform(final java.util.Map.Entry<K, java.util.Collection<V>> entry) {
                    return new com.google.common.collect.Multisets.AbstractEntry<K>(this) { // from class: com.google.common.collect.Multimaps.Keys.1.1
                        @Override // com.google.common.collect.Multiset.Entry
                        @com.google.common.collect.ParametricNullness
                        public K getElement() {
                            return (K) entry.getKey();
                        }

                        @Override // com.google.common.collect.Multiset.Entry
                        public int getCount() {
                            return ((java.util.Collection) entry.getValue()).size();
                        }
                    };
                }
            };
        }

        @Override // com.google.common.collect.AbstractMultiset
        int distinctElements() {
            return this.multimap.asMap().size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
        public int size() {
            return this.multimap.size();
        }

        @Override // com.google.common.collect.AbstractMultiset, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
        public boolean contains(@javax.annotation.CheckForNull java.lang.Object obj) {
            return this.multimap.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.Multiset
        public java.util.Iterator<K> iterator() {
            return com.google.common.collect.Maps.keyIterator(this.multimap.entries().iterator());
        }

        @Override // com.google.common.collect.Multiset
        public int count(@javax.annotation.CheckForNull java.lang.Object obj) {
            java.util.Collection collection = (java.util.Collection) com.google.common.collect.Maps.safeGet(this.multimap.asMap(), obj);
            if (collection == null) {
                return 0;
            }
            return collection.size();
        }

        @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
        public int remove(@javax.annotation.CheckForNull java.lang.Object obj, int i) {
            com.google.common.collect.CollectPreconditions.checkNonnegative(i, "occurrences");
            if (i == 0) {
                return count(obj);
            }
            java.util.Collection collection = (java.util.Collection) com.google.common.collect.Maps.safeGet(this.multimap.asMap(), obj);
            if (collection == null) {
                return 0;
            }
            int size = collection.size();
            if (i >= size) {
                collection.clear();
            } else {
                java.util.Iterator it = collection.iterator();
                for (int i2 = 0; i2 < i; i2++) {
                    it.next();
                    it.remove();
                }
            }
            return size;
        }

        @Override // com.google.common.collect.AbstractMultiset, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            this.multimap.clear();
        }

        @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
        public java.util.Set<K> elementSet() {
            return this.multimap.keySet();
        }

        @Override // com.google.common.collect.AbstractMultiset
        java.util.Iterator<K> elementIterator() {
            throw new java.lang.AssertionError("should never be called");
        }
    }

    static abstract class Entries<K, V> extends java.util.AbstractCollection<java.util.Map.Entry<K, V>> {
        abstract com.google.common.collect.Multimap<K, V> multimap();

        Entries() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return multimap().size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(@javax.annotation.CheckForNull java.lang.Object obj) {
            if (!(obj instanceof java.util.Map.Entry)) {
                return false;
            }
            java.util.Map.Entry entry = (java.util.Map.Entry) obj;
            return multimap().containsEntry(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(@javax.annotation.CheckForNull java.lang.Object obj) {
            if (!(obj instanceof java.util.Map.Entry)) {
                return false;
            }
            java.util.Map.Entry entry = (java.util.Map.Entry) obj;
            return multimap().remove(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            multimap().clear();
        }
    }

    static final class AsMap<K, V> extends com.google.common.collect.Maps.ViewCachingAbstractMap<K, java.util.Collection<V>> {
        private final com.google.common.collect.Multimap<K, V> multimap;

        AsMap(com.google.common.collect.Multimap<K, V> multimap) {
            this.multimap = (com.google.common.collect.Multimap) com.google.common.base.Preconditions.checkNotNull(multimap);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.multimap.keySet().size();
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap
        protected java.util.Set<java.util.Map.Entry<K, java.util.Collection<V>>> createEntrySet() {
            return new com.google.common.collect.Multimaps.AsMap.EntrySet();
        }

        void removeValuesForKey(@javax.annotation.CheckForNull java.lang.Object obj) {
            this.multimap.keySet().remove(obj);
        }

        class EntrySet extends com.google.common.collect.Maps.EntrySet<K, java.util.Collection<V>> {
            @Override // com.google.common.collect.Maps.EntrySet
            java.util.Map<K, java.util.Collection<V>> map() {
                return com.google.common.collect.Multimaps.AsMap.this;
            }

            EntrySet() {
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public java.util.Iterator<java.util.Map.Entry<K, java.util.Collection<V>>> iterator() {
                return com.google.common.collect.Maps.asMapEntryIterator(com.google.common.collect.Multimaps.AsMap.this.multimap.keySet(), new com.google.common.base.Function<K, java.util.Collection<V>>() { // from class: com.google.common.collect.Multimaps.AsMap.EntrySet.1
                    @Override // com.google.common.base.Function
                    public java.util.Collection<V> apply(@com.google.common.collect.ParametricNullness K k) {
                        return com.google.common.collect.Multimaps.AsMap.this.multimap.get(k);
                    }
                });
            }

            @Override // com.google.common.collect.Maps.EntrySet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(@javax.annotation.CheckForNull java.lang.Object obj) {
                if (!contains(obj)) {
                    return false;
                }
                com.google.common.collect.Multimaps.AsMap.this.removeValuesForKey(((java.util.Map.Entry) java.util.Objects.requireNonNull((java.util.Map.Entry) obj)).getKey());
                return true;
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        @javax.annotation.CheckForNull
        public java.util.Collection<V> get(@javax.annotation.CheckForNull java.lang.Object obj) {
            if (containsKey(obj)) {
                return this.multimap.get(obj);
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        @javax.annotation.CheckForNull
        public java.util.Collection<V> remove(@javax.annotation.CheckForNull java.lang.Object obj) {
            if (containsKey(obj)) {
                return this.multimap.removeAll(obj);
            }
            return null;
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap, java.util.AbstractMap, java.util.Map
        public java.util.Set<K> keySet() {
            return this.multimap.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            return this.multimap.isEmpty();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@javax.annotation.CheckForNull java.lang.Object obj) {
            return this.multimap.containsKey(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            this.multimap.clear();
        }
    }

    public static <K, V> com.google.common.collect.Multimap<K, V> filterKeys(com.google.common.collect.Multimap<K, V> multimap, com.google.common.base.Predicate<? super K> predicate) {
        if (multimap instanceof com.google.common.collect.SetMultimap) {
            return filterKeys((com.google.common.collect.SetMultimap) multimap, (com.google.common.base.Predicate) predicate);
        }
        if (multimap instanceof com.google.common.collect.ListMultimap) {
            return filterKeys((com.google.common.collect.ListMultimap) multimap, (com.google.common.base.Predicate) predicate);
        }
        if (multimap instanceof com.google.common.collect.FilteredKeyMultimap) {
            com.google.common.collect.FilteredKeyMultimap filteredKeyMultimap = (com.google.common.collect.FilteredKeyMultimap) multimap;
            return new com.google.common.collect.FilteredKeyMultimap(filteredKeyMultimap.unfiltered, com.google.common.base.Predicates.and(filteredKeyMultimap.keyPredicate, predicate));
        }
        if (multimap instanceof com.google.common.collect.FilteredMultimap) {
            return filterFiltered((com.google.common.collect.FilteredMultimap) multimap, com.google.common.collect.Maps.keyPredicateOnEntries(predicate));
        }
        return new com.google.common.collect.FilteredKeyMultimap(multimap, predicate);
    }

    public static <K, V> com.google.common.collect.SetMultimap<K, V> filterKeys(com.google.common.collect.SetMultimap<K, V> setMultimap, com.google.common.base.Predicate<? super K> predicate) {
        if (setMultimap instanceof com.google.common.collect.FilteredKeySetMultimap) {
            com.google.common.collect.FilteredKeySetMultimap filteredKeySetMultimap = (com.google.common.collect.FilteredKeySetMultimap) setMultimap;
            return new com.google.common.collect.FilteredKeySetMultimap(filteredKeySetMultimap.unfiltered(), com.google.common.base.Predicates.and(filteredKeySetMultimap.keyPredicate, predicate));
        }
        if (setMultimap instanceof com.google.common.collect.FilteredSetMultimap) {
            return filterFiltered((com.google.common.collect.FilteredSetMultimap) setMultimap, com.google.common.collect.Maps.keyPredicateOnEntries(predicate));
        }
        return new com.google.common.collect.FilteredKeySetMultimap(setMultimap, predicate);
    }

    public static <K, V> com.google.common.collect.ListMultimap<K, V> filterKeys(com.google.common.collect.ListMultimap<K, V> listMultimap, com.google.common.base.Predicate<? super K> predicate) {
        if (listMultimap instanceof com.google.common.collect.FilteredKeyListMultimap) {
            com.google.common.collect.FilteredKeyListMultimap filteredKeyListMultimap = (com.google.common.collect.FilteredKeyListMultimap) listMultimap;
            return new com.google.common.collect.FilteredKeyListMultimap(filteredKeyListMultimap.unfiltered(), com.google.common.base.Predicates.and(filteredKeyListMultimap.keyPredicate, predicate));
        }
        return new com.google.common.collect.FilteredKeyListMultimap(listMultimap, predicate);
    }

    public static <K, V> com.google.common.collect.Multimap<K, V> filterValues(com.google.common.collect.Multimap<K, V> multimap, com.google.common.base.Predicate<? super V> predicate) {
        return filterEntries(multimap, com.google.common.collect.Maps.valuePredicateOnEntries(predicate));
    }

    public static <K, V> com.google.common.collect.SetMultimap<K, V> filterValues(com.google.common.collect.SetMultimap<K, V> setMultimap, com.google.common.base.Predicate<? super V> predicate) {
        return filterEntries((com.google.common.collect.SetMultimap) setMultimap, com.google.common.collect.Maps.valuePredicateOnEntries(predicate));
    }

    public static <K, V> com.google.common.collect.Multimap<K, V> filterEntries(com.google.common.collect.Multimap<K, V> multimap, com.google.common.base.Predicate<? super java.util.Map.Entry<K, V>> predicate) {
        com.google.common.base.Preconditions.checkNotNull(predicate);
        if (multimap instanceof com.google.common.collect.SetMultimap) {
            return filterEntries((com.google.common.collect.SetMultimap) multimap, (com.google.common.base.Predicate) predicate);
        }
        if (multimap instanceof com.google.common.collect.FilteredMultimap) {
            return filterFiltered((com.google.common.collect.FilteredMultimap) multimap, predicate);
        }
        return new com.google.common.collect.FilteredEntryMultimap((com.google.common.collect.Multimap) com.google.common.base.Preconditions.checkNotNull(multimap), predicate);
    }

    public static <K, V> com.google.common.collect.SetMultimap<K, V> filterEntries(com.google.common.collect.SetMultimap<K, V> setMultimap, com.google.common.base.Predicate<? super java.util.Map.Entry<K, V>> predicate) {
        com.google.common.base.Preconditions.checkNotNull(predicate);
        if (setMultimap instanceof com.google.common.collect.FilteredSetMultimap) {
            return filterFiltered((com.google.common.collect.FilteredSetMultimap) setMultimap, (com.google.common.base.Predicate) predicate);
        }
        return new com.google.common.collect.FilteredEntrySetMultimap((com.google.common.collect.SetMultimap) com.google.common.base.Preconditions.checkNotNull(setMultimap), predicate);
    }

    private static <K, V> com.google.common.collect.Multimap<K, V> filterFiltered(com.google.common.collect.FilteredMultimap<K, V> filteredMultimap, com.google.common.base.Predicate<? super java.util.Map.Entry<K, V>> predicate) {
        return new com.google.common.collect.FilteredEntryMultimap(filteredMultimap.unfiltered(), com.google.common.base.Predicates.and(filteredMultimap.entryPredicate(), predicate));
    }

    private static <K, V> com.google.common.collect.SetMultimap<K, V> filterFiltered(com.google.common.collect.FilteredSetMultimap<K, V> filteredSetMultimap, com.google.common.base.Predicate<? super java.util.Map.Entry<K, V>> predicate) {
        return new com.google.common.collect.FilteredEntrySetMultimap(filteredSetMultimap.unfiltered(), com.google.common.base.Predicates.and(filteredSetMultimap.entryPredicate(), predicate));
    }

    static boolean equalsImpl(com.google.common.collect.Multimap<?, ?> multimap, @javax.annotation.CheckForNull java.lang.Object obj) {
        if (obj == multimap) {
            return true;
        }
        if (obj instanceof com.google.common.collect.Multimap) {
            return multimap.asMap().equals(((com.google.common.collect.Multimap) obj).asMap());
        }
        return false;
    }
}
