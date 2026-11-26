package com.google.common.io;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.io.ElementTypesAreNonnullByDefault
public final class ByteStreams {
    private static final int BUFFER_SIZE = 8192;
    private static final int MAX_ARRAY_LEN = 2147483639;
    private static final java.io.OutputStream NULL_OUTPUT_STREAM = new java.io.OutputStream() { // from class: com.google.common.io.ByteStreams.1
        public java.lang.String toString() {
            return "ByteStreams.nullOutputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i) {
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr) {
            com.google.common.base.Preconditions.checkNotNull(bArr);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) {
            com.google.common.base.Preconditions.checkNotNull(bArr);
            com.google.common.base.Preconditions.checkPositionIndexes(i, i2 + i, bArr.length);
        }
    };
    private static final int TO_BYTE_ARRAY_DEQUE_SIZE = 20;
    private static final int ZERO_COPY_CHUNK_SIZE = 524288;

    static byte[] createBuffer() {
        return new byte[8192];
    }

    public static java.io.OutputStream nullOutputStream() {
        return NULL_OUTPUT_STREAM;
    }

    private ByteStreams() {
    }

    public static long copy(java.io.InputStream inputStream, java.io.OutputStream outputStream) throws java.io.IOException {
        com.google.common.base.Preconditions.checkNotNull(inputStream);
        com.google.common.base.Preconditions.checkNotNull(outputStream);
        byte[] bArrCreateBuffer = createBuffer();
        long j = 0;
        while (true) {
            int i = inputStream.read(bArrCreateBuffer);
            if (i == -1) {
                return j;
            }
            outputStream.write(bArrCreateBuffer, 0, i);
            j += (long) i;
        }
    }

    public static long copy(java.nio.channels.ReadableByteChannel readableByteChannel, java.nio.channels.WritableByteChannel writableByteChannel) throws java.io.IOException {
        com.google.common.base.Preconditions.checkNotNull(readableByteChannel);
        com.google.common.base.Preconditions.checkNotNull(writableByteChannel);
        long jWrite = 0;
        if (readableByteChannel instanceof java.nio.channels.FileChannel) {
            java.nio.channels.FileChannel fileChannel = (java.nio.channels.FileChannel) readableByteChannel;
            long jPosition = fileChannel.position();
            long j = jPosition;
            while (true) {
                long jTransferTo = fileChannel.transferTo(j, android.support.v4.media.session.PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED, writableByteChannel);
                j += jTransferTo;
                fileChannel.position(j);
                if (jTransferTo <= 0 && j >= fileChannel.size()) {
                    return j - jPosition;
                }
            }
        } else {
            java.nio.ByteBuffer byteBufferWrap = java.nio.ByteBuffer.wrap(createBuffer());
            while (readableByteChannel.read(byteBufferWrap) != -1) {
                com.google.common.io.Java8Compatibility.flip(byteBufferWrap);
                while (byteBufferWrap.hasRemaining()) {
                    jWrite += (long) writableByteChannel.write(byteBufferWrap);
                }
                com.google.common.io.Java8Compatibility.clear(byteBufferWrap);
            }
            return jWrite;
        }
    }

    private static byte[] toByteArrayInternal(java.io.InputStream inputStream, java.util.Queue<byte[]> queue, int i) throws java.io.IOException {
        int iMin = java.lang.Math.min(8192, java.lang.Math.max(128, java.lang.Integer.highestOneBit(i) * 2));
        while (i < MAX_ARRAY_LEN) {
            int iMin2 = java.lang.Math.min(iMin, MAX_ARRAY_LEN - i);
            byte[] bArr = new byte[iMin2];
            queue.add(bArr);
            int i2 = 0;
            while (i2 < iMin2) {
                int i3 = inputStream.read(bArr, i2, iMin2 - i2);
                if (i3 == -1) {
                    return combineBuffers(queue, i);
                }
                i2 += i3;
                i += i3;
            }
            iMin = com.google.common.math.IntMath.saturatedMultiply(iMin, iMin < 4096 ? 4 : 2);
        }
        if (inputStream.read() == -1) {
            return combineBuffers(queue, MAX_ARRAY_LEN);
        }
        throw new java.lang.OutOfMemoryError("input is too large to fit in a byte array");
    }

