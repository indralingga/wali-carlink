package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.collect.ElementTypesAreNonnullByDefault
public interface Multiset<E> extends java.util.Collection<E> {

    public interface Entry<E> {
        boolean equals(@javax.annotation.CheckForNull java.lang.Object obj);

        int getCount();

        @com.google.common.collect.ParametricNullness
        E getElement();

        int hashCode();

        java.lang.String toString();
    }

    int add(@com.google.common.collect.ParametricNullness E e, int i);

    boolean add(@com.google.common.collect.ParametricNullness E e);

    boolean contains(@javax.annotation.CheckForNull java.lang.Object obj);

    @Override // java.util.Collection
    boolean containsAll(java.util.Collection<?> collection);

    int count(@javax.annotation.CheckForNull java.lang.Object obj);

    java.util.Set<E> elementSet();

    java.util.Set<com.google.common.collect.Multiset.Entry<E>> entrySet();

    boolean equals(@javax.annotation.CheckForNull java.lang.Object obj);

    int hashCode();

    java.util.Iterator<E> iterator();

    int remove(@javax.annotation.CheckForNull java.lang.Object obj, int i);

    boolean remove(@javax.annotation.CheckForNull java.lang.Object obj);

    boolean removeAll(java.util.Collection<?> collection);

    boolean retainAll(java.util.Collection<?> collection);

    int setCount(@com.google.common.collect.ParametricNullness E e, int i);

    boolean setCount(@com.google.common.collect.ParametricNullness E e, int i, int i2);

    int size();

    java.lang.String toString();
}
