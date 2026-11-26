package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.collect.ElementTypesAreNonnullByDefault
public abstract class AbstractSequentialIterator<T> extends com.google.common.collect.UnmodifiableIterator<T> {

    @javax.annotation.CheckForNull
    private T nextOrNull;

    @javax.annotation.CheckForNull
    protected abstract T computeNext(T t);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.nextOrNull != null;
    }

    protected AbstractSequentialIterator(@javax.annotation.CheckForNull T t) {
        this.nextOrNull = t;
    }

    @Override // java.util.Iterator
    public final T next() {
        T t = this.nextOrNull;
        if (t == null) {
            throw new java.util.NoSuchElementException();
        }
        this.nextOrNull = computeNext(t);
        return t;
    }
}
