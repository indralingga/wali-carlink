package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
@com.google.errorprone.annotations.DoNotMock("Use ImmutableTable, HashBasedTable, or another implementation")
@com.google.common.collect.ElementTypesAreNonnullByDefault
public interface Table<R, C, V> {

    public interface Cell<R, C, V> {
        boolean equals(@javax.annotation.CheckForNull java.lang.Object obj);

        @com.google.common.collect.ParametricNullness
        C getColumnKey();

        @com.google.common.collect.ParametricNullness
        R getRowKey();

        @com.google.common.collect.ParametricNullness
        V getValue();

        int hashCode();
    }

    java.util.Set<com.google.common.collect.Table.Cell<R, C, V>> cellSet();

    void clear();

    java.util.Map<R, V> column(@com.google.common.collect.ParametricNullness C c);

    java.util.Set<C> columnKeySet();

    java.util.Map<C, java.util.Map<R, V>> columnMap();

    boolean contains(@javax.annotation.CheckForNull java.lang.Object obj, @javax.annotation.CheckForNull java.lang.Object obj2);

    boolean containsColumn(@javax.annotation.CheckForNull java.lang.Object obj);

    boolean containsRow(@javax.annotation.CheckForNull java.lang.Object obj);

    boolean containsValue(@javax.annotation.CheckForNull java.lang.Object obj);

    boolean equals(@javax.annotation.CheckForNull java.lang.Object obj);

    @javax.annotation.CheckForNull
    V get(@javax.annotation.CheckForNull java.lang.Object obj, @javax.annotation.CheckForNull java.lang.Object obj2);

    int hashCode();

    boolean isEmpty();

    @javax.annotation.CheckForNull
    V put(@com.google.common.collect.ParametricNullness R r, @com.google.common.collect.ParametricNullness C c, @com.google.common.collect.ParametricNullness V v);

    void putAll(com.google.common.collect.Table<? extends R, ? extends C, ? extends V> table);

    @javax.annotation.CheckForNull
    V remove(@javax.annotation.CheckForNull java.lang.Object obj, @javax.annotation.CheckForNull java.lang.Object obj2);

    java.util.Map<C, V> row(@com.google.common.collect.ParametricNullness R r);

    java.util.Set<R> rowKeySet();

    java.util.Map<R, java.util.Map<C, V>> rowMap();

    int size();

    java.util.Collection<V> values();
}
