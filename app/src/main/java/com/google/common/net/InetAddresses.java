package com.google.common.net;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.net.ElementTypesAreNonnullByDefault
public final class InetAddresses {
    private static final int IPV4_PART_COUNT = 4;
    private static final int IPV6_PART_COUNT = 8;
    private static final char IPV4_DELIMITER = '.';
    private static final com.google.common.base.CharMatcher IPV4_DELIMITER_MATCHER = com.google.common.base.CharMatcher.is(IPV4_DELIMITER);
    private static final char IPV6_DELIMITER = ':';
    private static final com.google.common.base.CharMatcher IPV6_DELIMITER_MATCHER = com.google.common.base.CharMatcher.is(IPV6_DELIMITER);
    private static final java.net.Inet4Address LOOPBACK4 = (java.net.Inet4Address) forString("127.0.0.1");
    private static final java.net.Inet4Address ANY4 = (java.net.Inet4Address) forString("0.0.0.0");

    private InetAddresses() {
    }

    private static java.net.Inet4Address getInet4Address(byte[] bArr) {
        com.google.common.base.Preconditions.checkArgument(bArr.length == 4, "Byte array has invalid length for an IPv4 address: %s != 4.", bArr.length);
        return (java.net.Inet4Address) bytesToInetAddress(bArr);
    }

    public static java.net.InetAddress forString(java.lang.String str) {
        byte[] bArrIpStringToBytes = ipStringToBytes(str);
        if (bArrIpStringToBytes == null) {
            throw formatIllegalArgumentException("'%s' is not an IP string literal.", str);
        }
        return bytesToInetAddress(bArrIpStringToBytes);
    }

    public static boolean isInetAddress(java.lang.String str) {
        return ipStringToBytes(str) != null;
    }

    @javax.annotation.CheckForNull
    private static byte[] ipStringToBytes(java.lang.String str) {
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        while (true) {
            if (i >= str.length()) {
                i = -1;
                break;
            }
            char cCharAt = str.charAt(i);
            if (cCharAt == '.') {
                z = true;
            } else if (cCharAt == ':') {
                if (z) {
                    return null;
                }
                z2 = true;
            } else {
                if (cCharAt == '%') {
                    break;
                }
                if (java.lang.Character.digit(cCharAt, 16) == -1) {
                    return null;
                }
            }
            i++;
        }
        if (!z2) {
            if (z && i == -1) {
                return textToNumericFormatV4(str);
            }
            return null;
        }
        if (z && (str = convertDottedQuadToHex(str)) == null) {
            return null;
        }
        if (i != -1) {
            str = str.substring(0, i);
        }
        return textToNumericFormatV6(str);
    }

