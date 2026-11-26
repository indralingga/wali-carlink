package com.google.common.hash;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.hash.ElementTypesAreNonnullByDefault
public final class BloomFilter<T> implements com.google.common.base.Predicate<T>, java.io.Serializable {
    private final com.google.common.hash.BloomFilterStrategies.LockFreeBitArray bits;
    private final com.google.common.hash.Funnel<? super T> funnel;
    private final int numHashFunctions;
    private final com.google.common.hash.BloomFilter.Strategy strategy;

    interface Strategy extends java.io.Serializable {
        <T> boolean mightContain(@com.google.common.hash.ParametricNullness T t, com.google.common.hash.Funnel<? super T> funnel, int i, com.google.common.hash.BloomFilterStrategies.LockFreeBitArray lockFreeBitArray);

        int ordinal();

        <T> boolean put(@com.google.common.hash.ParametricNullness T t, com.google.common.hash.Funnel<? super T> funnel, int i, com.google.common.hash.BloomFilterStrategies.LockFreeBitArray lockFreeBitArray);
    }

    private BloomFilter(com.google.common.hash.BloomFilterStrategies.LockFreeBitArray lockFreeBitArray, int i, com.google.common.hash.Funnel<? super T> funnel, com.google.common.hash.BloomFilter.Strategy strategy) {
        com.google.common.base.Preconditions.checkArgument(i > 0, "numHashFunctions (%s) must be > 0", i);
        com.google.common.base.Preconditions.checkArgument(i <= 255, "numHashFunctions (%s) must be <= 255", i);
        this.bits = (com.google.common.hash.BloomFilterStrategies.LockFreeBitArray) com.google.common.base.Preconditions.checkNotNull(lockFreeBitArray);
        this.numHashFunctions = i;
        this.funnel = (com.google.common.hash.Funnel) com.google.common.base.Preconditions.checkNotNull(funnel);
        this.strategy = (com.google.common.hash.BloomFilter.Strategy) com.google.common.base.Preconditions.checkNotNull(strategy);
    }

    public com.google.common.hash.BloomFilter<T> copy() {
        return new com.google.common.hash.BloomFilter<>(this.bits.copy(), this.numHashFunctions, this.funnel, this.strategy);
    }

    public boolean mightContain(@com.google.common.hash.ParametricNullness T t) {
        return this.strategy.mightContain(t, this.funnel, this.numHashFunctions, this.bits);
    }

    @Override // com.google.common.base.Predicate
    @java.lang.Deprecated
    public boolean apply(@com.google.common.hash.ParametricNullness T t) {
        return mightContain(t);
    }

    public boolean put(@com.google.common.hash.ParametricNullness T t) {
        return this.strategy.put(t, this.funnel, this.numHashFunctions, this.bits);
    }

    public double expectedFpp() {
        return java.lang.Math.pow(this.bits.bitCount() / bitSize(), this.numHashFunctions);
    }

    public long approximateElementCount() {
        double dBitSize = this.bits.bitSize();
        return com.google.common.math.DoubleMath.roundToLong(((-java.lang.Math.log1p(-(this.bits.bitCount() / dBitSize))) * dBitSize) / ((double) this.numHashFunctions), java.math.RoundingMode.HALF_UP);
    }

    long bitSize() {
        return this.bits.bitSize();
    }

    public boolean isCompatible(com.google.common.hash.BloomFilter<T> bloomFilter) {
        com.google.common.base.Preconditions.checkNotNull(bloomFilter);
        return this != bloomFilter && this.numHashFunctions == bloomFilter.numHashFunctions && bitSize() == bloomFilter.bitSize() && this.strategy.equals(bloomFilter.strategy) && this.funnel.equals(bloomFilter.funnel);
    }

