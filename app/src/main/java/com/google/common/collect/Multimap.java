package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
@com.google.errorprone.annotations.DoNotMock("Use ImmutableMultimap, HashMultimap, or another implementation")
@com.google.common.collect.ElementTypesAreNonnullByDefault
public interface Multimap<K, V> {
    java.util.Map<K, java.util.Collection<V>> asMap();

    void clear();

    boolean containsEntry(@javax.annotation.CheckForNull java.lang.Object obj, @javax.annotation.CheckForNull java.lang.Object obj2);

    boolean containsKey(@javax.annotation.CheckForNull java.lang.Object obj);

    boolean containsValue(@javax.annotation.CheckForNull java.lang.Object obj);

    java.util.Collection<java.util.Map.Entry<K, V>> entries();

    boolean equals(@javax.annotation.CheckForNull java.lang.Object obj);

    java.util.Collection<V> get(@com.google.common.collect.ParametricNullness K k);

    int hashCode();

    boolean isEmpty();

    java.util.Set<K> keySet();

    com.google.common.collect.Multiset<K> keys();

    boolean put(@com.google.common.collect.ParametricNullness K k, @com.google.common.collect.ParametricNullness V v);

    boolean putAll(com.google.common.collect.Multimap<? extends K, ? extends V> multimap);

    boolean putAll(@com.google.common.collect.ParametricNullness K k, java.lang.Iterable<? extends V> iterable);

    boolean remove(@javax.annotation.CheckForNull java.lang.Object obj, @javax.annotation.CheckForNull java.lang.Object obj2);

    java.util.Collection<V> removeAll(@javax.annotation.CheckForNull java.lang.Object obj);

    java.util.Collection<V> replaceValues(@com.google.common.collect.ParametricNullness K k, java.lang.Iterable<? extends V> iterable);

    int size();

    java.util.Collection<V> values();
}
