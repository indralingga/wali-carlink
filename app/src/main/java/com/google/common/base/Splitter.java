package com.google.common.base;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.base.ElementTypesAreNonnullByDefault
public final class Splitter {
    private final int limit;
    private final boolean omitEmptyStrings;
    private final com.google.common.base.Splitter.Strategy strategy;
    private final com.google.common.base.CharMatcher trimmer;

    private interface Strategy {
        java.util.Iterator<java.lang.String> iterator(com.google.common.base.Splitter splitter, java.lang.CharSequence charSequence);
    }

    private Splitter(com.google.common.base.Splitter.Strategy strategy) {
        this(strategy, false, com.google.common.base.CharMatcher.none(), Integer.MAX_VALUE);
    }

    private Splitter(com.google.common.base.Splitter.Strategy strategy, boolean z, com.google.common.base.CharMatcher charMatcher, int i) {
        this.strategy = strategy;
        this.omitEmptyStrings = z;
        this.trimmer = charMatcher;
        this.limit = i;
    }

    public static com.google.common.base.Splitter on(char c) {
        return on(com.google.common.base.CharMatcher.is(c));
    }

    public static com.google.common.base.Splitter on(final com.google.common.base.CharMatcher charMatcher) {
        com.google.common.base.Preconditions.checkNotNull(charMatcher);
        return new com.google.common.base.Splitter(new com.google.common.base.Splitter.Strategy() { // from class: com.google.common.base.Splitter.1
            @Override // com.google.common.base.Splitter.Strategy
            public com.google.common.base.Splitter.SplittingIterator iterator(com.google.common.base.Splitter splitter, java.lang.CharSequence charSequence) {
                return new com.google.common.base.Splitter.SplittingIterator(splitter, charSequence) { // from class: com.google.common.base.Splitter.1.1
                    @Override // com.google.common.base.Splitter.SplittingIterator
                    int separatorEnd(int i) {
                        return i + 1;
                    }

                    @Override // com.google.common.base.Splitter.SplittingIterator
                    int separatorStart(int i) {
                        return charMatcher.indexIn(this.toSplit, i);
                    }
                };
            }
        });
    }

    public static com.google.common.base.Splitter on(final java.lang.String str) {
        com.google.common.base.Preconditions.checkArgument(str.length() != 0, "The separator may not be the empty string.");
        if (str.length() == 1) {
            return on(str.charAt(0));
        }
        return new com.google.common.base.Splitter(new com.google.common.base.Splitter.Strategy() { // from class: com.google.common.base.Splitter.2
            @Override // com.google.common.base.Splitter.Strategy
            public com.google.common.base.Splitter.SplittingIterator iterator(com.google.common.base.Splitter splitter, java.lang.CharSequence charSequence) {
                return new com.google.common.base.Splitter.SplittingIterator(splitter, charSequence) { // from class: com.google.common.base.Splitter.2.1
                    @Override // com.google.common.base.Splitter.SplittingIterator
                    public int separatorStart(int i) {
                        int length = str.length();
                        int length2 = this.toSplit.length() - length;
                        while (i <= length2) {
                            for (int i2 = 0; i2 < length; i2++) {
                                if (this.toSplit.charAt(i2 + i) != str.charAt(i2)) {
                                    i++;
                                }
                            }
                            return i;
                        }
                        return -1;
                    }

                    @Override // com.google.common.base.Splitter.SplittingIterator
                    public int separatorEnd(int i) {
                        return i + str.length();
                    }
                };
            }
        });
    }

    public static com.google.common.base.Splitter on(java.util.regex.Pattern pattern) {
        return on(new com.google.common.base.JdkPattern(pattern));
    }

