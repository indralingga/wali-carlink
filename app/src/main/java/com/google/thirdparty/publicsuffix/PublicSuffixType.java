package com.google.thirdparty.publicsuffix;

/* JADX INFO: loaded from: classes2.dex */
public enum PublicSuffixType {
    PRIVATE(':', ','),
    REGISTRY('!', '?');

    private final char innerNodeCode;
    private final char leafNodeCode;

    char getInnerNodeCode() {
        return this.innerNodeCode;
    }

    char getLeafNodeCode() {
        return this.leafNodeCode;
    }

    PublicSuffixType(char c, char c2) {
        this.innerNodeCode = c;
        this.leafNodeCode = c2;
    }

    static com.google.thirdparty.publicsuffix.PublicSuffixType fromCode(char c) {
        for (com.google.thirdparty.publicsuffix.PublicSuffixType publicSuffixType : values()) {
            if (publicSuffixType.getInnerNodeCode() == c || publicSuffixType.getLeafNodeCode() == c) {
                return publicSuffixType;
            }
        }
        throw new java.lang.IllegalArgumentException(new java.lang.StringBuilder(38).append("No enum corresponding to given code: ").append(c).toString());
    }
}
