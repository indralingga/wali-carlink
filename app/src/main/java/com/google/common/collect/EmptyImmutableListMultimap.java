package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.collect.ElementTypesAreNonnullByDefault
class EmptyImmutableListMultimap extends com.google.common.collect.ImmutableListMultimap<java.lang.Object, java.lang.Object> {
    static final com.google.common.collect.EmptyImmutableListMultimap INSTANCE = new com.google.common.collect.EmptyImmutableListMultimap();
    private static final long serialVersionUID = 0;

    private java.lang.Object readResolve() {
        return INSTANCE;
    }

    private EmptyImmutableListMultimap() {
        super(com.google.common.collect.ImmutableMap.of(), 0);
    }
}
