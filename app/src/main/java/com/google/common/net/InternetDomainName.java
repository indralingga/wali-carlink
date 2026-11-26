package com.google.common.net;

/* JADX INFO: loaded from: classes2.dex */
@com.google.errorprone.annotations.Immutable
@com.google.common.net.ElementTypesAreNonnullByDefault
public final class InternetDomainName {
    private static final com.google.common.base.CharMatcher DASH_MATCHER;
    private static final com.google.common.base.CharMatcher DIGIT_MATCHER;
    private static final com.google.common.base.CharMatcher LETTER_MATCHER;
    private static final int MAX_DOMAIN_PART_LENGTH = 63;
    private static final int MAX_LENGTH = 253;
    private static final int MAX_PARTS = 127;
    private static final int NO_SUFFIX_FOUND = -1;
    private static final com.google.common.base.CharMatcher PART_CHAR_MATCHER;
    private final java.lang.String name;
    private final com.google.common.collect.ImmutableList<java.lang.String> parts;
    private final int publicSuffixIndex;
    private final int registrySuffixIndex;
    private static final com.google.common.base.CharMatcher DOTS_MATCHER = com.google.common.base.CharMatcher.anyOf(".。．｡");
    private static final com.google.common.base.Splitter DOT_SPLITTER = com.google.common.base.Splitter.on('.');
    private static final com.google.common.base.Joiner DOT_JOINER = com.google.common.base.Joiner.on('.');

    public boolean hasPublicSuffix() {
        return this.publicSuffixIndex != -1;
    }

    public boolean hasRegistrySuffix() {
        return this.registrySuffixIndex != -1;
    }

    public boolean isPublicSuffix() {
        return this.publicSuffixIndex == 0;
    }

    public boolean isRegistrySuffix() {
        return this.registrySuffixIndex == 0;
    }

    public boolean isTopDomainUnderRegistrySuffix() {
        return this.registrySuffixIndex == 1;
    }

    public boolean isTopPrivateDomain() {
        return this.publicSuffixIndex == 1;
    }

    public boolean isUnderPublicSuffix() {
        return this.publicSuffixIndex > 0;
    }

    public boolean isUnderRegistrySuffix() {
        return this.registrySuffixIndex > 0;
    }

    public com.google.common.collect.ImmutableList<java.lang.String> parts() {
        return this.parts;
    }

    public java.lang.String toString() {
        return this.name;
    }

    static {
        com.google.common.base.CharMatcher charMatcherAnyOf = com.google.common.base.CharMatcher.anyOf("-_");
        DASH_MATCHER = charMatcherAnyOf;
        com.google.common.base.CharMatcher charMatcherInRange = com.google.common.base.CharMatcher.inRange('0', '9');
        DIGIT_MATCHER = charMatcherInRange;
        com.google.common.base.CharMatcher charMatcherOr = com.google.common.base.CharMatcher.inRange('a', 'z').or(com.google.common.base.CharMatcher.inRange('A', 'Z'));
        LETTER_MATCHER = charMatcherOr;
        PART_CHAR_MATCHER = charMatcherInRange.or(charMatcherOr).or(charMatcherAnyOf);
    }

    InternetDomainName(java.lang.String str) {
        java.lang.String lowerCase = com.google.common.base.Ascii.toLowerCase(DOTS_MATCHER.replaceFrom((java.lang.CharSequence) str, '.'));
        lowerCase = lowerCase.endsWith(".") ? lowerCase.substring(0, lowerCase.length() - 1) : lowerCase;
        com.google.common.base.Preconditions.checkArgument(lowerCase.length() <= MAX_LENGTH, "Domain name too long: '%s':", lowerCase);
        this.name = lowerCase;
        com.google.common.collect.ImmutableList<java.lang.String> immutableListCopyOf = com.google.common.collect.ImmutableList.copyOf(DOT_SPLITTER.split(lowerCase));
        this.parts = immutableListCopyOf;
        com.google.common.base.Preconditions.checkArgument(immutableListCopyOf.size() <= 127, "Domain has too many parts: '%s'", lowerCase);
        com.google.common.base.Preconditions.checkArgument(validateSyntax(immutableListCopyOf), "Not a valid domain name: '%s'", lowerCase);
        this.publicSuffixIndex = findSuffixOfType(com.google.common.base.Optional.absent());
        this.registrySuffixIndex = findSuffixOfType(com.google.common.base.Optional.of(com.google.thirdparty.publicsuffix.PublicSuffixType.REGISTRY));
    }

    private int findSuffixOfType(com.google.common.base.Optional<com.google.thirdparty.publicsuffix.PublicSuffixType> optional) {
        int size = this.parts.size();
        for (int i = 0; i < size; i++) {
            java.lang.String strJoin = DOT_JOINER.join(this.parts.subList(i, size));
            if (matchesType(optional, com.google.common.base.Optional.fromNullable(com.google.thirdparty.publicsuffix.PublicSuffixPatterns.EXACT.get(strJoin)))) {
                return i;
            }
            if (com.google.thirdparty.publicsuffix.PublicSuffixPatterns.EXCLUDED.containsKey(strJoin)) {
                return i + 1;
            }
            if (matchesWildcardSuffixType(optional, strJoin)) {
                return i;
            }
        }
        return -1;
    }

