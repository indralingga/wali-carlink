package com.google.common.primitives;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.primitives.ElementTypesAreNonnullByDefault
@com.google.errorprone.annotations.Immutable
public final class ImmutableDoubleArray implements java.io.Serializable {
    private static final com.google.common.primitives.ImmutableDoubleArray EMPTY = new com.google.common.primitives.ImmutableDoubleArray(new double[0]);
    private final double[] array;
    private final int end;
    private final transient int start;

    public static com.google.common.primitives.ImmutableDoubleArray of() {
        return EMPTY;
    }

    public boolean isEmpty() {
        return this.end == this.start;
    }

    public int length() {
        return this.end - this.start;
    }

    public static com.google.common.primitives.ImmutableDoubleArray of(double d) {
        return new com.google.common.primitives.ImmutableDoubleArray(new double[]{d});
    }

    public static com.google.common.primitives.ImmutableDoubleArray of(double d, double d2) {
        return new com.google.common.primitives.ImmutableDoubleArray(new double[]{d, d2});
    }

    public static com.google.common.primitives.ImmutableDoubleArray of(double d, double d2, double d3) {
        return new com.google.common.primitives.ImmutableDoubleArray(new double[]{d, d2, d3});
    }

    public static com.google.common.primitives.ImmutableDoubleArray of(double d, double d2, double d3, double d4) {
        return new com.google.common.primitives.ImmutableDoubleArray(new double[]{d, d2, d3, d4});
    }

    public static com.google.common.primitives.ImmutableDoubleArray of(double d, double d2, double d3, double d4, double d5) {
        return new com.google.common.primitives.ImmutableDoubleArray(new double[]{d, d2, d3, d4, d5});
    }

    public static com.google.common.primitives.ImmutableDoubleArray of(double d, double d2, double d3, double d4, double d5, double d6) {
        return new com.google.common.primitives.ImmutableDoubleArray(new double[]{d, d2, d3, d4, d5, d6});
    }

    public static com.google.common.primitives.ImmutableDoubleArray of(double d, double... dArr) {
        com.google.common.base.Preconditions.checkArgument(dArr.length <= 2147483646, "the total number of elements must fit in an int");
        double[] dArr2 = new double[dArr.length + 1];
        dArr2[0] = d;
        java.lang.System.arraycopy(dArr, 0, dArr2, 1, dArr.length);
        return new com.google.common.primitives.ImmutableDoubleArray(dArr2);
    }

    public static com.google.common.primitives.ImmutableDoubleArray copyOf(double[] dArr) {
        return dArr.length == 0 ? EMPTY : new com.google.common.primitives.ImmutableDoubleArray(java.util.Arrays.copyOf(dArr, dArr.length));
    }

    public static com.google.common.primitives.ImmutableDoubleArray copyOf(java.util.Collection<java.lang.Double> collection) {
        return collection.isEmpty() ? EMPTY : new com.google.common.primitives.ImmutableDoubleArray(com.google.common.primitives.Doubles.toArray(collection));
    }

    public static com.google.common.primitives.ImmutableDoubleArray copyOf(java.lang.Iterable<java.lang.Double> iterable) {
        if (iterable instanceof java.util.Collection) {
            return copyOf((java.util.Collection<java.lang.Double>) iterable);
        }
        return builder().addAll(iterable).build();
    }

    public static com.google.common.primitives.ImmutableDoubleArray.Builder builder(int i) {
        com.google.common.base.Preconditions.checkArgument(i >= 0, "Invalid initialCapacity: %s", i);
        return new com.google.common.primitives.ImmutableDoubleArray.Builder(i);
    }

    public static com.google.common.primitives.ImmutableDoubleArray.Builder builder() {
        return new com.google.common.primitives.ImmutableDoubleArray.Builder(10);
    }

    public static final class Builder {
        private double[] array;
        private int count = 0;

        Builder(int i) {
            this.array = new double[i];
        }

        public com.google.common.primitives.ImmutableDoubleArray.Builder add(double d) {
            ensureRoomFor(1);
            double[] dArr = this.array;
            int i = this.count;
            dArr[i] = d;
            this.count = i + 1;
            return this;
        }

