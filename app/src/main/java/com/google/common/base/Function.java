package com.google.common.base;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.base.ElementTypesAreNonnullByDefault
public interface Function<F, T> {
    @com.google.common.base.ParametricNullness
    T apply(@com.google.common.base.ParametricNullness F f);

    boolean equals(@javax.annotation.CheckForNull java.lang.Object obj);
}
