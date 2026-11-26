package com.google.common.util.concurrent;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.util.concurrent.ElementTypesAreNonnullByDefault
public class ExecutionError extends java.lang.Error {
    private static final long serialVersionUID = 0;

    protected ExecutionError() {
    }

    protected ExecutionError(@javax.annotation.CheckForNull java.lang.String str) {
        super(str);
    }

    public ExecutionError(@javax.annotation.CheckForNull java.lang.String str, @javax.annotation.CheckForNull java.lang.Error error) {
        super(str, error);
    }

    public ExecutionError(@javax.annotation.CheckForNull java.lang.Error error) {
        super(error);
    }
}