    public static com.google.common.net.InternetDomainName from(java.lang.String str) {
        return new com.google.common.net.InternetDomainName((java.lang.String) com.google.common.base.Preconditions.checkNotNull(str));
    }

    private static boolean validateSyntax(java.util.List<java.lang.String> list) {
        int size = list.size() - 1;
        if (!validatePart(list.get(size), true)) {
            return false;
        }
        for (int i = 0; i < size; i++) {
            if (!validatePart(list.get(i), false)) {
                return false;
            }
        }
        return true;
    }

    private static boolean validatePart(java.lang.String str, boolean z) {
        if (str.length() >= 1 && str.length() <= 63) {
            if (!PART_CHAR_MATCHER.matchesAllOf(com.google.common.base.CharMatcher.ascii().retainFrom(str))) {
                return false;
            }
            com.google.common.base.CharMatcher charMatcher = DASH_MATCHER;
            if (!charMatcher.matches(str.charAt(0)) && !charMatcher.matches(str.charAt(str.length() - 1))) {
                return (z && DIGIT_MATCHER.matches(str.charAt(0))) ? false : true;
            }
        }
        return false;
    }

    @javax.annotation.CheckForNull
    public com.google.common.net.InternetDomainName publicSuffix() {
        if (hasPublicSuffix()) {
            return ancestor(this.publicSuffixIndex);
        }
        return null;
    }

    public com.google.common.net.InternetDomainName topPrivateDomain() {
        if (isTopPrivateDomain()) {
            return this;
        }
        com.google.common.base.Preconditions.checkState(isUnderPublicSuffix(), "Not under a public suffix: %s", this.name);
        return ancestor(this.publicSuffixIndex - 1);
    }

    @javax.annotation.CheckForNull
    public com.google.common.net.InternetDomainName registrySuffix() {
        if (hasRegistrySuffix()) {
            return ancestor(this.registrySuffixIndex);
        }
        return null;
    }

    public com.google.common.net.InternetDomainName topDomainUnderRegistrySuffix() {
        if (isTopDomainUnderRegistrySuffix()) {
            return this;
        }
        com.google.common.base.Preconditions.checkState(isUnderRegistrySuffix(), "Not under a registry suffix: %s", this.name);
        return ancestor(this.registrySuffixIndex - 1);
    }

    public boolean hasParent() {
        return this.parts.size() > 1;
    }

    public com.google.common.net.InternetDomainName parent() {
        com.google.common.base.Preconditions.checkState(hasParent(), "Domain '%s' has no parent", this.name);
        return ancestor(1);
    }

    private com.google.common.net.InternetDomainName ancestor(int i) {
        com.google.common.base.Joiner joiner = DOT_JOINER;
        com.google.common.collect.ImmutableList<java.lang.String> immutableList = this.parts;
        return from(joiner.join(immutableList.subList(i, immutableList.size())));
    }

    public com.google.common.net.InternetDomainName child(java.lang.String str) {
        java.lang.String str2 = (java.lang.String) com.google.common.base.Preconditions.checkNotNull(str);
        java.lang.String str3 = this.name;
        return from(new java.lang.StringBuilder(java.lang.String.valueOf(str2).length() + 1 + java.lang.String.valueOf(str3).length()).append(str2).append(".").append(str3).toString());
    }

    public static boolean isValid(java.lang.String str) {
        try {
            from(str);
            return true;
        } catch (java.lang.IllegalArgumentException unused) {
            return false;
        }
    }

    private static boolean matchesWildcardSuffixType(com.google.common.base.Optional<com.google.thirdparty.publicsuffix.PublicSuffixType> optional, java.lang.String str) {
        java.util.List<java.lang.String> listSplitToList = DOT_SPLITTER.limit(2).splitToList(str);
        return listSplitToList.size() == 2 && matchesType(optional, com.google.common.base.Optional.fromNullable(com.google.thirdparty.publicsuffix.PublicSuffixPatterns.UNDER.get(listSplitToList.get(1))));
    }

    private static boolean matchesType(com.google.common.base.Optional<com.google.thirdparty.publicsuffix.PublicSuffixType> optional, com.google.common.base.Optional<com.google.thirdparty.publicsuffix.PublicSuffixType> optional2) {
        return optional.isPresent() ? optional.equals(optional2) : optional2.isPresent();
    }

    public boolean equals(@javax.annotation.CheckForNull java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof com.google.common.net.InternetDomainName) {
            return this.name.equals(((com.google.common.net.InternetDomainName) obj).name);
        }
        return false;
    }

    public int hashCode() {
        return this.name.hashCode();
    }
}
