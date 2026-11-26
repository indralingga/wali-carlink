package com.google.common.hash;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.hash.ElementTypesAreNonnullByDefault
final class FarmHashFingerprint64 extends com.google.common.hash.AbstractNonStreamingHashFunction {
    static final com.google.common.hash.HashFunction FARMHASH_FINGERPRINT_64 = new com.google.common.hash.FarmHashFingerprint64();
    private static final long K0 = -4348849565147123417L;
    private static final long K1 = -5435081209227447693L;
    private static final long K2 = -7286425919675154353L;

    private static long hashLength16(long j, long j2, long j3) {
        long j4 = (j ^ j2) * j3;
        long j5 = ((j4 ^ (j4 >>> 47)) ^ j2) * j3;
        return (j5 ^ (j5 >>> 47)) * j3;
    }

    private static long shiftMix(long j) {
        return j ^ (j >>> 47);
    }

    @Override // com.google.common.hash.HashFunction
    public int bits() {
        return 64;
    }

    public java.lang.String toString() {
        return "Hashing.farmHashFingerprint64()";
    }

    FarmHashFingerprint64() {
    }

    @Override // com.google.common.hash.AbstractNonStreamingHashFunction, com.google.common.hash.AbstractHashFunction, com.google.common.hash.HashFunction
    public com.google.common.hash.HashCode hashBytes(byte[] bArr, int i, int i2) {
        com.google.common.base.Preconditions.checkPositionIndexes(i, i + i2, bArr.length);
        return com.google.common.hash.HashCode.fromLong(fingerprint(bArr, i, i2));
    }

    static long fingerprint(byte[] bArr, int i, int i2) {
        if (i2 <= 32) {
            if (i2 <= 16) {
                return hashLength0to16(bArr, i, i2);
            }
            return hashLength17to32(bArr, i, i2);
        }
        if (i2 <= 64) {
            return hashLength33To64(bArr, i, i2);
        }
        return hashLength65Plus(bArr, i, i2);
    }

    private static void weakHashLength32WithSeeds(byte[] bArr, int i, long j, long j2, long[] jArr) {
        long jLoad64 = com.google.common.hash.LittleEndianByteArray.load64(bArr, i);
        long jLoad65 = com.google.common.hash.LittleEndianByteArray.load64(bArr, i + 8);
        long jLoad66 = com.google.common.hash.LittleEndianByteArray.load64(bArr, i + 16);
        long jLoad67 = com.google.common.hash.LittleEndianByteArray.load64(bArr, i + 24);
        long j3 = j + jLoad64;
        long j4 = jLoad65 + j3 + jLoad66;
        long jRotateRight = java.lang.Long.rotateRight(j2 + j3 + jLoad67, 21) + java.lang.Long.rotateRight(j4, 44);
        jArr[0] = j4 + jLoad67;
        jArr[1] = jRotateRight + j3;
    }

    private static long hashLength0to16(byte[] bArr, int i, int i2) {
        if (i2 >= 8) {
            long j = ((long) (i2 * 2)) + K2;
            long jLoad64 = com.google.common.hash.LittleEndianByteArray.load64(bArr, i) + K2;
            long jLoad65 = com.google.common.hash.LittleEndianByteArray.load64(bArr, (i + i2) - 8);
            return hashLength16((java.lang.Long.rotateRight(jLoad65, 37) * j) + jLoad64, (java.lang.Long.rotateRight(jLoad64, 25) + jLoad65) * j, j);
        }
        if (i2 >= 4) {
            return hashLength16(((long) i2) + ((((long) com.google.common.hash.LittleEndianByteArray.load32(bArr, i)) & 4294967295L) << 3), ((long) com.google.common.hash.LittleEndianByteArray.load32(bArr, (i + i2) - 4)) & 4294967295L, ((long) (i2 * 2)) + K2);
        }
        if (i2 <= 0) {
            return K2;
        }
        return shiftMix((((long) ((bArr[i] & 255) + ((bArr[(i2 >> 1) + i] & 255) << 8))) * K2) ^ (((long) (i2 + ((bArr[i + (i2 - 1)] & 255) << 2))) * K0)) * K2;
    }

    private static long hashLength17to32(byte[] bArr, int i, int i2) {
        long j = ((long) (i2 * 2)) + K2;
        long jLoad64 = com.google.common.hash.LittleEndianByteArray.load64(bArr, i) * K1;
        long jLoad65 = com.google.common.hash.LittleEndianByteArray.load64(bArr, i + 8);
        int i3 = i + i2;
        long jLoad66 = com.google.common.hash.LittleEndianByteArray.load64(bArr, i3 - 8) * j;
        return hashLength16((com.google.common.hash.LittleEndianByteArray.load64(bArr, i3 - 16) * K2) + java.lang.Long.rotateRight(jLoad64 + jLoad65, 43) + java.lang.Long.rotateRight(jLoad66, 30), jLoad64 + java.lang.Long.rotateRight(jLoad65 + K2, 18) + jLoad66, j);
    }

