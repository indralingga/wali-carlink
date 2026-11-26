package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.collect.ElementTypesAreNonnullByDefault
abstract class TransformedListIterator<F, T> extends com.google.common.collect.TransformedIterator<F, T> implements java.util.ListIterator<T> {
    TransformedListIterator(java.util.ListIterator<? extends F> listIterator) {
        super(listIterator);
    }

    private java.util.ListIterator<? extends F> backingIterator() {
        return com.google.common.collect.Iterators.cast(this.backingIterator);
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return backingIterator().hasPrevious();
    }

    @Override // java.util.ListIterator
    @com.google.common.collect.ParametricNullness
    public final T previous() {
        return transform(backingIterator().previous());
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return backingIterator().nextIndex();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return backingIterator().previousIndex();
    }

    public void set(@com.google.common.collect.ParametricNullness T t) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public void add(@com.google.common.collect.ParametricNullness T t) {
        throw new java.lang.UnsupportedOperationException();
    }
}
