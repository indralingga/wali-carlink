package com.google.common.base;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.base.ElementTypesAreNonnullByDefault
public abstract class CharMatcher implements com.google.common.base.Predicate<java.lang.Character> {
    private static final int DISTINCT_CHARS = 65536;

    private static boolean isSmall(int i, int i2) {
        return i <= 1023 && i2 > i * 64;
    }

    public abstract boolean matches(char c);

    public static com.google.common.base.CharMatcher any() {
        return com.google.common.base.CharMatcher.Any.INSTANCE;
    }

    public static com.google.common.base.CharMatcher none() {
        return com.google.common.base.CharMatcher.None.INSTANCE;
    }

    public static com.google.common.base.CharMatcher whitespace() {
        return com.google.common.base.CharMatcher.Whitespace.INSTANCE;
    }

    public static com.google.common.base.CharMatcher breakingWhitespace() {
        return com.google.common.base.CharMatcher.BreakingWhitespace.INSTANCE;
    }

    public static com.google.common.base.CharMatcher ascii() {
        return com.google.common.base.CharMatcher.Ascii.INSTANCE;
    }

    @java.lang.Deprecated
    public static com.google.common.base.CharMatcher digit() {
        return com.google.common.base.CharMatcher.Digit.INSTANCE;
    }

    @java.lang.Deprecated
    public static com.google.common.base.CharMatcher javaDigit() {
        return com.google.common.base.CharMatcher.JavaDigit.INSTANCE;
    }

    @java.lang.Deprecated
    public static com.google.common.base.CharMatcher javaLetter() {
        return com.google.common.base.CharMatcher.JavaLetter.INSTANCE;
    }

    @java.lang.Deprecated
    public static com.google.common.base.CharMatcher javaLetterOrDigit() {
        return com.google.common.base.CharMatcher.JavaLetterOrDigit.INSTANCE;
    }

    @java.lang.Deprecated
    public static com.google.common.base.CharMatcher javaUpperCase() {
        return com.google.common.base.CharMatcher.JavaUpperCase.INSTANCE;
    }

    @java.lang.Deprecated
    public static com.google.common.base.CharMatcher javaLowerCase() {
        return com.google.common.base.CharMatcher.JavaLowerCase.INSTANCE;
    }

    public static com.google.common.base.CharMatcher javaIsoControl() {
        return com.google.common.base.CharMatcher.JavaIsoControl.INSTANCE;
    }

    @java.lang.Deprecated
    public static com.google.common.base.CharMatcher invisible() {
        return com.google.common.base.CharMatcher.Invisible.INSTANCE;
    }

    @java.lang.Deprecated
    public static com.google.common.base.CharMatcher singleWidth() {
        return com.google.common.base.CharMatcher.SingleWidth.INSTANCE;
    }

    public static com.google.common.base.CharMatcher is(char c) {
        return new com.google.common.base.CharMatcher.Is(c);
    }

    public static com.google.common.base.CharMatcher isNot(char c) {
        return new com.google.common.base.CharMatcher.IsNot(c);
    }

    public static com.google.common.base.CharMatcher anyOf(java.lang.CharSequence charSequence) {
        int length = charSequence.length();
        if (length == 0) {
            return none();
        }
        if (length == 1) {
            return is(charSequence.charAt(0));
        }
        if (length == 2) {
            return isEither(charSequence.charAt(0), charSequence.charAt(1));
        }
        return new com.google.common.base.CharMatcher.AnyOf(charSequence);
    }

    public static com.google.common.base.CharMatcher noneOf(java.lang.CharSequence charSequence) {
        return anyOf(charSequence).negate();
    }

    public static com.google.common.base.CharMatcher inRange(char c, char c2) {
        return new com.google.common.base.CharMatcher.InRange(c, c2);
    }

    public static com.google.common.base.CharMatcher forPredicate(com.google.common.base.Predicate<? super java.lang.Character> predicate) {
        return predicate instanceof com.google.common.base.CharMatcher ? (com.google.common.base.CharMatcher) predicate : new com.google.common.base.CharMatcher.ForPredicate(predicate);
    }

    protected CharMatcher() {
    }

    public com.google.common.base.CharMatcher negate() {
        return new com.google.common.base.CharMatcher.Negated(this);
    }

    public com.google.common.base.CharMatcher and(com.google.common.base.CharMatcher charMatcher) {
        return new com.google.common.base.CharMatcher.And(this, charMatcher);
    }

    public com.google.common.base.CharMatcher or(com.google.common.base.CharMatcher charMatcher) {
        return new com.google.common.base.CharMatcher.Or(this, charMatcher);
    }

    public com.google.common.base.CharMatcher precomputed() {
        return com.google.common.base.Platform.precomputeCharMatcher(this);
    }

