package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.collect.ElementTypesAreNonnullByDefault
public class ImmutableListMultimap<K, V> extends com.google.common.collect.ImmutableMultimap<K, V> implements com.google.common.collect.ListMultimap<K, V> {
    private static final long serialVersionUID = 0;

    @javax.annotation.CheckForNull
    @com.google.errorprone.annotations.concurrent.LazyInit
    private transient com.google.common.collect.ImmutableListMultimap<V, K> inverse;

    public static <K, V> com.google.common.collect.ImmutableListMultimap<K, V> of() {
        return com.google.common.collect.EmptyImmutableListMultimap.INSTANCE;
    }

    public static <K, V> com.google.common.collect.ImmutableListMultimap<K, V> of(K k, V v) {
        com.google.common.collect.ImmutableListMultimap.Builder builder = builder();
        builder.put((java.lang.Object) k, (java.lang.Object) v);
        return builder.build();
    }

    public static <K, V> com.google.common.collect.ImmutableListMultimap<K, V> of(K k, V v, K k2, V v2) {
        com.google.common.collect.ImmutableListMultimap.Builder builder = builder();
        builder.put((java.lang.Object) k, (java.lang.Object) v);
        builder.put((java.lang.Object) k2, (java.lang.Object) v2);
        return builder.build();
    }

    public static <K, V> com.google.common.collect.ImmutableListMultimap<K, V> of(K k, V v, K k2, V v2, K k3, V v3) {
        com.google.common.collect.ImmutableListMultimap.Builder builder = builder();
        builder.put((java.lang.Object) k, (java.lang.Object) v);
        builder.put((java.lang.Object) k2, (java.lang.Object) v2);
        builder.put((java.lang.Object) k3, (java.lang.Object) v3);
        return builder.build();
    }

