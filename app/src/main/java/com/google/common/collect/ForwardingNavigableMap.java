package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.collect.ElementTypesAreNonnullByDefault
public abstract class ForwardingNavigableMap<K, V> extends com.google.common.collect.ForwardingSortedMap<K, V> implements java.util.NavigableMap<K, V> {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.ForwardingSortedMap, com.google.common.collect.ForwardingMap, com.google.common.collect.ForwardingObject
    public abstract java.util.NavigableMap<K, V> delegate();

    protected ForwardingNavigableMap() {
    }

    @Override // java.util.NavigableMap
    @javax.annotation.CheckForNull
    public java.util.Map.Entry<K, V> lowerEntry(@com.google.common.collect.ParametricNullness K k) {
        return delegate().lowerEntry(k);
    }

    @javax.annotation.CheckForNull
    protected java.util.Map.Entry<K, V> standardLowerEntry(@com.google.common.collect.ParametricNullness K k) {
        return headMap(k, false).lastEntry();
    }

    @Override // java.util.NavigableMap
    @javax.annotation.CheckForNull
    public K lowerKey(@com.google.common.collect.ParametricNullness K k) {
        return delegate().lowerKey(k);
    }

    @javax.annotation.CheckForNull
    protected K standardLowerKey(@com.google.common.collect.ParametricNullness K k) {
        return (K) com.google.common.collect.Maps.keyOrNull(lowerEntry(k));
    }

    @Override // java.util.NavigableMap
    @javax.annotation.CheckForNull
    public java.util.Map.Entry<K, V> floorEntry(@com.google.common.collect.ParametricNullness K k) {
        return delegate().floorEntry(k);
    }

    @javax.annotation.CheckForNull
    protected java.util.Map.Entry<K, V> standardFloorEntry(@com.google.common.collect.ParametricNullness K k) {
        return headMap(k, true).lastEntry();
    }

    @Override // java.util.NavigableMap
    @javax.annotation.CheckForNull
    public K floorKey(@com.google.common.collect.ParametricNullness K k) {
        return delegate().floorKey(k);
    }

    @javax.annotation.CheckForNull
    protected K standardFloorKey(@com.google.common.collect.ParametricNullness K k) {
        return (K) com.google.common.collect.Maps.keyOrNull(floorEntry(k));
    }

    @Override // java.util.NavigableMap
    @javax.annotation.CheckForNull
    public java.util.Map.Entry<K, V> ceilingEntry(@com.google.common.collect.ParametricNullness K k) {
        return delegate().ceilingEntry(k);
    }

    @javax.annotation.CheckForNull
    protected java.util.Map.Entry<K, V> standardCeilingEntry(@com.google.common.collect.ParametricNullness K k) {
        return tailMap(k, true).firstEntry();
    }

    @Override // java.util.NavigableMap
    @javax.annotation.CheckForNull
    public K ceilingKey(@com.google.common.collect.ParametricNullness K k) {
        return delegate().ceilingKey(k);
    }

    @javax.annotation.CheckForNull
    protected K standardCeilingKey(@com.google.common.collect.ParametricNullness K k) {
        return (K) com.google.common.collect.Maps.keyOrNull(ceilingEntry(k));
    }

    @Override // java.util.NavigableMap
    @javax.annotation.CheckForNull
    public java.util.Map.Entry<K, V> higherEntry(@com.google.common.collect.ParametricNullness K k) {
        return delegate().higherEntry(k);
    }

    @javax.annotation.CheckForNull
    protected java.util.Map.Entry<K, V> standardHigherEntry(@com.google.common.collect.ParametricNullness K k) {
        return tailMap(k, false).firstEntry();
    }

    @Override // java.util.NavigableMap
    @javax.annotation.CheckForNull
    public K higherKey(@com.google.common.collect.ParametricNullness K k) {
        return delegate().higherKey(k);
    }

    @javax.annotation.CheckForNull
    protected K standardHigherKey(@com.google.common.collect.ParametricNullness K k) {
        return (K) com.google.common.collect.Maps.keyOrNull(higherEntry(k));
    }

    @Override // java.util.NavigableMap
    @javax.annotation.CheckForNull
    public java.util.Map.Entry<K, V> firstEntry() {
        return delegate().firstEntry();
    }

    @javax.annotation.CheckForNull
    protected java.util.Map.Entry<K, V> standardFirstEntry() {
        return (java.util.Map.Entry) com.google.common.collect.Iterables.getFirst(entrySet(), null);
    }

    protected K standardFirstKey() {
        java.util.Map.Entry<K, V> entryFirstEntry = firstEntry();
        if (entryFirstEntry == null) {
            throw new java.util.NoSuchElementException();
        }
        return entryFirstEntry.getKey();
    }

    @Override // java.util.NavigableMap
    @javax.annotation.CheckForNull
    public java.util.Map.Entry<K, V> lastEntry() {
        return delegate().lastEntry();
    }

    @javax.annotation.CheckForNull
    protected java.util.Map.Entry<K, V> standardLastEntry() {
        return (java.util.Map.Entry) com.google.common.collect.Iterables.getFirst(descendingMap().entrySet(), null);
    }

