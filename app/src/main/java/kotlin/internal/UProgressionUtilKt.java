package kotlin.internal;

/* JADX INFO: compiled from: UProgressionUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\u0000\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\t\u001a'\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u000f\u0010\u0006\u001a'\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0011\u0010\t¨\u0006\u0012"}, d2 = {"differenceModulo", "Lkotlin/UInt;", "a", "b", "c", "differenceModulo-WZ9TVnA", "(III)I", "Lkotlin/ULong;", "differenceModulo-sambcqE", "(JJJ)J", "getProgressionLastElement", "start", "end", "step", "", "getProgressionLastElement-Nkh28Cs", "", "getProgressionLastElement-7ftBX0g", "kotlin-stdlib"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class UProgressionUtilKt {
    /* JADX INFO: renamed from: differenceModulo-WZ9TVnA, reason: not valid java name */
    private static final int m7582differenceModuloWZ9TVnA(int i, int i2, int i3) {
        int iM = kotlin.UByte$$ExternalSyntheticBackport0.m(i, i3);
        int iM2 = kotlin.UByte$$ExternalSyntheticBackport0.m(i2, i3);
        int iCompare = java.lang.Integer.compare(iM ^ Integer.MIN_VALUE, iM2 ^ Integer.MIN_VALUE);
        int iM6470constructorimpl = kotlin.UInt.m6470constructorimpl(iM - iM2);
        return iCompare >= 0 ? iM6470constructorimpl : kotlin.UInt.m6470constructorimpl(iM6470constructorimpl + i3);
    }

    /* JADX INFO: renamed from: differenceModulo-sambcqE, reason: not valid java name */
    private static final long m7583differenceModulosambcqE(long j, long j2, long j3) {
        long jM6443m = kotlin.UByte$$ExternalSyntheticBackport0.m6443m(j, j3);
        long jM6443m2 = kotlin.UByte$$ExternalSyntheticBackport0.m6443m(j2, j3);
        int iCompare = java.lang.Long.compare(jM6443m ^ Long.MIN_VALUE, jM6443m2 ^ Long.MIN_VALUE);
        long jM6549constructorimpl = kotlin.ULong.m6549constructorimpl(jM6443m - jM6443m2);
        return iCompare >= 0 ? jM6549constructorimpl : kotlin.ULong.m6549constructorimpl(jM6549constructorimpl + j3);
    }

    /* JADX INFO: renamed from: getProgressionLastElement-Nkh28Cs, reason: not valid java name */
    public static final int m7585getProgressionLastElementNkh28Cs(int i, int i2, int i3) {
        if (i3 > 0) {
            return java.lang.Integer.compare(i ^ Integer.MIN_VALUE, i2 ^ Integer.MIN_VALUE) >= 0 ? i2 : kotlin.UInt.m6470constructorimpl(i2 - m7582differenceModuloWZ9TVnA(i2, i, kotlin.UInt.m6470constructorimpl(i3)));
        }
        if (i3 < 0) {
            return java.lang.Integer.compare(i ^ Integer.MIN_VALUE, i2 ^ Integer.MIN_VALUE) <= 0 ? i2 : kotlin.UInt.m6470constructorimpl(i2 + m7582differenceModuloWZ9TVnA(i, i2, kotlin.UInt.m6470constructorimpl(-i3)));
        }
        throw new java.lang.IllegalArgumentException("Step is zero.");
    }

    /* JADX INFO: renamed from: getProgressionLastElement-7ftBX0g, reason: not valid java name */
    public static final long m7584getProgressionLastElement7ftBX0g(long j, long j2, long j3) {
        if (j3 > 0) {
            return java.lang.Long.compare(j ^ Long.MIN_VALUE, j2 ^ Long.MIN_VALUE) >= 0 ? j2 : kotlin.ULong.m6549constructorimpl(j2 - m7583differenceModulosambcqE(j2, j, kotlin.ULong.m6549constructorimpl(j3)));
        }
        if (j3 < 0) {
            return java.lang.Long.compare(j ^ Long.MIN_VALUE, j2 ^ Long.MIN_VALUE) <= 0 ? j2 : kotlin.ULong.m6549constructorimpl(j2 + m7583differenceModulosambcqE(j, j2, kotlin.ULong.m6549constructorimpl(-j3)));
        }
        throw new java.lang.IllegalArgumentException("Step is zero.");
    }
}
