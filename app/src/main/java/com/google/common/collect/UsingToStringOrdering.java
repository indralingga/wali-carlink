package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.collect.ElementTypesAreNonnullByDefault
final class UsingToStringOrdering extends com.google.common.collect.Ordering<java.lang.Object> implements java.io.Serializable {
    static final com.google.common.collect.UsingToStringOrdering INSTANCE = new com.google.common.collect.UsingToStringOrdering();
    private static final long serialVersionUID = 0;

    private java.lang.Object readResolve() {
        return INSTANCE;
    }

    public java.lang.String toString() {
        return "Ordering.usingToString()";
    }

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    public int compare(java.lang.Object obj, java.lang.Object obj2) {
        return obj.toString().compareTo(obj2.toString());
    }

    private UsingToStringOrdering() {
    }
}