    private static byte[] combineBuffers(java.util.Queue<byte[]> queue, int i) {
        if (queue.isEmpty()) {
            return new byte[0];
        }
        byte[] bArrRemove = queue.remove();
        if (bArrRemove.length == i) {
            return bArrRemove;
        }
        int length = i - bArrRemove.length;
        byte[] bArrCopyOf = java.util.Arrays.copyOf(bArrRemove, i);
        while (length > 0) {
            byte[] bArrRemove2 = queue.remove();
            int iMin = java.lang.Math.min(length, bArrRemove2.length);
            java.lang.System.arraycopy(bArrRemove2, 0, bArrCopyOf, i - length, iMin);
            length -= iMin;
        }
        return bArrCopyOf;
    }

    public static byte[] toByteArray(java.io.InputStream inputStream) throws java.io.IOException {
        com.google.common.base.Preconditions.checkNotNull(inputStream);
        return toByteArrayInternal(inputStream, new java.util.ArrayDeque(20), 0);
    }

    static byte[] toByteArray(java.io.InputStream inputStream, long j) throws java.io.IOException {
        com.google.common.base.Preconditions.checkArgument(j >= 0, "expectedSize (%s) must be non-negative", j);
        if (j > 2147483639) {
            throw new java.lang.OutOfMemoryError(new java.lang.StringBuilder(62).append(j).append(" bytes is too large to fit in a byte array").toString());
        }
        int i = (int) j;
        byte[] bArr = new byte[i];
        int i2 = i;
        while (i2 > 0) {
            int i3 = i - i2;
            int i4 = inputStream.read(bArr, i3, i2);
            if (i4 == -1) {
                return java.util.Arrays.copyOf(bArr, i3);
            }
            i2 -= i4;
        }
        int i5 = inputStream.read();
        if (i5 == -1) {
            return bArr;
        }
        java.util.ArrayDeque arrayDeque = new java.util.ArrayDeque(22);
        arrayDeque.add(bArr);
        arrayDeque.add(new byte[]{(byte) i5});
        return toByteArrayInternal(inputStream, arrayDeque, i + 1);
    }

    public static long exhaust(java.io.InputStream inputStream) throws java.io.IOException {
        byte[] bArrCreateBuffer = createBuffer();
        long j = 0;
        while (true) {
            long j2 = inputStream.read(bArrCreateBuffer);
            if (j2 == -1) {
                return j;
            }
            j += j2;
        }
    }

    public static com.google.common.io.ByteArrayDataInput newDataInput(byte[] bArr) {
        return newDataInput(new java.io.ByteArrayInputStream(bArr));
    }

    public static com.google.common.io.ByteArrayDataInput newDataInput(byte[] bArr, int i) {
        com.google.common.base.Preconditions.checkPositionIndex(i, bArr.length);
        return newDataInput(new java.io.ByteArrayInputStream(bArr, i, bArr.length - i));
    }

    public static com.google.common.io.ByteArrayDataInput newDataInput(java.io.ByteArrayInputStream byteArrayInputStream) {
        return new com.google.common.io.ByteStreams.ByteArrayDataInputStream((java.io.ByteArrayInputStream) com.google.common.base.Preconditions.checkNotNull(byteArrayInputStream));
    }

    private static class ByteArrayDataInputStream implements com.google.common.io.ByteArrayDataInput {
        final java.io.DataInput input;

        ByteArrayDataInputStream(java.io.ByteArrayInputStream byteArrayInputStream) {
            this.input = new java.io.DataInputStream(byteArrayInputStream);
        }

        @Override // com.google.common.io.ByteArrayDataInput, java.io.DataInput
        public void readFully(byte[] bArr) {
            try {
                this.input.readFully(bArr);
            } catch (java.io.IOException e) {
                throw new java.lang.IllegalStateException(e);
            }
        }

        @Override // com.google.common.io.ByteArrayDataInput, java.io.DataInput
        public void readFully(byte[] bArr, int i, int i2) {
            try {
                this.input.readFully(bArr, i, i2);
            } catch (java.io.IOException e) {
                throw new java.lang.IllegalStateException(e);
            }
        }

        @Override // com.google.common.io.ByteArrayDataInput, java.io.DataInput
        public int skipBytes(int i) {
            try {
                return this.input.skipBytes(i);
            } catch (java.io.IOException e) {
                throw new java.lang.IllegalStateException(e);
            }
        }

        @Override // com.google.common.io.ByteArrayDataInput, java.io.DataInput
        public boolean readBoolean() {
            try {
                return this.input.readBoolean();
            } catch (java.io.IOException e) {
                throw new java.lang.IllegalStateException(e);
            }
        }

