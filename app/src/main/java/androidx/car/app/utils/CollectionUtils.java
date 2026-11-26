package androidx.car.app.utils;

/* JADX INFO: loaded from: classes.dex */
public final class CollectionUtils {
    public static <T> java.util.List<T> emptyIfNull(java.util.List<T> list) {
        return list != null ? list : java.util.Collections.emptyList();
    }

    public static <K, V> java.util.Map<K, V> unmodifiableCopy(java.util.Map<K, V> map) {
        return map == null ? java.util.Collections.emptyMap() : java.util.Collections.unmodifiableMap(new java.util.HashMap(map));
    }

    public static <T> java.util.List<T> unmodifiableCopy(java.util.List<T> list) {
        return list == null ? java.util.Collections.emptyList() : java.util.Collections.unmodifiableList(new java.util.ArrayList(list));
    }

    private CollectionUtils() {
    }
}
