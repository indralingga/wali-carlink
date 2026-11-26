package com.google.common.base;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.base.ElementTypesAreNonnullByDefault
final class Java8Compatibility {
    static void clear(java.nio.Buffer buffer) {
        buffer.clear();
    }

    static void flip(java.nio.Buffer buffer) {
        buffer.flip();
    }

    static void limit(java.nio.Buffer buffer, int i) {
        buffer.limit(i);
    }

    static void position(java.nio.Buffer buffer, int i) {
        buffer.position(i);
    }

    private Java8Compatibility() {
    }
}
