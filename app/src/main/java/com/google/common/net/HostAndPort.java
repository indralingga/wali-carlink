package com.google.common.net;

/* JADX INFO: loaded from: classes2.dex */
@com.google.errorprone.annotations.Immutable
@com.google.common.net.ElementTypesAreNonnullByDefault
public final class HostAndPort implements java.io.Serializable {
    private static final int NO_PORT = -1;
    private static final long serialVersionUID = 0;
    private final boolean hasBracketlessColons;
    private final java.lang.String host;
    private final int port;

    private static boolean isValidPort(int i) {
        return i >= 0 && i <= 65535;
    }

    public java.lang.String getHost() {
        return this.host;
    }

    public boolean hasPort() {
        return this.port >= 0;
    }

    private HostAndPort(java.lang.String str, int i, boolean z) {
        this.host = str;
        this.port = i;
        this.hasBracketlessColons = z;
    }

    public int getPort() {
        com.google.common.base.Preconditions.checkState(hasPort());
        return this.port;
    }

    public int getPortOrDefault(int i) {
        return hasPort() ? this.port : i;
    }

    public static com.google.common.net.HostAndPort fromParts(java.lang.String str, int i) {
        com.google.common.base.Preconditions.checkArgument(isValidPort(i), "Port out of range: %s", i);
        com.google.common.net.HostAndPort hostAndPortFromString = fromString(str);
        com.google.common.base.Preconditions.checkArgument(!hostAndPortFromString.hasPort(), "Host has a port: %s", str);
        return new com.google.common.net.HostAndPort(hostAndPortFromString.host, i, hostAndPortFromString.hasBracketlessColons);
    }

    public static com.google.common.net.HostAndPort fromHost(java.lang.String str) {
        com.google.common.net.HostAndPort hostAndPortFromString = fromString(str);
        com.google.common.base.Preconditions.checkArgument(!hostAndPortFromString.hasPort(), "Host has a port: %s", str);
        return hostAndPortFromString;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    /* JADX WARN: Code duplicated, block: B:19:0x004a  */
    /* JADX WARN: Code duplicated, block: B:22:0x0055  */
    public static com.google.common.net.HostAndPort fromString(java.lang.String str) {
        java.lang.String str2;
        boolean z;
        java.lang.String strSubstring;
        java.lang.String strSubstring2;
        com.google.common.base.Preconditions.checkNotNull(str);
        int i = -1;
        if (str.startsWith("[")) {
            java.lang.String[] hostAndPortFromBracketedHost = getHostAndPortFromBracketedHost(str);
            strSubstring2 = hostAndPortFromBracketedHost[0];
            strSubstring = hostAndPortFromBracketedHost[1];
        } else {
            int iIndexOf = str.indexOf(58);
            if (iIndexOf >= 0) {
                int i2 = iIndexOf + 1;
                if (str.indexOf(58, i2) == -1) {
                    strSubstring2 = str.substring(0, iIndexOf);
                    strSubstring = str.substring(i2);
                }
                if (!com.google.common.base.Strings.isNullOrEmpty(strSubstring)) {
                    com.google.common.base.Preconditions.checkArgument(strSubstring.startsWith("+") && com.google.common.base.CharMatcher.ascii().matchesAllOf(strSubstring), "Unparseable port number: %s", str);
                    try {
                        i = java.lang.Integer.parseInt(strSubstring);
                        com.google.common.base.Preconditions.checkArgument(isValidPort(i), "Port number out of range: %s", str);
                    } catch (java.lang.NumberFormatException unused) {
                        java.lang.String strValueOf = java.lang.String.valueOf(str);
                        throw new java.lang.IllegalArgumentException(strValueOf.length() != 0 ? "Unparseable port number: ".concat(strValueOf) : new java.lang.String("Unparseable port number: "));
                    }
                }
                return new com.google.common.net.HostAndPort(str2, i, z);
            }
            str2 = str;
            z = iIndexOf >= 0;
            strSubstring = null;
            if (!com.google.common.base.Strings.isNullOrEmpty(strSubstring)) {
                com.google.common.base.Preconditions.checkArgument(strSubstring.startsWith("+") && com.google.common.base.CharMatcher.ascii().matchesAllOf(strSubstring), "Unparseable port number: %s", str);
                i = java.lang.Integer.parseInt(strSubstring);
                com.google.common.base.Preconditions.checkArgument(isValidPort(i), "Port number out of range: %s", str);
            }
            return new com.google.common.net.HostAndPort(str2, i, z);
        }
        str2 = strSubstring2;
        z = false;
        if (!com.google.common.base.Strings.isNullOrEmpty(strSubstring)) {
            com.google.common.base.Preconditions.checkArgument(strSubstring.startsWith("+") && com.google.common.base.CharMatcher.ascii().matchesAllOf(strSubstring), "Unparseable port number: %s", str);
            i = java.lang.Integer.parseInt(strSubstring);
            com.google.common.base.Preconditions.checkArgument(isValidPort(i), "Port number out of range: %s", str);
        }
        return new com.google.common.net.HostAndPort(str2, i, z);
    }

    private static java.lang.String[] getHostAndPortFromBracketedHost(java.lang.String str) {
        com.google.common.base.Preconditions.checkArgument(str.charAt(0) == '[', "Bracketed host-port string must start with a bracket: %s", str);
        int iIndexOf = str.indexOf(58);
        int iLastIndexOf = str.lastIndexOf(93);
        com.google.common.base.Preconditions.checkArgument(iIndexOf > -1 && iLastIndexOf > iIndexOf, "Invalid bracketed host/port: %s", str);
        java.lang.String strSubstring = str.substring(1, iLastIndexOf);
        int i = iLastIndexOf + 1;
        if (i == str.length()) {
            return new java.lang.String[]{strSubstring, ""};
        }
        com.google.common.base.Preconditions.checkArgument(str.charAt(i) == ':', "Only a colon may follow a close bracket: %s", str);
        int i2 = iLastIndexOf + 2;
        for (int i3 = i2; i3 < str.length(); i3++) {
            com.google.common.base.Preconditions.checkArgument(java.lang.Character.isDigit(str.charAt(i3)), "Port must be numeric: %s", str);
        }
        return new java.lang.String[]{strSubstring, str.substring(i2)};
    }

    public com.google.common.net.HostAndPort withDefaultPort(int i) {
        com.google.common.base.Preconditions.checkArgument(isValidPort(i));
        return hasPort() ? this : new com.google.common.net.HostAndPort(this.host, i, this.hasBracketlessColons);
    }

    public com.google.common.net.HostAndPort requireBracketsForIPv6() {
        com.google.common.base.Preconditions.checkArgument(!this.hasBracketlessColons, "Possible bracketless IPv6 literal: %s", this.host);
        return this;
    }

    public boolean equals(@javax.annotation.CheckForNull java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.google.common.net.HostAndPort)) {
            return false;
        }
        com.google.common.net.HostAndPort hostAndPort = (com.google.common.net.HostAndPort) obj;
        return com.google.common.base.Objects.equal(this.host, hostAndPort.host) && this.port == hostAndPort.port;
    }

    public int hashCode() {
        return com.google.common.base.Objects.hashCode(this.host, java.lang.Integer.valueOf(this.port));
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder(this.host.length() + 8);
        if (this.host.indexOf(58) >= 0) {
            sb.append('[').append(this.host).append(']');
        } else {
            sb.append(this.host);
        }
        if (hasPort()) {
            sb.append(':').append(this.port);
        }
        return sb.toString();
    }
}
