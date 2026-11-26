package com.google.common.io;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.io.ElementTypesAreNonnullByDefault
public abstract class ByteSink {
    public abstract java.io.OutputStream openStream() throws java.io.IOException;

    protected ByteSink() {
    }

    public com.google.common.io.CharSink asCharSink(java.nio.charset.Charset charset) {
        return new com.google.common.io.ByteSink.AsCharSink(charset);
    }

    public java.io.OutputStream openBufferedStream() throws java.io.IOException {
        java.io.OutputStream outputStreamOpenStream = openStream();
        if (outputStreamOpenStream instanceof java.io.BufferedOutputStream) {
            return (java.io.BufferedOutputStream) outputStreamOpenStream;
        }
        return new java.io.BufferedOutputStream(outputStreamOpenStream);
    }

    public void write(byte[] bArr) throws java.lang.Throwable {
        com.google.common.base.Preconditions.checkNotNull(bArr);
        com.google.common.io.Closer closerCreate = com.google.common.io.Closer.create();
        try {
            java.io.OutputStream outputStream = (java.io.OutputStream) closerCreate.register(openStream());
            outputStream.write(bArr);
            outputStream.flush();
            closerCreate.close();
        } catch (java.lang.Throwable th) {
            try {
                throw closerCreate.rethrow(th);
            } catch (java.lang.Throwable th2) {
                closerCreate.close();
                throw th2;
            }
        }
    }

    public long writeFrom(java.io.InputStream inputStream) throws java.lang.Throwable {
        com.google.common.base.Preconditions.checkNotNull(inputStream);
        com.google.common.io.Closer closerCreate = com.google.common.io.Closer.create();
        try {
            java.io.OutputStream outputStream = (java.io.OutputStream) closerCreate.register(openStream());
            long jCopy = com.google.common.io.ByteStreams.copy(inputStream, outputStream);
            outputStream.flush();
            closerCreate.close();
            return jCopy;
        } catch (java.lang.Throwable th) {
            try {
                throw closerCreate.rethrow(th);
            } catch (java.lang.Throwable th2) {
                closerCreate.close();
                throw th2;
            }
        }
    }

    private final class AsCharSink extends com.google.common.io.CharSink {
        private final java.nio.charset.Charset charset;

        private AsCharSink(java.nio.charset.Charset charset) {
            this.charset = (java.nio.charset.Charset) com.google.common.base.Preconditions.checkNotNull(charset);
        }

        @Override // com.google.common.io.CharSink
        public java.io.Writer openStream() throws java.io.IOException {
            return new java.io.OutputStreamWriter(com.google.common.io.ByteSink.this.openStream(), this.charset);
        }

        public java.lang.String toString() {
            java.lang.String string = com.google.common.io.ByteSink.this.toString();
            java.lang.String strValueOf = java.lang.String.valueOf(this.charset);
            return new java.lang.StringBuilder(java.lang.String.valueOf(string).length() + 13 + java.lang.String.valueOf(strValueOf).length()).append(string).append(".asCharSink(").append(strValueOf).append(")").toString();
        }
    }
}
