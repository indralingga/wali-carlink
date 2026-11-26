package com.google.common.reflect;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.reflect.ElementTypesAreNonnullByDefault
abstract class TypeVisitor {
    private final java.util.Set<java.lang.reflect.Type> visited = com.google.common.collect.Sets.newHashSet();

    void visitClass(java.lang.Class<?> cls) {
    }

    void visitGenericArrayType(java.lang.reflect.GenericArrayType genericArrayType) {
    }

    void visitParameterizedType(java.lang.reflect.ParameterizedType parameterizedType) {
    }

    void visitTypeVariable(java.lang.reflect.TypeVariable<?> typeVariable) {
    }

    void visitWildcardType(java.lang.reflect.WildcardType wildcardType) {
    }

    TypeVisitor() {
    }

    public final void visit(java.lang.reflect.Type... typeArr) {
        for (java.lang.reflect.Type type : typeArr) {
            if (type != null && this.visited.add(type)) {
                try {
                    if (type instanceof java.lang.reflect.TypeVariable) {
                        visitTypeVariable((java.lang.reflect.TypeVariable) type);
                    } else if (type instanceof java.lang.reflect.WildcardType) {
                        visitWildcardType((java.lang.reflect.WildcardType) type);
                    } else if (type instanceof java.lang.reflect.ParameterizedType) {
                        visitParameterizedType((java.lang.reflect.ParameterizedType) type);
                    } else if (type instanceof java.lang.Class) {
                        visitClass((java.lang.Class) type);
                    } else if (type instanceof java.lang.reflect.GenericArrayType) {
                        visitGenericArrayType((java.lang.reflect.GenericArrayType) type);
                    } else {
                        java.lang.String strValueOf = java.lang.String.valueOf(type);
                        throw new java.lang.AssertionError(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 14).append("Unknown type: ").append(strValueOf).toString());
                    }
                } catch (java.lang.Throwable th) {
                    this.visited.remove(type);
                    throw th;
                }
            }
        }
    }
}