        public com.google.common.primitives.ImmutableDoubleArray.Builder addAll(double[] dArr) {
            ensureRoomFor(dArr.length);
            java.lang.System.arraycopy(dArr, 0, this.array, this.count, dArr.length);
            this.count += dArr.length;
            return this;
        }

        public com.google.common.primitives.ImmutableDoubleArray.Builder addAll(java.lang.Iterable<java.lang.Double> iterable) {
            if (iterable instanceof java.util.Collection) {
                return addAll((java.util.Collection<java.lang.Double>) iterable);
            }
            java.util.Iterator<java.lang.Double> it = iterable.iterator();
            while (it.hasNext()) {
                add(it.next().doubleValue());
            }
            return this;
        }

        public com.google.common.primitives.ImmutableDoubleArray.Builder addAll(java.util.Collection<java.lang.Double> collection) {
            ensureRoomFor(collection.size());
            for (java.lang.Double d : collection) {
                double[] dArr = this.array;
                int i = this.count;
                this.count = i + 1;
                dArr[i] = d.doubleValue();
            }
            return this;
        }

        public com.google.common.primitives.ImmutableDoubleArray.Builder addAll(com.google.common.primitives.ImmutableDoubleArray immutableDoubleArray) {
            ensureRoomFor(immutableDoubleArray.length());
            java.lang.System.arraycopy(immutableDoubleArray.array, immutableDoubleArray.start, this.array, this.count, immutableDoubleArray.length());
            this.count += immutableDoubleArray.length();
            return this;
        }

        private void ensureRoomFor(int i) {
            int i2 = this.count + i;
            double[] dArr = this.array;
            if (i2 > dArr.length) {
                this.array = java.util.Arrays.copyOf(dArr, expandedCapacity(dArr.length, i2));
            }
        }

        private static int expandedCapacity(int i, int i2) {
            if (i2 < 0) {
                throw new java.lang.AssertionError("cannot store more than MAX_VALUE elements");
            }
            int iHighestOneBit = i + (i >> 1) + 1;
            if (iHighestOneBit < i2) {
                iHighestOneBit = java.lang.Integer.highestOneBit(i2 - 1) << 1;
            }
            if (iHighestOneBit < 0) {
                return Integer.MAX_VALUE;
            }
            return iHighestOneBit;
        }

        @com.google.errorprone.annotations.CheckReturnValue
        public com.google.common.primitives.ImmutableDoubleArray build() {
            if (this.count == 0) {
                return com.google.common.primitives.ImmutableDoubleArray.EMPTY;
            }
            return new com.google.common.primitives.ImmutableDoubleArray(this.array, 0, this.count);
        }
    }

    private ImmutableDoubleArray(double[] dArr) {
        this(dArr, 0, dArr.length);
    }

    private ImmutableDoubleArray(double[] dArr, int i, int i2) {
        this.array = dArr;
        this.start = i;
        this.end = i2;
    }

    public double get(int i) {
        com.google.common.base.Preconditions.checkElementIndex(i, length());
        return this.array[this.start + i];
    }

    public int indexOf(double d) {
        for (int i = this.start; i < this.end; i++) {
            if (areEqual(this.array[i], d)) {
                return i - this.start;
            }
        }
        return -1;
    }

    public int lastIndexOf(double d) {
        int i = this.end;
        do {
            i--;
            if (i < this.start) {
                return -1;
            }
        } while (!areEqual(this.array[i], d));
        return i - this.start;
    }

    public boolean contains(double d) {
        return indexOf(d) >= 0;
    }

    public double[] toArray() {
        return java.util.Arrays.copyOfRange(this.array, this.start, this.end);
    }

    public com.google.common.primitives.ImmutableDoubleArray subArray(int i, int i2) {
        com.google.common.base.Preconditions.checkPositionIndexes(i, i2, length());
        if (i == i2) {
            return EMPTY;
        }
        double[] dArr = this.array;
        int i3 = this.start;
        return new com.google.common.primitives.ImmutableDoubleArray(dArr, i + i3, i3 + i2);
    }

