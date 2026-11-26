package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.collect.ElementTypesAreNonnullByDefault
public final class Comparators {
    private Comparators() {
    }

    public static <T, S extends T> java.util.Comparator<java.lang.Iterable<S>> lexicographical(java.util.Comparator<T> comparator) {
        return new com.google.common.collect.LexicographicalOrdering((java.util.Comparator) com.google.common.base.Preconditions.checkNotNull(comparator));
    }

    public static <T> boolean isInOrder(java.lang.Iterable<? extends T> iterable, java.util.Comparator<T> comparator) {
        com.google.common.base.Preconditions.checkNotNull(comparator);
        java.util.Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return true;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (comparator.compare(next, next2) > 0) {
                return false;
            }
            next = next2;
        }
        return true;
    }

    public static <T> boolean isInStrictOrder(java.lang.Iterable<? extends T> iterable, java.util.Comparator<T> comparator) {
        com.google.common.base.Preconditions.checkNotNull(comparator);
        java.util.Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return true;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (comparator.compare(next, next2) >= 0) {
                return false;
            }
            next = next2;
        }
        return true;
    }

    public static <T extends java.lang.Comparable<? super T>> T min(T t, T t2) {
        return t.compareTo(t2) <= 0 ? t : t2;
    }

    @com.google.common.collect.ParametricNullness
    public static <T> T min(@com.google.common.collect.ParametricNullness T t, @com.google.common.collect.ParametricNullness T t2, java.util.Comparator<T> comparator) {
        return comparator.compare(t, t2) <= 0 ? t : t2;
    }

    public static <T extends java.lang.Comparable<? super T>> T max(T t, T t2) {
        return t.compareTo(t2) >= 0 ? t : t2;
    }

    @com.google.common.collect.ParametricNullness
    public static <T> T max(@com.google.common.collect.ParametricNullness T t, @com.google.common.collect.ParametricNullness T t2, java.util.Comparator<T> comparator) {
        return comparator.compare(t, t2) >= 0 ? t : t2;
    }
}