        @Override // com.google.common.io.ByteArrayDataInput, java.io.DataInput
        public byte readByte() {
            try {
                return this.input.readByte();
            } catch (java.io.EOFException e) {
                throw new java.lang.IllegalStateException(e);
            } catch (java.io.IOException e2) {
                throw new java.lang.AssertionError(e2);
            }
        }

        @Override // com.google.common.io.ByteArrayDataInput, java.io.DataInput
        public int readUnsignedByte() {
            try {
                return this.input.readUnsignedByte();
            } catch (java.io.IOException e) {
                throw new java.lang.IllegalStateException(e);
            }
        }

        @Override // com.google.common.io.ByteArrayDataInput, java.io.DataInput
        public short readShort() {
            try {
                return this.input.readShort();
            } catch (java.io.IOException e) {
                throw new java.lang.IllegalStateException(e);
            }
        }

        @Override // com.google.common.io.ByteArrayDataInput, java.io.DataInput
        public int readUnsignedShort() {
            try {
                return this.input.readUnsignedShort();
            } catch (java.io.IOException e) {
                throw new java.lang.IllegalStateException(e);
            }
        }

        @Override // com.google.common.io.ByteArrayDataInput, java.io.DataInput
        public char readChar() {
            try {
                return this.input.readChar();
            } catch (java.io.IOException e) {
                throw new java.lang.IllegalStateException(e);
            }
        }

        @Override // com.google.common.io.ByteArrayDataInput, java.io.DataInput
        public int readInt() {
            try {
                return this.input.readInt();
            } catch (java.io.IOException e) {
                throw new java.lang.IllegalStateException(e);
            }
        }

        @Override // com.google.common.io.ByteArrayDataInput, java.io.DataInput
        public long readLong() {
            try {
                return this.input.readLong();
            } catch (java.io.IOException e) {
                throw new java.lang.IllegalStateException(e);
            }
        }

        @Override // com.google.common.io.ByteArrayDataInput, java.io.DataInput
        public float readFloat() {
            try {
                return this.input.readFloat();
            } catch (java.io.IOException e) {
                throw new java.lang.IllegalStateException(e);
            }
        }

        @Override // com.google.common.io.ByteArrayDataInput, java.io.DataInput
        public double readDouble() {
            try {
                return this.input.readDouble();
            } catch (java.io.IOException e) {
                throw new java.lang.IllegalStateException(e);
            }
        }

        @Override // com.google.common.io.ByteArrayDataInput, java.io.DataInput
        @javax.annotation.CheckForNull
        public java.lang.String readLine() {
            try {
                return this.input.readLine();
            } catch (java.io.IOException e) {
                throw new java.lang.IllegalStateException(e);
            }
        }

        @Override // com.google.common.io.ByteArrayDataInput, java.io.DataInput
        public java.lang.String readUTF() {
            try {
                return this.input.readUTF();
            } catch (java.io.IOException e) {
                throw new java.lang.IllegalStateException(e);
            }
        }
    }

    public static com.google.common.io.ByteArrayDataOutput newDataOutput() {
        return newDataOutput(new java.io.ByteArrayOutputStream());
    }

    public static com.google.common.io.ByteArrayDataOutput newDataOutput(int i) {
        if (i < 0) {
            throw new java.lang.IllegalArgumentException(java.lang.String.format("Invalid size: %s", java.lang.Integer.valueOf(i)));
        }
        return newDataOutput(new java.io.ByteArrayOutputStream(i));
    }

    public static com.google.common.io.ByteArrayDataOutput newDataOutput(java.io.ByteArrayOutputStream byteArrayOutputStream) {
        return new com.google.common.io.ByteStreams.ByteArrayDataOutputStream((java.io.ByteArrayOutputStream) com.google.common.base.Preconditions.checkNotNull(byteArrayOutputStream));
    }

    private static class ByteArrayDataOutputStream implements com.google.common.io.ByteArrayDataOutput {
        final java.io.ByteArrayOutputStream byteArrayOutputStream;
        final java.io.DataOutput output;

        ByteArrayDataOutputStream(java.io.ByteArrayOutputStream byteArrayOutputStream) {
            this.byteArrayOutputStream = byteArrayOutputStream;
            this.output = new java.io.DataOutputStream(byteArrayOutputStream);
        }

        @Override // com.google.common.io.ByteArrayDataOutput, java.io.DataOutput
        public void write(int i) {
            try {
                this.output.write(i);
            } catch (java.io.IOException e) {
                throw new java.lang.AssertionError(e);
            }
        }