    private static long hashLength33To64(byte[] bArr, int i, int i2) {
        long j = ((long) (i2 * 2)) + K2;
        long jLoad64 = com.google.common.hash.LittleEndianByteArray.load64(bArr, i) * K2;
        long jLoad65 = com.google.common.hash.LittleEndianByteArray.load64(bArr, i + 8);
        int i3 = i + i2;
        long jLoad66 = com.google.common.hash.LittleEndianByteArray.load64(bArr, i3 - 8) * j;
        long jRotateRight = java.lang.Long.rotateRight(jLoad64 + jLoad65, 43) + java.lang.Long.rotateRight(jLoad66, 30) + (com.google.common.hash.LittleEndianByteArray.load64(bArr, i3 - 16) * K2);
        long jHashLength16 = hashLength16(jRotateRight, jLoad66 + java.lang.Long.rotateRight(jLoad65 + K2, 18) + jLoad64, j);
        long jLoad67 = com.google.common.hash.LittleEndianByteArray.load64(bArr, i + 16) * j;
        long jLoad68 = com.google.common.hash.LittleEndianByteArray.load64(bArr, i + 24);
        long jLoad69 = (jRotateRight + com.google.common.hash.LittleEndianByteArray.load64(bArr, i3 - 32)) * j;
        return hashLength16(((jHashLength16 + com.google.common.hash.LittleEndianByteArray.load64(bArr, i3 - 24)) * j) + java.lang.Long.rotateRight(jLoad67 + jLoad68, 43) + java.lang.Long.rotateRight(jLoad69, 30), jLoad67 + java.lang.Long.rotateRight(jLoad68 + jLoad64, 18) + jLoad69, j);
    }

    private static long hashLength65Plus(byte[] bArr, int i, int i2) {
        long j = 81;
        long j2 = (j * K1) + 113;
        long jShiftMix = shiftMix((j2 * K2) + 113) * K2;
        long[] jArr = new long[2];
        long[] jArr2 = new long[2];
        long jLoad64 = (j * K2) + com.google.common.hash.LittleEndianByteArray.load64(bArr, i);
        int i3 = i2 - 1;
        int i4 = i + ((i3 / 64) * 64);
        int i5 = i3 & 63;
        int i6 = i4 + i5;
        int i7 = i6 - 63;
        int i8 = i;
        while (true) {
            long jRotateRight = java.lang.Long.rotateRight(jLoad64 + j2 + jArr[0] + com.google.common.hash.LittleEndianByteArray.load64(bArr, i8 + 8), 37) * K1;
            long jRotateRight2 = java.lang.Long.rotateRight(j2 + jArr[1] + com.google.common.hash.LittleEndianByteArray.load64(bArr, i8 + 48), 42) * K1;
            long j3 = jRotateRight ^ jArr2[1];
            long jLoad65 = jRotateRight2 + jArr[0] + com.google.common.hash.LittleEndianByteArray.load64(bArr, i8 + 40);
            long jRotateRight3 = java.lang.Long.rotateRight(jShiftMix + jArr2[0], 33) * K1;
            weakHashLength32WithSeeds(bArr, i8, jArr[1] * K1, j3 + jArr2[0], jArr);
            weakHashLength32WithSeeds(bArr, i8 + 32, jRotateRight3 + jArr2[1], jLoad65 + com.google.common.hash.LittleEndianByteArray.load64(bArr, i8 + 16), jArr2);
            int i9 = i8 + 64;
            if (i9 == i4) {
                long j4 = K1 + ((j3 & 255) << 1);
                long j5 = jArr2[0] + ((long) i5);
                jArr2[0] = j5;
                long j6 = jArr[0] + j5;
                jArr[0] = j6;
                jArr2[0] = jArr2[0] + j6;
                long jRotateRight4 = java.lang.Long.rotateRight(jRotateRight3 + jLoad65 + jArr[0] + com.google.common.hash.LittleEndianByteArray.load64(bArr, i6 - 55), 37) * j4;
                long jRotateRight5 = java.lang.Long.rotateRight(jLoad65 + jArr[1] + com.google.common.hash.LittleEndianByteArray.load64(bArr, i6 - 15), 42) * j4;
                long j7 = jRotateRight4 ^ (jArr2[1] * 9);
                long jLoad66 = jRotateRight5 + (jArr[0] * 9) + com.google.common.hash.LittleEndianByteArray.load64(bArr, i6 - 23);
                long jRotateRight6 = java.lang.Long.rotateRight(j3 + jArr2[0], 33) * j4;
                weakHashLength32WithSeeds(bArr, i7, jArr[1] * j4, j7 + jArr2[0], jArr);
                weakHashLength32WithSeeds(bArr, i6 - 31, jRotateRight6 + jArr2[1], jLoad66 + com.google.common.hash.LittleEndianByteArray.load64(bArr, i6 - 47), jArr2);
                return hashLength16(hashLength16(jArr[0], jArr2[0], j4) + (shiftMix(jLoad66) * K0) + j7, hashLength16(jArr[1], jArr2[1], j4) + jRotateRight6, j4);
            }
            i8 = i9;
            jShiftMix = j3;
            j2 = jLoad65;
            jLoad64 = jRotateRight3;
        }
    }
}