    @javax.annotation.CheckForNull
    private static byte[] textToNumericFormatV4(java.lang.String str) {
        if (IPV4_DELIMITER_MATCHER.countIn(str) + 1 != 4) {
            return null;
        }
        byte[] bArr = new byte[4];
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            int iIndexOf = str.indexOf(46, i);
            if (iIndexOf == -1) {
                iIndexOf = str.length();
            }
            try {
                bArr[i2] = parseOctet(str, i, iIndexOf);
                i = iIndexOf + 1;
            } catch (java.lang.NumberFormatException unused) {
                return null;
            }
        }
        return bArr;
    }

    @javax.annotation.CheckForNull
    private static byte[] textToNumericFormatV6(java.lang.String str) {
        int iCountIn = IPV6_DELIMITER_MATCHER.countIn(str);
        if (iCountIn >= 2 && iCountIn <= 8) {
            int i = 1;
            int i2 = iCountIn + 1;
            int i3 = 8 - i2;
            boolean z = false;
            for (int i4 = 0; i4 < str.length() - 1; i4++) {
                if (str.charAt(i4) == ':' && str.charAt(i4 + 1) == ':') {
                    if (z) {
                        return null;
                    }
                    int i5 = i3 + 1;
                    if (i4 == 0) {
                        i5 = i3 + 2;
                    }
                    if (i4 == str.length() - 2) {
                        i5++;
                    }
                    i3 = i5;
                    z = true;
                }
            }
            if (str.charAt(0) == ':' && str.charAt(1) != ':') {
                return null;
            }
            if (str.charAt(str.length() - 1) == ':' && str.charAt(str.length() - 2) != ':') {
                return null;
            }
            if (z && i3 <= 0) {
                return null;
            }
            if (!z && i2 != 8) {
                return null;
            }
            java.nio.ByteBuffer byteBufferAllocate = java.nio.ByteBuffer.allocate(16);
            try {
                if (str.charAt(0) != ':') {
                    i = 0;
                }
                while (i < str.length()) {
                    int iIndexOf = str.indexOf(58, i);
                    if (iIndexOf == -1) {
                        iIndexOf = str.length();
                    }
                    if (str.charAt(i) == ':') {
                        for (int i6 = 0; i6 < i3; i6++) {
                            byteBufferAllocate.putShort((short) 0);
                        }
                    } else {
                        byteBufferAllocate.putShort(parseHextet(str, i, iIndexOf));
                    }
                    i = iIndexOf + 1;
                }
                return byteBufferAllocate.array();
            } catch (java.lang.NumberFormatException unused) {
            }
        }
        return null;
    }

    @javax.annotation.CheckForNull
    private static java.lang.String convertDottedQuadToHex(java.lang.String str) {
        int iLastIndexOf = str.lastIndexOf(58) + 1;
        java.lang.String strSubstring = str.substring(0, iLastIndexOf);
        byte[] bArrTextToNumericFormatV4 = textToNumericFormatV4(str.substring(iLastIndexOf));
        if (bArrTextToNumericFormatV4 == null) {
            return null;
        }
        java.lang.String hexString = java.lang.Integer.toHexString(((bArrTextToNumericFormatV4[0] & 255) << 8) | (bArrTextToNumericFormatV4[1] & 255));
        java.lang.String hexString2 = java.lang.Integer.toHexString((bArrTextToNumericFormatV4[3] & 255) | ((bArrTextToNumericFormatV4[2] & 255) << 8));
        return new java.lang.StringBuilder(java.lang.String.valueOf(strSubstring).length() + 1 + java.lang.String.valueOf(hexString).length() + java.lang.String.valueOf(hexString2).length()).append(strSubstring).append(hexString).append(":").append(hexString2).toString();
    }

    private static byte parseOctet(java.lang.String str, int i, int i2) {
        int i3 = i2 - i;
        if (i3 <= 0 || i3 > 3) {
            throw new java.lang.NumberFormatException();
        }
        if (i3 > 1 && str.charAt(i) == '0') {
            throw new java.lang.NumberFormatException();
        }
        int i4 = 0;
        while (i < i2) {
            int i5 = i4 * 10;
            int iDigit = java.lang.Character.digit(str.charAt(i), 10);
            if (iDigit < 0) {
                throw new java.lang.NumberFormatException();
            }
            i4 = i5 + iDigit;
            i++;
        }
        if (i4 <= 255) {
            return (byte) i4;
        }
        throw new java.lang.NumberFormatException();
    }

    private static short parseHextet(java.lang.String str, int i, int i2) {
        int i3 = i2 - i;
        if (i3 <= 0 || i3 > 4) {
            throw new java.lang.NumberFormatException();
        }
        int iDigit = 0;
        while (i < i2) {
            iDigit = (iDigit << 4) | java.lang.Character.digit(str.charAt(i), 16);
            i++;
        }
        return (short) iDigit;
    }

    private static java.net.InetAddress bytesToInetAddress(byte[] bArr) {
        try {
            return java.net.InetAddress.getByAddress(bArr);
        } catch (java.net.UnknownHostException e) {
            throw new java.lang.AssertionError(e);
        }
    }

    public static java.lang.String toAddrString(java.net.InetAddress inetAddress) {
        com.google.common.base.Preconditions.checkNotNull(inetAddress);
        if (inetAddress instanceof java.net.Inet4Address) {
            return inetAddress.getHostAddress();
        }
        com.google.common.base.Preconditions.checkArgument(inetAddress instanceof java.net.Inet6Address);
        byte[] address = inetAddress.getAddress();
        int[] iArr = new int[8];
        for (int i = 0; i < 8; i++) {
            int i2 = i * 2;
            iArr[i] = com.google.common.primitives.Ints.fromBytes((byte) 0, (byte) 0, address[i2], address[i2 + 1]);
        }
        compressLongestRunOfZeroes(iArr);
        return hextetsToIPv6String(iArr);
    }

    private static void compressLongestRunOfZeroes(int[] iArr) {
        int i = -1;
        int i2 = -1;
        int i3 = -1;
        for (int i4 = 0; i4 < iArr.length + 1; i4++) {
            if (i4 >= iArr.length || iArr[i4] != 0) {
                if (i3 >= 0) {
                    int i5 = i4 - i3;
                    if (i5 > i) {
                        i2 = i3;
                        i = i5;
                    }
                    i3 = -1;
                }
            } else if (i3 < 0) {
                i3 = i4;
            }
        }
        if (i >= 2) {
            java.util.Arrays.fill(iArr, i2, i + i2, -1);
        }
    }

    private static java.lang.String hextetsToIPv6String(int[] iArr) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder(39);
        int i = 0;
        boolean z = false;
        while (i < iArr.length) {
            boolean z2 = iArr[i] >= 0;
            if (z2) {
                if (z) {
                    sb.append(IPV6_DELIMITER);
                }
                sb.append(java.lang.Integer.toHexString(iArr[i]));
            } else if (i == 0 || z) {
                sb.append("::");
            }
            i++;
            z = z2;
        }
        return sb.toString();
    }

    public static java.lang.String toUriString(java.net.InetAddress inetAddress) {
        if (inetAddress instanceof java.net.Inet6Address) {
            java.lang.String addrString = toAddrString(inetAddress);
            return new java.lang.StringBuilder(java.lang.String.valueOf(addrString).length() + 2).append("[").append(addrString).append("]").toString();
        }
        return toAddrString(inetAddress);
    }

    public static java.net.InetAddress forUriString(java.lang.String str) {
        java.net.InetAddress inetAddressForUriStringNoThrow = forUriStringNoThrow(str);
        if (inetAddressForUriStringNoThrow != null) {
            return inetAddressForUriStringNoThrow;
        }
        throw formatIllegalArgumentException("Not a valid URI IP literal: '%s'", str);
    }

    @javax.annotation.CheckForNull
    private static java.net.InetAddress forUriStringNoThrow(java.lang.String str) {
        int i;
        com.google.common.base.Preconditions.checkNotNull(str);
        if (str.startsWith("[") && str.endsWith("]")) {
            str = str.substring(1, str.length() - 1);
            i = 16;
        } else {
            i = 4;
        }
        byte[] bArrIpStringToBytes = ipStringToBytes(str);
        if (bArrIpStringToBytes == null || bArrIpStringToBytes.length != i) {
            return null;
        }
        return bytesToInetAddress(bArrIpStringToBytes);
    }

    public static boolean isUriInetAddress(java.lang.String str) {
        return forUriStringNoThrow(str) != null;
    }

    public static boolean isCompatIPv4Address(java.net.Inet6Address inet6Address) {
        byte b;
        if (!inet6Address.isIPv4CompatibleAddress()) {
            return false;
        }
        byte[] address = inet6Address.getAddress();
        return (address[12] == 0 && address[13] == 0 && address[14] == 0 && ((b = address[15]) == 0 || b == 1)) ? false : true;
    }

    public static java.net.Inet4Address getCompatIPv4Address(java.net.Inet6Address inet6Address) {
        com.google.common.base.Preconditions.checkArgument(isCompatIPv4Address(inet6Address), "Address '%s' is not IPv4-compatible.", toAddrString(inet6Address));
        return getInet4Address(java.util.Arrays.copyOfRange(inet6Address.getAddress(), 12, 16));
    }

    public static boolean is6to4Address(java.net.Inet6Address inet6Address) {
        byte[] address = inet6Address.getAddress();
        return address[0] == 32 && address[1] == 2;
    }

    public static java.net.Inet4Address get6to4IPv4Address(java.net.Inet6Address inet6Address) {
        com.google.common.base.Preconditions.checkArgument(is6to4Address(inet6Address), "Address '%s' is not a 6to4 address.", toAddrString(inet6Address));
        return getInet4Address(java.util.Arrays.copyOfRange(inet6Address.getAddress(), 2, 6));
    }

    public static final class TeredoInfo {
        private final java.net.Inet4Address client;
        private final int flags;
        private final int port;
        private final java.net.Inet4Address server;

        public java.net.Inet4Address getClient() {
            return this.client;
        }

        public int getFlags() {
            return this.flags;
        }

        public int getPort() {
            return this.port;
        }

        public java.net.Inet4Address getServer() {
            return this.server;
        }

        public TeredoInfo(@javax.annotation.CheckForNull java.net.Inet4Address inet4Address, @javax.annotation.CheckForNull java.net.Inet4Address inet4Address2, int i, int i2) {
            com.google.common.base.Preconditions.checkArgument(i >= 0 && i <= 65535, "port '%s' is out of range (0 <= port <= 0xffff)", i);
            com.google.common.base.Preconditions.checkArgument(i2 >= 0 && i2 <= 65535, "flags '%s' is out of range (0 <= flags <= 0xffff)", i2);
            this.server = (java.net.Inet4Address) com.google.common.base.MoreObjects.firstNonNull(inet4Address, com.google.common.net.InetAddresses.ANY4);
            this.client = (java.net.Inet4Address) com.google.common.base.MoreObjects.firstNonNull(inet4Address2, com.google.common.net.InetAddresses.ANY4);
            this.port = i;
            this.flags = i2;
        }
    }

    public static boolean isTeredoAddress(java.net.Inet6Address inet6Address) {
        byte[] address = inet6Address.getAddress();
        return address[0] == 32 && address[1] == 1 && address[2] == 0 && address[3] == 0;
    }

    public static com.google.common.net.InetAddresses.TeredoInfo getTeredoInfo(java.net.Inet6Address inet6Address) {
        com.google.common.base.Preconditions.checkArgument(isTeredoAddress(inet6Address), "Address '%s' is not a Teredo address.", toAddrString(inet6Address));
        byte[] address = inet6Address.getAddress();
        java.net.Inet4Address inet4Address = getInet4Address(java.util.Arrays.copyOfRange(address, 4, 8));
        int i = com.google.common.io.ByteStreams.newDataInput(address, 8).readShort() & kotlin.UShort.MAX_VALUE;
        int i2 = 65535 & (~com.google.common.io.ByteStreams.newDataInput(address, 10).readShort());
        byte[] bArrCopyOfRange = java.util.Arrays.copyOfRange(address, 12, 16);
        for (int i3 = 0; i3 < bArrCopyOfRange.length; i3++) {
            bArrCopyOfRange[i3] = (byte) (~bArrCopyOfRange[i3]);
        }
        return new com.google.common.net.InetAddresses.TeredoInfo(inet4Address, getInet4Address(bArrCopyOfRange), i2, i);
    }

    public static boolean isIsatapAddress(java.net.Inet6Address inet6Address) {
        if (isTeredoAddress(inet6Address)) {
            return false;
        }
        byte[] address = inet6Address.getAddress();
        return (address[8] | 3) == 3 && address[9] == 0 && address[10] == 94 && address[11] == -2;
    }

    public static java.net.Inet4Address getIsatapIPv4Address(java.net.Inet6Address inet6Address) {
        com.google.common.base.Preconditions.checkArgument(isIsatapAddress(inet6Address), "Address '%s' is not an ISATAP address.", toAddrString(inet6Address));
        return getInet4Address(java.util.Arrays.copyOfRange(inet6Address.getAddress(), 12, 16));
    }

    public static boolean hasEmbeddedIPv4ClientAddress(java.net.Inet6Address inet6Address) {
        return isCompatIPv4Address(inet6Address) || is6to4Address(inet6Address) || isTeredoAddress(inet6Address);
    }

    public static java.net.Inet4Address getEmbeddedIPv4ClientAddress(java.net.Inet6Address inet6Address) {
        if (isCompatIPv4Address(inet6Address)) {
            return getCompatIPv4Address(inet6Address);
        }
        if (is6to4Address(inet6Address)) {
            return get6to4IPv4Address(inet6Address);
        }
        if (isTeredoAddress(inet6Address)) {
            return getTeredoInfo(inet6Address).getClient();
        }
        throw formatIllegalArgumentException("'%s' has no embedded IPv4 address.", toAddrString(inet6Address));
    }

    public static boolean isMappedIPv4Address(java.lang.String str) {
        byte[] bArrIpStringToBytes = ipStringToBytes(str);
        if (bArrIpStringToBytes == null || bArrIpStringToBytes.length != 16) {
            return false;
        }
        int i = 0;
        while (true) {
            if (i >= 10) {
                for (int i2 = 10; i2 < 12; i2++) {
                    if (bArrIpStringToBytes[i2] != -1) {
                        return false;
                    }
                }
                return true;
            }
            if (bArrIpStringToBytes[i] != 0) {
                return false;
            }
            i++;
        }
    }

    public static java.net.Inet4Address getCoercedIPv4Address(java.net.InetAddress inetAddress) {
        boolean z;
        long jHashCode;
        if (inetAddress instanceof java.net.Inet4Address) {
            return (java.net.Inet4Address) inetAddress;
        }
        byte[] address = inetAddress.getAddress();
        int i = 0;
        while (true) {
            if (i >= 15) {
                z = true;
                break;
            }
            if (address[i] != 0) {
                z = false;
                break;
            }
            i++;
        }
        if (z && address[15] == 1) {
            return LOOPBACK4;
        }
        if (z && address[15] == 0) {
            return ANY4;
        }
        java.net.Inet6Address inet6Address = (java.net.Inet6Address) inetAddress;
        if (hasEmbeddedIPv4ClientAddress(inet6Address)) {
            jHashCode = getEmbeddedIPv4ClientAddress(inet6Address).hashCode();
        } else {
            jHashCode = java.nio.ByteBuffer.wrap(inet6Address.getAddress(), 0, 8).getLong();
        }
        int iAsInt = com.google.common.hash.Hashing.murmur3_32_fixed().hashLong(jHashCode).asInt() | (-536870912);
        if (iAsInt == -1) {
            iAsInt = -2;
        }
        return getInet4Address(com.google.common.primitives.Ints.toByteArray(iAsInt));
    }

    public static int coerceToInteger(java.net.InetAddress inetAddress) {
        return com.google.common.io.ByteStreams.newDataInput(getCoercedIPv4Address(inetAddress).getAddress()).readInt();
    }

    public static java.math.BigInteger toBigInteger(java.net.InetAddress inetAddress) {
        return new java.math.BigInteger(1, inetAddress.getAddress());
    }

    public static java.net.Inet4Address fromInteger(int i) {
        return getInet4Address(com.google.common.primitives.Ints.toByteArray(i));
    }

    public static java.net.Inet4Address fromIPv4BigInteger(java.math.BigInteger bigInteger) {
        return (java.net.Inet4Address) fromBigInteger(bigInteger, false);
    }

    public static java.net.Inet6Address fromIPv6BigInteger(java.math.BigInteger bigInteger) {
        return (java.net.Inet6Address) fromBigInteger(bigInteger, true);
    }

    private static java.net.InetAddress fromBigInteger(java.math.BigInteger bigInteger, boolean z) {
        com.google.common.base.Preconditions.checkArgument(bigInteger.signum() >= 0, "BigInteger must be greater than or equal to 0");
        int i = z ? 16 : 4;
        byte[] byteArray = bigInteger.toByteArray();
        byte[] bArr = new byte[i];
        int iMax = java.lang.Math.max(0, byteArray.length - i);
        int length = byteArray.length - iMax;
        int i2 = i - length;
        for (int i3 = 0; i3 < iMax; i3++) {
            if (byteArray[i3] != 0) {
                throw formatIllegalArgumentException("BigInteger cannot be converted to InetAddress because it has more than %d bytes: %s", java.lang.Integer.valueOf(i), bigInteger);
            }
        }
        java.lang.System.arraycopy(byteArray, iMax, bArr, i2, length);
        try {
            return java.net.InetAddress.getByAddress(bArr);
        } catch (java.net.UnknownHostException e) {
            throw new java.lang.AssertionError(e);
        }
    }

    public static java.net.InetAddress fromLittleEndianByteArray(byte[] bArr) throws java.net.UnknownHostException {
        byte[] bArr2 = new byte[bArr.length];
        for (int i = 0; i < bArr.length; i++) {
            bArr2[i] = bArr[(bArr.length - i) - 1];
        }
        return java.net.InetAddress.getByAddress(bArr2);
    }

    public static java.net.InetAddress decrement(java.net.InetAddress inetAddress) {
        byte[] address = inetAddress.getAddress();
        int length = address.length - 1;
        while (length >= 0 && address[length] == 0) {
            address[length] = -1;
            length--;
        }
        com.google.common.base.Preconditions.checkArgument(length >= 0, "Decrementing %s would wrap.", inetAddress);
        address[length] = (byte) (address[length] - 1);
        return bytesToInetAddress(address);
    }

    public static java.net.InetAddress increment(java.net.InetAddress inetAddress) {
        byte[] address = inetAddress.getAddress();
        int length = address.length - 1;
        while (true) {
            if (length < 0 || address[length] != -1) {
                break;
            }
            address[length] = 0;
            length--;
        }
        com.google.common.base.Preconditions.checkArgument(length >= 0, "Incrementing %s would wrap.", inetAddress);
        address[length] = (byte) (address[length] + 1);
        return bytesToInetAddress(address);
    }

    public static boolean isMaximum(java.net.InetAddress inetAddress) {
        for (byte b : inetAddress.getAddress()) {
            if (b != -1) {
                return false;
            }
        }
        return true;
    }

    private static java.lang.IllegalArgumentException formatIllegalArgumentException(java.lang.String str, java.lang.Object... objArr) {
        return new java.lang.IllegalArgumentException(java.lang.String.format(java.util.Locale.ROOT, str, objArr));
    }
}