        @Override // com.google.common.io.ByteArrayDataOutput, java.io.DataOutput
        public void write(byte[] bArr) {
            try {
                this.output.write(bArr);
            } catch (java.io.IOException e) {
                throw new java.lang.AssertionError(e);
            }
        }

        @Override // com.google.common.io.ByteArrayDataOutput, java.io.DataOutput
        public void write(byte[] bArr, int i, int i2) {
            try {
                this.output.write(bArr, i, i2);
            } catch (java.io.IOException e) {
                throw new java.lang.AssertionError(e);
            }
        }

        @Override // com.google.common.io.ByteArrayDataOutput, java.io.DataOutput
        public void writeBoolean(boolean z) {
            try {
                this.output.writeBoolean(z);
            } catch (java.io.IOException e) {
                throw new java.lang.AssertionError(e);
            }
        }

        @Override // com.google.common.io.ByteArrayDataOutput, java.io.DataOutput
        public void writeByte(int i) {
            try {
                this.output.writeByte(i);
            } catch (java.io.IOException e) {
                throw new java.lang.AssertionError(e);
            }
        }

        @Override // com.google.common.io.ByteArrayDataOutput, java.io.DataOutput
        public void writeBytes(java.lang.String str) {
            try {
                this.output.writeBytes(str);
            } catch (java.io.IOException e) {
                throw new java.lang.AssertionError(e);
            }
        }

        @Override // com.google.common.io.ByteArrayDataOutput, java.io.DataOutput
        public void writeChar(int i) {
            try {
                this.output.writeChar(i);
            } catch (java.io.IOException e) {
                throw new java.lang.AssertionError(e);
            }
        }

        @Override // com.google.common.io.ByteArrayDataOutput, java.io.DataOutput
        public void writeChars(java.lang.String str) {
            try {
                this.output.writeChars(str);
            } catch (java.io.IOException e) {
                throw new java.lang.AssertionError(e);
            }
        }

        @Override // com.google.common.io.ByteArrayDataOutput, java.io.DataOutput
        public void writeDouble(double d) {
            try {
                this.output.writeDouble(d);
            } catch (java.io.IOException e) {
                throw new java.lang.AssertionError(e);
            }
        }

        @Override // com.google.common.io.ByteArrayDataOutput, java.io.DataOutput
        public void writeFloat(float f) {
            try {
                this.output.writeFloat(f);
            } catch (java.io.IOException e) {
                throw new java.lang.AssertionError(e);
            }
        }

        @Override // com.google.common.io.ByteArrayDataOutput, java.io.DataOutput
        public void writeInt(int i) {
            try {
                this.output.writeInt(i);
            } catch (java.io.IOException e) {
                throw new java.lang.AssertionError(e);
            }
        }

        @Override // com.google.common.io.ByteArrayDataOutput, java.io.DataOutput
        public void writeLong(long j) {
            try {
                this.output.writeLong(j);
            } catch (java.io.IOException e) {
                throw new java.lang.AssertionError(e);
            }
        }

        @Override // com.google.common.io.ByteArrayDataOutput, java.io.DataOutput
        public void writeShort(int i) {
            try {
                this.output.writeShort(i);
            } catch (java.io.IOException e) {
                throw new java.lang.AssertionError(e);
            }
        }

        @Override // com.google.common.io.ByteArrayDataOutput, java.io.DataOutput
        public void writeUTF(java.lang.String str) {
            try {
                this.output.writeUTF(str);
            } catch (java.io.IOException e) {
                throw new java.lang.AssertionError(e);
            }
        }

        @Override // com.google.common.io.ByteArrayDataOutput
        public byte[] toByteArray() {
            return this.byteArrayOutputStream.toByteArray();
        }
    }

    public static java.io.InputStream limit(java.io.InputStream inputStream, long j) {
        return new com.google.common.io.ByteStreams.LimitedInputStream(inputStream, j);
    }

    private static final class LimitedInputStream extends java.io.FilterInputStream {
        private long left;
        private long mark;

