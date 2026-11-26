package com.google.common.io;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.io.ElementTypesAreNonnullByDefault
public final class Files {
    private static final com.google.common.graph.SuccessorsFunction<java.io.File> FILE_TREE = new com.google.common.graph.SuccessorsFunction<java.io.File>() { // from class: com.google.common.io.Files.2
        @Override // com.google.common.graph.SuccessorsFunction, com.google.common.graph.Graph
        public java.lang.Iterable<java.io.File> successors(java.io.File file) {
            java.io.File[] fileArrListFiles;
            if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                return java.util.Collections.unmodifiableList(java.util.Arrays.asList(fileArrListFiles));
            }
            return com.google.common.collect.ImmutableList.of();
        }
    };
    private static final int TEMP_DIR_ATTEMPTS = 10000;

    private enum FilePredicate implements com.google.common.base.Predicate<java.io.File> {
        IS_DIRECTORY { // from class: com.google.common.io.Files.FilePredicate.1
            @Override // java.lang.Enum
            public java.lang.String toString() {
                return "Files.isDirectory()";
            }

            @Override // com.google.common.base.Predicate
            public boolean apply(java.io.File file) {
                return file.isDirectory();
            }
        },
        IS_FILE { // from class: com.google.common.io.Files.FilePredicate.2
            @Override // java.lang.Enum
            public java.lang.String toString() {
                return "Files.isFile()";
            }

            @Override // com.google.common.base.Predicate
            public boolean apply(java.io.File file) {
                return file.isFile();
            }
        }
    }

    private Files() {
    }

    public static java.io.BufferedReader newReader(java.io.File file, java.nio.charset.Charset charset) throws java.io.FileNotFoundException {
        com.google.common.base.Preconditions.checkNotNull(file);
        com.google.common.base.Preconditions.checkNotNull(charset);
        return new java.io.BufferedReader(new java.io.InputStreamReader(new java.io.FileInputStream(file), charset));
    }

    public static java.io.BufferedWriter newWriter(java.io.File file, java.nio.charset.Charset charset) throws java.io.FileNotFoundException {
        com.google.common.base.Preconditions.checkNotNull(file);
        com.google.common.base.Preconditions.checkNotNull(charset);
        return new java.io.BufferedWriter(new java.io.OutputStreamWriter(new java.io.FileOutputStream(file), charset));
    }

    public static com.google.common.io.ByteSource asByteSource(java.io.File file) {
        return new com.google.common.io.Files.FileByteSource(file);
    }

    private static final class FileByteSource extends com.google.common.io.ByteSource {
        private final java.io.File file;

        private FileByteSource(java.io.File file) {
            this.file = (java.io.File) com.google.common.base.Preconditions.checkNotNull(file);
        }

        @Override // com.google.common.io.ByteSource
        public java.io.FileInputStream openStream() throws java.io.IOException {
            return new java.io.FileInputStream(this.file);
        }

        @Override // com.google.common.io.ByteSource
        public com.google.common.base.Optional<java.lang.Long> sizeIfKnown() {
            if (this.file.isFile()) {
                return com.google.common.base.Optional.of(java.lang.Long.valueOf(this.file.length()));
            }
            return com.google.common.base.Optional.absent();
        }

        @Override // com.google.common.io.ByteSource
        public long size() throws java.io.IOException {
            if (!this.file.isFile()) {
                throw new java.io.FileNotFoundException(this.file.toString());
            }
            return this.file.length();
        }

        @Override // com.google.common.io.ByteSource
        public byte[] read() throws java.lang.Throwable {
            com.google.common.io.Closer closerCreate = com.google.common.io.Closer.create();
            try {
                java.io.FileInputStream fileInputStream = (java.io.FileInputStream) closerCreate.register(openStream());
                byte[] byteArray = com.google.common.io.ByteStreams.toByteArray(fileInputStream, fileInputStream.getChannel().size());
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

        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.file);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 20).append("Files.asByteSource(").append(strValueOf).append(")").toString();
        }
    }

    public static com.google.common.io.ByteSink asByteSink(java.io.File file, com.google.common.io.FileWriteMode... fileWriteModeArr) {
        return new com.google.common.io.Files.FileByteSink(file, fileWriteModeArr);
    }

    private static final class FileByteSink extends com.google.common.io.ByteSink {
        private final java.io.File file;
        private final com.google.common.collect.ImmutableSet<com.google.common.io.FileWriteMode> modes;

        private FileByteSink(java.io.File file, com.google.common.io.FileWriteMode... fileWriteModeArr) {
            this.file = (java.io.File) com.google.common.base.Preconditions.checkNotNull(file);
            this.modes = com.google.common.collect.ImmutableSet.copyOf(fileWriteModeArr);
        }

        @Override // com.google.common.io.ByteSink
        public java.io.FileOutputStream openStream() throws java.io.IOException {
            return new java.io.FileOutputStream(this.file, this.modes.contains(com.google.common.io.FileWriteMode.APPEND));
        }

        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.file);
            java.lang.String strValueOf2 = java.lang.String.valueOf(this.modes);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 20 + java.lang.String.valueOf(strValueOf2).length()).append("Files.asByteSink(").append(strValueOf).append(", ").append(strValueOf2).append(")").toString();
        }
    }

    public static com.google.common.io.CharSource asCharSource(java.io.File file, java.nio.charset.Charset charset) {
        return asByteSource(file).asCharSource(charset);
    }

    public static com.google.common.io.CharSink asCharSink(java.io.File file, java.nio.charset.Charset charset, com.google.common.io.FileWriteMode... fileWriteModeArr) {
        return asByteSink(file, fileWriteModeArr).asCharSink(charset);
    }

    public static byte[] toByteArray(java.io.File file) throws java.io.IOException {
        return asByteSource(file).read();
    }

    @java.lang.Deprecated
    public static java.lang.String toString(java.io.File file, java.nio.charset.Charset charset) throws java.io.IOException {
        return asCharSource(file, charset).read();
    }

    public static void write(byte[] bArr, java.io.File file) throws java.lang.Throwable {
        asByteSink(file, new com.google.common.io.FileWriteMode[0]).write(bArr);
    }

    @java.lang.Deprecated
    public static void write(java.lang.CharSequence charSequence, java.io.File file, java.nio.charset.Charset charset) throws java.lang.Throwable {
        asCharSink(file, charset, new com.google.common.io.FileWriteMode[0]).write(charSequence);
    }

    public static void copy(java.io.File file, java.io.OutputStream outputStream) throws java.lang.Throwable {
        asByteSource(file).copyTo(outputStream);
    }

    public static void copy(java.io.File file, java.io.File file2) throws java.lang.Throwable {
        com.google.common.base.Preconditions.checkArgument(!file.equals(file2), "Source %s and destination %s must be different", file, file2);
        asByteSource(file).copyTo(asByteSink(file2, new com.google.common.io.FileWriteMode[0]));
    }

    @java.lang.Deprecated
    public static void copy(java.io.File file, java.nio.charset.Charset charset, java.lang.Appendable appendable) throws java.lang.Throwable {
        asCharSource(file, charset).copyTo(appendable);
    }

    @java.lang.Deprecated
    public static void append(java.lang.CharSequence charSequence, java.io.File file, java.nio.charset.Charset charset) throws java.lang.Throwable {
        asCharSink(file, charset, com.google.common.io.FileWriteMode.APPEND).write(charSequence);
    }

    public static boolean equal(java.io.File file, java.io.File file2) throws java.io.IOException {
        com.google.common.base.Preconditions.checkNotNull(file);
        com.google.common.base.Preconditions.checkNotNull(file2);
        if (file == file2 || file.equals(file2)) {
            return true;
        }
        long length = file.length();
        long length2 = file2.length();
        if (length == 0 || length2 == 0 || length == length2) {
            return asByteSource(file).contentEquals(asByteSource(file2));
        }
        return false;
    }

    @java.lang.Deprecated
    public static java.io.File createTempDir() {
        java.io.File file = new java.io.File(java.lang.System.getProperty("java.io.tmpdir"));
        java.lang.String string = new java.lang.StringBuilder(21).append(java.lang.System.currentTimeMillis()).append("-").toString();
        for (int i = 0; i < TEMP_DIR_ATTEMPTS; i++) {
            java.io.File file2 = new java.io.File(file, new java.lang.StringBuilder(java.lang.String.valueOf(string).length() + 11).append(string).append(i).toString());
            if (file2.mkdir()) {
                return file2;
            }
        }
        throw new java.lang.IllegalStateException(new java.lang.StringBuilder(java.lang.String.valueOf(string).length() + 66 + java.lang.String.valueOf(string).length()).append("Failed to create directory within 10000 attempts (tried ").append(string).append("0 to ").append(string).append("9999)").toString());
    }

    public static void touch(java.io.File file) throws java.io.IOException {
        com.google.common.base.Preconditions.checkNotNull(file);
        if (file.createNewFile() || file.setLastModified(java.lang.System.currentTimeMillis())) {
            return;
        }
        java.lang.String strValueOf = java.lang.String.valueOf(file);
        throw new java.io.IOException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 38).append("Unable to update modification time of ").append(strValueOf).toString());
    }

    public static void createParentDirs(java.io.File file) throws java.io.IOException {
        com.google.common.base.Preconditions.checkNotNull(file);
        java.io.File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile == null) {
            return;
        }
        parentFile.mkdirs();
        if (parentFile.isDirectory()) {
            return;
        }
        java.lang.String strValueOf = java.lang.String.valueOf(file);
        throw new java.io.IOException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 39).append("Unable to create parent directories of ").append(strValueOf).toString());
    }

    public static void move(java.io.File file, java.io.File file2) throws java.lang.Throwable {
        com.google.common.base.Preconditions.checkNotNull(file);
        com.google.common.base.Preconditions.checkNotNull(file2);
        com.google.common.base.Preconditions.checkArgument(!file.equals(file2), "Source %s and destination %s must be different", file, file2);
        if (file.renameTo(file2)) {
            return;
        }
        copy(file, file2);
        if (file.delete()) {
            return;
        }
        if (!file2.delete()) {
            java.lang.String strValueOf = java.lang.String.valueOf(file2);
            throw new java.io.IOException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 17).append("Unable to delete ").append(strValueOf).toString());
        }
        java.lang.String strValueOf2 = java.lang.String.valueOf(file);
        throw new java.io.IOException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf2).length() + 17).append("Unable to delete ").append(strValueOf2).toString());
    }

    @javax.annotation.CheckForNull
    @java.lang.Deprecated
    public static java.lang.String readFirstLine(java.io.File file, java.nio.charset.Charset charset) throws java.io.IOException {
        return asCharSource(file, charset).readFirstLine();
    }

    public static java.util.List<java.lang.String> readLines(java.io.File file, java.nio.charset.Charset charset) throws java.io.IOException {
        return (java.util.List) asCharSource(file, charset).readLines(new com.google.common.io.LineProcessor<java.util.List<java.lang.String>>() { // from class: com.google.common.io.Files.1
            final java.util.List<java.lang.String> result = com.google.common.collect.Lists.newArrayList();

            @Override // com.google.common.io.LineProcessor
            public java.util.List<java.lang.String> getResult() {
                return this.result;
            }

            @Override // com.google.common.io.LineProcessor
            public boolean processLine(java.lang.String str) {
                this.result.add(str);
                return true;
            }
        });
    }

    @com.google.common.io.ParametricNullness
    @java.lang.Deprecated
    public static <T> T readLines(java.io.File file, java.nio.charset.Charset charset, com.google.common.io.LineProcessor<T> lineProcessor) throws java.io.IOException {
        return (T) asCharSource(file, charset).readLines(lineProcessor);
    }

    @com.google.common.io.ParametricNullness
    @java.lang.Deprecated
    public static <T> T readBytes(java.io.File file, com.google.common.io.ByteProcessor<T> byteProcessor) throws java.io.IOException {
        return (T) asByteSource(file).read(byteProcessor);
    }

    @java.lang.Deprecated
    public static com.google.common.hash.HashCode hash(java.io.File file, com.google.common.hash.HashFunction hashFunction) throws java.io.IOException {
        return asByteSource(file).hash(hashFunction);
    }

    public static java.nio.MappedByteBuffer map(java.io.File file) throws java.io.IOException {
        com.google.common.base.Preconditions.checkNotNull(file);
        return map(file, java.nio.channels.FileChannel.MapMode.READ_ONLY);
    }

    public static java.nio.MappedByteBuffer map(java.io.File file, java.nio.channels.FileChannel.MapMode mapMode) throws java.io.IOException {
        return mapInternal(file, mapMode, -1L);
    }

    public static java.nio.MappedByteBuffer map(java.io.File file, java.nio.channels.FileChannel.MapMode mapMode, long j) throws java.io.IOException {
        com.google.common.base.Preconditions.checkArgument(j >= 0, "size (%s) may not be negative", j);
        return mapInternal(file, mapMode, j);
    }

    private static java.nio.MappedByteBuffer mapInternal(java.io.File file, java.nio.channels.FileChannel.MapMode mapMode, long j) throws java.lang.Throwable {
        com.google.common.base.Preconditions.checkNotNull(file);
        com.google.common.base.Preconditions.checkNotNull(mapMode);
        com.google.common.io.Closer closerCreate = com.google.common.io.Closer.create();
        try {
            java.nio.channels.FileChannel fileChannel = (java.nio.channels.FileChannel) closerCreate.register(((java.io.RandomAccessFile) closerCreate.register(new java.io.RandomAccessFile(file, mapMode == java.nio.channels.FileChannel.MapMode.READ_ONLY ? "r" : "rw"))).getChannel());
            if (j == -1) {
                j = fileChannel.size();
            }
            java.nio.MappedByteBuffer map = fileChannel.map(mapMode, 0L, j);
            closerCreate.close();
            return map;
        } catch (java.lang.Throwable th) {
            try {
                throw closerCreate.rethrow(th);
            } catch (java.lang.Throwable th2) {
                closerCreate.close();
                throw th2;
            }
        }
    }

    public static java.lang.String simplifyPath(java.lang.String str) {
        com.google.common.base.Preconditions.checkNotNull(str);
        if (str.length() == 0) {
            return ".";
        }
        java.lang.Iterable<java.lang.String> iterableSplit = com.google.common.base.Splitter.on('/').omitEmptyStrings().split(str);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.String str2 : iterableSplit) {
            str2.hashCode();
            if (!str2.equals(".")) {
                if (str2.equals("..")) {
                    if (arrayList.size() > 0 && !((java.lang.String) arrayList.get(arrayList.size() - 1)).equals("..")) {
                        arrayList.remove(arrayList.size() - 1);
                    } else {
                        arrayList.add("..");
                    }
                } else {
                    arrayList.add(str2);
                }
            }
        }
        java.lang.String strJoin = com.google.common.base.Joiner.on('/').join(arrayList);
        if (str.charAt(0) == '/') {
            java.lang.String strValueOf = java.lang.String.valueOf(strJoin);
            strJoin = strValueOf.length() != 0 ? "/".concat(strValueOf) : new java.lang.String("/");
        }
        while (strJoin.startsWith("/../")) {
            strJoin = strJoin.substring(3);
        }
        if (strJoin.equals("/..")) {
            return "/";
        }
        return "".equals(strJoin) ? "." : strJoin;
    }

    public static java.lang.String getFileExtension(java.lang.String str) {
        com.google.common.base.Preconditions.checkNotNull(str);
        java.lang.String name = new java.io.File(str).getName();
        int iLastIndexOf = name.lastIndexOf(46);
        return iLastIndexOf == -1 ? "" : name.substring(iLastIndexOf + 1);
    }

    public static java.lang.String getNameWithoutExtension(java.lang.String str) {
        com.google.common.base.Preconditions.checkNotNull(str);
        java.lang.String name = new java.io.File(str).getName();
        int iLastIndexOf = name.lastIndexOf(46);
        return iLastIndexOf == -1 ? name : name.substring(0, iLastIndexOf);
    }

    public static com.google.common.graph.Traverser<java.io.File> fileTraverser() {
        return com.google.common.graph.Traverser.forTree(FILE_TREE);
    }

    public static com.google.common.base.Predicate<java.io.File> isDirectory() {
        return com.google.common.io.Files.FilePredicate.IS_DIRECTORY;
    }

    public static com.google.common.base.Predicate<java.io.File> isFile() {
        return com.google.common.io.Files.FilePredicate.IS_FILE;
    }
}
