package com.google.common.hash;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.hash.ElementTypesAreNonnullByDefault
enum BloomFilterStrategies implements com.google.common.hash.BloomFilter.Strategy {
    MURMUR128_MITZ_32 { // from class: com.google.common.hash.BloomFilterStrategies.1
        @Override // com.google.common.hash.BloomFilter.Strategy
        public <T> boolean put(@com.google.common.hash.ParametricNullness T t, com.google.common.hash.Funnel<? super T> funnel, int i, com.google.common.hash.BloomFilterStrategies.LockFreeBitArray lockFreeBitArray) {
            long jBitSize = lockFreeBitArray.bitSize();
            long jAsLong = com.google.common.hash.Hashing.murmur3_128().hashObject(t, funnel).asLong();
            int i2 = (int) jAsLong;
            int i3 = (int) (jAsLong >>> 32);
            boolean z = false;
            for (int i4 = 1; i4 <= i; i4++) {
                int i5 = (i4 * i3) + i2;
                if (i5 < 0) {
                    i5 = ~i5;
                }
                z |= lockFreeBitArray.set(((long) i5) % jBitSize);
            }
            return z;
        }

        @Override // com.google.common.hash.BloomFilter.Strategy
        public <T> boolean mightContain(@com.google.common.hash.ParametricNullness T t, com.google.common.hash.Funnel<? super T> funnel, int i, com.google.common.hash.BloomFilterStrategies.LockFreeBitArray lockFreeBitArray) {
            long jBitSize = lockFreeBitArray.bitSize();
            long jAsLong = com.google.common.hash.Hashing.murmur3_128().hashObject(t, funnel).asLong();
            int i2 = (int) jAsLong;
            int i3 = (int) (jAsLong >>> 32);
            for (int i4 = 1; i4 <= i; i4++) {
                int i5 = (i4 * i3) + i2;
                if (i5 < 0) {
                    i5 = ~i5;
                }
                if (!lockFreeBitArray.get(((long) i5) % jBitSize)) {
                    return false;
                }
            }
            return true;
        }
    },
    MURMUR128_MITZ_64 { // from class: com.google.common.hash.BloomFilterStrategies.2
        @Override // com.google.common.hash.BloomFilter.Strategy
        public <T> boolean put(@com.google.common.hash.ParametricNullness T t, com.google.common.hash.Funnel<? super T> funnel, int i, com.google.common.hash.BloomFilterStrategies.LockFreeBitArray lockFreeBitArray) {
            long jBitSize = lockFreeBitArray.bitSize();
            byte[] bytesInternal = com.google.common.hash.Hashing.murmur3_128().hashObject(t, funnel).getBytesInternal();
            long jLowerEight = lowerEight(bytesInternal);
            long jUpperEight = upperEight(bytesInternal);
            boolean z = false;
            for (int i2 = 0; i2 < i; i2++) {
                z |= lockFreeBitArray.set((Long.MAX_VALUE & jLowerEight) % jBitSize);
                jLowerEight += jUpperEight;
            }
            return z;
        }

        @Override // com.google.common.hash.BloomFilter.Strategy
        public <T> boolean mightContain(@com.google.common.hash.ParametricNullness T t, com.google.common.hash.Funnel<? super T> funnel, int i, com.google.common.hash.BloomFilterStrategies.LockFreeBitArray lockFreeBitArray) {
            long jBitSize = lockFreeBitArray.bitSize();
            byte[] bytesInternal = com.google.common.hash.Hashing.murmur3_128().hashObject(t, funnel).getBytesInternal();
            long jLowerEight = lowerEight(bytesInternal);
            long jUpperEight = upperEight(bytesInternal);
            for (int i2 = 0; i2 < i; i2++) {
                if (!lockFreeBitArray.get((Long.MAX_VALUE & jLowerEight) % jBitSize)) {
                    return false;
                }
                jLowerEight += jUpperEight;
            }
            return true;
        }

        private long lowerEight(byte[] bArr) {
            return com.google.common.primitives.Longs.fromBytes(bArr[7], bArr[6], bArr[5], bArr[4], bArr[3], bArr[2], bArr[1], bArr[0]);
        }

        private long upperEight(byte[] bArr) {
            return com.google.common.primitives.Longs.fromBytes(bArr[15], bArr[14], bArr[13], bArr[12], bArr[11], bArr[10], bArr[9], bArr[8]);
        }
    };