    com.google.common.base.CharMatcher precomputedInternal() {
        java.lang.String strConcat;
        java.util.BitSet bitSet = new java.util.BitSet();
        setBits(bitSet);
        int iCardinality = bitSet.cardinality();
        if (iCardinality * 2 <= 65536) {
            return precomputedPositive(iCardinality, bitSet, toString());
        }
        bitSet.flip(0, 65536);
        int i = 65536 - iCardinality;
        final java.lang.String string = toString();
        if (string.endsWith(".negate()")) {
            strConcat = string.substring(0, string.length() - 9);
        } else {
            java.lang.String strValueOf = java.lang.String.valueOf(string);
            strConcat = ".negate()".length() != 0 ? strValueOf.concat(".negate()") : new java.lang.String(strValueOf);
        }
        return new com.google.common.base.CharMatcher.NegatedFastMatcher(this, precomputedPositive(i, bitSet, strConcat)) { // from class: com.google.common.base.CharMatcher.1
            @Override // com.google.common.base.CharMatcher.Negated, com.google.common.base.CharMatcher
            public java.lang.String toString() {
                return string;
            }
        };
    }

    private static com.google.common.base.CharMatcher precomputedPositive(int i, java.util.BitSet bitSet, java.lang.String str) {
        if (i == 0) {
            return none();
        }
        if (i == 1) {
            return is((char) bitSet.nextSetBit(0));
        }
        if (i == 2) {
            char cNextSetBit = (char) bitSet.nextSetBit(0);
            return isEither(cNextSetBit, (char) bitSet.nextSetBit(cNextSetBit + 1));
        }
        if (isSmall(i, bitSet.length())) {
            return com.google.common.base.SmallCharMatcher.from(bitSet, str);
        }
        return new com.google.common.base.CharMatcher.BitSetMatcher(bitSet, str);
    }

    void setBits(java.util.BitSet bitSet) {
        for (int i = 65535; i >= 0; i--) {
            if (matches((char) i)) {
                bitSet.set(i);
            }
        }
    }

    public boolean matchesAnyOf(java.lang.CharSequence charSequence) {
        return !matchesNoneOf(charSequence);
    }

    public boolean matchesAllOf(java.lang.CharSequence charSequence) {
        for (int length = charSequence.length() - 1; length >= 0; length--) {
            if (!matches(charSequence.charAt(length))) {
                return false;
            }
        }
        return true;
    }

    public boolean matchesNoneOf(java.lang.CharSequence charSequence) {
        return indexIn(charSequence) == -1;
    }

    public int indexIn(java.lang.CharSequence charSequence) {
        return indexIn(charSequence, 0);
    }

