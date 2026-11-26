package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.collect.ElementTypesAreNonnullByDefault
final class CompoundOrdering<T> extends com.google.common.collect.Ordering<T> implements java.io.Serializable {
    private static final long serialVersionUID = 0;
    final java.util.Comparator<? super T>[] comparators;

    CompoundOrdering(java.util.Comparator<? super T> comparator, java.util.Comparator<? super T> comparator2) {
        this.comparators = new java.util.Comparator[]{comparator, comparator2};
    }

    CompoundOrdering(java.lang.Iterable<? extends java.util.Comparator<? super T>> iterable) {
        this.comparators = (java.util.Comparator[]) com.google.common.collect.Iterables.toArray(iterable, new java.util.Comparator[0]);
    }

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    public int compare(@com.google.common.collect.ParametricNullness T t, @com.google.common.collect.ParametricNullness T t2) {
        int i = 0;
        while (true) {
            java.util.Comparator<? super T>[] comparatorArr = this.comparators;
            if (i >= comparatorArr.length) {
                return 0;
            }
            int iCompare = comparatorArr[i].compare(t, t2);
            if (iCompare != 0) {
                return iCompare;
            }
            i++;
        }
    }

    @Override // java.util.Comparator
    public boolean equals(@javax.annotation.CheckForNull java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof com.google.common.collect.CompoundOrdering) {
            return java.util.Arrays.equals(this.comparators, ((com.google.common.collect.CompoundOrdering) obj).comparators);
        }
        return false;
    }

    public int hashCode() {
        return java.util.Arrays.hashCode(this.comparators);
    }

    public java.lang.String toString() {
        java.lang.String string = java.util.Arrays.toString(this.comparators);
        return new java.lang.StringBuilder(java.lang.String.valueOf(string).length() + 19).append("Ordering.compound(").append(string).append(")").toString();
    }
}
