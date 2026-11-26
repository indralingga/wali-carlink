package com.google.common.reflect;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.reflect.ElementTypesAreNonnullByDefault
public final class Parameter implements java.lang.reflect.AnnotatedElement {
    private final com.google.common.collect.ImmutableList<java.lang.annotation.Annotation> annotations;
    private final com.google.common.reflect.Invokable<?, ?> declaration;
    private final int position;
    private final com.google.common.reflect.TypeToken<?> type;

    public com.google.common.reflect.Invokable<?, ?> getDeclaringInvokable() {
        return this.declaration;
    }

    public com.google.common.reflect.TypeToken<?> getType() {
        return this.type;
    }

    public int hashCode() {
        return this.position;
    }

    Parameter(com.google.common.reflect.Invokable<?, ?> invokable, int i, com.google.common.reflect.TypeToken<?> typeToken, java.lang.annotation.Annotation[] annotationArr) {
        this.declaration = invokable;
        this.position = i;
        this.type = typeToken;
        this.annotations = com.google.common.collect.ImmutableList.copyOf(annotationArr);
    }

    @Override // java.lang.reflect.AnnotatedElement
    public boolean isAnnotationPresent(java.lang.Class<? extends java.lang.annotation.Annotation> cls) {
        return getAnnotation(cls) != null;
    }

    @Override // java.lang.reflect.AnnotatedElement
    @javax.annotation.CheckForNull
    public <A extends java.lang.annotation.Annotation> A getAnnotation(java.lang.Class<A> cls) {
        com.google.common.base.Preconditions.checkNotNull(cls);
        com.google.common.collect.UnmodifiableIterator<java.lang.annotation.Annotation> it = this.annotations.iterator();
        while (it.hasNext()) {
            java.lang.annotation.Annotation next = it.next();
            if (cls.isInstance(next)) {
                return cls.cast(next);
            }
        }
        return null;
    }

    @Override // java.lang.reflect.AnnotatedElement
    public java.lang.annotation.Annotation[] getAnnotations() {
        return getDeclaredAnnotations();
    }

    @Override // java.lang.reflect.AnnotatedElement
    public <A extends java.lang.annotation.Annotation> A[] getAnnotationsByType(java.lang.Class<A> cls) {
        return (A[]) getDeclaredAnnotationsByType(cls);
    }

    @Override // java.lang.reflect.AnnotatedElement
    public java.lang.annotation.Annotation[] getDeclaredAnnotations() {
        return (java.lang.annotation.Annotation[]) this.annotations.toArray(new java.lang.annotation.Annotation[0]);
    }

    @Override // java.lang.reflect.AnnotatedElement
    @javax.annotation.CheckForNull
    public <A extends java.lang.annotation.Annotation> A getDeclaredAnnotation(java.lang.Class<A> cls) {
        com.google.common.base.Preconditions.checkNotNull(cls);
        return (A) com.google.common.collect.FluentIterable.from(this.annotations).filter(cls).first().orNull();
    }

    @Override // java.lang.reflect.AnnotatedElement
    public <A extends java.lang.annotation.Annotation> A[] getDeclaredAnnotationsByType(java.lang.Class<A> cls) {
        return (A[]) ((java.lang.annotation.Annotation[]) com.google.common.collect.FluentIterable.from(this.annotations).filter(cls).toArray(cls));
    }

    public boolean equals(@javax.annotation.CheckForNull java.lang.Object obj) {
        if (!(obj instanceof com.google.common.reflect.Parameter)) {
            return false;
        }
        com.google.common.reflect.Parameter parameter = (com.google.common.reflect.Parameter) obj;
        return this.position == parameter.position && this.declaration.equals(parameter.declaration);
    }

    public java.lang.String toString() {
        java.lang.String strValueOf = java.lang.String.valueOf(this.type);
        return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 15).append(strValueOf).append(" arg").append(this.position).toString();
    }
}
