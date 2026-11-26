package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.collect.ElementTypesAreNonnullByDefault
public final class EnumBiMap<K extends java.lang.Enum<K>, V extends java.lang.Enum<V>> extends com.google.common.collect.AbstractBiMap<K, V> {
    private static final long serialVersionUID = 0;
    private transient java.lang.Class<K> keyType;
    private transient java.lang.Class<V> valueType;

    public java.lang.Class<K> keyType() {
        return this.keyType;
    }

    public java.lang.Class<V> valueType() {
        return this.valueType;
    }

    @Override // com.google.common.collect.AbstractBiMap, com.google.common.collect.ForwardingMap, java.util.Map
    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    @Override // com.google.common.collect.AbstractBiMap, com.google.common.collect.ForwardingMap, java.util.Map
    public /* bridge */ /* synthetic */ boolean containsValue(@javax.annotation.CheckForNull java.lang.Object obj) {
        return super.containsValue(obj);
    }

    @Override // com.google.common.collect.AbstractBiMap, com.google.common.collect.ForwardingMap, java.util.Map
    public /* bridge */ /* synthetic */ java.util.Set entrySet() {
        return super.entrySet();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.AbstractBiMap, com.google.common.collect.BiMap
    @javax.annotation.CheckForNull
    public /* bridge */ /* synthetic */ java.lang.Object forcePut(@com.google.common.collect.ParametricNullness java.lang.Object obj, @com.google.common.collect.ParametricNullness java.lang.Object obj2) {
        return super.forcePut(obj, obj2);
    }

    @Override // com.google.common.collect.AbstractBiMap, com.google.common.collect.BiMap
    public /* bridge */ /* synthetic */ com.google.common.collect.BiMap inverse() {
        return super.inverse();
    }

    @Override // com.google.common.collect.AbstractBiMap, com.google.common.collect.ForwardingMap, java.util.Map
    public /* bridge */ /* synthetic */ java.util.Set keySet() {
        return super.keySet();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.AbstractBiMap, com.google.common.collect.ForwardingMap, java.util.Map, com.google.common.collect.BiMap
    @javax.annotation.CheckForNull
    public /* bridge */ /* synthetic */ java.lang.Object put(@com.google.common.collect.ParametricNullness java.lang.Object obj, @com.google.common.collect.ParametricNullness java.lang.Object obj2) {
        return super.put(obj, obj2);
    }

    @Override // com.google.common.collect.AbstractBiMap, com.google.common.collect.ForwardingMap, java.util.Map, com.google.common.collect.BiMap
    public /* bridge */ /* synthetic */ void putAll(java.util.Map map) {
        super.putAll(map);
    }

    @Override // com.google.common.collect.AbstractBiMap, com.google.common.collect.ForwardingMap, java.util.Map
    @javax.annotation.CheckForNull
    public /* bridge */ /* synthetic */ java.lang.Object remove(@javax.annotation.CheckForNull java.lang.Object obj) {
        return super.remove(obj);
    }

    @Override // com.google.common.collect.AbstractBiMap, com.google.common.collect.ForwardingMap, java.util.Map, com.google.common.collect.BiMap
    public /* bridge */ /* synthetic */ java.util.Set values() {
        return super.values();
    }

    public static <K extends java.lang.Enum<K>, V extends java.lang.Enum<V>> com.google.common.collect.EnumBiMap<K, V> create(java.lang.Class<K> cls, java.lang.Class<V> cls2) {
        return new com.google.common.collect.EnumBiMap<>(cls, cls2);
    }

    public static <K extends java.lang.Enum<K>, V extends java.lang.Enum<V>> com.google.common.collect.EnumBiMap<K, V> create(java.util.Map<K, V> map) {
        com.google.common.collect.EnumBiMap<K, V> enumBiMapCreate = create(inferKeyType(map), inferValueType(map));
        enumBiMapCreate.putAll(map);
        return enumBiMapCreate;
    }

    private EnumBiMap(java.lang.Class<K> cls, java.lang.Class<V> cls2) {
        super(new java.util.EnumMap(cls), new java.util.EnumMap(cls2));
        this.keyType = cls;
        this.valueType = cls2;
    }

    static <K extends java.lang.Enum<K>> java.lang.Class<K> inferKeyType(java.util.Map<K, ?> map) {
        if (map instanceof com.google.common.collect.EnumBiMap) {
            return ((com.google.common.collect.EnumBiMap) map).keyType();
        }
        if (map instanceof com.google.common.collect.EnumHashBiMap) {
            return ((com.google.common.collect.EnumHashBiMap) map).keyType();
        }
        com.google.common.base.Preconditions.checkArgument(!map.isEmpty());
        return map.keySet().iterator().next().getDeclaringClass();
    }

    private static <V extends java.lang.Enum<V>> java.lang.Class<V> inferValueType(java.util.Map<?, V> map) {
        if (map instanceof com.google.common.collect.EnumBiMap) {
            return ((com.google.common.collect.EnumBiMap) map).valueType;
        }
        com.google.common.base.Preconditions.checkArgument(!map.isEmpty());
        return map.values().iterator().next().getDeclaringClass();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.AbstractBiMap
    public K checkKey(K k) {
        return (K) com.google.common.base.Preconditions.checkNotNull(k);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.AbstractBiMap
    public V checkValue(V v) {
        return (V) com.google.common.base.Preconditions.checkNotNull(v);
    }

    private void writeObject(java.io.ObjectOutputStream objectOutputStream) throws java.io.IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.keyType);
        objectOutputStream.writeObject(this.valueType);
        com.google.common.collect.Serialization.writeMap(this, objectOutputStream);
    }

    private void readObject(java.io.ObjectInputStream objectInputStream) throws java.lang.ClassNotFoundException, java.io.IOException {
        objectInputStream.defaultReadObject();
        this.keyType = (java.lang.Class) objectInputStream.readObject();
        this.valueType = (java.lang.Class) objectInputStream.readObject();
        setDelegates(new java.util.EnumMap(this.keyType), new java.util.EnumMap(this.valueType));
        com.google.common.collect.Serialization.populateMap(this, objectInputStream);
    }
}
