package com.google.common.util.concurrent;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.util.concurrent.ElementTypesAreNonnullByDefault
public interface FutureCallback<V> {
    void onFailure(java.lang.Throwable th);

    void onSuccess(@com.google.common.util.concurrent.ParametricNullness V v);
}
