package com.google.common.hash;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.hash.ElementTypesAreNonnullByDefault
public final class Funnels {
    private Funnels() {
    }

    public static com.google.common.hash.Funnel<byte[]> byteArrayFunnel() {
        return com.google.common.hash.Funnels.ByteArrayFunnel.INSTANCE;
    }

    private enum ByteArrayFunnel implements com.google.common.hash.Funnel<byte[]> {
        INSTANCE;

        @Override // java.lang.Enum
        public java.lang.String toString() {
            return "Funnels.byteArrayFunnel()";
        }

        @Override // com.google.common.hash.Funnel
        public void funnel(byte[] bArr, com.google.common.hash.PrimitiveSink primitiveSink) {
            primitiveSink.putBytes(bArr);
        }
    }

    public static com.google.common.hash.Funnel<java.lang.CharSequence> unencodedCharsFunnel() {
        return com.google.common.hash.Funnels.UnencodedCharsFunnel.INSTANCE;
    }

    private enum UnencodedCharsFunnel implements com.google.common.hash.Funnel<java.lang.CharSequence> {
        INSTANCE;

        @Override // java.lang.Enum
        public java.lang.String toString() {
            return "Funnels.unencodedCharsFunnel()";
        }

        @Override // com.google.common.hash.Funnel
        public void funnel(java.lang.CharSequence charSequence, com.google.common.hash.PrimitiveSink primitiveSink) {
            primitiveSink.putUnencodedChars(charSequence);
        }
    }

    public static com.google.common.hash.Funnel<java.lang.CharSequence> stringFunnel(java.nio.charset.Charset charset) {
        return new com.google.common.hash.Funnels.StringCharsetFunnel(charset);
    }

    private static class StringCharsetFunnel implements com.google.common.hash.Funnel<java.lang.CharSequence>, java.io.Serializable {
        private final java.nio.charset.Charset charset;

        StringCharsetFunnel(java.nio.charset.Charset charset) {
            this.charset = (java.nio.charset.Charset) com.google.common.base.Preconditions.checkNotNull(charset);
        }

        @Override // com.google.common.hash.Funnel
        public void funnel(java.lang.CharSequence charSequence, com.google.common.hash.PrimitiveSink primitiveSink) {
            primitiveSink.putString(charSequence, this.charset);
        }

        public java.lang.String toString() {
            java.lang.String strName = this.charset.name();
            return new java.lang.StringBuilder(java.lang.String.valueOf(strName).length() + 22).append("Funnels.stringFunnel(").append(strName).append(")").toString();
        }

        public boolean equals(@javax.annotation.CheckForNull java.lang.Object obj) {
            if (obj instanceof com.google.common.hash.Funnels.StringCharsetFunnel) {
                return this.charset.equals(((com.google.common.hash.Funnels.StringCharsetFunnel) obj).charset);
            }
            return false;
        }

        public int hashCode() {
            return com.google.common.hash.Funnels.StringCharsetFunnel.class.hashCode() ^ this.charset.hashCode();
        }

        java.lang.Object writeReplace() {
            return new com.google.common.hash.Funnels.StringCharsetFunnel.SerializedForm(this.charset);
        }

        private static class SerializedForm implements java.io.Serializable {
            private static final long serialVersionUID = 0;
            private final java.lang.String charsetCanonicalName;

            SerializedForm(java.nio.charset.Charset charset) {
                this.charsetCanonicalName = charset.name();
            }

            private java.lang.Object readResolve() {
                return com.google.common.hash.Funnels.stringFunnel(java.nio.charset.Charset.forName(this.charsetCanonicalName));
            }
        }
    }

    public static com.google.common.hash.Funnel<java.lang.Integer> integerFunnel() {
        return com.google.common.hash.Funnels.IntegerFunnel.INSTANCE;
    }

    private enum IntegerFunnel implements com.google.common.hash.Funnel<java.lang.Integer> {
        INSTANCE;

        @Override // java.lang.Enum
        public java.lang.String toString() {
            return "Funnels.integerFunnel()";
        }

        @Override // com.google.common.hash.Funnel
        public void funnel(java.lang.Integer num, com.google.common.hash.PrimitiveSink primitiveSink) {
            primitiveSink.putInt(num.intValue());
        }
    }

    public static <E> com.google.common.hash.Funnel<java.lang.Iterable<? extends E>> sequentialFunnel(com.google.common.hash.Funnel<E> funnel) {
        return new com.google.common.hash.Funnels.SequentialFunnel(funnel);
    }

    private static class SequentialFunnel<E> implements com.google.common.hash.Funnel<java.lang.Iterable<? extends E>>, java.io.Serializable {
        private final com.google.common.hash.Funnel<E> elementFunnel;

        SequentialFunnel(com.google.common.hash.Funnel<E> funnel) {
            this.elementFunnel = (com.google.common.hash.Funnel) com.google.common.base.Preconditions.checkNotNull(funnel);
        }

        @Override // com.google.common.hash.Funnel
        public void funnel(java.lang.Iterable<? extends E> iterable, com.google.common.hash.PrimitiveSink primitiveSink) {
            java.util.Iterator<? extends E> it = iterable.iterator();
            while (it.hasNext()) {
                this.elementFunnel.funnel(it.next(), primitiveSink);
            }
        }

        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.elementFunnel);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 26).append("Funnels.sequentialFunnel(").append(strValueOf).append(")").toString();
        }

        public boolean equals(@javax.annotation.CheckForNull java.lang.Object obj) {
            if (obj instanceof com.google.common.hash.Funnels.SequentialFunnel) {
                return this.elementFunnel.equals(((com.google.common.hash.Funnels.SequentialFunnel) obj).elementFunnel);
            }
            return false;
        }

        public int hashCode() {
            return com.google.common.hash.Funnels.SequentialFunnel.class.hashCode() ^ this.elementFunnel.hashCode();
        }
    }

    public static com.google.common.hash.Funnel<java.lang.Long> longFunnel() {
        return com.google.common.hash.Funnels.LongFunnel.INSTANCE;
    }

    private enum LongFunnel implements com.google.common.hash.Funnel<java.lang.Long> {
        INSTANCE;

        @Override // java.lang.Enum
        public java.lang.String toString() {
            return "Funnels.longFunnel()";
        }

        @Override // com.google.common.hash.Funnel
        public void funnel(java.lang.Long l, com.google.common.hash.PrimitiveSink primitiveSink) {
            primitiveSink.putLong(l.longValue());
        }
    }

    public static java.io.OutputStream asOutputStream(com.google.common.hash.PrimitiveSink primitiveSink) {
        return new com.google.common.hash.Funnels.SinkAsStream(primitiveSink);
    }

    private static class SinkAsStream extends java.io.OutputStream {
        final com.google.common.hash.PrimitiveSink sink;

        SinkAsStream(com.google.common.hash.PrimitiveSink primitiveSink) {
            this.sink = (com.google.common.hash.PrimitiveSink) com.google.common.base.Preconditions.checkNotNull(primitiveSink);
        }

        @Override // java.io.OutputStream
        public void write(int i) {
            this.sink.putByte((byte) i);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr) {
            this.sink.putBytes(bArr);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) {
            this.sink.putBytes(bArr, i, i2);
        }

        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.sink);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 24).append("Funnels.asOutputStream(").append(strValueOf).append(")").toString();
        }
    }
}
