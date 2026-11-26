package com.google.common.util.concurrent;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.util.concurrent.ElementTypesAreNonnullByDefault
abstract class CollectionFuture<V, C> extends com.google.common.util.concurrent.AggregateFuture<V, C> {

    @javax.annotation.CheckForNull
    private java.util.List<com.google.common.util.concurrent.CollectionFuture.Present<V>> values;

    abstract C combine(java.util.List<com.google.common.util.concurrent.CollectionFuture.Present<V>> list);

    CollectionFuture(com.google.common.collect.ImmutableCollection<? extends com.google.common.util.concurrent.ListenableFuture<? extends V>> immutableCollection, boolean z) {
        java.util.List<com.google.common.util.concurrent.CollectionFuture.Present<V>> listNewArrayListWithCapacity;
        super(immutableCollection, z, true);
        if (immutableCollection.isEmpty()) {
            listNewArrayListWithCapacity = java.util.Collections.emptyList();
        } else {
            listNewArrayListWithCapacity = com.google.common.collect.Lists.newArrayListWithCapacity(immutableCollection.size());
        }
        for (int i = 0; i < immutableCollection.size(); i++) {
            listNewArrayListWithCapacity.add(null);
        }
        this.values = listNewArrayListWithCapacity;
    }

    @Override // com.google.common.util.concurrent.AggregateFuture
    final void collectOneValue(int i, @com.google.common.util.concurrent.ParametricNullness V v) {
        java.util.List<com.google.common.util.concurrent.CollectionFuture.Present<V>> list = this.values;
        if (list != null) {
            list.set(i, new com.google.common.util.concurrent.CollectionFuture.Present<>(v));
        }
    }

    @Override // com.google.common.util.concurrent.AggregateFuture
    final void handleAllCompleted() {
        java.util.List<com.google.common.util.concurrent.CollectionFuture.Present<V>> list = this.values;
        if (list != null) {
            set(combine(list));
        }
    }

    @Override // com.google.common.util.concurrent.AggregateFuture
    void releaseResources(com.google.common.util.concurrent.AggregateFuture.ReleaseResourcesReason releaseResourcesReason) {
        super.releaseResources(releaseResourcesReason);
        this.values = null;
    }

    static final class ListFuture<V> extends com.google.common.util.concurrent.CollectionFuture<V, java.util.List<V>> {
        ListFuture(com.google.common.collect.ImmutableCollection<? extends com.google.common.util.concurrent.ListenableFuture<? extends V>> immutableCollection, boolean z) {
            super(immutableCollection, z);
            init();
        }

        @Override // com.google.common.util.concurrent.CollectionFuture
        public java.util.List<V> combine(java.util.List<com.google.common.util.concurrent.CollectionFuture.Present<V>> list) {
            java.util.ArrayList arrayListNewArrayListWithCapacity = com.google.common.collect.Lists.newArrayListWithCapacity(list.size());
            java.util.Iterator<com.google.common.util.concurrent.CollectionFuture.Present<V>> it = list.iterator();
            while (it.hasNext()) {
                com.google.common.util.concurrent.CollectionFuture.Present<V> next = it.next();
                arrayListNewArrayListWithCapacity.add(next != null ? next.value : null);
            }
            return java.util.Collections.unmodifiableList(arrayListNewArrayListWithCapacity);
        }
    }

    private static final class Present<V> {
        V value;

        Present(V v) {
            this.value = v;
        }
    }
}
