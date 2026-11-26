package com.google.common.io;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.io.ElementTypesAreNonnullByDefault
public abstract class ByteSource {
    public abstract java.io.InputStream openStream() throws java.io.IOException;

    protected ByteSource() {
    }

    public com.google.common.io.CharSource asCharSource(java.nio.charset.Charset charset) {
        return new com.google.common.io.ByteSource.AsCharSource(charset);
    }

    public java.io.InputStream openBufferedStream() throws java.io.IOException {
        java.io.InputStream inputStreamOpenStream = openStream();
        if (inputStreamOpenStream instanceof java.io.BufferedInputStream) {
            return (java.io.BufferedInputStream) inputStreamOpenStream;
        }
        return new java.io.BufferedInputStream(inputStreamOpenStream);
    }

    public com.google.common.io.ByteSource slice(long j, long j2) {
        return new com.google.common.io.ByteSource.SlicedByteSource(j, j2);
    }

    public boolean isEmpty() throws java.lang.Throwable {
        com.google.common.base.Optional<java.lang.Long> optionalSizeIfKnown = sizeIfKnown();
        if (optionalSizeIfKnown.isPresent()) {
            return optionalSizeIfKnown.get().longValue() == 0;
        }
        com.google.common.io.Closer closerCreate = com.google.common.io.Closer.create();
        try {
            boolean z = ((java.io.InputStream) closerCreate.register(openStream())).read() == -1;
            closerCreate.close();
            return z;
        } catch (java.lang.Throwable th) {
            try {
                throw closerCreate.rethrow(th);
            } catch (java.lang.Throwable th2) {
                closerCreate.close();
                throw th2;
            }
        }
    }

    public com.google.common.base.Optional<java.lang.Long> sizeIfKnown() {
        return com.google.common.base.Optional.absent();
    }

    public long size() throws java.lang.Throwable {
        com.google.common.base.Optional<java.lang.Long> optionalSizeIfKnown = sizeIfKnown();
        if (optionalSizeIfKnown.isPresent()) {
            return optionalSizeIfKnown.get().longValue();
        }
        com.google.common.io.Closer closerCreate = com.google.common.io.Closer.create();
        try {
            long jCountBySkipping = countBySkipping((java.io.InputStream) closerCreate.register(openStream()));
            closerCreate.close();
            return jCountBySkipping;
        } catch (java.io.IOException unused) {
            closerCreate.close();
            com.google.common.io.Closer closerCreate2 = com.google.common.io.Closer.create();
            try {
                long jExhaust = com.google.common.io.ByteStreams.exhaust((java.io.InputStream) closerCreate2.register(openStream()));
                closerCreate2.close();
                return jExhaust;
            } catch (java.lang.Throwable th) {
                try {
                    throw closerCreate2.rethrow(th);
                } catch (java.lang.Throwable th2) {
                    closerCreate2.close();
                    throw th2;
                }
            }
        } catch (java.lang.Throwable th3) {
            closerCreate.close();
            throw th3;
        }
    }

    private long countBySkipping(java.io.InputStream inputStream) throws java.io.IOException {
        long j = 0;
        while (true) {
            long jSkipUpTo = com.google.common.io.ByteStreams.skipUpTo(inputStream, 2147483647L);
            if (jSkipUpTo <= 0) {
                return j;
            }
            j += jSkipUpTo;
        }
    }

