package com.google.common.util.concurrent;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.util.concurrent.ElementTypesAreNonnullByDefault
public class UncheckedExecutionException extends java.lang.RuntimeException {
    private static final long serialVersionUID = 0;

    protected UncheckedExecutionException() {
    }

    protected UncheckedExecutionException(@javax.annotation.CheckForNull java.lang.String str) {
        super(str);
    }

    public UncheckedExecutionException(@javax.annotation.CheckForNull java.lang.String str, @javax.annotation.CheckForNull java.lang.Throwable th) {
        super(str, th);
    }

    public UncheckedExecutionException(@javax.annotation.CheckForNull java.lang.Throwable th) {
        super(th);
    }
}
