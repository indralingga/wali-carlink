package com.google.common.primitives;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.primitives.ElementTypesAreNonnullByDefault
public final class Doubles extends com.google.common.primitives.DoublesMethodsForWeb {
    public static final int BYTES = 8;
    static final java.util.regex.Pattern FLOATING_POINT_PATTERN = fpPattern();

    public static boolean isFinite(double d) {
        return Double.NEGATIVE_INFINITY < d && d < Double.POSITIVE_INFINITY;
    }

    private Doubles() {
    }

    public static int hashCode(double d) {
        return java.lang.Double.valueOf(d).hashCode();
    }

    public static int compare(double d, double d2) {
        return java.lang.Double.compare(d, d2);
    }

    public static boolean contains(double[] dArr, double d) {
        for (double d2 : dArr) {
            if (d2 == d) {
                return true;
            }
        }
        return false;
    }

    public static int indexOf(double[] dArr, double d) {
        return indexOf(dArr, d, 0, dArr.length);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int indexOf(double[] dArr, double d, int i, int i2) {
        while (i < i2) {
            if (dArr[i] == d) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static int indexOf(double[] dArr, double[] dArr2) {
        com.google.common.base.Preconditions.checkNotNull(dArr, "array");
        com.google.common.base.Preconditions.checkNotNull(dArr2, androidx.constraintlayout.core.motion.utils.TypedValues.AttributesType.S_TARGET);
        if (dArr2.length == 0) {
            return 0;
        }
        for (int i = 0; i < (dArr.length - dArr2.length) + 1; i++) {
            for (int i2 = 0; i2 < dArr2.length; i2++) {
                if (dArr[i + i2] != dArr2[i2]) {
                }
            }
            return i;
        }
        return -1;
    }

    public static int lastIndexOf(double[] dArr, double d) {
        return lastIndexOf(dArr, d, 0, dArr.length);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int lastIndexOf(double[] dArr, double d, int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            if (dArr[i3] == d) {
                return i3;
            }
        }
        return -1;
    }

    public static double min(double... dArr) {
        com.google.common.base.Preconditions.checkArgument(dArr.length > 0);
        double dMin = dArr[0];
        for (int i = 1; i < dArr.length; i++) {
            dMin = java.lang.Math.min(dMin, dArr[i]);
        }
        return dMin;
    }

    public static double max(double... dArr) {
        com.google.common.base.Preconditions.checkArgument(dArr.length > 0);
        double dMax = dArr[0];
        for (int i = 1; i < dArr.length; i++) {
            dMax = java.lang.Math.max(dMax, dArr[i]);
        }
        return dMax;
    }

    public static double constrainToRange(double d, double d2, double d3) {
        if (d2 <= d3) {
            return java.lang.Math.min(java.lang.Math.max(d, d2), d3);
        }
        throw new java.lang.IllegalArgumentException(com.google.common.base.Strings.lenientFormat("min (%s) must be less than or equal to max (%s)", java.lang.Double.valueOf(d2), java.lang.Double.valueOf(d3)));
    }

    public static double[] concat(double[]... dArr) {
        int length = 0;
        for (double[] dArr2 : dArr) {
            length += dArr2.length;
        }
        double[] dArr3 = new double[length];
        int length2 = 0;
        for (double[] dArr4 : dArr) {
            java.lang.System.arraycopy(dArr4, 0, dArr3, length2, dArr4.length);
            length2 += dArr4.length;
        }
        return dArr3;
    }

    private static final class DoubleConverter extends com.google.common.base.Converter<java.lang.String, java.lang.Double> implements java.io.Serializable {
        static final com.google.common.primitives.Doubles.DoubleConverter INSTANCE = new com.google.common.primitives.Doubles.DoubleConverter();
        private static final long serialVersionUID = 1;

        private java.lang.Object readResolve() {
            return INSTANCE;
        }

        public java.lang.String toString() {
            return "Doubles.stringConverter()";
        }

        private DoubleConverter() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.base.Converter
        public java.lang.Double doForward(java.lang.String str) {
            return java.lang.Double.valueOf(str);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.base.Converter
        public java.lang.String doBackward(java.lang.Double d) {
            return d.toString();
        }
    }

    public static com.google.common.base.Converter<java.lang.String, java.lang.Double> stringConverter() {
        return com.google.common.primitives.Doubles.DoubleConverter.INSTANCE;
    }

    public static double[] ensureCapacity(double[] dArr, int i, int i2) {
        com.google.common.base.Preconditions.checkArgument(i >= 0, "Invalid minLength: %s", i);
        com.google.common.base.Preconditions.checkArgument(i2 >= 0, "Invalid padding: %s", i2);
        return dArr.length < i ? java.util.Arrays.copyOf(dArr, i + i2) : dArr;
    }

    public static java.lang.String join(java.lang.String str, double... dArr) {
        com.google.common.base.Preconditions.checkNotNull(str);
        if (dArr.length == 0) {
            return "";
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder(dArr.length * 12);
        sb.append(dArr[0]);
        for (int i = 1; i < dArr.length; i++) {
            sb.append(str).append(dArr[i]);
        }
        return sb.toString();
    }

    public static java.util.Comparator<double[]> lexicographicalComparator() {
        return com.google.common.primitives.Doubles.LexicographicalComparator.INSTANCE;
    }

    private enum LexicographicalComparator implements java.util.Comparator<double[]> {
        INSTANCE;

        @Override // java.lang.Enum
        public java.lang.String toString() {
            return "Doubles.lexicographicalComparator()";
        }

        @Override // java.util.Comparator
        public int compare(double[] dArr, double[] dArr2) {
            int iMin = java.lang.Math.min(dArr.length, dArr2.length);
            for (int i = 0; i < iMin; i++) {
                int iCompare = java.lang.Double.compare(dArr[i], dArr2[i]);
                if (iCompare != 0) {
                    return iCompare;
                }
            }
            return dArr.length - dArr2.length;
        }
    }

    public static void sortDescending(double[] dArr) {
        com.google.common.base.Preconditions.checkNotNull(dArr);
        sortDescending(dArr, 0, dArr.length);
    }

    public static void sortDescending(double[] dArr, int i, int i2) {
        com.google.common.base.Preconditions.checkNotNull(dArr);
        com.google.common.base.Preconditions.checkPositionIndexes(i, i2, dArr.length);
        java.util.Arrays.sort(dArr, i, i2);
        reverse(dArr, i, i2);
    }

    public static void reverse(double[] dArr) {
        com.google.common.base.Preconditions.checkNotNull(dArr);
        reverse(dArr, 0, dArr.length);
    }

    public static void reverse(double[] dArr, int i, int i2) {
        com.google.common.base.Preconditions.checkNotNull(dArr);
        com.google.common.base.Preconditions.checkPositionIndexes(i, i2, dArr.length);
        for (int i3 = i2 - 1; i < i3; i3--) {
            double d = dArr[i];
            dArr[i] = dArr[i3];
            dArr[i3] = d;
            i++;
        }
    }

    public static double[] toArray(java.util.Collection<? extends java.lang.Number> collection) {
        if (collection instanceof com.google.common.primitives.Doubles.DoubleArrayAsList) {
            return ((com.google.common.primitives.Doubles.DoubleArrayAsList) collection).toDoubleArray();
        }
        java.lang.Object[] array = collection.toArray();
        int length = array.length;
        double[] dArr = new double[length];
        for (int i = 0; i < length; i++) {
            dArr[i] = ((java.lang.Number) com.google.common.base.Preconditions.checkNotNull(array[i])).doubleValue();
        }
        return dArr;
    }

    public static java.util.List<java.lang.Double> asList(double... dArr) {
        if (dArr.length == 0) {
            return java.util.Collections.emptyList();
        }
        return new com.google.common.primitives.Doubles.DoubleArrayAsList(dArr);
    }

    private static class DoubleArrayAsList extends java.util.AbstractList<java.lang.Double> implements java.util.RandomAccess, java.io.Serializable {
        private static final long serialVersionUID = 0;
        final double[] array;
        final int end;
        final int start;

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.end - this.start;
        }

        DoubleArrayAsList(double[] dArr) {
            this(dArr, 0, dArr.length);
        }

        DoubleArrayAsList(double[] dArr, int i, int i2) {
            this.array = dArr;
            this.start = i;
            this.end = i2;
        }

        @Override // java.util.AbstractList, java.util.List
        public java.lang.Double get(int i) {
            com.google.common.base.Preconditions.checkElementIndex(i, size());
            return java.lang.Double.valueOf(this.array[this.start + i]);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(@javax.annotation.CheckForNull java.lang.Object obj) {
            return (obj instanceof java.lang.Double) && com.google.common.primitives.Doubles.indexOf(this.array, ((java.lang.Double) obj).doubleValue(), this.start, this.end) != -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(@javax.annotation.CheckForNull java.lang.Object obj) {
            int iIndexOf;
            if (!(obj instanceof java.lang.Double) || (iIndexOf = com.google.common.primitives.Doubles.indexOf(this.array, ((java.lang.Double) obj).doubleValue(), this.start, this.end)) < 0) {
                return -1;
            }
            return iIndexOf - this.start;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(@javax.annotation.CheckForNull java.lang.Object obj) {
            int iLastIndexOf;
            if (!(obj instanceof java.lang.Double) || (iLastIndexOf = com.google.common.primitives.Doubles.lastIndexOf(this.array, ((java.lang.Double) obj).doubleValue(), this.start, this.end)) < 0) {
                return -1;
            }
            return iLastIndexOf - this.start;
        }

        @Override // java.util.AbstractList, java.util.List
        public java.lang.Double set(int i, java.lang.Double d) {
            com.google.common.base.Preconditions.checkElementIndex(i, size());
            double[] dArr = this.array;
            int i2 = this.start;
            double d2 = dArr[i2 + i];
            dArr[i2 + i] = ((java.lang.Double) com.google.common.base.Preconditions.checkNotNull(d)).doubleValue();
            return java.lang.Double.valueOf(d2);
        }

        @Override // java.util.AbstractList, java.util.List
        public java.util.List<java.lang.Double> subList(int i, int i2) {
            com.google.common.base.Preconditions.checkPositionIndexes(i, i2, size());
            if (i == i2) {
                return java.util.Collections.emptyList();
            }
            double[] dArr = this.array;
            int i3 = this.start;
            return new com.google.common.primitives.Doubles.DoubleArrayAsList(dArr, i + i3, i3 + i2);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(@javax.annotation.CheckForNull java.lang.Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof com.google.common.primitives.Doubles.DoubleArrayAsList) {
                com.google.common.primitives.Doubles.DoubleArrayAsList doubleArrayAsList = (com.google.common.primitives.Doubles.DoubleArrayAsList) obj;
                int size = size();
                if (doubleArrayAsList.size() != size) {
                    return false;
                }
                for (int i = 0; i < size; i++) {
                    if (this.array[this.start + i] != doubleArrayAsList.array[doubleArrayAsList.start + i]) {
                        return false;
                    }
                }
                return true;
            }
            return super.equals(obj);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int iHashCode = 1;
            for (int i = this.start; i < this.end; i++) {
                iHashCode = (iHashCode * 31) + com.google.common.primitives.Doubles.hashCode(this.array[i]);
            }
            return iHashCode;
        }

        @Override // java.util.AbstractCollection
        public java.lang.String toString() {
            java.lang.StringBuilder sb = new java.lang.StringBuilder(size() * 12);
            sb.append('[').append(this.array[this.start]);
            int i = this.start;
            while (true) {
                i++;
                if (i < this.end) {
                    sb.append(", ").append(this.array[i]);
                } else {
                    return sb.append(']').toString();
                }
            }
        }

        double[] toDoubleArray() {
            return java.util.Arrays.copyOfRange(this.array, this.start, this.end);
        }
    }

    private static java.util.regex.Pattern fpPattern() {
        java.lang.String strConcat = "(?:\\d+#(?:\\.\\d*#)?|\\.\\d+#)".concat("(?:[eE][+-]?\\d+#)?[fFdD]?");
        java.lang.String string = new java.lang.StringBuilder("(?:[0-9a-fA-F]+#(?:\\.[0-9a-fA-F]*#)?|\\.[0-9a-fA-F]+#)".length() + 25).append("0[xX](?:[0-9a-fA-F]+#(?:\\.[0-9a-fA-F]*#)?|\\.[0-9a-fA-F]+#)[pP][+-]?\\d+#[fFdD]?").toString();
        return java.util.regex.Pattern.compile(new java.lang.StringBuilder(java.lang.String.valueOf(strConcat).length() + 23 + java.lang.String.valueOf(string).length()).append("[+-]?(?:NaN|Infinity|").append(strConcat).append("|").append(string).append(")").toString().replace("#", "+"));
    }

    @javax.annotation.CheckForNull
    public static java.lang.Double tryParse(java.lang.String str) {
        if (!FLOATING_POINT_PATTERN.matcher(str).matches()) {
            return null;
        }
        try {
            return java.lang.Double.valueOf(java.lang.Double.parseDouble(str));
        } catch (java.lang.NumberFormatException unused) {
            return null;
        }
    }
}
