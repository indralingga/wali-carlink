package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.collect.ElementTypesAreNonnullByDefault
public interface BiMap<K, V> extends java.util.Map<K, V> {
    @javax.annotation.CheckForNull
    V forcePut(@com.google.common.collect.ParametricNullness K k, @com.google.common.collect.ParametricNullness V v);

    com.google.common.collect.BiMap<V, K> inverse();

    @javax.annotation.CheckForNull
    V put(@com.google.common.collect.ParametricNullness K k, @com.google.common.collect.ParametricNullness V v);

    void putAll(java.util.Map<? extends K, ? extends V> map);

    @Override // com.google.common.collect.BiMap
    java.util.Set<V> values();
}
