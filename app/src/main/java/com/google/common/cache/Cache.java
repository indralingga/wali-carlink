package com.google.common.cache;

/* JADX INFO: loaded from: classes2.dex */
@com.google.errorprone.annotations.DoNotMock("Use CacheBuilder.newBuilder().build()")
@com.google.common.cache.ElementTypesAreNonnullByDefault
public interface Cache<K, V> {
    @com.google.errorprone.annotations.CheckReturnValue
    java.util.concurrent.ConcurrentMap<K, V> asMap();

    void cleanUp();

    V get(K k, java.util.concurrent.Callable<? extends V> callable) throws java.util.concurrent.ExecutionException;

    com.google.common.collect.ImmutableMap<K, V> getAllPresent(java.lang.Iterable<? extends java.lang.Object> iterable);

    @javax.annotation.CheckForNull
    V getIfPresent(java.lang.Object obj);

    void invalidate(java.lang.Object obj);

    void invalidateAll();

    void invalidateAll(java.lang.Iterable<? extends java.lang.Object> iterable);

    void put(K k, V v);

    void putAll(java.util.Map<? extends K, ? extends V> map);

    @com.google.errorprone.annotations.CheckReturnValue
    long size();

    @com.google.errorprone.annotations.CheckReturnValue
    com.google.common.cache.CacheStats stats();
}
