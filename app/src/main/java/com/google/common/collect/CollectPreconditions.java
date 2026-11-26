package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.collect.ElementTypesAreNonnullByDefault
final class CollectPreconditions {
    CollectPreconditions() {
    }

    static void checkEntryNotNull(java.lang.Object obj, java.lang.Object obj2) {
        if (obj == null) {
            java.lang.String strValueOf = java.lang.String.valueOf(obj2);
            throw new java.lang.NullPointerException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 24).append("null key in entry: null=").append(strValueOf).toString());
        }
        if (obj2 != null) {
            return;
        }
        java.lang.String strValueOf2 = java.lang.String.valueOf(obj);
        throw new java.lang.NullPointerException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf2).length() + 26).append("null value in entry: ").append(strValueOf2).append("=null").toString());
    }

    static int checkNonnegative(int i, java.lang.String str) {
        if (i >= 0) {
            return i;
        }
        throw new java.lang.IllegalArgumentException(new java.lang.StringBuilder(java.lang.String.valueOf(str).length() + 40).append(str).append(" cannot be negative but was: ").append(i).toString());
    }

    static long checkNonnegative(long j, java.lang.String str) {
        if (j >= 0) {
            return j;
        }
        throw new java.lang.IllegalArgumentException(new java.lang.StringBuilder(java.lang.String.valueOf(str).length() + 49).append(str).append(" cannot be negative but was: ").append(j).toString());
    }

    static void checkPositive(int i, java.lang.String str) {
        if (i <= 0) {
            throw new java.lang.IllegalArgumentException(new java.lang.StringBuilder(java.lang.String.valueOf(str).length() + 38).append(str).append(" must be positive but was: ").append(i).toString());
        }
    }

    static void checkRemove(boolean z) {
        com.google.common.base.Preconditions.checkState(z, "no calls to next() since the last call to remove()");
    }
}