    protected K standardLastKey() {
        java.util.Map.Entry<K, V> entryLastEntry = lastEntry();
        if (entryLastEntry == null) {
            throw new java.util.NoSuchElementException();
        }
        return entryLastEntry.getKey();
    }

    @Override // java.util.NavigableMap
    @javax.annotation.CheckForNull
    public java.util.Map.Entry<K, V> pollFirstEntry() {
        return delegate().pollFirstEntry();
    }

    @javax.annotation.CheckForNull
    protected java.util.Map.Entry<K, V> standardPollFirstEntry() {
        return (java.util.Map.Entry) com.google.common.collect.Iterators.pollNext(entrySet().iterator());
    }

    @Override // java.util.NavigableMap
    @javax.annotation.CheckForNull
    public java.util.Map.Entry<K, V> pollLastEntry() {
        return delegate().pollLastEntry();
    }

    @javax.annotation.CheckForNull
    protected java.util.Map.Entry<K, V> standardPollLastEntry() {
        return (java.util.Map.Entry) com.google.common.collect.Iterators.pollNext(descendingMap().entrySet().iterator());
    }

    @Override // java.util.NavigableMap
    public java.util.NavigableMap<K, V> descendingMap() {
        return delegate().descendingMap();
    }

    protected class StandardDescendingMap extends com.google.common.collect.Maps.DescendingMap<K, V> {
        @Override // com.google.common.collect.Maps.DescendingMap
        java.util.NavigableMap<K, V> forward() {
            return com.google.common.collect.ForwardingNavigableMap.this;
        }

        public StandardDescendingMap() {
        }

        @Override // com.google.common.collect.Maps.DescendingMap
        protected java.util.Iterator<java.util.Map.Entry<K, V>> entryIterator() {
            return new java.util.Iterator<java.util.Map.Entry<K, V>>() { // from class: com.google.common.collect.ForwardingNavigableMap.StandardDescendingMap.1

                @javax.annotation.CheckForNull
                private java.util.Map.Entry<K, V> nextOrNull;

                @javax.annotation.CheckForNull
                private java.util.Map.Entry<K, V> toRemove = null;

                @Override // java.util.Iterator
                public boolean hasNext() {
                    return this.nextOrNull != null;
                }

                {
                    this.nextOrNull = com.google.common.collect.ForwardingNavigableMap.StandardDescendingMap.this.forward().lastEntry();
                }

                @Override // java.util.Iterator
                public java.util.Map.Entry<K, V> next() {
                    java.util.Map.Entry<K, V> entry = this.nextOrNull;
                    if (entry == null) {
                        throw new java.util.NoSuchElementException();
                    }
                    this.toRemove = entry;
                    this.nextOrNull = com.google.common.collect.ForwardingNavigableMap.StandardDescendingMap.this.forward().lowerEntry(this.nextOrNull.getKey());
                    return entry;
                }

                @Override // java.util.Iterator
                public void remove() {
                    if (this.toRemove == null) {
                        throw new java.lang.IllegalStateException("no calls to next() since the last call to remove()");
                    }
                    com.google.common.collect.ForwardingNavigableMap.StandardDescendingMap.this.forward().remove(this.toRemove.getKey());
                    this.toRemove = null;
                }
            };
        }
    }

    @Override // java.util.NavigableMap
    public java.util.NavigableSet<K> navigableKeySet() {
        return delegate().navigableKeySet();
    }

    protected class StandardNavigableKeySet extends com.google.common.collect.Maps.NavigableKeySet<K, V> {
        public StandardNavigableKeySet(com.google.common.collect.ForwardingNavigableMap forwardingNavigableMap) {
            super(forwardingNavigableMap);
        }
    }

    @Override // java.util.NavigableMap
    public java.util.NavigableSet<K> descendingKeySet() {
        return delegate().descendingKeySet();
    }

    protected java.util.NavigableSet<K> standardDescendingKeySet() {
        return descendingMap().navigableKeySet();
    }

    @Override // com.google.common.collect.ForwardingSortedMap
    protected java.util.SortedMap<K, V> standardSubMap(@com.google.common.collect.ParametricNullness K k, @com.google.common.collect.ParametricNullness K k2) {
        return subMap(k, true, k2, false);
    }

    @Override // java.util.NavigableMap
    public java.util.NavigableMap<K, V> subMap(@com.google.common.collect.ParametricNullness K k, boolean z, @com.google.common.collect.ParametricNullness K k2, boolean z2) {
        return delegate().subMap(k, z, k2, z2);
    }

    @Override // java.util.NavigableMap
    public java.util.NavigableMap<K, V> headMap(@com.google.common.collect.ParametricNullness K k, boolean z) {
        return delegate().headMap(k, z);
    }

    @Override // java.util.NavigableMap
    public java.util.NavigableMap<K, V> tailMap(@com.google.common.collect.ParametricNullness K k, boolean z) {
        return delegate().tailMap(k, z);
    }

    protected java.util.SortedMap<K, V> standardHeadMap(@com.google.common.collect.ParametricNullness K k) {
        return headMap(k, false);
    }

    protected java.util.SortedMap<K, V> standardTailMap(@com.google.common.collect.ParametricNullness K k) {
        return tailMap(k, true);
    }
}
