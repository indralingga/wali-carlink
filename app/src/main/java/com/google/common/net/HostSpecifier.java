package com.google.common.net;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.net.ElementTypesAreNonnullByDefault
public final class HostSpecifier {
    private final java.lang.String canonicalForm;

    public java.lang.String toString() {
        return this.canonicalForm;
    }

    private HostSpecifier(java.lang.String str) {
        this.canonicalForm = str;
    }

    public static com.google.common.net.HostSpecifier fromValid(java.lang.String str) {
        java.net.InetAddress inetAddressForString;
        com.google.common.net.HostAndPort hostAndPortFromString = com.google.common.net.HostAndPort.fromString(str);
        com.google.common.base.Preconditions.checkArgument(!hostAndPortFromString.hasPort());
        java.lang.String host = hostAndPortFromString.getHost();
        try {
            inetAddressForString = com.google.common.net.InetAddresses.forString(host);
        } catch (java.lang.IllegalArgumentException unused) {
            inetAddressForString = null;
        }
        if (inetAddressForString != null) {
            return new com.google.common.net.HostSpecifier(com.google.common.net.InetAddresses.toUriString(inetAddressForString));
        }
        com.google.common.net.InternetDomainName internetDomainNameFrom = com.google.common.net.InternetDomainName.from(host);
        if (internetDomainNameFrom.hasPublicSuffix()) {
            return new com.google.common.net.HostSpecifier(internetDomainNameFrom.toString());
        }
        java.lang.String strValueOf = java.lang.String.valueOf(host);
        throw new java.lang.IllegalArgumentException(strValueOf.length() != 0 ? "Domain name does not have a recognized public suffix: ".concat(strValueOf) : new java.lang.String("Domain name does not have a recognized public suffix: "));
    }

    public static com.google.common.net.HostSpecifier from(java.lang.String str) throws java.text.ParseException {
        try {
            return fromValid(str);
        } catch (java.lang.IllegalArgumentException e) {
            java.lang.String strValueOf = java.lang.String.valueOf(str);
            java.text.ParseException parseException = new java.text.ParseException(strValueOf.length() != 0 ? "Invalid host specifier: ".concat(strValueOf) : new java.lang.String("Invalid host specifier: "), 0);
            parseException.initCause(e);
            throw parseException;
        }
    }

    public static boolean isValid(java.lang.String str) {
        try {
            fromValid(str);
            return true;
        } catch (java.lang.IllegalArgumentException unused) {
            return false;
        }
    }

    public boolean equals(@javax.annotation.CheckForNull java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof com.google.common.net.HostSpecifier) {
            return this.canonicalForm.equals(((com.google.common.net.HostSpecifier) obj).canonicalForm);
        }
        return false;
    }

    public int hashCode() {
        return this.canonicalForm.hashCode();
    }
}
