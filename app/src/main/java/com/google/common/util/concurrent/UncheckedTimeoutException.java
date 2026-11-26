package com.google.common.util.concurrent;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.util.concurrent.ElementTypesAreNonnullByDefault
public class UncheckedTimeoutException extends java.lang.RuntimeException {
    private static final long serialVersionUID = 0;

    public UncheckedTimeoutException() {
    }

    public UncheckedTimeoutException(@javax.annotation.CheckForNull java.lang.String str) {
        super(str);
    }

    public UncheckedTimeoutException(@javax.annotation.CheckForNull java.lang.Throwable th) {
        super(th);
    }

    public UncheckedTimeoutException(@javax.annotation.CheckForNull java.lang.String str, @javax.annotation.CheckForNull java.lang.Throwable th) {
        super(str, th);
    }
}
