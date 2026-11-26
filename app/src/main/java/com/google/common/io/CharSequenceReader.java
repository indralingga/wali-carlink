package com.google.common.io;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.io.ElementTypesAreNonnullByDefault
final class CharSequenceReader extends java.io.Reader {
    private int mark;
    private int pos;

    @javax.annotation.CheckForNull
    private java.lang.CharSequence seq;

    @Override // java.io.Reader
    public boolean markSupported() {
        return true;
    }

    public CharSequenceReader(java.lang.CharSequence charSequence) {
        this.seq = (java.lang.CharSequence) com.google.common.base.Preconditions.checkNotNull(charSequence);
    }

    private void checkOpen() throws java.io.IOException {
        if (this.seq == null) {
            throw new java.io.IOException("reader closed");
        }
    }

    private boolean hasRemaining() {
        return remaining() > 0;
    }

    private int remaining() {
        java.util.Objects.requireNonNull(this.seq);
        return this.seq.length() - this.pos;
    }

    @Override // java.io.Reader, java.lang.Readable
    public synchronized int read(java.nio.CharBuffer charBuffer) throws java.io.IOException {
        com.google.common.base.Preconditions.checkNotNull(charBuffer);
        checkOpen();
        java.util.Objects.requireNonNull(this.seq);
        if (!hasRemaining()) {
            return -1;
        }
        int iMin = java.lang.Math.min(charBuffer.remaining(), remaining());
        for (int i = 0; i < iMin; i++) {
            java.lang.CharSequence charSequence = this.seq;
            int i2 = this.pos;
            this.pos = i2 + 1;
            charBuffer.put(charSequence.charAt(i2));
        }
        return iMin;
    }

    @Override // java.io.Reader
    public synchronized int read() throws java.io.IOException {
        int iCharAt;
        checkOpen();
        java.util.Objects.requireNonNull(this.seq);
        if (hasRemaining()) {
            java.lang.CharSequence charSequence = this.seq;
            int i = this.pos;
            this.pos = i + 1;
            iCharAt = charSequence.charAt(i);
        } else {
            iCharAt = -1;
        }
        return iCharAt;
    }

    @Override // java.io.Reader
    public synchronized int read(char[] cArr, int i, int i2) throws java.io.IOException {
        com.google.common.base.Preconditions.checkPositionIndexes(i, i + i2, cArr.length);
        checkOpen();
        java.util.Objects.requireNonNull(this.seq);
        if (!hasRemaining()) {
            return -1;
        }
        int iMin = java.lang.Math.min(i2, remaining());
        for (int i3 = 0; i3 < iMin; i3++) {
            java.lang.CharSequence charSequence = this.seq;
            int i4 = this.pos;
            this.pos = i4 + 1;
            cArr[i + i3] = charSequence.charAt(i4);
        }
        return iMin;
    }

    @Override // java.io.Reader
    public synchronized long skip(long j) throws java.io.IOException {
        int iMin;
        com.google.common.base.Preconditions.checkArgument(j >= 0, "n (%s) may not be negative", j);
        checkOpen();
        iMin = (int) java.lang.Math.min(remaining(), j);
        this.pos += iMin;
        return iMin;
    }

    @Override // java.io.Reader
    public synchronized boolean ready() throws java.io.IOException {
        checkOpen();
        return true;
    }

    @Override // java.io.Reader
    public synchronized void mark(int i) throws java.io.IOException {
        com.google.common.base.Preconditions.checkArgument(i >= 0, "readAheadLimit (%s) may not be negative", i);
        checkOpen();
        this.mark = this.pos;
    }

    @Override // java.io.Reader
    public synchronized void reset() throws java.io.IOException {
        checkOpen();
        this.pos = this.mark;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws java.io.IOException {
        this.seq = null;
    }
}
