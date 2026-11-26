package com.google.common.graph;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.graph.ElementTypesAreNonnullByDefault
class MapIteratorCache<K, V> {
    private final java.util.Map<K, V> backingMap;

    @javax.annotation.CheckForNull
    private volatile transient java.util.Map.Entry<K, V> cacheEntry;

    void clearCache() {
        this.cacheEntry = null;
    }

    MapIteratorCache(java.util.Map<K, V> map) {
        this.backingMap = (java.util.Map) com.google.common.base.Preconditions.checkNotNull(map);
    }

    @javax.annotation.CheckForNull
    final V put(K k, V v) {
        com.google.common.base.Preconditions.checkNotNull(k);
        com.google.common.base.Preconditions.checkNotNull(v);
        clearCache();
        return this.backingMap.put(k, v);
    }

    @javax.annotation.CheckForNull
    final V remove(java.lang.Object obj) {
        com.google.common.base.Preconditions.checkNotNull(obj);
        clearCache();
        return this.backingMap.remove(obj);
    }

    final void clear() {
        clearCache();
        this.backingMap.clear();
    }

    @javax.annotation.CheckForNull
    V get(java.lang.Object obj) {
        com.google.common.base.Preconditions.checkNotNull(obj);
        V ifCached = getIfCached(obj);
        return ifCached == null ? getWithoutCaching(obj) : ifCached;
    }

    @javax.annotation.CheckForNull
    final V getWithoutCaching(java.lang.Object obj) {
        com.google.common.base.Preconditions.checkNotNull(obj);
        return this.backingMap.get(obj);
    }

    final boolean containsKey(@javax.annotation.CheckForNull java.lang.Object obj) {
        return getIfCached(obj) != null || this.backingMap.containsKey(obj);
    }

    final java.util.Set<K> unmodifiableKeySet() {
        return new java.util.AbstractSet<K>() { // from class: com.google.common.graph.MapIteratorCache.1
            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public com.google.common.collect.UnmodifiableIterator<K> iterator() {
                final java.util.Iterator<java.util.Map.Entry<K, V>> it = com.google.common.graph.MapIteratorCache.this.backingMap.entrySet().iterator();
                return new com.google.common.collect.UnmodifiableIterator<K>() { // from class: com.google.common.graph.MapIteratorCache.1.1
                    @Override // java.util.Iterator
                    public boolean hasNext() {
                        return it.hasNext();
                    }

                    @Override // java.util.Iterator
                    public K next() {
                        java.util.Map.Entry entry = (java.util.Map.Entry) it.next();
                        com.google.common.graph.MapIteratorCache.this.cacheEntry = entry;
                        return (K) entry.getKey();
                    }
                };
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return com.google.common.graph.MapIteratorCache.this.backingMap.size();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(@javax.annotation.CheckForNull java.lang.Object obj) {
                return com.google.common.graph.MapIteratorCache.this.containsKey(obj);
            }
        };
    }

    @javax.annotation.CheckForNull
    V getIfCached(@javax.annotation.CheckForNull java.lang.Object obj) {
        java.util.Map.Entry<K, V> entry = this.cacheEntry;
        if (entry == null || entry.getKey() != obj) {
            return null;
        }
        return entry.getValue();
    }
}