    public int indexIn(java.lang.CharSequence charSequence, int i) {
        int length = charSequence.length();
        com.google.common.base.Preconditions.checkPositionIndex(i, length);
        while (i < length) {
            if (matches(charSequence.charAt(i))) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public int lastIndexIn(java.lang.CharSequence charSequence) {
        for (int length = charSequence.length() - 1; length >= 0; length--) {
            if (matches(charSequence.charAt(length))) {
                return length;
            }
        }
        return -1;
    }

    public int countIn(java.lang.CharSequence charSequence) {
        int i = 0;
        for (int i2 = 0; i2 < charSequence.length(); i2++) {
            if (matches(charSequence.charAt(i2))) {
                i++;
            }
        }
        return i;
    }

    public java.lang.String removeFrom(java.lang.CharSequence charSequence) {
        java.lang.String string = charSequence.toString();
        int iIndexIn = indexIn(string);
        if (iIndexIn == -1) {
            return string;
        }
        char[] charArray = string.toCharArray();
        int i = 1;
        while (true) {
            iIndexIn++;
            while (iIndexIn != charArray.length) {
                if (matches(charArray[iIndexIn])) {
                    i++;
                } else {
                    charArray[iIndexIn - i] = charArray[iIndexIn];
                    iIndexIn++;
                }
            }
            return new java.lang.String(charArray, 0, iIndexIn - i);
        }
    }

    public java.lang.String retainFrom(java.lang.CharSequence charSequence) {
        return negate().removeFrom(charSequence);
    }

    public java.lang.String replaceFrom(java.lang.CharSequence charSequence, char c) {
        java.lang.String string = charSequence.toString();
        int iIndexIn = indexIn(string);
        if (iIndexIn == -1) {
            return string;
        }
        char[] charArray = string.toCharArray();
        charArray[iIndexIn] = c;
        while (true) {
            iIndexIn++;
            if (iIndexIn < charArray.length) {
                if (matches(charArray[iIndexIn])) {
                    charArray[iIndexIn] = c;
                }
            } else {
                return new java.lang.String(charArray);
            }
        }
    }

    public java.lang.String replaceFrom(java.lang.CharSequence charSequence, java.lang.CharSequence charSequence2) {
        int length = charSequence2.length();
        if (length == 0) {
            return removeFrom(charSequence);
        }
        int i = 0;
        if (length == 1) {
            return replaceFrom(charSequence, charSequence2.charAt(0));
        }
        java.lang.String string = charSequence.toString();
        int iIndexIn = indexIn(string);
        if (iIndexIn == -1) {
            return string;
        }
        int length2 = string.length();
        java.lang.StringBuilder sb = new java.lang.StringBuilder(((length2 * 3) / 2) + 16);
        do {
            sb.append((java.lang.CharSequence) string, i, iIndexIn);
            sb.append(charSequence2);
            i = iIndexIn + 1;
            iIndexIn = indexIn(string, i);
        } while (iIndexIn != -1);
        sb.append((java.lang.CharSequence) string, i, length2);
        return sb.toString();
    }

    public java.lang.String trimFrom(java.lang.CharSequence charSequence) {
        int length = charSequence.length();
        int i = 0;
        while (i < length && matches(charSequence.charAt(i))) {
            i++;
        }
        int i2 = length - 1;
        while (i2 > i && matches(charSequence.charAt(i2))) {
            i2--;
        }
        return charSequence.subSequence(i, i2 + 1).toString();
    }

    public java.lang.String trimLeadingFrom(java.lang.CharSequence charSequence) {
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            if (!matches(charSequence.charAt(i))) {
                return charSequence.subSequence(i, length).toString();
            }
        }
        return "";
    }

    public java.lang.String trimTrailingFrom(java.lang.CharSequence charSequence) {
        for (int length = charSequence.length() - 1; length >= 0; length--) {
            if (!matches(charSequence.charAt(length))) {
                return charSequence.subSequence(0, length + 1).toString();
            }
        }
        return "";
    }

    public java.lang.String collapseFrom(java.lang.CharSequence charSequence, char c) {
        int length = charSequence.length();
        int i = 0;
        while (i < length) {
            char cCharAt = charSequence.charAt(i);
            if (matches(cCharAt)) {
                if (cCharAt != c || (i != length - 1 && matches(charSequence.charAt(i + 1)))) {
                    return finishCollapseFrom(charSequence, i + 1, length, c, new java.lang.StringBuilder(length).append(charSequence, 0, i).append(c), true);
                }
                i++;
            }
            i++;
        }
        return charSequence.toString();
    }

    public java.lang.String trimAndCollapseFrom(java.lang.CharSequence charSequence, char c) {
        int length = charSequence.length();
        int i = length - 1;
        int i2 = 0;
        while (i2 < length && matches(charSequence.charAt(i2))) {
            i2++;
        }
        int i3 = i;
        while (i3 > i2 && matches(charSequence.charAt(i3))) {
            i3--;
        }
        if (i2 == 0 && i3 == i) {
            return collapseFrom(charSequence, c);
        }
        int i4 = i3 + 1;
        return finishCollapseFrom(charSequence, i2, i4, c, new java.lang.StringBuilder(i4 - i2), false);
    }

    private java.lang.String finishCollapseFrom(java.lang.CharSequence charSequence, int i, int i2, char c, java.lang.StringBuilder sb, boolean z) {
        while (i < i2) {
            char cCharAt = charSequence.charAt(i);
            if (!matches(cCharAt)) {
                sb.append(cCharAt);
                z = false;
            } else if (!z) {
                sb.append(c);
                z = true;
            }
            i++;
        }
        return sb.toString();
    }

    @Override // com.google.common.base.Predicate
    @java.lang.Deprecated
    public boolean apply(java.lang.Character ch) {
        return matches(ch.charValue());
    }

    public java.lang.String toString() {
        return super.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static java.lang.String showCharacter(char c) {
        char[] cArr = {'\\', 'u', 0, 0, 0, 0};
        for (int i = 0; i < 4; i++) {
            cArr[5 - i] = "0123456789ABCDEF".charAt(c & 15);
            c = (char) (c >> 4);
        }
        return java.lang.String.copyValueOf(cArr);
    }

    static abstract class FastMatcher extends com.google.common.base.CharMatcher {
        @Override // com.google.common.base.CharMatcher
        public final com.google.common.base.CharMatcher precomputed() {
            return this;
        }

        FastMatcher() {
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        @java.lang.Deprecated
        public /* bridge */ /* synthetic */ boolean apply(java.lang.Character ch) {
            return super.apply(ch);
        }

        @Override // com.google.common.base.CharMatcher
        public com.google.common.base.CharMatcher negate() {
            return new com.google.common.base.CharMatcher.NegatedFastMatcher(this);
        }
    }

    static abstract class NamedFastMatcher extends com.google.common.base.CharMatcher.FastMatcher {
        private final java.lang.String description;

        @Override // com.google.common.base.CharMatcher
        public final java.lang.String toString() {
            return this.description;
        }

        NamedFastMatcher(java.lang.String str) {
            this.description = (java.lang.String) com.google.common.base.Preconditions.checkNotNull(str);
        }
    }

    static class NegatedFastMatcher extends com.google.common.base.CharMatcher.Negated {
        @Override // com.google.common.base.CharMatcher
        public final com.google.common.base.CharMatcher precomputed() {
            return this;
        }

        NegatedFastMatcher(com.google.common.base.CharMatcher charMatcher) {
            super(charMatcher);
        }
    }

    private static final class BitSetMatcher extends com.google.common.base.CharMatcher.NamedFastMatcher {
        private final java.util.BitSet table;

        private BitSetMatcher(java.util.BitSet bitSet, java.lang.String str) {
            super(str);
            this.table = bitSet.length() + 64 < bitSet.size() ? (java.util.BitSet) bitSet.clone() : bitSet;
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return this.table.get(c);
        }

        @Override // com.google.common.base.CharMatcher
        void setBits(java.util.BitSet bitSet) {
            bitSet.or(this.table);
        }
    }

    private static final class Any extends com.google.common.base.CharMatcher.NamedFastMatcher {
        static final com.google.common.base.CharMatcher.Any INSTANCE = new com.google.common.base.CharMatcher.Any();

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return true;
        }

        private Any() {
            super("CharMatcher.any()");
        }

        @Override // com.google.common.base.CharMatcher
        public int indexIn(java.lang.CharSequence charSequence) {
            return charSequence.length() == 0 ? -1 : 0;
        }

        @Override // com.google.common.base.CharMatcher
        public int indexIn(java.lang.CharSequence charSequence, int i) {
            int length = charSequence.length();
            com.google.common.base.Preconditions.checkPositionIndex(i, length);
            if (i == length) {
                return -1;
            }
            return i;
        }

        @Override // com.google.common.base.CharMatcher
        public int lastIndexIn(java.lang.CharSequence charSequence) {
            return charSequence.length() - 1;
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matchesAllOf(java.lang.CharSequence charSequence) {
            com.google.common.base.Preconditions.checkNotNull(charSequence);
            return true;
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matchesNoneOf(java.lang.CharSequence charSequence) {
            return charSequence.length() == 0;
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String removeFrom(java.lang.CharSequence charSequence) {
            com.google.common.base.Preconditions.checkNotNull(charSequence);
            return "";
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String replaceFrom(java.lang.CharSequence charSequence, char c) {
            char[] cArr = new char[charSequence.length()];
            java.util.Arrays.fill(cArr, c);
            return new java.lang.String(cArr);
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String replaceFrom(java.lang.CharSequence charSequence, java.lang.CharSequence charSequence2) {
            java.lang.StringBuilder sb = new java.lang.StringBuilder(charSequence.length() * charSequence2.length());
            for (int i = 0; i < charSequence.length(); i++) {
                sb.append(charSequence2);
            }
            return sb.toString();
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String collapseFrom(java.lang.CharSequence charSequence, char c) {
            return charSequence.length() == 0 ? "" : java.lang.String.valueOf(c);
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String trimFrom(java.lang.CharSequence charSequence) {
            com.google.common.base.Preconditions.checkNotNull(charSequence);
            return "";
        }

        @Override // com.google.common.base.CharMatcher
        public int countIn(java.lang.CharSequence charSequence) {
            return charSequence.length();
        }

        @Override // com.google.common.base.CharMatcher
        public com.google.common.base.CharMatcher and(com.google.common.base.CharMatcher charMatcher) {
            return (com.google.common.base.CharMatcher) com.google.common.base.Preconditions.checkNotNull(charMatcher);
        }

        @Override // com.google.common.base.CharMatcher
        public com.google.common.base.CharMatcher or(com.google.common.base.CharMatcher charMatcher) {
            com.google.common.base.Preconditions.checkNotNull(charMatcher);
            return this;
        }

        @Override // com.google.common.base.CharMatcher.FastMatcher, com.google.common.base.CharMatcher
        public com.google.common.base.CharMatcher negate() {
            return none();
        }
    }

    private static final class None extends com.google.common.base.CharMatcher.NamedFastMatcher {
        static final com.google.common.base.CharMatcher.None INSTANCE = new com.google.common.base.CharMatcher.None();

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return false;
        }

        private None() {
            super("CharMatcher.none()");
        }

        @Override // com.google.common.base.CharMatcher
        public int indexIn(java.lang.CharSequence charSequence) {
            com.google.common.base.Preconditions.checkNotNull(charSequence);
            return -1;
        }

        @Override // com.google.common.base.CharMatcher
        public int indexIn(java.lang.CharSequence charSequence, int i) {
            com.google.common.base.Preconditions.checkPositionIndex(i, charSequence.length());
            return -1;
        }

        @Override // com.google.common.base.CharMatcher
        public int lastIndexIn(java.lang.CharSequence charSequence) {
            com.google.common.base.Preconditions.checkNotNull(charSequence);
            return -1;
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matchesAllOf(java.lang.CharSequence charSequence) {
            return charSequence.length() == 0;
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matchesNoneOf(java.lang.CharSequence charSequence) {
            com.google.common.base.Preconditions.checkNotNull(charSequence);
            return true;
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String removeFrom(java.lang.CharSequence charSequence) {
            return charSequence.toString();
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String replaceFrom(java.lang.CharSequence charSequence, char c) {
            return charSequence.toString();
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String replaceFrom(java.lang.CharSequence charSequence, java.lang.CharSequence charSequence2) {
            com.google.common.base.Preconditions.checkNotNull(charSequence2);
            return charSequence.toString();
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String collapseFrom(java.lang.CharSequence charSequence, char c) {
            return charSequence.toString();
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String trimFrom(java.lang.CharSequence charSequence) {
            return charSequence.toString();
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String trimLeadingFrom(java.lang.CharSequence charSequence) {
            return charSequence.toString();
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String trimTrailingFrom(java.lang.CharSequence charSequence) {
            return charSequence.toString();
        }

        @Override // com.google.common.base.CharMatcher
        public int countIn(java.lang.CharSequence charSequence) {
            com.google.common.base.Preconditions.checkNotNull(charSequence);
            return 0;
        }

        @Override // com.google.common.base.CharMatcher
        public com.google.common.base.CharMatcher and(com.google.common.base.CharMatcher charMatcher) {
            com.google.common.base.Preconditions.checkNotNull(charMatcher);
            return this;
        }

        @Override // com.google.common.base.CharMatcher
        public com.google.common.base.CharMatcher or(com.google.common.base.CharMatcher charMatcher) {
            return (com.google.common.base.CharMatcher) com.google.common.base.Preconditions.checkNotNull(charMatcher);
        }

        @Override // com.google.common.base.CharMatcher.FastMatcher, com.google.common.base.CharMatcher
        public com.google.common.base.CharMatcher negate() {
            return any();
        }
    }

    static final class Whitespace extends com.google.common.base.CharMatcher.NamedFastMatcher {
        static final int MULTIPLIER = 1682554634;
        static final java.lang.String TABLE = "\u2002\u3000\r\u0085\u200a\u2005\u2000\u3000\u2029\u000b\u3000\u2008\u2003\u205f\u3000\u1680\t \u2006\u2001  \f\u2009\u3000\u2004\u3000\u3000\u2028\n \u3000";
        static final int SHIFT = java.lang.Integer.numberOfLeadingZeros(31);
        static final com.google.common.base.CharMatcher.Whitespace INSTANCE = new com.google.common.base.CharMatcher.Whitespace();

        Whitespace() {
            super("CharMatcher.whitespace()");
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return TABLE.charAt((MULTIPLIER * c) >>> SHIFT) == c;
        }

        @Override // com.google.common.base.CharMatcher
        void setBits(java.util.BitSet bitSet) {
            for (int i = 0; i < 32; i++) {
                bitSet.set(TABLE.charAt(i));
            }
        }
    }

    private static final class BreakingWhitespace extends com.google.common.base.CharMatcher {
        static final com.google.common.base.CharMatcher INSTANCE = new com.google.common.base.CharMatcher.BreakingWhitespace();

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            if (c != ' ' && c != 133 && c != 5760) {
                if (c == 8199) {
                    return false;
                }
                if (c != 8287 && c != 12288 && c != 8232 && c != 8233) {
                    switch (c) {
                        case '\t':
                        case '\n':
                        case 11:
                        case '\f':
                        case '\r':
                            break;
                        default:
                            return c >= 8192 && c <= 8202;
                    }
                }
            }
            return true;
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String toString() {
            return "CharMatcher.breakingWhitespace()";
        }

        private BreakingWhitespace() {
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        @java.lang.Deprecated
        public /* bridge */ /* synthetic */ boolean apply(java.lang.Character ch) {
            return super.apply(ch);
        }
    }

    private static final class Ascii extends com.google.common.base.CharMatcher.NamedFastMatcher {
        static final com.google.common.base.CharMatcher.Ascii INSTANCE = new com.google.common.base.CharMatcher.Ascii();

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return c <= 127;
        }

        Ascii() {
            super("CharMatcher.ascii()");
        }
    }

    private static class RangesMatcher extends com.google.common.base.CharMatcher {
        private final java.lang.String description;
        private final char[] rangeEnds;
        private final char[] rangeStarts;

        @Override // com.google.common.base.CharMatcher
        public java.lang.String toString() {
            return this.description;
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        @java.lang.Deprecated
        public /* bridge */ /* synthetic */ boolean apply(java.lang.Character ch) {
            return super.apply(ch);
        }

        RangesMatcher(java.lang.String str, char[] cArr, char[] cArr2) {
            this.description = str;
            this.rangeStarts = cArr;
            this.rangeEnds = cArr2;
            com.google.common.base.Preconditions.checkArgument(cArr.length == cArr2.length);
            int i = 0;
            while (i < cArr.length) {
                com.google.common.base.Preconditions.checkArgument(cArr[i] <= cArr2[i]);
                int i2 = i + 1;
                if (i2 < cArr.length) {
                    com.google.common.base.Preconditions.checkArgument(cArr2[i] < cArr[i2]);
                }
                i = i2;
            }
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            int iBinarySearch = java.util.Arrays.binarySearch(this.rangeStarts, c);
            if (iBinarySearch >= 0) {
                return true;
            }
            int i = (~iBinarySearch) - 1;
            return i >= 0 && c <= this.rangeEnds[i];
        }
    }

    private static final class Digit extends com.google.common.base.CharMatcher.RangesMatcher {
        static final com.google.common.base.CharMatcher.Digit INSTANCE = new com.google.common.base.CharMatcher.Digit();
        private static final java.lang.String ZEROES = "0٠۰߀०০੦૦୦௦౦೦൦෦๐໐༠၀႐០᠐᥆᧐᪀᪐᭐᮰᱀᱐꘠꣐꤀꧐꧰꩐꯰０";

        private static char[] zeroes() {
            return ZEROES.toCharArray();
        }

        private static char[] nines() {
            char[] cArr = new char[37];
            for (int i = 0; i < 37; i++) {
                cArr[i] = (char) (ZEROES.charAt(i) + '\t');
            }
            return cArr;
        }

        private Digit() {
            super("CharMatcher.digit()", zeroes(), nines());
        }
    }

    private static final class JavaDigit extends com.google.common.base.CharMatcher {
        static final com.google.common.base.CharMatcher.JavaDigit INSTANCE = new com.google.common.base.CharMatcher.JavaDigit();

        @Override // com.google.common.base.CharMatcher
        public java.lang.String toString() {
            return "CharMatcher.javaDigit()";
        }

        private JavaDigit() {
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        @java.lang.Deprecated
        public /* bridge */ /* synthetic */ boolean apply(java.lang.Character ch) {
            return super.apply(ch);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return java.lang.Character.isDigit(c);
        }
    }

    private static final class JavaLetter extends com.google.common.base.CharMatcher {
        static final com.google.common.base.CharMatcher.JavaLetter INSTANCE = new com.google.common.base.CharMatcher.JavaLetter();

        @Override // com.google.common.base.CharMatcher
        public java.lang.String toString() {
            return "CharMatcher.javaLetter()";
        }

        private JavaLetter() {
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        @java.lang.Deprecated
        public /* bridge */ /* synthetic */ boolean apply(java.lang.Character ch) {
            return super.apply(ch);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return java.lang.Character.isLetter(c);
        }
    }

    private static final class JavaLetterOrDigit extends com.google.common.base.CharMatcher {
        static final com.google.common.base.CharMatcher.JavaLetterOrDigit INSTANCE = new com.google.common.base.CharMatcher.JavaLetterOrDigit();

        @Override // com.google.common.base.CharMatcher
        public java.lang.String toString() {
            return "CharMatcher.javaLetterOrDigit()";
        }

        private JavaLetterOrDigit() {
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        @java.lang.Deprecated
        public /* bridge */ /* synthetic */ boolean apply(java.lang.Character ch) {
            return super.apply(ch);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return java.lang.Character.isLetterOrDigit(c);
        }
    }

    private static final class JavaUpperCase extends com.google.common.base.CharMatcher {
        static final com.google.common.base.CharMatcher.JavaUpperCase INSTANCE = new com.google.common.base.CharMatcher.JavaUpperCase();

        @Override // com.google.common.base.CharMatcher
        public java.lang.String toString() {
            return "CharMatcher.javaUpperCase()";
        }

        private JavaUpperCase() {
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        @java.lang.Deprecated
        public /* bridge */ /* synthetic */ boolean apply(java.lang.Character ch) {
            return super.apply(ch);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return java.lang.Character.isUpperCase(c);
        }
    }

    private static final class JavaLowerCase extends com.google.common.base.CharMatcher {
        static final com.google.common.base.CharMatcher.JavaLowerCase INSTANCE = new com.google.common.base.CharMatcher.JavaLowerCase();

        @Override // com.google.common.base.CharMatcher
        public java.lang.String toString() {
            return "CharMatcher.javaLowerCase()";
        }

        private JavaLowerCase() {
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        @java.lang.Deprecated
        public /* bridge */ /* synthetic */ boolean apply(java.lang.Character ch) {
            return super.apply(ch);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return java.lang.Character.isLowerCase(c);
        }
    }

    private static final class JavaIsoControl extends com.google.common.base.CharMatcher.NamedFastMatcher {
        static final com.google.common.base.CharMatcher.JavaIsoControl INSTANCE = new com.google.common.base.CharMatcher.JavaIsoControl();

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return c <= 31 || (c >= 127 && c <= 159);
        }

        private JavaIsoControl() {
            super("CharMatcher.javaIsoControl()");
        }
    }

    private static final class Invisible extends com.google.common.base.CharMatcher.RangesMatcher {
        static final com.google.common.base.CharMatcher.Invisible INSTANCE = new com.google.common.base.CharMatcher.Invisible();
        private static final java.lang.String RANGE_ENDS = "  \u00ad\u0605\u061c\u06dd\u070f\u0891\u08e2\u1680\u180e\u200f \u2064\u206f\u3000\uf8ff\ufeff\ufffb";
        private static final java.lang.String RANGE_STARTS = "\u0000\u007f\u00ad\u0600\u061c\u06dd\u070f\u0890\u08e2\u1680\u180e\u2000\u2028\u205f\u2066\u3000\ud800\ufeff\ufff9";

        private Invisible() {
            super("CharMatcher.invisible()", RANGE_STARTS.toCharArray(), RANGE_ENDS.toCharArray());
        }
    }

    private static final class SingleWidth extends com.google.common.base.CharMatcher.RangesMatcher {
        static final com.google.common.base.CharMatcher.SingleWidth INSTANCE = new com.google.common.base.CharMatcher.SingleWidth();

        private SingleWidth() {
            super("CharMatcher.singleWidth()", "\u0000־א׳\u0600ݐ\u0e00Ḁ℀ﭐﹰ｡".toCharArray(), "ӹ־ת״ۿݿ\u0e7f₯℺\ufdff\ufeffￜ".toCharArray());
        }
    }

    private static class Negated extends com.google.common.base.CharMatcher {
        final com.google.common.base.CharMatcher original;

        @Override // com.google.common.base.CharMatcher
        public com.google.common.base.CharMatcher negate() {
            return this.original;
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        @java.lang.Deprecated
        public /* bridge */ /* synthetic */ boolean apply(java.lang.Character ch) {
            return super.apply(ch);
        }

        Negated(com.google.common.base.CharMatcher charMatcher) {
            this.original = (com.google.common.base.CharMatcher) com.google.common.base.Preconditions.checkNotNull(charMatcher);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return !this.original.matches(c);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matchesAllOf(java.lang.CharSequence charSequence) {
            return this.original.matchesNoneOf(charSequence);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matchesNoneOf(java.lang.CharSequence charSequence) {
            return this.original.matchesAllOf(charSequence);
        }

        @Override // com.google.common.base.CharMatcher
        public int countIn(java.lang.CharSequence charSequence) {
            return charSequence.length() - this.original.countIn(charSequence);
        }

        @Override // com.google.common.base.CharMatcher
        void setBits(java.util.BitSet bitSet) {
            java.util.BitSet bitSet2 = new java.util.BitSet();
            this.original.setBits(bitSet2);
            bitSet2.flip(0, 65536);
            bitSet.or(bitSet2);
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.original);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 9).append(strValueOf).append(".negate()").toString();
        }
    }

    private static final class And extends com.google.common.base.CharMatcher {
        final com.google.common.base.CharMatcher first;
        final com.google.common.base.CharMatcher second;

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        @java.lang.Deprecated
        public /* bridge */ /* synthetic */ boolean apply(java.lang.Character ch) {
            return super.apply(ch);
        }

        And(com.google.common.base.CharMatcher charMatcher, com.google.common.base.CharMatcher charMatcher2) {
            this.first = (com.google.common.base.CharMatcher) com.google.common.base.Preconditions.checkNotNull(charMatcher);
            this.second = (com.google.common.base.CharMatcher) com.google.common.base.Preconditions.checkNotNull(charMatcher2);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return this.first.matches(c) && this.second.matches(c);
        }

        @Override // com.google.common.base.CharMatcher
        void setBits(java.util.BitSet bitSet) {
            java.util.BitSet bitSet2 = new java.util.BitSet();
            this.first.setBits(bitSet2);
            java.util.BitSet bitSet3 = new java.util.BitSet();
            this.second.setBits(bitSet3);
            bitSet2.and(bitSet3);
            bitSet.or(bitSet2);
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.first);
            java.lang.String strValueOf2 = java.lang.String.valueOf(this.second);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 19 + java.lang.String.valueOf(strValueOf2).length()).append("CharMatcher.and(").append(strValueOf).append(", ").append(strValueOf2).append(")").toString();
        }
    }

    private static final class Or extends com.google.common.base.CharMatcher {
        final com.google.common.base.CharMatcher first;
        final com.google.common.base.CharMatcher second;

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        @java.lang.Deprecated
        public /* bridge */ /* synthetic */ boolean apply(java.lang.Character ch) {
            return super.apply(ch);
        }

        Or(com.google.common.base.CharMatcher charMatcher, com.google.common.base.CharMatcher charMatcher2) {
            this.first = (com.google.common.base.CharMatcher) com.google.common.base.Preconditions.checkNotNull(charMatcher);
            this.second = (com.google.common.base.CharMatcher) com.google.common.base.Preconditions.checkNotNull(charMatcher2);
        }

        @Override // com.google.common.base.CharMatcher
        void setBits(java.util.BitSet bitSet) {
            this.first.setBits(bitSet);
            this.second.setBits(bitSet);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return this.first.matches(c) || this.second.matches(c);
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.first);
            java.lang.String strValueOf2 = java.lang.String.valueOf(this.second);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 18 + java.lang.String.valueOf(strValueOf2).length()).append("CharMatcher.or(").append(strValueOf).append(", ").append(strValueOf2).append(")").toString();
        }
    }

    private static final class Is extends com.google.common.base.CharMatcher.FastMatcher {
        private final char match;

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return c == this.match;
        }

        Is(char c) {
            this.match = c;
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String replaceFrom(java.lang.CharSequence charSequence, char c) {
            return charSequence.toString().replace(this.match, c);
        }

        @Override // com.google.common.base.CharMatcher
        public com.google.common.base.CharMatcher and(com.google.common.base.CharMatcher charMatcher) {
            return charMatcher.matches(this.match) ? this : none();
        }

        @Override // com.google.common.base.CharMatcher
        public com.google.common.base.CharMatcher or(com.google.common.base.CharMatcher charMatcher) {
            return charMatcher.matches(this.match) ? charMatcher : super.or(charMatcher);
        }

        @Override // com.google.common.base.CharMatcher.FastMatcher, com.google.common.base.CharMatcher
        public com.google.common.base.CharMatcher negate() {
            return isNot(this.match);
        }

        @Override // com.google.common.base.CharMatcher
        void setBits(java.util.BitSet bitSet) {
            bitSet.set(this.match);
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String toString() {
            java.lang.String strShowCharacter = com.google.common.base.CharMatcher.showCharacter(this.match);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strShowCharacter).length() + 18).append("CharMatcher.is('").append(strShowCharacter).append("')").toString();
        }
    }

    private static final class IsNot extends com.google.common.base.CharMatcher.FastMatcher {
        private final char match;

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return c != this.match;
        }

        IsNot(char c) {
            this.match = c;
        }

        @Override // com.google.common.base.CharMatcher
        public com.google.common.base.CharMatcher and(com.google.common.base.CharMatcher charMatcher) {
            return charMatcher.matches(this.match) ? super.and(charMatcher) : charMatcher;
        }

        @Override // com.google.common.base.CharMatcher
        public com.google.common.base.CharMatcher or(com.google.common.base.CharMatcher charMatcher) {
            return charMatcher.matches(this.match) ? any() : this;
        }

        @Override // com.google.common.base.CharMatcher
        void setBits(java.util.BitSet bitSet) {
            bitSet.set(0, this.match);
            bitSet.set(this.match + 1, 65536);
        }

        @Override // com.google.common.base.CharMatcher.FastMatcher, com.google.common.base.CharMatcher
        public com.google.common.base.CharMatcher negate() {
            return is(this.match);
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String toString() {
            java.lang.String strShowCharacter = com.google.common.base.CharMatcher.showCharacter(this.match);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strShowCharacter).length() + 21).append("CharMatcher.isNot('").append(strShowCharacter).append("')").toString();
        }
    }

    private static com.google.common.base.CharMatcher.IsEither isEither(char c, char c2) {
        return new com.google.common.base.CharMatcher.IsEither(c, c2);
    }

    private static final class IsEither extends com.google.common.base.CharMatcher.FastMatcher {
        private final char match1;
        private final char match2;

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return c == this.match1 || c == this.match2;
        }

        IsEither(char c, char c2) {
            this.match1 = c;
            this.match2 = c2;
        }

        @Override // com.google.common.base.CharMatcher
        void setBits(java.util.BitSet bitSet) {
            bitSet.set(this.match1);
            bitSet.set(this.match2);
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String toString() {
            java.lang.String strShowCharacter = com.google.common.base.CharMatcher.showCharacter(this.match1);
            java.lang.String strShowCharacter2 = com.google.common.base.CharMatcher.showCharacter(this.match2);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strShowCharacter).length() + 21 + java.lang.String.valueOf(strShowCharacter2).length()).append("CharMatcher.anyOf(\"").append(strShowCharacter).append(strShowCharacter2).append("\")").toString();
        }
    }

    private static final class AnyOf extends com.google.common.base.CharMatcher {
        private final char[] chars;

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        @java.lang.Deprecated
        public /* bridge */ /* synthetic */ boolean apply(java.lang.Character ch) {
            return super.apply(ch);
        }

        public AnyOf(java.lang.CharSequence charSequence) {
            char[] charArray = charSequence.toString().toCharArray();
            this.chars = charArray;
            java.util.Arrays.sort(charArray);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return java.util.Arrays.binarySearch(this.chars, c) >= 0;
        }

        @Override // com.google.common.base.CharMatcher
        void setBits(java.util.BitSet bitSet) {
            for (char c : this.chars) {
                bitSet.set(c);
            }
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String toString() {
            java.lang.StringBuilder sb = new java.lang.StringBuilder("CharMatcher.anyOf(\"");
            for (char c : this.chars) {
                sb.append(com.google.common.base.CharMatcher.showCharacter(c));
            }
            sb.append("\")");
            return sb.toString();
        }
    }

    private static final class InRange extends com.google.common.base.CharMatcher.FastMatcher {
        private final char endInclusive;
        private final char startInclusive;

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return this.startInclusive <= c && c <= this.endInclusive;
        }

        InRange(char c, char c2) {
            com.google.common.base.Preconditions.checkArgument(c2 >= c);
            this.startInclusive = c;
            this.endInclusive = c2;
        }

        @Override // com.google.common.base.CharMatcher
        void setBits(java.util.BitSet bitSet) {
            bitSet.set(this.startInclusive, this.endInclusive + 1);
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String toString() {
            java.lang.String strShowCharacter = com.google.common.base.CharMatcher.showCharacter(this.startInclusive);
            java.lang.String strShowCharacter2 = com.google.common.base.CharMatcher.showCharacter(this.endInclusive);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strShowCharacter).length() + 27 + java.lang.String.valueOf(strShowCharacter2).length()).append("CharMatcher.inRange('").append(strShowCharacter).append("', '").append(strShowCharacter2).append("')").toString();
        }
    }

    private static final class ForPredicate extends com.google.common.base.CharMatcher {
        private final com.google.common.base.Predicate<? super java.lang.Character> predicate;

        ForPredicate(com.google.common.base.Predicate<? super java.lang.Character> predicate) {
            this.predicate = (com.google.common.base.Predicate) com.google.common.base.Preconditions.checkNotNull(predicate);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return this.predicate.apply(java.lang.Character.valueOf(c));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        public boolean apply(java.lang.Character ch) {
            return this.predicate.apply(com.google.common.base.Preconditions.checkNotNull(ch));
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.predicate);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 26).append("CharMatcher.forPredicate(").append(strValueOf).append(")").toString();
        }
    }
}