    static final class LockFreeBitArray {
        private static final int LONG_ADDRESSABLE_BITS = 6;
        private final com.google.common.hash.LongAddable bitCount;
        final java.util.concurrent.atomic.AtomicLongArray data;

        LockFreeBitArray(long j) {
            com.google.common.base.Preconditions.checkArgument(j > 0, "data length is zero!");
            this.data = new java.util.concurrent.atomic.AtomicLongArray(com.google.common.primitives.Ints.checkedCast(com.google.common.math.LongMath.divide(j, 64L, java.math.RoundingMode.CEILING)));
            this.bitCount = com.google.common.hash.LongAddables.create();
        }

        LockFreeBitArray(long[] jArr) {
            com.google.common.base.Preconditions.checkArgument(jArr.length > 0, "data length is zero!");
            this.data = new java.util.concurrent.atomic.AtomicLongArray(jArr);
            this.bitCount = com.google.common.hash.LongAddables.create();
            long jBitCount = 0;
            for (long j : jArr) {
                jBitCount += (long) java.lang.Long.bitCount(j);
            }
            this.bitCount.add(jBitCount);
        }

        boolean set(long j) {
            long j2;
            long j3;
            if (get(j)) {
                return false;
            }
            int i = (int) (j >>> 6);
            long j4 = 1 << ((int) j);
            do {
                j2 = this.data.get(i);
                j3 = j2 | j4;
                if (j2 == j3) {
                    return false;
                }
            } while (!this.data.compareAndSet(i, j2, j3));
            this.bitCount.increment();
            return true;
        }

        boolean get(long j) {
            return ((1 << ((int) j)) & this.data.get((int) (j >>> 6))) != 0;
        }

        public static long[] toPlainArray(java.util.concurrent.atomic.AtomicLongArray atomicLongArray) {
            int length = atomicLongArray.length();
            long[] jArr = new long[length];
            for (int i = 0; i < length; i++) {
                jArr[i] = atomicLongArray.get(i);
            }
            return jArr;
        }

        long bitSize() {
            return ((long) this.data.length()) * 64;
        }

        long bitCount() {
            return this.bitCount.sum();
        }

        com.google.common.hash.BloomFilterStrategies.LockFreeBitArray copy() {
            return new com.google.common.hash.BloomFilterStrategies.LockFreeBitArray(toPlainArray(this.data));
        }

        void putAll(com.google.common.hash.BloomFilterStrategies.LockFreeBitArray lockFreeBitArray) {
            com.google.common.base.Preconditions.checkArgument(this.data.length() == lockFreeBitArray.data.length(), "BitArrays must be of equal length (%s != %s)", this.data.length(), lockFreeBitArray.data.length());
            for (int i = 0; i < this.data.length(); i++) {
                putData(i, lockFreeBitArray.data.get(i));
            }
        }

        void putData(int i, long j) {
            long j2;
            long j3;
            do {
                j2 = this.data.get(i);
                j3 = j2 | j;
                if (j2 == j3) {
                    return;
                }
            } while (!this.data.compareAndSet(i, j2, j3));
            this.bitCount.add(java.lang.Long.bitCount(j3) - java.lang.Long.bitCount(j2));
        }

        int dataLength() {
            return this.data.length();
        }

        public boolean equals(@javax.annotation.CheckForNull java.lang.Object obj) {
            if (obj instanceof com.google.common.hash.BloomFilterStrategies.LockFreeBitArray) {
                return java.util.Arrays.equals(toPlainArray(this.data), toPlainArray(((com.google.common.hash.BloomFilterStrategies.LockFreeBitArray) obj).data));
            }
            return false;
        }

        public int hashCode() {
            return java.util.Arrays.hashCode(toPlainArray(this.data));
        }
    }
}
