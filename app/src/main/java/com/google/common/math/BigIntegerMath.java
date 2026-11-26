package com.google.common.math;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.math.ElementTypesAreNonnullByDefault
public final class BigIntegerMath {
    static final int SQRT2_PRECOMPUTE_THRESHOLD = 256;
    static final java.math.BigInteger SQRT2_PRECOMPUTED_BITS = new java.math.BigInteger("16a09e667f3bcc908b2fb1366ea957d3e3adec17512775099da2f590b0667322a", 16);
    private static final double LN_10 = java.lang.Math.log(10.0d);
    private static final double LN_2 = java.lang.Math.log(2.0d);

    public static java.math.BigInteger ceilingPowerOfTwo(java.math.BigInteger bigInteger) {
        return java.math.BigInteger.ZERO.setBit(log2(bigInteger, java.math.RoundingMode.CEILING));
    }

    public static java.math.BigInteger floorPowerOfTwo(java.math.BigInteger bigInteger) {
        return java.math.BigInteger.ZERO.setBit(log2(bigInteger, java.math.RoundingMode.FLOOR));
    }

    public static boolean isPowerOfTwo(java.math.BigInteger bigInteger) {
        com.google.common.base.Preconditions.checkNotNull(bigInteger);
        return bigInteger.signum() > 0 && bigInteger.getLowestSetBit() == bigInteger.bitLength() - 1;
    }

    public static int log2(java.math.BigInteger bigInteger, java.math.RoundingMode roundingMode) {
        com.google.common.math.MathPreconditions.checkPositive("x", (java.math.BigInteger) com.google.common.base.Preconditions.checkNotNull(bigInteger));
        int iBitLength = bigInteger.bitLength();
        int i = iBitLength - 1;
        switch (com.google.common.math.BigIntegerMath.AnonymousClass1.$SwitchMap$java$math$RoundingMode[roundingMode.ordinal()]) {
            case 1:
                com.google.common.math.MathPreconditions.checkRoundingUnnecessary(isPowerOfTwo(bigInteger));
            case 2:
            case 3:
                return i;
            case 4:
            case 5:
                return isPowerOfTwo(bigInteger) ? i : iBitLength;
            case 6:
            case 7:
            case 8:
                if (i < 256) {
                    return bigInteger.compareTo(SQRT2_PRECOMPUTED_BITS.shiftRight(256 - i)) <= 0 ? i : iBitLength;
                }
                return bigInteger.pow(2).bitLength() + (-1) < (i * 2) + 1 ? i : iBitLength;
            default:
                throw new java.lang.AssertionError();
        }
    }

