package com.google.common.base;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.base.ElementTypesAreNonnullByDefault
public interface Predicate<T> {
    boolean apply(@com.google.common.base.ParametricNullness T t);

    boolean equals(@javax.annotation.CheckForNull java.lang.Object obj);
}