    public static <K, V> com.google.common.collect.ImmutableListMultimap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4) {
        com.google.common.collect.ImmutableListMultimap.Builder builder = builder();
        builder.put((java.lang.Object) k, (java.lang.Object) v);
        builder.put((java.lang.Object) k2, (java.lang.Object) v2);
        builder.put((java.lang.Object) k3, (java.lang.Object) v3);
        builder.put((java.lang.Object) k4, (java.lang.Object) v4);
        return builder.build();
    }

    public static <K, V> com.google.common.collect.ImmutableListMultimap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        com.google.common.collect.ImmutableListMultimap.Builder builder = builder();
        builder.put((java.lang.Object) k, (java.lang.Object) v);
        builder.put((java.lang.Object) k2, (java.lang.Object) v2);
        builder.put((java.lang.Object) k3, (java.lang.Object) v3);
        builder.put((java.lang.Object) k4, (java.lang.Object) v4);
        builder.put((java.lang.Object) k5, (java.lang.Object) v5);
        return builder.build();
    }

    public static <K, V> com.google.common.collect.ImmutableListMultimap.Builder<K, V> builder() {
        return new com.google.common.collect.ImmutableListMultimap.Builder<>();
    }

    public static final class Builder<K, V> extends com.google.common.collect.ImmutableMultimap.Builder<K, V> {
        @Override // com.google.common.collect.ImmutableMultimap.Builder
        public com.google.common.collect.ImmutableListMultimap.Builder<K, V> put(K k, V v) {
            super.put((java.lang.Object) k, (java.lang.Object) v);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultimap.Builder
        public com.google.common.collect.ImmutableListMultimap.Builder<K, V> put(java.util.Map.Entry<? extends K, ? extends V> entry) {
            super.put((java.util.Map.Entry) entry);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultimap.Builder
        public com.google.common.collect.ImmutableListMultimap.Builder<K, V> putAll(java.lang.Iterable<? extends java.util.Map.Entry<? extends K, ? extends V>> iterable) {
            super.putAll((java.lang.Iterable) iterable);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultimap.Builder
        public com.google.common.collect.ImmutableListMultimap.Builder<K, V> putAll(K k, java.lang.Iterable<? extends V> iterable) {
            super.putAll((java.lang.Object) k, (java.lang.Iterable) iterable);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultimap.Builder
        public com.google.common.collect.ImmutableListMultimap.Builder<K, V> putAll(K k, V... vArr) {
            super.putAll((java.lang.Object) k, (java.lang.Object[]) vArr);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultimap.Builder
        public com.google.common.collect.ImmutableListMultimap.Builder<K, V> putAll(com.google.common.collect.Multimap<? extends K, ? extends V> multimap) {
            super.putAll((com.google.common.collect.Multimap) multimap);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultimap.Builder
        public com.google.common.collect.ImmutableListMultimap.Builder<K, V> orderKeysBy(java.util.Comparator<? super K> comparator) {
            super.orderKeysBy((java.util.Comparator) comparator);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultimap.Builder
        public com.google.common.collect.ImmutableListMultimap.Builder<K, V> orderValuesBy(java.util.Comparator<? super V> comparator) {
            super.orderValuesBy((java.util.Comparator) comparator);
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.ImmutableMultimap.Builder
        public com.google.common.collect.ImmutableListMultimap.Builder<K, V> combine(com.google.common.collect.ImmutableMultimap.Builder<K, V> builder) {
            super.combine((com.google.common.collect.ImmutableMultimap.Builder) builder);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultimap.Builder
        public com.google.common.collect.ImmutableListMultimap<K, V> build() {
            return (com.google.common.collect.ImmutableListMultimap) super.build();
        }
    }

    public static <K, V> com.google.common.collect.ImmutableListMultimap<K, V> copyOf(com.google.common.collect.Multimap<? extends K, ? extends V> multimap) {
        if (multimap.isEmpty()) {
            return of();
        }
        if (multimap instanceof com.google.common.collect.ImmutableListMultimap) {
            com.google.common.collect.ImmutableListMultimap<K, V> immutableListMultimap = (com.google.common.collect.ImmutableListMultimap) multimap;
            if (!immutableListMultimap.isPartialView()) {
                return immutableListMultimap;
            }
        }
        return fromMapEntries(multimap.asMap().entrySet(), null);
    }

    public static <K, V> com.google.common.collect.ImmutableListMultimap<K, V> copyOf(java.lang.Iterable<? extends java.util.Map.Entry<? extends K, ? extends V>> iterable) {
        return new com.google.common.collect.ImmutableListMultimap.Builder().putAll((java.lang.Iterable) iterable).build();
    }

    static <K, V> com.google.common.collect.ImmutableListMultimap<K, V> fromMapEntries(java.util.Collection<? extends java.util.Map.Entry<? extends K, ? extends java.util.Collection<? extends V>>> collection, java.util.Comparator<? super V> comparator) {
        com.google.common.collect.ImmutableList immutableListSortedCopyOf;
        if (collection.isEmpty()) {
            return of();
        }
        com.google.common.collect.ImmutableMap.Builder builder = new com.google.common.collect.ImmutableMap.Builder(collection.size());
        int size = 0;
        for (java.util.Map.Entry<? extends K, ? extends java.util.Collection<? extends V>> entry : collection) {
            K key = entry.getKey();
            java.util.Collection<? extends V> value = entry.getValue();
            if (comparator == null) {
                immutableListSortedCopyOf = com.google.common.collect.ImmutableList.copyOf((java.util.Collection) value);
            } else {
                immutableListSortedCopyOf = com.google.common.collect.ImmutableList.sortedCopyOf(comparator, value);
            }
            if (!immutableListSortedCopyOf.isEmpty()) {
                builder.put(key, immutableListSortedCopyOf);
                size += immutableListSortedCopyOf.size();
            }
        }
        return new com.google.common.collect.ImmutableListMultimap<>(builder.buildOrThrow(), size);
    }

    ImmutableListMultimap(com.google.common.collect.ImmutableMap<K, com.google.common.collect.ImmutableList<V>> immutableMap, int i) {
        super(immutableMap, i);
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
    public com.google.common.collect.ImmutableList<V> get(K k) {
        com.google.common.collect.ImmutableList<V> immutableList = (com.google.common.collect.ImmutableList) this.map.get(k);
        return immutableList == null ? com.google.common.collect.ImmutableList.of() : immutableList;
    }

    @Override // com.google.common.collect.ImmutableMultimap
    public com.google.common.collect.ImmutableListMultimap<V, K> inverse() {
        com.google.common.collect.ImmutableListMultimap<V, K> immutableListMultimap = this.inverse;
        if (immutableListMultimap != null) {
            return immutableListMultimap;
        }
        com.google.common.collect.ImmutableListMultimap<V, K> immutableListMultimapInvert = invert();
        this.inverse = immutableListMultimapInvert;
        return immutableListMultimapInvert;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private com.google.common.collect.ImmutableListMultimap<V, K> invert() {
        com.google.common.collect.ImmutableListMultimap.Builder builder = builder();
        com.google.common.collect.UnmodifiableIterator it = entries().iterator();
        while (it.hasNext()) {
            java.util.Map.Entry entry = (java.util.Map.Entry) it.next();
            builder.put(entry.getValue(), entry.getKey());
        }
        com.google.common.collect.ImmutableListMultimap<V, K> immutableListMultimapBuild = builder.build();
        immutableListMultimapBuild.inverse = this;
        return immutableListMultimapBuild;
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
    @java.lang.Deprecated
    public final com.google.common.collect.ImmutableList<V> removeAll(@javax.annotation.CheckForNull java.lang.Object obj) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
    @java.lang.Deprecated
    public final com.google.common.collect.ImmutableList<V> replaceValues(K k, java.lang.Iterable<? extends V> iterable) {
        throw new java.lang.UnsupportedOperationException();
    }

    private void writeObject(java.io.ObjectOutputStream objectOutputStream) throws java.io.IOException {
        objectOutputStream.defaultWriteObject();
        com.google.common.collect.Serialization.writeMultimap(this, objectOutputStream);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(java.io.ObjectInputStream objectInputStream) throws java.lang.ClassNotFoundException, java.io.IOException {
        objectInputStream.defaultReadObject();
        int i = objectInputStream.readInt();
        if (i < 0) {
            throw new java.io.InvalidObjectException(new java.lang.StringBuilder(29).append("Invalid key count ").append(i).toString());
        }
        com.google.common.collect.ImmutableMap.Builder builder = com.google.common.collect.ImmutableMap.builder();
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            java.lang.Object object = objectInputStream.readObject();
            int i4 = objectInputStream.readInt();
            if (i4 <= 0) {
                throw new java.io.InvalidObjectException(new java.lang.StringBuilder(31).append("Invalid value count ").append(i4).toString());
            }
            com.google.common.collect.ImmutableList.Builder builder2 = com.google.common.collect.ImmutableList.builder();
            for (int i5 = 0; i5 < i4; i5++) {
                builder2.add(objectInputStream.readObject());
            }
            builder.put(object, builder2.build());
            i2 += i4;
        }
        try {
            com.google.common.collect.ImmutableMultimap.FieldSettersHolder.MAP_FIELD_SETTER.set(this, builder.buildOrThrow());
            com.google.common.collect.ImmutableMultimap.FieldSettersHolder.SIZE_FIELD_SETTER.set(this, i2);
        } catch (java.lang.IllegalArgumentException e) {
            throw ((java.io.InvalidObjectException) new java.io.InvalidObjectException(e.getMessage()).initCause(e));
        }
    }
}
