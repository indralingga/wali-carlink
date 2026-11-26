package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.collect.ElementTypesAreNonnullByDefault
final class Platform {
    static void checkGwtRpcEnabled() {
    }

    static int reduceExponentIfGwt(int i) {
        return i;
    }

    static int reduceIterationsIfGwt(int i) {
        return i;
    }

    static <K, V> java.util.Map<K, V> newHashMapWithExpectedSize(int i) {
        return com.google.common.collect.CompactHashMap.createWithExpectedSize(i);
    }

    static <K, V> java.util.Map<K, V> newLinkedHashMapWithExpectedSize(int i) {
        return com.google.common.collect.CompactLinkedHashMap.createWithExpectedSize(i);
    }

    static <E> java.util.Set<E> newHashSetWithExpectedSize(int i) {
        return com.google.common.collect.CompactHashSet.createWithExpectedSize(i);
    }

    static <E> java.util.Set<E> newLinkedHashSetWithExpectedSize(int i) {
        return com.google.common.collect.CompactLinkedHashSet.createWithExpectedSize(i);
    }

    static <K, V> java.util.Map<K, V> preservesInsertionOrderOnPutsMap() {
        return com.google.common.collect.CompactHashMap.create();
    }

    static <E> java.util.Set<E> preservesInsertionOrderOnAddsSet() {
        return com.google.common.collect.CompactHashSet.create();
    }

    static <T> T[] newArray(T[] tArr, int i) {
        return (T[]) ((java.lang.Object[]) java.lang.reflect.Array.newInstance(tArr.getClass().getComponentType(), i));
    }

    static <T> T[] copy(java.lang.Object[] objArr, int i, int i2, T[] tArr) {
        return (T[]) java.util.Arrays.copyOfRange(objArr, i, i2, tArr.getClass());
    }

    static com.google.common.collect.MapMaker tryWeakKeys(com.google.common.collect.MapMaker mapMaker) {
        return mapMaker.weakKeys();
    }

    private Platform() {
    }
}
