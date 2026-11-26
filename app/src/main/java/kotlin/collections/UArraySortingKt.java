package kotlin.collections;

/* JADX INFO: compiled from: UArraySorting.kt */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0010\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\t\u0010\n\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\f\u0010\r\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a'\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a'\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a'\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a'\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a'\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u001e\u0010\u0014\u001a'\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u001f\u0010\u0016\u001a'\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0004\b \u0010\u0018\u001a'\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0004\b!\u0010\u001a¨\u0006\""}, d2 = {"partition", "", "array", "Lkotlin/UByteArray;", "left", "right", "partition-4UcCI2c", "([BII)I", "Lkotlin/UIntArray;", "partition-oBK06Vg", "([III)I", "Lkotlin/ULongArray;", "partition--nroSd4", "([JII)I", "Lkotlin/UShortArray;", "partition-Aa5vz7o", "([SII)I", "quickSort", "", "quickSort-4UcCI2c", "([BII)V", "quickSort-oBK06Vg", "([III)V", "quickSort--nroSd4", "([JII)V", "quickSort-Aa5vz7o", "([SII)V", "sortArray", "fromIndex", "toIndex", "sortArray-4UcCI2c", "sortArray-oBK06Vg", "sortArray--nroSd4", "sortArray-Aa5vz7o", "kotlin-stdlib"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class UArraySortingKt {
    /* JADX INFO: renamed from: partition-4UcCI2c, reason: not valid java name */
    private static final int m6831partition4UcCI2c(byte[] bArr, int i, int i2) {
        int i3;
        byte bM6451getw2LRezQ = kotlin.UByteArray.m6451getw2LRezQ(bArr, (i + i2) / 2);
        while (i <= i2) {
            while (true) {
                i3 = bM6451getw2LRezQ & 255;
                if (kotlin.jvm.internal.Intrinsics.compare(kotlin.UByteArray.m6451getw2LRezQ(bArr, i) & 255, i3) >= 0) {
                    break;
                }
                i++;
            }
            while (kotlin.jvm.internal.Intrinsics.compare(kotlin.UByteArray.m6451getw2LRezQ(bArr, i2) & 255, i3) > 0) {
                i2--;
            }
            if (i <= i2) {
                byte bM6451getw2LRezQ2 = kotlin.UByteArray.m6451getw2LRezQ(bArr, i);
                kotlin.UByteArray.m6456setVurrAj0(bArr, i, kotlin.UByteArray.m6451getw2LRezQ(bArr, i2));
                kotlin.UByteArray.m6456setVurrAj0(bArr, i2, bM6451getw2LRezQ2);
                i++;
                i2--;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: quickSort-4UcCI2c, reason: not valid java name */
    private static final void m6835quickSort4UcCI2c(byte[] bArr, int i, int i2) {
        int iM6831partition4UcCI2c = m6831partition4UcCI2c(bArr, i, i2);
        int i3 = iM6831partition4UcCI2c - 1;
        if (i < i3) {
            m6835quickSort4UcCI2c(bArr, i, i3);
        }
        if (iM6831partition4UcCI2c < i2) {
            m6835quickSort4UcCI2c(bArr, iM6831partition4UcCI2c, i2);
        }
    }

    /* JADX INFO: renamed from: partition-Aa5vz7o, reason: not valid java name */
    private static final int m6832partitionAa5vz7o(short[] sArr, int i, int i2) {
        int i3;
        short sM6714getMh2AYeg = kotlin.UShortArray.m6714getMh2AYeg(sArr, (i + i2) / 2);
        while (i <= i2) {
            while (true) {
                int iM6714getMh2AYeg = kotlin.UShortArray.m6714getMh2AYeg(sArr, i) & kotlin.UShort.MAX_VALUE;
                i3 = sM6714getMh2AYeg & kotlin.UShort.MAX_VALUE;
                if (kotlin.jvm.internal.Intrinsics.compare(iM6714getMh2AYeg, i3) >= 0) {
                    break;
                }
                i++;
            }
            while (kotlin.jvm.internal.Intrinsics.compare(kotlin.UShortArray.m6714getMh2AYeg(sArr, i2) & kotlin.UShort.MAX_VALUE, i3) > 0) {
                i2--;
            }
            if (i <= i2) {
                short sM6714getMh2AYeg2 = kotlin.UShortArray.m6714getMh2AYeg(sArr, i);
                kotlin.UShortArray.m6719set01HTLdE(sArr, i, kotlin.UShortArray.m6714getMh2AYeg(sArr, i2));
                kotlin.UShortArray.m6719set01HTLdE(sArr, i2, sM6714getMh2AYeg2);
                i++;
                i2--;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: quickSort-Aa5vz7o, reason: not valid java name */
    private static final void m6836quickSortAa5vz7o(short[] sArr, int i, int i2) {
        int iM6832partitionAa5vz7o = m6832partitionAa5vz7o(sArr, i, i2);
        int i3 = iM6832partitionAa5vz7o - 1;
        if (i < i3) {
            m6836quickSortAa5vz7o(sArr, i, i3);
        }
        if (iM6832partitionAa5vz7o < i2) {
            m6836quickSortAa5vz7o(sArr, iM6832partitionAa5vz7o, i2);
        }
    }

    /* JADX INFO: renamed from: partition-oBK06Vg, reason: not valid java name */
    private static final int m6833partitionoBK06Vg(int[] iArr, int i, int i2) {
        int iM6530getpVg5ArA = kotlin.UIntArray.m6530getpVg5ArA(iArr, (i + i2) / 2);
        while (i <= i2) {
            while (java.lang.Integer.compare(kotlin.UIntArray.m6530getpVg5ArA(iArr, i) ^ Integer.MIN_VALUE, iM6530getpVg5ArA ^ Integer.MIN_VALUE) < 0) {
                i++;
            }
            while (java.lang.Integer.compare(kotlin.UIntArray.m6530getpVg5ArA(iArr, i2) ^ Integer.MIN_VALUE, iM6530getpVg5ArA ^ Integer.MIN_VALUE) > 0) {
                i2--;
            }
            if (i <= i2) {
                int iM6530getpVg5ArA2 = kotlin.UIntArray.m6530getpVg5ArA(iArr, i);
                kotlin.UIntArray.m6535setVXSXFK8(iArr, i, kotlin.UIntArray.m6530getpVg5ArA(iArr, i2));
                kotlin.UIntArray.m6535setVXSXFK8(iArr, i2, iM6530getpVg5ArA2);
                i++;
                i2--;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: quickSort-oBK06Vg, reason: not valid java name */
    private static final void m6837quickSortoBK06Vg(int[] iArr, int i, int i2) {
        int iM6833partitionoBK06Vg = m6833partitionoBK06Vg(iArr, i, i2);
        int i3 = iM6833partitionoBK06Vg - 1;
        if (i < i3) {
            m6837quickSortoBK06Vg(iArr, i, i3);
        }
        if (iM6833partitionoBK06Vg < i2) {
            m6837quickSortoBK06Vg(iArr, iM6833partitionoBK06Vg, i2);
        }
    }

    /* JADX INFO: renamed from: partition--nroSd4, reason: not valid java name */
    private static final int m6830partitionnroSd4(long[] jArr, int i, int i2) {
        long jM6609getsVKNKU = kotlin.ULongArray.m6609getsVKNKU(jArr, (i + i2) / 2);
        while (i <= i2) {
            while (java.lang.Long.compare(kotlin.ULongArray.m6609getsVKNKU(jArr, i) ^ Long.MIN_VALUE, jM6609getsVKNKU ^ Long.MIN_VALUE) < 0) {
                i++;
            }
            while (java.lang.Long.compare(kotlin.ULongArray.m6609getsVKNKU(jArr, i2) ^ Long.MIN_VALUE, jM6609getsVKNKU ^ Long.MIN_VALUE) > 0) {
                i2--;
            }
            if (i <= i2) {
                long jM6609getsVKNKU2 = kotlin.ULongArray.m6609getsVKNKU(jArr, i);
                kotlin.ULongArray.m6614setk8EXiF4(jArr, i, kotlin.ULongArray.m6609getsVKNKU(jArr, i2));
                kotlin.ULongArray.m6614setk8EXiF4(jArr, i2, jM6609getsVKNKU2);
                i++;
                i2--;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: quickSort--nroSd4, reason: not valid java name */
    private static final void m6834quickSortnroSd4(long[] jArr, int i, int i2) {
        int iM6830partitionnroSd4 = m6830partitionnroSd4(jArr, i, i2);
        int i3 = iM6830partitionnroSd4 - 1;
        if (i < i3) {
            m6834quickSortnroSd4(jArr, i, i3);
        }
        if (iM6830partitionnroSd4 < i2) {
            m6834quickSortnroSd4(jArr, iM6830partitionnroSd4, i2);
        }
    }

    /* JADX INFO: renamed from: sortArray-4UcCI2c, reason: not valid java name */
    public static final void m6839sortArray4UcCI2c(byte[] array, int i, int i2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(array, "array");
        m6835quickSort4UcCI2c(array, i, i2 - 1);
    }

    /* JADX INFO: renamed from: sortArray-Aa5vz7o, reason: not valid java name */
    public static final void m6840sortArrayAa5vz7o(short[] array, int i, int i2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(array, "array");
        m6836quickSortAa5vz7o(array, i, i2 - 1);
    }

    /* JADX INFO: renamed from: sortArray-oBK06Vg, reason: not valid java name */
    public static final void m6841sortArrayoBK06Vg(int[] array, int i, int i2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(array, "array");
        m6837quickSortoBK06Vg(array, i, i2 - 1);
    }

    /* JADX INFO: renamed from: sortArray--nroSd4, reason: not valid java name */
    public static final void m6838sortArraynroSd4(long[] array, int i, int i2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(array, "array");
        m6834quickSortnroSd4(array, i, i2 - 1);
    }
}
