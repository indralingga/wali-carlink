package com.google.common.io;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.io.ElementTypesAreNonnullByDefault
public final class FileBackedOutputStream extends java.io.OutputStream {

    @javax.annotation.CheckForNull
    private java.io.File file;
    private final int fileThreshold;

    @javax.annotation.CheckForNull
    private com.google.common.io.FileBackedOutputStream.MemoryOutput memory;
    private java.io.OutputStream out;

    @javax.annotation.CheckForNull
    private final java.io.File parentDirectory;
    private final boolean resetOnFinalize;
    private final com.google.common.io.ByteSource source;

    public com.google.common.io.ByteSource asByteSource() {
        return this.source;
    }

    private static class MemoryOutput extends java.io.ByteArrayOutputStream {
        private MemoryOutput() {
        }

        byte[] getBuffer() {
            return this.buf;
        }

        int getCount() {
            return this.count;
        }
    }

    @javax.annotation.CheckForNull
    synchronized java.io.File getFile() {
        return this.file;
    }

    public FileBackedOutputStream(int i) {
        this(i, false);
    }

    public FileBackedOutputStream(int i, boolean z) {
        this(i, z, null);
    }

    private FileBackedOutputStream(int i, boolean z, @javax.annotation.CheckForNull java.io.File file) {
        this.fileThreshold = i;
        this.resetOnFinalize = z;
        this.parentDirectory = file;
        com.google.common.io.FileBackedOutputStream.MemoryOutput memoryOutput = new com.google.common.io.FileBackedOutputStream.MemoryOutput();
        this.memory = memoryOutput;
        this.out = memoryOutput;
        if (z) {
            this.source = new com.google.common.io.ByteSource() { // from class: com.google.common.io.FileBackedOutputStream.1
                @Override // com.google.common.io.ByteSource
                public java.io.InputStream openStream() throws java.io.IOException {
                    return com.google.common.io.FileBackedOutputStream.this.openInputStream();
                }

                protected void finalize() {
                    try {
                        com.google.common.io.FileBackedOutputStream.this.reset();
                    } catch (java.lang.Throwable th) {
                        th.printStackTrace(java.lang.System.err);
                    }
                }
            };
        } else {
            this.source = new com.google.common.io.ByteSource() { // from class: com.google.common.io.FileBackedOutputStream.2
                @Override // com.google.common.io.ByteSource
                public java.io.InputStream openStream() throws java.io.IOException {
                    return com.google.common.io.FileBackedOutputStream.this.openInputStream();
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized java.io.InputStream openInputStream() throws java.io.IOException {
        if (this.file != null) {
            return new java.io.FileInputStream(this.file);
        }
        java.util.Objects.requireNonNull(this.memory);
        return new java.io.ByteArrayInputStream(this.memory.getBuffer(), 0, this.memory.getCount());
    }

    public synchronized void reset() throws java.io.IOException {
        try {
            close();
            com.google.common.io.FileBackedOutputStream.MemoryOutput memoryOutput = this.memory;
            if (memoryOutput == null) {
                this.memory = new com.google.common.io.FileBackedOutputStream.MemoryOutput();
            } else {
                memoryOutput.reset();
            }
            this.out = this.memory;
            java.io.File file = this.file;
            if (file != null) {
                this.file = null;
                if (!file.delete()) {
                    java.lang.String strValueOf = java.lang.String.valueOf(file);
                    throw new java.io.IOException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 18).append("Could not delete: ").append(strValueOf).toString());
                }
            }
        } catch (java.lang.Throwable th) {
            if (this.memory == null) {
                this.memory = new com.google.common.io.FileBackedOutputStream.MemoryOutput();
            } else {
                this.memory.reset();
            }
            this.out = this.memory;
            java.io.File file2 = this.file;
            if (file2 != null) {
                this.file = null;
                if (!file2.delete()) {
                    java.lang.String strValueOf2 = java.lang.String.valueOf(file2);
                    throw new java.io.IOException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf2).length() + 18).append("Could not delete: ").append(strValueOf2).toString());
                }
            }
            throw th;
        }
    }

    @Override // java.io.OutputStream
    public synchronized void write(int i) throws java.io.IOException {
        update(1);
        this.out.write(i);
    }

    @Override // java.io.OutputStream
    public synchronized void write(byte[] bArr) throws java.io.IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public synchronized void write(byte[] bArr, int i, int i2) throws java.io.IOException {
        update(i2);
        this.out.write(bArr, i, i2);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws java.io.IOException {
        this.out.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public synchronized void flush() throws java.io.IOException {
        this.out.flush();
    }

    private void update(int i) throws java.io.IOException {
        com.google.common.io.FileBackedOutputStream.MemoryOutput memoryOutput = this.memory;
        if (memoryOutput == null || memoryOutput.getCount() + i <= this.fileThreshold) {
            return;
        }
        java.io.File fileCreateTempFile = java.io.File.createTempFile("FileBackedOutputStream", null, this.parentDirectory);
        if (this.resetOnFinalize) {
            fileCreateTempFile.deleteOnExit();
        }
        try {
            java.io.FileOutputStream fileOutputStream = new java.io.FileOutputStream(fileCreateTempFile);
            fileOutputStream.write(this.memory.getBuffer(), 0, this.memory.getCount());
            fileOutputStream.flush();
            this.out = fileOutputStream;
            this.file = fileCreateTempFile;
            this.memory = null;
        } catch (java.io.IOException e) {
            fileCreateTempFile.delete();
            throw e;
        }
    }
}
