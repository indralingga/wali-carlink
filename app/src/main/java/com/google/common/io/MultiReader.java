package com.google.common.io;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.io.ElementTypesAreNonnullByDefault
class MultiReader extends java.io.Reader {

    @javax.annotation.CheckForNull
    private java.io.Reader current;
    private final java.util.Iterator<? extends com.google.common.io.CharSource> it;

    MultiReader(java.util.Iterator<? extends com.google.common.io.CharSource> it) throws java.io.IOException {
        this.it = it;
        advance();
    }

    private void advance() throws java.io.IOException {
        close();
        if (this.it.hasNext()) {
            this.current = this.it.next().openStream();
        }
    }

    @Override // java.io.Reader
    public int read(char[] cArr, int i, int i2) throws java.io.IOException {
        com.google.common.base.Preconditions.checkNotNull(cArr);
        java.io.Reader reader = this.current;
        if (reader == null) {
            return -1;
        }
        int i3 = reader.read(cArr, i, i2);
        if (i3 != -1) {
            return i3;
        }
        advance();
        return read(cArr, i, i2);
    }

    @Override // java.io.Reader
    public long skip(long j) throws java.io.IOException {
        com.google.common.base.Preconditions.checkArgument(j >= 0, "n is negative");
        if (j > 0) {
            while (true) {
                java.io.Reader reader = this.current;
                if (reader == null) {
                    break;
                }
                long jSkip = reader.skip(j);
                if (jSkip > 0) {
                    return jSkip;
                }
                advance();
            }
        }
        return 0L;
    }

    @Override // java.io.Reader
    public boolean ready() throws java.io.IOException {
        java.io.Reader reader = this.current;
        return reader != null && reader.ready();
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        java.io.Reader reader = this.current;
        if (reader != null) {
            try {
                reader.close();
            } finally {
                this.current = null;
            }
        }
    }
}