    public java.util.List<java.lang.Double> asList() {
        return new com.google.common.primitives.ImmutableDoubleArray.AsList();
    }

    static class AsList extends java.util.AbstractList<java.lang.Double> implements java.util.RandomAccess, java.io.Serializable {
        private final com.google.common.primitives.ImmutableDoubleArray parent;

        private AsList(com.google.common.primitives.ImmutableDoubleArray immutableDoubleArray) {
            this.parent = immutableDoubleArray;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.parent.length();
        }

        @Override // java.util.AbstractList, java.util.List
        public java.lang.Double get(int i) {
            return java.lang.Double.valueOf(this.parent.get(i));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(@javax.annotation.CheckForNull java.lang.Object obj) {
            return indexOf(obj) >= 0;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(@javax.annotation.CheckForNull java.lang.Object obj) {
            if (obj instanceof java.lang.Double) {
                return this.parent.indexOf(((java.lang.Double) obj).doubleValue());
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(@javax.annotation.CheckForNull java.lang.Object obj) {
            if (obj instanceof java.lang.Double) {
                return this.parent.lastIndexOf(((java.lang.Double) obj).doubleValue());
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public java.util.List<java.lang.Double> subList(int i, int i2) {
            return this.parent.subArray(i, i2).asList();
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(@javax.annotation.CheckForNull java.lang.Object obj) {
            if (obj instanceof com.google.common.primitives.ImmutableDoubleArray.AsList) {
                return this.parent.equals(((com.google.common.primitives.ImmutableDoubleArray.AsList) obj).parent);
            }
            if (!(obj instanceof java.util.List)) {
                return false;
            }
            java.util.List list = (java.util.List) obj;
            if (size() != list.size()) {
                return false;
            }
            int i = this.parent.start;
            for (java.lang.Object obj2 : list) {
                if (obj2 instanceof java.lang.Double) {
                    int i2 = i + 1;
                    if (com.google.common.primitives.ImmutableDoubleArray.areEqual(this.parent.array[i], ((java.lang.Double) obj2).doubleValue())) {
                        i = i2;
                    }
                }
                return false;
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            return this.parent.hashCode();
        }

        @Override // java.util.AbstractCollection
        public java.lang.String toString() {
            return this.parent.toString();
        }
    }

    public boolean equals(@javax.annotation.CheckForNull java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof com.google.common.primitives.ImmutableDoubleArray)) {
            return false;
        }
        com.google.common.primitives.ImmutableDoubleArray immutableDoubleArray = (com.google.common.primitives.ImmutableDoubleArray) obj;
        if (length() != immutableDoubleArray.length()) {
            return false;
        }
        for (int i = 0; i < length(); i++) {
            if (!areEqual(get(i), immutableDoubleArray.get(i))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean areEqual(double d, double d2) {
        return java.lang.Double.doubleToLongBits(d) == java.lang.Double.doubleToLongBits(d2);
    }

    public int hashCode() {
        int iHashCode = 1;
        for (int i = this.start; i < this.end; i++) {
            iHashCode = (iHashCode * 31) + com.google.common.primitives.Doubles.hashCode(this.array[i]);
        }
        return iHashCode;
    }

    public java.lang.String toString() {
        if (isEmpty()) {
            return okhttp3.HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder(length() * 5);
        sb.append('[').append(this.array[this.start]);
        int i = this.start;
        while (true) {
            i++;
            if (i < this.end) {
                sb.append(", ").append(this.array[i]);
            } else {
                sb.append(']');
                return sb.toString();
            }
        }
    }

    public com.google.common.primitives.ImmutableDoubleArray trimmed() {
        return isPartialView() ? new com.google.common.primitives.ImmutableDoubleArray(toArray()) : this;
    }

    private boolean isPartialView() {
        return this.start > 0 || this.end < this.array.length;
    }

    java.lang.Object writeReplace() {
        return trimmed();
    }

    java.lang.Object readResolve() {
        return isEmpty() ? EMPTY : this;
    }
}