    public long copyTo(java.io.OutputStream outputStream) throws java.lang.Throwable {
        com.google.common.base.Preconditions.checkNotNull(outputStream);
        com.google.common.io.Closer closerCreate = com.google.common.io.Closer.create();
        try {
            long jCopy = com.google.common.io.ByteStreams.copy((java.io.InputStream) closerCreate.register(openStream()), outputStream);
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

    public long copyTo(com.google.common.io.ByteSink byteSink) throws java.lang.Throwable {
        com.google.common.base.Preconditions.checkNotNull(byteSink);
        com.google.common.io.Closer closerCreate = com.google.common.io.Closer.create();
        try {
            long jCopy = com.google.common.io.ByteStreams.copy((java.io.InputStream) closerCreate.register(openStream()), (java.io.OutputStream) closerCreate.register(byteSink.openStream()));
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

    public byte[] read() throws java.lang.Throwable {
        byte[] byteArray;
        com.google.common.io.Closer closerCreate = com.google.common.io.Closer.create();
        try {
            java.io.InputStream inputStream = (java.io.InputStream) closerCreate.register(openStream());
            com.google.common.base.Optional<java.lang.Long> optionalSizeIfKnown = sizeIfKnown();
            if (optionalSizeIfKnown.isPresent()) {
                byteArray = com.google.common.io.ByteStreams.toByteArray(inputStream, optionalSizeIfKnown.get().longValue());
            } else {
                byteArray = com.google.common.io.ByteStreams.toByteArray(inputStream);
            }
            closerCreate.close();
            return byteArray;
        } catch (java.lang.Throwable th) {
            try {
                throw closerCreate.rethrow(th);
            } catch (java.lang.Throwable th2) {
                closerCreate.close();
                throw th2;
            }
        }
    }

    public <T> T read(com.google.common.io.ByteProcessor<T> byteProcessor) throws java.lang.Throwable {
        com.google.common.base.Preconditions.checkNotNull(byteProcessor);
        com.google.common.io.Closer closerCreate = com.google.common.io.Closer.create();
        try {
            T t = (T) com.google.common.io.ByteStreams.readBytes((java.io.InputStream) closerCreate.register(openStream()), byteProcessor);
            closerCreate.close();
            return t;
        } catch (java.lang.Throwable th) {
            try {
                throw closerCreate.rethrow(th);
            } catch (java.lang.Throwable th2) {
                closerCreate.close();
                throw th2;
            }
        }
    }

    public com.google.common.hash.HashCode hash(com.google.common.hash.HashFunction hashFunction) throws java.lang.Throwable {
        com.google.common.hash.Hasher hasherNewHasher = hashFunction.newHasher();
        copyTo(com.google.common.hash.Funnels.asOutputStream(hasherNewHasher));
        return hasherNewHasher.hash();
    }

    public boolean contentEquals(com.google.common.io.ByteSource byteSource) throws java.lang.Throwable {
        int i;
        com.google.common.base.Preconditions.checkNotNull(byteSource);
        byte[] bArrCreateBuffer = com.google.common.io.ByteStreams.createBuffer();
        byte[] bArrCreateBuffer2 = com.google.common.io.ByteStreams.createBuffer();
        com.google.common.io.Closer closerCreate = com.google.common.io.Closer.create();
        try {
            java.io.InputStream inputStream = (java.io.InputStream) closerCreate.register(openStream());
            java.io.InputStream inputStream2 = (java.io.InputStream) closerCreate.register(byteSource.openStream());
            do {
                i = com.google.common.io.ByteStreams.read(inputStream, bArrCreateBuffer, 0, bArrCreateBuffer.length);
                if (i == com.google.common.io.ByteStreams.read(inputStream2, bArrCreateBuffer2, 0, bArrCreateBuffer2.length) && java.util.Arrays.equals(bArrCreateBuffer, bArrCreateBuffer2)) {
                }
                closerCreate.close();
                return false;
            } while (i == bArrCreateBuffer.length);
            closerCreate.close();
            return true;
        } catch (java.lang.Throwable th) {
            try {
                throw closerCreate.rethrow(th);
            } catch (java.lang.Throwable th2) {
                closerCreate.close();
                throw th2;
            }
        }
    }

    public static com.google.common.io.ByteSource concat(java.lang.Iterable<? extends com.google.common.io.ByteSource> iterable) {
        return new com.google.common.io.ByteSource.ConcatenatedByteSource(iterable);
    }

    public static com.google.common.io.ByteSource concat(java.util.Iterator<? extends com.google.common.io.ByteSource> it) {
        return concat(com.google.common.collect.ImmutableList.copyOf(it));
    }

    public static com.google.common.io.ByteSource concat(com.google.common.io.ByteSource... byteSourceArr) {
        return concat(com.google.common.collect.ImmutableList.copyOf(byteSourceArr));
    }

    public static com.google.common.io.ByteSource wrap(byte[] bArr) {
        return new com.google.common.io.ByteSource.ByteArrayByteSource(bArr);
    }

    public static com.google.common.io.ByteSource empty() {
        return com.google.common.io.ByteSource.EmptyByteSource.INSTANCE;
    }

    class AsCharSource extends com.google.common.io.CharSource {
        final java.nio.charset.Charset charset;

        AsCharSource(java.nio.charset.Charset charset) {
            this.charset = (java.nio.charset.Charset) com.google.common.base.Preconditions.checkNotNull(charset);
        }

        @Override // com.google.common.io.CharSource
        public com.google.common.io.ByteSource asByteSource(java.nio.charset.Charset charset) {
            return charset.equals(this.charset) ? com.google.common.io.ByteSource.this : super.asByteSource(charset);
        }

        @Override // com.google.common.io.CharSource
        public java.io.Reader openStream() throws java.io.IOException {
            return new java.io.InputStreamReader(com.google.common.io.ByteSource.this.openStream(), this.charset);
        }

        @Override // com.google.common.io.CharSource
        public java.lang.String read() throws java.io.IOException {
            return new java.lang.String(com.google.common.io.ByteSource.this.read(), this.charset);
        }

        public java.lang.String toString() {
            java.lang.String string = com.google.common.io.ByteSource.this.toString();
            java.lang.String strValueOf = java.lang.String.valueOf(this.charset);
            return new java.lang.StringBuilder(java.lang.String.valueOf(string).length() + 15 + java.lang.String.valueOf(strValueOf).length()).append(string).append(".asCharSource(").append(strValueOf).append(")").toString();
        }
    }

    private final class SlicedByteSource extends com.google.common.io.ByteSource {
        final long length;
        final long offset;

        SlicedByteSource(long j, long j2) {
            com.google.common.base.Preconditions.checkArgument(j >= 0, "offset (%s) may not be negative", j);
            com.google.common.base.Preconditions.checkArgument(j2 >= 0, "length (%s) may not be negative", j2);
            this.offset = j;
            this.length = j2;
        }

        @Override // com.google.common.io.ByteSource
        public java.io.InputStream openStream() throws java.io.IOException {
            return sliceStream(com.google.common.io.ByteSource.this.openStream());
        }

        @Override // com.google.common.io.ByteSource
        public java.io.InputStream openBufferedStream() throws java.io.IOException {
            return sliceStream(com.google.common.io.ByteSource.this.openBufferedStream());
        }

        private java.io.InputStream sliceStream(java.io.InputStream inputStream) throws java.lang.Throwable {
            long j = this.offset;
            if (j > 0) {
                try {
                    if (com.google.common.io.ByteStreams.skipUpTo(inputStream, j) < this.offset) {
                        inputStream.close();
                        return new java.io.ByteArrayInputStream(new byte[0]);
                    }
                } catch (java.lang.Throwable th) {
                    com.google.common.io.Closer closerCreate = com.google.common.io.Closer.create();
                    closerCreate.register(inputStream);
                    try {
                        throw closerCreate.rethrow(th);
                    } catch (java.lang.Throwable th2) {
                        closerCreate.close();
                        throw th2;
                    }
                }
            }
            return com.google.common.io.ByteStreams.limit(inputStream, this.length);
        }

        @Override // com.google.common.io.ByteSource
        public com.google.common.io.ByteSource slice(long j, long j2) {
            com.google.common.base.Preconditions.checkArgument(j >= 0, "offset (%s) may not be negative", j);
            com.google.common.base.Preconditions.checkArgument(j2 >= 0, "length (%s) may not be negative", j2);
            long j3 = this.length - j;
            if (j3 <= 0) {
                return com.google.common.io.ByteSource.empty();
            }
            return com.google.common.io.ByteSource.this.slice(this.offset + j, java.lang.Math.min(j2, j3));
        }

        @Override // com.google.common.io.ByteSource
        public boolean isEmpty() throws java.io.IOException {
            return this.length == 0 || super.isEmpty();
        }

        @Override // com.google.common.io.ByteSource
        public com.google.common.base.Optional<java.lang.Long> sizeIfKnown() {
            com.google.common.base.Optional<java.lang.Long> optionalSizeIfKnown = com.google.common.io.ByteSource.this.sizeIfKnown();
            if (optionalSizeIfKnown.isPresent()) {
                long jLongValue = optionalSizeIfKnown.get().longValue();
                return com.google.common.base.Optional.of(java.lang.Long.valueOf(java.lang.Math.min(this.length, jLongValue - java.lang.Math.min(this.offset, jLongValue))));
            }
            return com.google.common.base.Optional.absent();
        }

        public java.lang.String toString() {
            java.lang.String string = com.google.common.io.ByteSource.this.toString();
            long j = this.offset;
            return new java.lang.StringBuilder(java.lang.String.valueOf(string).length() + 50).append(string).append(".slice(").append(j).append(", ").append(this.length).append(")").toString();
        }
    }

    private static class ByteArrayByteSource extends com.google.common.io.ByteSource {
        final byte[] bytes;
        final int length;
        final int offset;

        @Override // com.google.common.io.ByteSource
        public boolean isEmpty() {
            return this.length == 0;
        }

        @Override // com.google.common.io.ByteSource
        public long size() {
            return this.length;
        }

        ByteArrayByteSource(byte[] bArr) {
            this(bArr, 0, bArr.length);
        }

        ByteArrayByteSource(byte[] bArr, int i, int i2) {
            this.bytes = bArr;
            this.offset = i;
            this.length = i2;
        }

        @Override // com.google.common.io.ByteSource
        public java.io.InputStream openStream() {
            return new java.io.ByteArrayInputStream(this.bytes, this.offset, this.length);
        }

        @Override // com.google.common.io.ByteSource
        public java.io.InputStream openBufferedStream() throws java.io.IOException {
            return openStream();
        }

        @Override // com.google.common.io.ByteSource
        public com.google.common.base.Optional<java.lang.Long> sizeIfKnown() {
            return com.google.common.base.Optional.of(java.lang.Long.valueOf(this.length));
        }

        @Override // com.google.common.io.ByteSource
        public byte[] read() {
            byte[] bArr = this.bytes;
            int i = this.offset;
            return java.util.Arrays.copyOfRange(bArr, i, this.length + i);
        }

        @Override // com.google.common.io.ByteSource
        @com.google.common.io.ParametricNullness
        public <T> T read(com.google.common.io.ByteProcessor<T> byteProcessor) throws java.io.IOException {
            byteProcessor.processBytes(this.bytes, this.offset, this.length);
            return byteProcessor.getResult();
        }

        @Override // com.google.common.io.ByteSource
        public long copyTo(java.io.OutputStream outputStream) throws java.io.IOException {
            outputStream.write(this.bytes, this.offset, this.length);
            return this.length;
        }

        @Override // com.google.common.io.ByteSource
        public com.google.common.hash.HashCode hash(com.google.common.hash.HashFunction hashFunction) throws java.io.IOException {
            return hashFunction.hashBytes(this.bytes, this.offset, this.length);
        }

        @Override // com.google.common.io.ByteSource
        public com.google.common.io.ByteSource slice(long j, long j2) {
            com.google.common.base.Preconditions.checkArgument(j >= 0, "offset (%s) may not be negative", j);
            com.google.common.base.Preconditions.checkArgument(j2 >= 0, "length (%s) may not be negative", j2);
            long jMin = java.lang.Math.min(j, this.length);
            return new com.google.common.io.ByteSource.ByteArrayByteSource(this.bytes, this.offset + ((int) jMin), (int) java.lang.Math.min(j2, ((long) this.length) - jMin));
        }

        public java.lang.String toString() {
            java.lang.String strTruncate = com.google.common.base.Ascii.truncate(com.google.common.io.BaseEncoding.base16().encode(this.bytes, this.offset, this.length), 30, "...");
            return new java.lang.StringBuilder(java.lang.String.valueOf(strTruncate).length() + 17).append("ByteSource.wrap(").append(strTruncate).append(")").toString();
        }
    }

    private static final class EmptyByteSource extends com.google.common.io.ByteSource.ByteArrayByteSource {
        static final com.google.common.io.ByteSource.EmptyByteSource INSTANCE = new com.google.common.io.ByteSource.EmptyByteSource();

        @Override // com.google.common.io.ByteSource.ByteArrayByteSource
        public java.lang.String toString() {
            return "ByteSource.empty()";
        }

        EmptyByteSource() {
            super(new byte[0]);
        }

        @Override // com.google.common.io.ByteSource
        public com.google.common.io.CharSource asCharSource(java.nio.charset.Charset charset) {
            com.google.common.base.Preconditions.checkNotNull(charset);
            return com.google.common.io.CharSource.empty();
        }

        @Override // com.google.common.io.ByteSource.ByteArrayByteSource, com.google.common.io.ByteSource
        public byte[] read() {
            return this.bytes;
        }
    }

    private static final class ConcatenatedByteSource extends com.google.common.io.ByteSource {
        final java.lang.Iterable<? extends com.google.common.io.ByteSource> sources;

        ConcatenatedByteSource(java.lang.Iterable<? extends com.google.common.io.ByteSource> iterable) {
            this.sources = (java.lang.Iterable) com.google.common.base.Preconditions.checkNotNull(iterable);
        }

        @Override // com.google.common.io.ByteSource
        public java.io.InputStream openStream() throws java.io.IOException {
            return new com.google.common.io.MultiInputStream(this.sources.iterator());
        }

        @Override // com.google.common.io.ByteSource
        public boolean isEmpty() throws java.io.IOException {
            java.util.Iterator<? extends com.google.common.io.ByteSource> it = this.sources.iterator();
            while (it.hasNext()) {
                if (!it.next().isEmpty()) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.common.io.ByteSource
        public com.google.common.base.Optional<java.lang.Long> sizeIfKnown() {
            java.lang.Iterable<? extends com.google.common.io.ByteSource> iterable = this.sources;
            if (!(iterable instanceof java.util.Collection)) {
                return com.google.common.base.Optional.absent();
            }
            java.util.Iterator<? extends com.google.common.io.ByteSource> it = iterable.iterator();
            long jLongValue = 0;
            while (it.hasNext()) {
                com.google.common.base.Optional<java.lang.Long> optionalSizeIfKnown = it.next().sizeIfKnown();
                if (!optionalSizeIfKnown.isPresent()) {
                    return com.google.common.base.Optional.absent();
                }
                jLongValue += optionalSizeIfKnown.get().longValue();
                if (jLongValue < 0) {
                    return com.google.common.base.Optional.of(Long.MAX_VALUE);
                }
            }
            return com.google.common.base.Optional.of(java.lang.Long.valueOf(jLongValue));
        }

        @Override // com.google.common.io.ByteSource
        public long size() throws java.io.IOException {
            java.util.Iterator<? extends com.google.common.io.ByteSource> it = this.sources.iterator();
            long size = 0;
            while (it.hasNext()) {
                size += it.next().size();
                if (size < 0) {
                    return Long.MAX_VALUE;
                }
            }
            return size;
        }

        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.sources);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 19).append("ByteSource.concat(").append(strValueOf).append(")").toString();
        }
    }
}
