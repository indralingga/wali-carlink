package com.google.common.util.concurrent;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.util.concurrent.ElementTypesAreNonnullByDefault
final class Platform {
    static boolean isInstanceOfThrowableClass(@javax.annotation.CheckForNull java.lang.Throwable th, java.lang.Class<? extends java.lang.Throwable> cls) {
        return cls.isInstance(th);
    }

    private Platform() {
    }
}
