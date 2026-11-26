package com.google.common.base;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.base.ElementTypesAreNonnullByDefault
public class VerifyException extends java.lang.RuntimeException {
    public VerifyException() {
    }

    public VerifyException(@javax.annotation.CheckForNull java.lang.String str) {
        super(str);
    }

    public VerifyException(@javax.annotation.CheckForNull java.lang.Throwable th) {
        super(th);
    }

    public VerifyException(@javax.annotation.CheckForNull java.lang.String str, @javax.annotation.CheckForNull java.lang.Throwable th) {
        super(str, th);
    }
}
