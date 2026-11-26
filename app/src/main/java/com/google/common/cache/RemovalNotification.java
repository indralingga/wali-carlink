package com.google.common.cache;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.cache.ElementTypesAreNonnullByDefault
public final class RemovalNotification<K, V> extends java.util.AbstractMap.SimpleImmutableEntry<K, V> {
    private static final long serialVersionUID = 0;
    private final com.google.common.cache.RemovalCause cause;

    public com.google.common.cache.RemovalCause getCause() {
        return this.cause;
    }

    public static <K, V> com.google.common.cache.RemovalNotification<K, V> create(@javax.annotation.CheckForNull K k, @javax.annotation.CheckForNull V v, com.google.common.cache.RemovalCause removalCause) {
        return new com.google.common.cache.RemovalNotification<>(k, v, removalCause);
    }

    private RemovalNotification(@javax.annotation.CheckForNull K k, @javax.annotation.CheckForNull V v, com.google.common.cache.RemovalCause removalCause) {
        super(k, v);
        this.cause = (com.google.common.cache.RemovalCause) com.google.common.base.Preconditions.checkNotNull(removalCause);
    }

    public boolean wasEvicted() {
        return this.cause.wasEvicted();
    }
}