    /* JADX INFO: renamed from: com.google.common.math.BigIntegerMath$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$java$math$RoundingMode;

        static {
            int[] iArr = new int[java.math.RoundingMode.values().length];
            $SwitchMap$java$math$RoundingMode = iArr;
            try {
                iArr[java.math.RoundingMode.UNNECESSARY.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[java.math.RoundingMode.DOWN.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[java.math.RoundingMode.FLOOR.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[java.math.RoundingMode.UP.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[java.math.RoundingMode.CEILING.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[java.math.RoundingMode.HALF_DOWN.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[java.math.RoundingMode.HALF_UP.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[java.math.RoundingMode.HALF_EVEN.ordinal()] = 8;
            } catch (java.lang.NoSuchFieldError unused8) {
            }
        }
    }

    public static int log10(java.math.BigInteger bigInteger, java.math.RoundingMode roundingMode) {
        int iCompareTo;
        com.google.common.math.MathPreconditions.checkPositive("x", bigInteger);
        if (fitsInLong(bigInteger)) {
            return com.google.common.math.LongMath.log10(bigInteger.longValue(), roundingMode);
        }
        int iLog2 = (int) ((((double) log2(bigInteger, java.math.RoundingMode.FLOOR)) * LN_2) / LN_10);
        java.math.BigInteger bigIntegerPow = java.math.BigInteger.TEN.pow(iLog2);
        int iCompareTo2 = bigIntegerPow.compareTo(bigInteger);
        if (iCompareTo2 > 0) {
            do {
                iLog2--;
                bigIntegerPow = bigIntegerPow.divide(java.math.BigInteger.TEN);
                iCompareTo = bigIntegerPow.compareTo(bigInteger);
            } while (iCompareTo > 0);
        } else {
            java.math.BigInteger bigIntegerMultiply = java.math.BigInteger.TEN.multiply(bigIntegerPow);
            int i = iCompareTo2;
            int iCompareTo3 = bigIntegerMultiply.compareTo(bigInteger);
            while (iCompareTo3 <= 0) {
                iLog2++;
                java.math.BigInteger bigIntegerMultiply2 = java.math.BigInteger.TEN.multiply(bigIntegerMultiply);
                int iCompareTo4 = bigIntegerMultiply2.compareTo(bigInteger);
                java.math.BigInteger bigInteger2 = bigIntegerMultiply;
                bigIntegerMultiply = bigIntegerMultiply2;
                bigIntegerPow = bigInteger2;
                i = iCompareTo3;
                iCompareTo3 = iCompareTo4;
            }
            iCompareTo = i;
        }
        switch (com.google.common.math.BigIntegerMath.AnonymousClass1.$SwitchMap$java$math$RoundingMode[roundingMode.ordinal()]) {
            case 1:
                com.google.common.math.MathPreconditions.checkRoundingUnnecessary(iCompareTo == 0);
            case 2:
            case 3:
                return iLog2;
            case 4:
            case 5:
                return bigIntegerPow.equals(bigInteger) ? iLog2 : iLog2 + 1;
            case 6:
            case 7:
            case 8:
                return bigInteger.pow(2).compareTo(bigIntegerPow.pow(2).multiply(java.math.BigInteger.TEN)) <= 0 ? iLog2 : iLog2 + 1;
            default:
                throw new java.lang.AssertionError();
        }
    }

    public static java.math.BigInteger sqrt(java.math.BigInteger bigInteger, java.math.RoundingMode roundingMode) {
        com.google.common.math.MathPreconditions.checkNonNegative("x", bigInteger);
        if (fitsInLong(bigInteger)) {
            return java.math.BigInteger.valueOf(com.google.common.math.LongMath.sqrt(bigInteger.longValue(), roundingMode));
        }
        java.math.BigInteger bigIntegerSqrtFloor = sqrtFloor(bigInteger);
        switch (com.google.common.math.BigIntegerMath.AnonymousClass1.$SwitchMap$java$math$RoundingMode[roundingMode.ordinal()]) {
            case 1:
                com.google.common.math.MathPreconditions.checkRoundingUnnecessary(bigIntegerSqrtFloor.pow(2).equals(bigInteger));
            case 2:
            case 3:
                return bigIntegerSqrtFloor;
            case 4:
            case 5:
                int iIntValue = bigIntegerSqrtFloor.intValue();
                return (iIntValue * iIntValue == bigInteger.intValue() && bigIntegerSqrtFloor.pow(2).equals(bigInteger)) ? bigIntegerSqrtFloor : bigIntegerSqrtFloor.add(java.math.BigInteger.ONE);
            case 6:
            case 7:
            case 8:
                return bigIntegerSqrtFloor.pow(2).add(bigIntegerSqrtFloor).compareTo(bigInteger) >= 0 ? bigIntegerSqrtFloor : bigIntegerSqrtFloor.add(java.math.BigInteger.ONE);
            default:
                throw new java.lang.AssertionError();
        }
    }

    private static java.math.BigInteger sqrtFloor(java.math.BigInteger bigInteger) {
        java.math.BigInteger bigIntegerShiftLeft;
        int iLog2 = log2(bigInteger, java.math.RoundingMode.FLOOR);
        if (iLog2 < 1023) {
            bigIntegerShiftLeft = sqrtApproxWithDoubles(bigInteger);
        } else {
            int i = (iLog2 - 52) & (-2);
            bigIntegerShiftLeft = sqrtApproxWithDoubles(bigInteger.shiftRight(i)).shiftLeft(i >> 1);
        }
        java.math.BigInteger bigIntegerShiftRight = bigIntegerShiftLeft.add(bigInteger.divide(bigIntegerShiftLeft)).shiftRight(1);
        if (bigIntegerShiftLeft.equals(bigIntegerShiftRight)) {
            return bigIntegerShiftLeft;
        }
        while (true) {
            java.math.BigInteger bigIntegerShiftRight2 = bigIntegerShiftRight.add(bigInteger.divide(bigIntegerShiftRight)).shiftRight(1);
            if (bigIntegerShiftRight2.compareTo(bigIntegerShiftRight) >= 0) {
                return bigIntegerShiftRight;
            }
            bigIntegerShiftRight = bigIntegerShiftRight2;
        }
    }

    private static java.math.BigInteger sqrtApproxWithDoubles(java.math.BigInteger bigInteger) {
        return com.google.common.math.DoubleMath.roundToBigInteger(java.lang.Math.sqrt(com.google.common.math.DoubleUtils.bigToDouble(bigInteger)), java.math.RoundingMode.HALF_EVEN);
    }

    public static double roundToDouble(java.math.BigInteger bigInteger, java.math.RoundingMode roundingMode) {
        return com.google.common.math.BigIntegerMath.BigIntegerToDoubleRounder.INSTANCE.roundToDouble(bigInteger, roundingMode);
    }

    private static class BigIntegerToDoubleRounder extends com.google.common.math.ToDoubleRounder<java.math.BigInteger> {
        static final com.google.common.math.BigIntegerMath.BigIntegerToDoubleRounder INSTANCE = new com.google.common.math.BigIntegerMath.BigIntegerToDoubleRounder();

        private BigIntegerToDoubleRounder() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.math.ToDoubleRounder
        public double roundToDoubleArbitrarily(java.math.BigInteger bigInteger) {
            return com.google.common.math.DoubleUtils.bigToDouble(bigInteger);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.math.ToDoubleRounder
        public int sign(java.math.BigInteger bigInteger) {
            return bigInteger.signum();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.math.ToDoubleRounder
        public java.math.BigInteger toX(double d, java.math.RoundingMode roundingMode) {
            return com.google.common.math.DoubleMath.roundToBigInteger(d, roundingMode);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.math.ToDoubleRounder
        public java.math.BigInteger minus(java.math.BigInteger bigInteger, java.math.BigInteger bigInteger2) {
            return bigInteger.subtract(bigInteger2);
        }
    }

    public static java.math.BigInteger divide(java.math.BigInteger bigInteger, java.math.BigInteger bigInteger2, java.math.RoundingMode roundingMode) {
        return new java.math.BigDecimal(bigInteger).divide(new java.math.BigDecimal(bigInteger2), 0, roundingMode).toBigIntegerExact();
    }

    public static java.math.BigInteger factorial(int i) {
        com.google.common.math.MathPreconditions.checkNonNegative("n", i);
        if (i < com.google.common.math.LongMath.factorials.length) {
            return java.math.BigInteger.valueOf(com.google.common.math.LongMath.factorials[i]);
        }
        java.util.ArrayList arrayList = new java.util.ArrayList(com.google.common.math.IntMath.divide(com.google.common.math.IntMath.log2(i, java.math.RoundingMode.CEILING) * i, 64, java.math.RoundingMode.CEILING));
        int length = com.google.common.math.LongMath.factorials.length;
        long j = com.google.common.math.LongMath.factorials[length - 1];
        int iNumberOfTrailingZeros = java.lang.Long.numberOfTrailingZeros(j);
        long j2 = j >> iNumberOfTrailingZeros;
        int iLog2 = com.google.common.math.LongMath.log2(j2, java.math.RoundingMode.FLOOR) + 1;
        long j3 = length;
        int iLog3 = com.google.common.math.LongMath.log2(j3, java.math.RoundingMode.FLOOR);
        int i2 = iLog3 + 1;
        int i3 = 1 << iLog3;
        while (j3 <= i) {
            if ((j3 & ((long) i3)) != 0) {
                i3 <<= 1;
                i2++;
            }
            int iNumberOfTrailingZeros2 = java.lang.Long.numberOfTrailingZeros(j3);
            long j4 = j3 >> iNumberOfTrailingZeros2;
            iNumberOfTrailingZeros += iNumberOfTrailingZeros2;
            if ((i2 - iNumberOfTrailingZeros2) + iLog2 >= 64) {
                arrayList.add(java.math.BigInteger.valueOf(j2));
                j2 = 1;
            }
            j2 *= j4;
            iLog2 = com.google.common.math.LongMath.log2(j2, java.math.RoundingMode.FLOOR) + 1;
            j3++;
        }
        if (j2 > 1) {
            arrayList.add(java.math.BigInteger.valueOf(j2));
        }
        return listProduct(arrayList).shiftLeft(iNumberOfTrailingZeros);
    }

    static java.math.BigInteger listProduct(java.util.List<java.math.BigInteger> list) {
        return listProduct(list, 0, list.size());
    }

    static java.math.BigInteger listProduct(java.util.List<java.math.BigInteger> list, int i, int i2) {
        int i3 = i2 - i;
        if (i3 == 0) {
            return java.math.BigInteger.ONE;
        }
        if (i3 == 1) {
            return list.get(i);
        }
        if (i3 == 2) {
            return list.get(i).multiply(list.get(i + 1));
        }
        if (i3 == 3) {
            return list.get(i).multiply(list.get(i + 1)).multiply(list.get(i + 2));
        }
        int i4 = (i2 + i) >>> 1;
        return listProduct(list, i, i4).multiply(listProduct(list, i4, i2));
    }

    public static java.math.BigInteger binomial(int i, int i2) {
        com.google.common.math.MathPreconditions.checkNonNegative("n", i);
        com.google.common.math.MathPreconditions.checkNonNegative("k", i2);
        int i3 = 1;
        com.google.common.base.Preconditions.checkArgument(i2 <= i, "k (%s) > n (%s)", i2, i);
        if (i2 > (i >> 1)) {
            i2 = i - i2;
        }
        if (i2 < com.google.common.math.LongMath.biggestBinomials.length && i <= com.google.common.math.LongMath.biggestBinomials[i2]) {
            return java.math.BigInteger.valueOf(com.google.common.math.LongMath.binomial(i, i2));
        }
        java.math.BigInteger bigIntegerDivide = java.math.BigInteger.ONE;
        long j = i;
        int iLog2 = com.google.common.math.LongMath.log2(j, java.math.RoundingMode.CEILING);
        long j2 = 1;
        while (true) {
            int i4 = iLog2;
            while (i3 < i2) {
                int i5 = i - i3;
                i3++;
                i4 += iLog2;
                if (i4 >= 63) {
                    bigIntegerDivide = bigIntegerDivide.multiply(java.math.BigInteger.valueOf(j)).divide(java.math.BigInteger.valueOf(j2));
                    j = i5;
                    j2 = i3;
                } else {
                    j *= (long) i5;
                    j2 *= (long) i3;
                }
            }
            return bigIntegerDivide.multiply(java.math.BigInteger.valueOf(j)).divide(java.math.BigInteger.valueOf(j2));
        }
    }

    static boolean fitsInLong(java.math.BigInteger bigInteger) {
        return bigInteger.bitLength() <= 63;
    }

    private BigIntegerMath() {
    }
}
