package com.google.common.reflect;

/* JADX INFO: loaded from: classes2.dex */
@com.google.errorprone.annotations.DoNotMock("Use ImmutableTypeToInstanceMap or MutableTypeToInstanceMap")
@com.google.common.reflect.ElementTypesAreNonnullByDefault
public interface TypeToInstanceMap<B> extends java.util.Map<com.google.common.reflect.TypeToken<? extends B>, B> {
    @javax.annotation.CheckForNull
    <T extends B> T getInstance(com.google.common.reflect.TypeToken<T> typeToken);

    @javax.annotation.CheckForNull
    <T extends B> T getInstance(java.lang.Class<T> cls);

    @javax.annotation.CheckForNull
    <T extends B> T putInstance(com.google.common.reflect.TypeToken<T> typeToken, T t);

    @javax.annotation.CheckForNull
    <T extends B> T putInstance(java.lang.Class<T> cls, T t);
}