    private static com.google.common.base.Splitter on(final com.google.common.base.CommonPattern commonPattern) {
        com.google.common.base.Preconditions.checkArgument(!commonPattern.matcher("").matches(), "The pattern may not match the empty string: %s", commonPattern);
        return new com.google.common.base.Splitter(new com.google.common.base.Splitter.Strategy() { // from class: com.google.common.base.Splitter.3
            @Override // com.google.common.base.Splitter.Strategy
            public com.google.common.base.Splitter.SplittingIterator iterator(com.google.common.base.Splitter splitter, java.lang.CharSequence charSequence) {
                final com.google.common.base.CommonMatcher commonMatcherMatcher = commonPattern.matcher(charSequence);
                return new com.google.common.base.Splitter.SplittingIterator(this, splitter, charSequence) { // from class: com.google.common.base.Splitter.3.1
                    @Override // com.google.common.base.Splitter.SplittingIterator
                    public int separatorStart(int i) {
                        if (commonMatcherMatcher.find(i)) {
                            return commonMatcherMatcher.start();
                        }
                        return -1;
                    }

                    @Override // com.google.common.base.Splitter.SplittingIterator
                    public int separatorEnd(int i) {
                        return commonMatcherMatcher.end();
                    }
                };
            }
        });
    }

    public static com.google.common.base.Splitter onPattern(java.lang.String str) {
        return on(com.google.common.base.Platform.compilePattern(str));
    }

    public static com.google.common.base.Splitter fixedLength(final int i) {
        com.google.common.base.Preconditions.checkArgument(i > 0, "The length may not be less than 1");
        return new com.google.common.base.Splitter(new com.google.common.base.Splitter.Strategy() { // from class: com.google.common.base.Splitter.4
            @Override // com.google.common.base.Splitter.Strategy
            public com.google.common.base.Splitter.SplittingIterator iterator(com.google.common.base.Splitter splitter, java.lang.CharSequence charSequence) {
                return new com.google.common.base.Splitter.SplittingIterator(splitter, charSequence) { // from class: com.google.common.base.Splitter.4.1
                    @Override // com.google.common.base.Splitter.SplittingIterator
                    public int separatorEnd(int i2) {
                        return i2;
                    }

                    @Override // com.google.common.base.Splitter.SplittingIterator
                    public int separatorStart(int i2) {
                        int i3 = i2 + i;
                        if (i3 < this.toSplit.length()) {
                            return i3;
                        }
                        return -1;
                    }
                };
            }
        });
    }

    public com.google.common.base.Splitter omitEmptyStrings() {
        return new com.google.common.base.Splitter(this.strategy, true, this.trimmer, this.limit);
    }

    public com.google.common.base.Splitter limit(int i) {
        com.google.common.base.Preconditions.checkArgument(i > 0, "must be greater than zero: %s", i);
        return new com.google.common.base.Splitter(this.strategy, this.omitEmptyStrings, this.trimmer, i);
    }

    public com.google.common.base.Splitter trimResults() {
        return trimResults(com.google.common.base.CharMatcher.whitespace());
    }

    public com.google.common.base.Splitter trimResults(com.google.common.base.CharMatcher charMatcher) {
        com.google.common.base.Preconditions.checkNotNull(charMatcher);
        return new com.google.common.base.Splitter(this.strategy, this.omitEmptyStrings, charMatcher, this.limit);
    }

