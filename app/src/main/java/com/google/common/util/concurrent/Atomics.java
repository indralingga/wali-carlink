package com.google.common.util.concurrent;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.util.concurrent.ElementTypesAreNonnullByDefault
public final class Atomics {
    private Atomics() {
    }

    public static <V> java.util.concurrent.atomic.AtomicReference<V> newReference() {
        return new java.util.concurrent.atomic.AtomicReference<>();
    }

    public static <V> java.util.concurrent.atomic.AtomicReference<V> newReference(@com.google.common.util.concurrent.ParametricNullness V v) {
        return new java.util.concurrent.atomic.AtomicReference<>(v);
    }

    public static <E> java.util.concurrent.atomic.AtomicReferenceArray<E> newReferenceArray(int i) {
        return new java.util.concurrent.atomic.AtomicReferenceArray<>(i);
    }

    public static <E> java.util.concurrent.atomic.AtomicReferenceArray<E> newReferenceArray(E[] eArr) {
        return new java.util.concurrent.atomic.AtomicReferenceArray<>(eArr);
    }
}