        LimitedInputStream(java.io.InputStream inputStream, long j) {
            super(inputStream);
            this.mark = -1L;
            com.google.common.base.Preconditions.checkNotNull(inputStream);
            com.google.common.base.Preconditions.checkArgument(j >= 0, "limit must be non-negative");
            this.left = j;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int available() throws java.io.IOException {
            return (int) java.lang.Math.min(this.in.available(), this.left);
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public synchronized void mark(int i) {
            this.in.mark(i);
            this.mark = this.left;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() throws java.io.IOException {
            if (this.left == 0) {
                return -1;
            }
            int i = this.in.read();
            if (i != -1) {
                this.left--;
            }
            return i;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws java.io.IOException {
            long j = this.left;
            if (j == 0) {
                return -1;
            }
            int i3 = this.in.read(bArr, i, (int) java.lang.Math.min(i2, j));
            if (i3 != -1) {
                this.left -= (long) i3;
            }
            return i3;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public synchronized void reset() throws java.io.IOException {
            if (!this.in.markSupported()) {
                throw new java.io.IOException("Mark not supported");
            }
            if (this.mark == -1) {
                throw new java.io.IOException("Mark not set");
            }
            this.in.reset();
            this.left = this.mark;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public long skip(long j) throws java.io.IOException {
            long jSkip = this.in.skip(java.lang.Math.min(j, this.left));
            this.left -= jSkip;
            return jSkip;
        }
    }

    public static void readFully(java.io.InputStream inputStream, byte[] bArr) throws java.io.IOException {
        readFully(inputStream, bArr, 0, bArr.length);
    }

    public static void readFully(java.io.InputStream inputStream, byte[] bArr, int i, int i2) throws java.io.IOException {
        int i3 = read(inputStream, bArr, i, i2);
        if (i3 != i2) {
            throw new java.io.EOFException(new java.lang.StringBuilder(81).append("reached end of stream after reading ").append(i3).append(" bytes; ").append(i2).append(" bytes expected").toString());
        }
    }

    public static void skipFully(java.io.InputStream inputStream, long j) throws java.io.IOException {
        long jSkipUpTo = skipUpTo(inputStream, j);
        if (jSkipUpTo < j) {
            throw new java.io.EOFException(new java.lang.StringBuilder(100).append("reached end of stream after skipping ").append(jSkipUpTo).append(" bytes; ").append(j).append(" bytes expected").toString());
        }
    }

    static long skipUpTo(java.io.InputStream inputStream, long j) throws java.io.IOException {
        byte[] bArr = null;
        long j2 = 0;
        while (j2 < j) {
            long j3 = j - j2;
            long jSkipSafely = skipSafely(inputStream, j3);
            if (jSkipSafely == 0) {
                int iMin = (int) java.lang.Math.min(j3, android.support.v4.media.session.PlaybackStateCompat.ACTION_PLAY_FROM_URI);
                if (bArr == null) {
                    bArr = new byte[iMin];
                }
                jSkipSafely = inputStream.read(bArr, 0, iMin);
                if (jSkipSafely == -1) {
                    break;
                }
            }
            j2 += jSkipSafely;
        }
        return j2;
    }

    private static long skipSafely(java.io.InputStream inputStream, long j) throws java.io.IOException {
        int iAvailable = inputStream.available();
        if (iAvailable == 0) {
            return 0L;
        }
        return inputStream.skip(java.lang.Math.min(iAvailable, j));
    }

    @com.google.common.io.ParametricNullness
    public static <T> T readBytes(java.io.InputStream inputStream, com.google.common.io.ByteProcessor<T> byteProcessor) throws java.io.IOException {
        int i;
        com.google.common.base.Preconditions.checkNotNull(inputStream);
        com.google.common.base.Preconditions.checkNotNull(byteProcessor);
        byte[] bArrCreateBuffer = createBuffer();
        do {
            i = inputStream.read(bArrCreateBuffer);
            if (i == -1) {
                break;
            }
        } while (byteProcessor.processBytes(bArrCreateBuffer, 0, i));
        return byteProcessor.getResult();
    }

    public static int read(java.io.InputStream inputStream, byte[] bArr, int i, int i2) throws java.io.IOException {
        com.google.common.base.Preconditions.checkNotNull(inputStream);
        com.google.common.base.Preconditions.checkNotNull(bArr);
        if (i2 < 0) {
            throw new java.lang.IndexOutOfBoundsException(java.lang.String.format("len (%s) cannot be negative", java.lang.Integer.valueOf(i2)));
        }
        com.google.common.base.Preconditions.checkPositionIndexes(i, i + i2, bArr.length);
        int i3 = 0;
        while (i3 < i2) {
            int i4 = inputStream.read(bArr, i + i3, i2 - i3);
            if (i4 == -1) {
                break;
            }
            i3 += i4;
        }
        return i3;
    }
}