    public java.lang.Iterable<java.lang.String> split(final java.lang.CharSequence charSequence) {
        com.google.common.base.Preconditions.checkNotNull(charSequence);
        return new java.lang.Iterable<java.lang.String>() { // from class: com.google.common.base.Splitter.5
            @Override // java.lang.Iterable
            public java.util.Iterator<java.lang.String> iterator() {
                return com.google.common.base.Splitter.this.splittingIterator(charSequence);
            }

            public java.lang.String toString() {
                return com.google.common.base.Joiner.on(", ").appendTo(new java.lang.StringBuilder().append('['), (java.lang.Iterable<? extends java.lang.Object>) this).append(']').toString();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public java.util.Iterator<java.lang.String> splittingIterator(java.lang.CharSequence charSequence) {
        return this.strategy.iterator(this, charSequence);
    }

    public java.util.List<java.lang.String> splitToList(java.lang.CharSequence charSequence) {
        com.google.common.base.Preconditions.checkNotNull(charSequence);
        java.util.Iterator<java.lang.String> itSplittingIterator = splittingIterator(charSequence);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        while (itSplittingIterator.hasNext()) {
            arrayList.add(itSplittingIterator.next());
        }
        return java.util.Collections.unmodifiableList(arrayList);
    }

    public com.google.common.base.Splitter.MapSplitter withKeyValueSeparator(java.lang.String str) {
        return withKeyValueSeparator(on(str));
    }

    public com.google.common.base.Splitter.MapSplitter withKeyValueSeparator(char c) {
        return withKeyValueSeparator(on(c));
    }

    public com.google.common.base.Splitter.MapSplitter withKeyValueSeparator(com.google.common.base.Splitter splitter) {
        return new com.google.common.base.Splitter.MapSplitter(splitter);
    }

    public static final class MapSplitter {
        private static final java.lang.String INVALID_ENTRY_MESSAGE = "Chunk [%s] is not a valid entry";
        private final com.google.common.base.Splitter entrySplitter;
        private final com.google.common.base.Splitter outerSplitter;

        private MapSplitter(com.google.common.base.Splitter splitter, com.google.common.base.Splitter splitter2) {
            this.outerSplitter = splitter;
            this.entrySplitter = (com.google.common.base.Splitter) com.google.common.base.Preconditions.checkNotNull(splitter2);
        }

        public java.util.Map<java.lang.String, java.lang.String> split(java.lang.CharSequence charSequence) {
            java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
            for (java.lang.String str : this.outerSplitter.split(charSequence)) {
                java.util.Iterator itSplittingIterator = this.entrySplitter.splittingIterator(str);
                com.google.common.base.Preconditions.checkArgument(itSplittingIterator.hasNext(), INVALID_ENTRY_MESSAGE, str);
                java.lang.String str2 = (java.lang.String) itSplittingIterator.next();
                com.google.common.base.Preconditions.checkArgument(!linkedHashMap.containsKey(str2), "Duplicate key [%s] found.", str2);
                com.google.common.base.Preconditions.checkArgument(itSplittingIterator.hasNext(), INVALID_ENTRY_MESSAGE, str);
                linkedHashMap.put(str2, (java.lang.String) itSplittingIterator.next());
                com.google.common.base.Preconditions.checkArgument(!itSplittingIterator.hasNext(), INVALID_ENTRY_MESSAGE, str);
            }
            return java.util.Collections.unmodifiableMap(linkedHashMap);
        }
    }

    private static abstract class SplittingIterator extends com.google.common.base.AbstractIterator<java.lang.String> {
        int limit;
        int offset = 0;
        final boolean omitEmptyStrings;
        final java.lang.CharSequence toSplit;
        final com.google.common.base.CharMatcher trimmer;

        abstract int separatorEnd(int i);

        abstract int separatorStart(int i);

        protected SplittingIterator(com.google.common.base.Splitter splitter, java.lang.CharSequence charSequence) {
            this.trimmer = splitter.trimmer;
            this.omitEmptyStrings = splitter.omitEmptyStrings;
            this.limit = splitter.limit;
            this.toSplit = charSequence;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.base.AbstractIterator
        @javax.annotation.CheckForNull
        public java.lang.String computeNext() {
            int i = this.offset;
            while (true) {
                int i2 = this.offset;
                if (i2 != -1) {
                    int iSeparatorStart = separatorStart(i2);
                    if (iSeparatorStart == -1) {
                        iSeparatorStart = this.toSplit.length();
                        this.offset = -1;
                    } else {
                        this.offset = separatorEnd(iSeparatorStart);
                    }
                    int i3 = this.offset;
                    if (i3 == i) {
                        int i4 = i3 + 1;
                        this.offset = i4;
                        if (i4 > this.toSplit.length()) {
                            this.offset = -1;
                        }
                    } else {
                        while (i < iSeparatorStart && this.trimmer.matches(this.toSplit.charAt(i))) {
                            i++;
                        }
                        while (iSeparatorStart > i && this.trimmer.matches(this.toSplit.charAt(iSeparatorStart - 1))) {
                            iSeparatorStart--;
                        }
                        if (!this.omitEmptyStrings || i != iSeparatorStart) {
                            int i5 = this.limit;
                            if (i5 == 1) {
                                iSeparatorStart = this.toSplit.length();
                                this.offset = -1;
                                while (iSeparatorStart > i && this.trimmer.matches(this.toSplit.charAt(iSeparatorStart - 1))) {
                                    iSeparatorStart--;
                                }
                            } else {
                                this.limit = i5 - 1;
                            }
                            return this.toSplit.subSequence(i, iSeparatorStart).toString();
                        }
                        i = this.offset;
                    }
                } else {
                    return endOfData();
                }
            }
        }
    }
}