    public void putAll(com.google.common.hash.BloomFilter<T> bloomFilter) {
        com.google.common.base.Preconditions.checkNotNull(bloomFilter);
        com.google.common.base.Preconditions.checkArgument(this != bloomFilter, "Cannot combine a BloomFilter with itself.");
        int i = this.numHashFunctions;
        int i2 = bloomFilter.numHashFunctions;
        com.google.common.base.Preconditions.checkArgument(i == i2, "BloomFilters must have the same number of hash functions (%s != %s)", i, i2);
        com.google.common.base.Preconditions.checkArgument(bitSize() == bloomFilter.bitSize(), "BloomFilters must have the same size underlying bit arrays (%s != %s)", bitSize(), bloomFilter.bitSize());
        com.google.common.base.Preconditions.checkArgument(this.strategy.equals(bloomFilter.strategy), "BloomFilters must have equal strategies (%s != %s)", this.strategy, bloomFilter.strategy);
        com.google.common.base.Preconditions.checkArgument(this.funnel.equals(bloomFilter.funnel), "BloomFilters must have equal funnels (%s != %s)", this.funnel, bloomFilter.funnel);
        this.bits.putAll(bloomFilter.bits);
    }

    @Override // com.google.common.base.Predicate
    public boolean equals(@javax.annotation.CheckForNull java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof com.google.common.hash.BloomFilter)) {
            return false;
        }
        com.google.common.hash.BloomFilter bloomFilter = (com.google.common.hash.BloomFilter) obj;
        return this.numHashFunctions == bloomFilter.numHashFunctions && this.funnel.equals(bloomFilter.funnel) && this.bits.equals(bloomFilter.bits) && this.strategy.equals(bloomFilter.strategy);
    }

    public int hashCode() {
        return com.google.common.base.Objects.hashCode(java.lang.Integer.valueOf(this.numHashFunctions), this.funnel, this.strategy, this.bits);
    }

    public static <T> com.google.common.hash.BloomFilter<T> create(com.google.common.hash.Funnel<? super T> funnel, int i, double d) {
        return create(funnel, i, d);
    }

    public static <T> com.google.common.hash.BloomFilter<T> create(com.google.common.hash.Funnel<? super T> funnel, long j, double d) {
        return create(funnel, j, d, com.google.common.hash.BloomFilterStrategies.MURMUR128_MITZ_64);
    }

    static <T> com.google.common.hash.BloomFilter<T> create(com.google.common.hash.Funnel<? super T> funnel, long j, double d, com.google.common.hash.BloomFilter.Strategy strategy) {
        com.google.common.base.Preconditions.checkNotNull(funnel);
        com.google.common.base.Preconditions.checkArgument(j >= 0, "Expected insertions (%s) must be >= 0", j);
        com.google.common.base.Preconditions.checkArgument(d > 0.0d, "False positive probability (%s) must be > 0.0", java.lang.Double.valueOf(d));
        com.google.common.base.Preconditions.checkArgument(d < 1.0d, "False positive probability (%s) must be < 1.0", java.lang.Double.valueOf(d));
        com.google.common.base.Preconditions.checkNotNull(strategy);
        if (j == 0) {
            j = 1;
        }
        long jOptimalNumOfBits = optimalNumOfBits(j, d);
        try {
            return new com.google.common.hash.BloomFilter<>(new com.google.common.hash.BloomFilterStrategies.LockFreeBitArray(jOptimalNumOfBits), optimalNumOfHashFunctions(j, jOptimalNumOfBits), funnel, strategy);
        } catch (java.lang.IllegalArgumentException e) {
            throw new java.lang.IllegalArgumentException(new java.lang.StringBuilder(57).append("Could not create BloomFilter of ").append(jOptimalNumOfBits).append(" bits").toString(), e);
        }
    }

    public static <T> com.google.common.hash.BloomFilter<T> create(com.google.common.hash.Funnel<? super T> funnel, int i) {
        return create(funnel, i);
    }

    public static <T> com.google.common.hash.BloomFilter<T> create(com.google.common.hash.Funnel<? super T> funnel, long j) {
        return create(funnel, j, 0.03d);
    }

    static int optimalNumOfHashFunctions(long j, long j2) {
        return java.lang.Math.max(1, (int) java.lang.Math.round((j2 / j) * java.lang.Math.log(2.0d)));
    }

    static long optimalNumOfBits(long j, double d) {
        if (d == 0.0d) {
            d = Double.MIN_VALUE;
        }
        return (long) (((-j) * java.lang.Math.log(d)) / (java.lang.Math.log(2.0d) * java.lang.Math.log(2.0d)));
    }

    private java.lang.Object writeReplace() {
        return new com.google.common.hash.BloomFilter.SerialForm(this);
    }

    private static class SerialForm<T> implements java.io.Serializable {
        private static final long serialVersionUID = 1;
        final long[] data;
        final com.google.common.hash.Funnel<? super T> funnel;
        final int numHashFunctions;
        final com.google.common.hash.BloomFilter.Strategy strategy;

        SerialForm(com.google.common.hash.BloomFilter<T> bloomFilter) {
            this.data = com.google.common.hash.BloomFilterStrategies.LockFreeBitArray.toPlainArray(((com.google.common.hash.BloomFilter) bloomFilter).bits.data);
            this.numHashFunctions = ((com.google.common.hash.BloomFilter) bloomFilter).numHashFunctions;
            this.funnel = ((com.google.common.hash.BloomFilter) bloomFilter).funnel;
            this.strategy = ((com.google.common.hash.BloomFilter) bloomFilter).strategy;
        }

        java.lang.Object readResolve() {
            return new com.google.common.hash.BloomFilter(new com.google.common.hash.BloomFilterStrategies.LockFreeBitArray(this.data), this.numHashFunctions, this.funnel, this.strategy);
        }
    }

    public void writeTo(java.io.OutputStream outputStream) throws java.io.IOException {
        java.io.DataOutputStream dataOutputStream = new java.io.DataOutputStream(outputStream);
        dataOutputStream.writeByte(com.google.common.primitives.SignedBytes.checkedCast(this.strategy.ordinal()));
        dataOutputStream.writeByte(com.google.common.primitives.UnsignedBytes.checkedCast(this.numHashFunctions));
        dataOutputStream.writeInt(this.bits.data.length());
        for (int i = 0; i < this.bits.data.length(); i++) {
            dataOutputStream.writeLong(this.bits.data.get(i));
        }
    }

    public static <T> com.google.common.hash.BloomFilter<T> readFrom(java.io.InputStream inputStream, com.google.common.hash.Funnel<? super T> funnel) throws java.io.IOException {
        int i;
        int i2;
        com.google.common.base.Preconditions.checkNotNull(inputStream, "InputStream");
        com.google.common.base.Preconditions.checkNotNull(funnel, "Funnel");
        int i3 = -1;
        try {
            java.io.DataInputStream dataInputStream = new java.io.DataInputStream(inputStream);
            byte b = dataInputStream.readByte();
            try {
                i2 = com.google.common.primitives.UnsignedBytes.toInt(dataInputStream.readByte());
                try {
                    i3 = dataInputStream.readInt();
                    com.google.common.hash.BloomFilterStrategies bloomFilterStrategies = com.google.common.hash.BloomFilterStrategies.values()[b];
                    com.google.common.hash.BloomFilterStrategies.LockFreeBitArray lockFreeBitArray = new com.google.common.hash.BloomFilterStrategies.LockFreeBitArray(com.google.common.math.LongMath.checkedMultiply(i3, 64L));
                    for (int i4 = 0; i4 < i3; i4++) {
                        lockFreeBitArray.putData(i4, dataInputStream.readLong());
                    }
                    return new com.google.common.hash.BloomFilter<>(lockFreeBitArray, i2, funnel, bloomFilterStrategies);
                } catch (java.lang.RuntimeException e) {
                    e = e;
                    int i5 = i3;
                    i3 = b;
                    i = i5;
                    throw new java.io.IOException(new java.lang.StringBuilder(134).append("Unable to deserialize BloomFilter from InputStream. strategyOrdinal: ").append(i3).append(" numHashFunctions: ").append(i2).append(" dataLength: ").append(i).toString(), e);
                }
            } catch (java.lang.RuntimeException e2) {
                e = e2;
                i2 = -1;
                i3 = b;
                i = -1;
            }
        } catch (java.lang.RuntimeException e3) {
            e = e3;
            i = -1;
            i2 = -1;
        }
    }
}
