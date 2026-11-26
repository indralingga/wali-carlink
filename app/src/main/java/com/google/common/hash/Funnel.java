package com.google.common.hash;

/* JADX INFO: loaded from: classes2.dex */
@com.google.errorprone.annotations.DoNotMock("Implement with a lambda")
@com.google.common.hash.ElementTypesAreNonnullByDefault
public interface Funnel<T> extends java.io.Serializable {
    void funnel(@com.google.common.hash.ParametricNullness T t, com.google.common.hash.PrimitiveSink primitiveSink);
}
