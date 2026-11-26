package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.collect.ElementTypesAreNonnullByDefault
final class FilteredMultimapValues<K, V> extends java.util.AbstractCollection<V> {
    private final com.google.common.collect.FilteredMultimap<K, V> multimap;

    FilteredMultimapValues(com.google.common.collect.FilteredMultimap<K, V> filteredMultimap) {
        this.multimap = (com.google.common.collect.FilteredMultimap) com.google.common.base.Preconditions.checkNotNull(filteredMultimap);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public java.util.Iterator<V> iterator() {
        return com.google.common.collect.Maps.valueIterator(this.multimap.entries().iterator());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(@javax.annotation.CheckForNull java.lang.Object obj) {
        return this.multimap.containsValue(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return this.multimap.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(@javax.annotation.CheckForNull java.lang.Object obj) {
        com.google.common.base.Predicate<? super java.util.Map.Entry<K, V>> predicateEntryPredicate = this.multimap.entryPredicate();
        java.util.Iterator<java.util.Map.Entry<K, V>> it = this.multimap.unfiltered().entries().iterator();
        while (it.hasNext()) {
            java.util.Map.Entry<K, V> next = it.next();
            if (predicateEntryPredicate.apply(next) && com.google.common.base.Objects.equal(next.getValue(), obj)) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(java.util.Collection<?> collection) {
        return com.google.common.collect.Iterables.removeIf(this.multimap.unfiltered().entries(), com.google.common.base.Predicates.and(this.multimap.entryPredicate(), com.google.common.collect.Maps.valuePredicateOnEntries(com.google.common.base.Predicates.in(collection))));
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(java.util.Collection<?> collection) {
        return com.google.common.collect.Iterables.removeIf(this.multimap.unfiltered().entries(), com.google.common.base.Predicates.and(this.multimap.entryPredicate(), com.google.common.collect.Maps.valuePredicateOnEntries(com.google.common.base.Predicates.not(com.google.common.base.Predicates.in(collection)))));
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.multimap.clear();
    }
}
