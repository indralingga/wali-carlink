package com.google.common.base;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.base.ElementTypesAreNonnullByDefault
public final class Strings {
    private Strings() {
    }

    public static java.lang.String nullToEmpty(@javax.annotation.CheckForNull java.lang.String str) {
        return com.google.common.base.Platform.nullToEmpty(str);
    }

    @javax.annotation.CheckForNull
    public static java.lang.String emptyToNull(@javax.annotation.CheckForNull java.lang.String str) {
        return com.google.common.base.Platform.emptyToNull(str);
    }

    public static boolean isNullOrEmpty(@javax.annotation.CheckForNull java.lang.String str) {
        return com.google.common.base.Platform.stringIsNullOrEmpty(str);
    }

    public static java.lang.String padStart(java.lang.String str, int i, char c) {
        com.google.common.base.Preconditions.checkNotNull(str);
        if (str.length() >= i) {
            return str;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder(i);
        for (int length = str.length(); length < i; length++) {
            sb.append(c);
        }
        sb.append(str);
        return sb.toString();
    }

    public static java.lang.String padEnd(java.lang.String str, int i, char c) {
        com.google.common.base.Preconditions.checkNotNull(str);
        if (str.length() >= i) {
            return str;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder(i);
        sb.append(str);
        for (int length = str.length(); length < i; length++) {
            sb.append(c);
        }
        return sb.toString();
    }

    public static java.lang.String repeat(java.lang.String str, int i) {
        com.google.common.base.Preconditions.checkNotNull(str);
        if (i <= 1) {
            com.google.common.base.Preconditions.checkArgument(i >= 0, "invalid count: %s", i);
            return i == 0 ? "" : str;
        }
        int length = str.length();
        long j = ((long) length) * ((long) i);
        int i2 = (int) j;
        if (i2 != j) {
            throw new java.lang.ArrayIndexOutOfBoundsException(new java.lang.StringBuilder(51).append("Required array size too large: ").append(j).toString());
        }
        char[] cArr = new char[i2];
        str.getChars(0, length, cArr, 0);
        while (true) {
            int i3 = i2 - length;
            if (length < i3) {
                java.lang.System.arraycopy(cArr, 0, cArr, length, length);
                length <<= 1;
            } else {
                java.lang.System.arraycopy(cArr, 0, cArr, length, i3);
                return new java.lang.String(cArr);
            }
        }
    }

    public static java.lang.String commonPrefix(java.lang.CharSequence charSequence, java.lang.CharSequence charSequence2) {
        com.google.common.base.Preconditions.checkNotNull(charSequence);
        com.google.common.base.Preconditions.checkNotNull(charSequence2);
        int iMin = java.lang.Math.min(charSequence.length(), charSequence2.length());
        int i = 0;
        while (i < iMin && charSequence.charAt(i) == charSequence2.charAt(i)) {
            i++;
        }
        int i2 = i - 1;
        if (validSurrogatePairAt(charSequence, i2) || validSurrogatePairAt(charSequence2, i2)) {
            i--;
        }
        return charSequence.subSequence(0, i).toString();
    }

    public static java.lang.String commonSuffix(java.lang.CharSequence charSequence, java.lang.CharSequence charSequence2) {
        com.google.common.base.Preconditions.checkNotNull(charSequence);
        com.google.common.base.Preconditions.checkNotNull(charSequence2);
        int iMin = java.lang.Math.min(charSequence.length(), charSequence2.length());
        int i = 0;
        while (i < iMin && charSequence.charAt((charSequence.length() - i) - 1) == charSequence2.charAt((charSequence2.length() - i) - 1)) {
            i++;
        }
        if (validSurrogatePairAt(charSequence, (charSequence.length() - i) - 1) || validSurrogatePairAt(charSequence2, (charSequence2.length() - i) - 1)) {
            i--;
        }
        return charSequence.subSequence(charSequence.length() - i, charSequence.length()).toString();
    }

    static boolean validSurrogatePairAt(java.lang.CharSequence charSequence, int i) {
        return i >= 0 && i <= charSequence.length() + (-2) && java.lang.Character.isHighSurrogate(charSequence.charAt(i)) && java.lang.Character.isLowSurrogate(charSequence.charAt(i + 1));
    }

    public static java.lang.String lenientFormat(@javax.annotation.CheckForNull java.lang.String str, @javax.annotation.CheckForNull java.lang.Object... objArr) {
        int iIndexOf;
        java.lang.String strValueOf = java.lang.String.valueOf(str);
        int i = 0;
        if (objArr == null) {
            objArr = new java.lang.Object[]{"(Object[])null"};
        } else {
            for (int i2 = 0; i2 < objArr.length; i2++) {
                objArr[i2] = lenientToString(objArr[i2]);
            }
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder(strValueOf.length() + (objArr.length * 16));
        int i3 = 0;
        while (i < objArr.length && (iIndexOf = strValueOf.indexOf("%s", i3)) != -1) {
            sb.append((java.lang.CharSequence) strValueOf, i3, iIndexOf);
            sb.append(objArr[i]);
            i3 = iIndexOf + 2;
            i++;
        }
        sb.append((java.lang.CharSequence) strValueOf, i3, strValueOf.length());
        if (i < objArr.length) {
            sb.append(" [");
            sb.append(objArr[i]);
            for (int i4 = i + 1; i4 < objArr.length; i4++) {
                sb.append(", ");
                sb.append(objArr[i4]);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    private static java.lang.String lenientToString(@javax.annotation.CheckForNull java.lang.Object obj) {
        if (obj == null) {
            return "null";
        }
        try {
            return obj.toString();
        } catch (java.lang.Exception e) {
            java.lang.String name = obj.getClass().getName();
            java.lang.String hexString = java.lang.Integer.toHexString(java.lang.System.identityHashCode(obj));
            java.lang.String string = new java.lang.StringBuilder(java.lang.String.valueOf(name).length() + 1 + java.lang.String.valueOf(hexString).length()).append(name).append('@').append(hexString).toString();
            java.util.logging.Logger logger = java.util.logging.Logger.getLogger("com.google.common.base.Strings");
            java.util.logging.Level level = java.util.logging.Level.WARNING;
            java.lang.String strValueOf = java.lang.String.valueOf(string);
            logger.log(level, strValueOf.length() != 0 ? "Exception during lenientFormat for ".concat(strValueOf) : new java.lang.String("Exception during lenientFormat for "), (java.lang.Throwable) e);
            java.lang.String name2 = e.getClass().getName();
            return new java.lang.StringBuilder(java.lang.String.valueOf(string).length() + 9 + java.lang.String.valueOf(name2).length()).append("<").append(string).append(" threw ").append(name2).append(">").toString();
        }
    }
}
