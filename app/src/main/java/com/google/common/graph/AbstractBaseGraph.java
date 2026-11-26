package com.google.common.graph;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.graph.ElementTypesAreNonnullByDefault
abstract class AbstractBaseGraph<N> implements com.google.common.graph.BaseGraph<N> {
    AbstractBaseGraph() {
    }

    protected long edgeCount() {
        java.util.Iterator<N> it = nodes().iterator();
        long jDegree = 0;
        while (it.hasNext()) {
            jDegree += (long) degree(it.next());
        }
        com.google.common.base.Preconditions.checkState((1 & jDegree) == 0);
        return jDegree >>> 1;
    }

    @Override // com.google.common.graph.BaseGraph
    public java.util.Set<com.google.common.graph.EndpointPair<N>> edges() {
        return new java.util.AbstractSet<com.google.common.graph.EndpointPair<N>>() { // from class: com.google.common.graph.AbstractBaseGraph.1
            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public com.google.common.collect.UnmodifiableIterator<com.google.common.graph.EndpointPair<N>> iterator() {
                return com.google.common.graph.EndpointPairIterator.of(com.google.common.graph.AbstractBaseGraph.this);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return com.google.common.primitives.Ints.saturatedCast(com.google.common.graph.AbstractBaseGraph.this.edgeCount());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(@javax.annotation.CheckForNull java.lang.Object obj) {
                throw new java.lang.UnsupportedOperationException();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(@javax.annotation.CheckForNull java.lang.Object obj) {
                if (!(obj instanceof com.google.common.graph.EndpointPair)) {
                    return false;
                }
                com.google.common.graph.EndpointPair<?> endpointPair = (com.google.common.graph.EndpointPair) obj;
                return com.google.common.graph.AbstractBaseGraph.this.isOrderingCompatible(endpointPair) && com.google.common.graph.AbstractBaseGraph.this.nodes().contains(endpointPair.nodeU()) && com.google.common.graph.AbstractBaseGraph.this.successors(endpointPair.nodeU()).contains(endpointPair.nodeV());
            }
        };
    }

    @Override // com.google.common.graph.BaseGraph
    public com.google.common.graph.ElementOrder<N> incidentEdgeOrder() {
        return com.google.common.graph.ElementOrder.unordered();
    }

    @Override // com.google.common.graph.BaseGraph
    public java.util.Set<com.google.common.graph.EndpointPair<N>> incidentEdges(N n) {
        com.google.common.base.Preconditions.checkNotNull(n);
        com.google.common.base.Preconditions.checkArgument(nodes().contains(n), "Node %s is not an element of this graph.", n);
        return new com.google.common.graph.AbstractBaseGraph.AnonymousClass2(this, this, n);
    }

    /* JADX INFO: renamed from: com.google.common.graph.AbstractBaseGraph$2, reason: invalid class name */
    class AnonymousClass2 extends com.google.common.graph.IncidentEdgeSet<N> {
        AnonymousClass2(com.google.common.graph.AbstractBaseGraph abstractBaseGraph, com.google.common.graph.BaseGraph baseGraph, java.lang.Object obj) {
            super(baseGraph, obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public com.google.common.collect.UnmodifiableIterator<com.google.common.graph.EndpointPair<N>> iterator() {
            if (this.graph.isDirected()) {
                return com.google.common.collect.Iterators.unmodifiableIterator(com.google.common.collect.Iterators.concat(com.google.common.collect.Iterators.transform(this.graph.predecessors((java.lang.Object) this.node).iterator(), new com.google.common.base.Function() { // from class: com.google.common.graph.AbstractBaseGraph$2$$ExternalSyntheticLambda0
                    @Override // com.google.common.base.Function
                    public final java.lang.Object apply(java.lang.Object obj) {
                        return this.f$0.m6186lambda$iterator$0$comgooglecommongraphAbstractBaseGraph$2(obj);
                    }
                }), com.google.common.collect.Iterators.transform(com.google.common.collect.Sets.difference(this.graph.successors((java.lang.Object) this.node), com.google.common.collect.ImmutableSet.of(this.node)).iterator(), new com.google.common.base.Function() { // from class: com.google.common.graph.AbstractBaseGraph$2$$ExternalSyntheticLambda1
                    @Override // com.google.common.base.Function
                    public final java.lang.Object apply(java.lang.Object obj) {
                        return this.f$0.m6187lambda$iterator$1$comgooglecommongraphAbstractBaseGraph$2(obj);
                    }
                })));
            }
            return com.google.common.collect.Iterators.unmodifiableIterator(com.google.common.collect.Iterators.transform(this.graph.adjacentNodes(this.node).iterator(), new com.google.common.base.Function() { // from class: com.google.common.graph.AbstractBaseGraph$2$$ExternalSyntheticLambda2
                @Override // com.google.common.base.Function
                public final java.lang.Object apply(java.lang.Object obj) {
                    return this.f$0.m6188lambda$iterator$2$comgooglecommongraphAbstractBaseGraph$2(obj);
                }
            }));
        }

        /* JADX INFO: renamed from: lambda$iterator$0$com-google-common-graph-AbstractBaseGraph$2, reason: not valid java name */
        /* synthetic */ com.google.common.graph.EndpointPair m6186lambda$iterator$0$comgooglecommongraphAbstractBaseGraph$2(java.lang.Object obj) {
            return com.google.common.graph.EndpointPair.ordered(obj, this.node);
        }

        /* JADX INFO: renamed from: lambda$iterator$1$com-google-common-graph-AbstractBaseGraph$2, reason: not valid java name */
        /* synthetic */ com.google.common.graph.EndpointPair m6187lambda$iterator$1$comgooglecommongraphAbstractBaseGraph$2(java.lang.Object obj) {
            return com.google.common.graph.EndpointPair.ordered(this.node, obj);
        }

        /* JADX INFO: renamed from: lambda$iterator$2$com-google-common-graph-AbstractBaseGraph$2, reason: not valid java name */
        /* synthetic */ com.google.common.graph.EndpointPair m6188lambda$iterator$2$comgooglecommongraphAbstractBaseGraph$2(java.lang.Object obj) {
            return com.google.common.graph.EndpointPair.unordered(this.node, obj);
        }
    }

    @Override // com.google.common.graph.BaseGraph
    public int degree(N n) {
        if (isDirected()) {
            return com.google.common.math.IntMath.saturatedAdd(predecessors((java.lang.Object) n).size(), successors((java.lang.Object) n).size());
        }
        java.util.Set<N> setAdjacentNodes = adjacentNodes(n);
        return com.google.common.math.IntMath.saturatedAdd(setAdjacentNodes.size(), (allowsSelfLoops() && setAdjacentNodes.contains(n)) ? 1 : 0);
    }

    @Override // com.google.common.graph.BaseGraph
    public int inDegree(N n) {
        return isDirected() ? predecessors((java.lang.Object) n).size() : degree(n);
    }

    @Override // com.google.common.graph.BaseGraph
    public int outDegree(N n) {
        return isDirected() ? successors((java.lang.Object) n).size() : degree(n);
    }

    @Override // com.google.common.graph.BaseGraph
    public boolean hasEdgeConnecting(N n, N n2) {
        com.google.common.base.Preconditions.checkNotNull(n);
        com.google.common.base.Preconditions.checkNotNull(n2);
        return nodes().contains(n) && successors((java.lang.Object) n).contains(n2);
    }

    @Override // com.google.common.graph.BaseGraph
    public boolean hasEdgeConnecting(com.google.common.graph.EndpointPair<N> endpointPair) {
        com.google.common.base.Preconditions.checkNotNull(endpointPair);
        if (!isOrderingCompatible(endpointPair)) {
            return false;
        }
        N nNodeU = endpointPair.nodeU();
        return nodes().contains(nNodeU) && successors((java.lang.Object) nNodeU).contains(endpointPair.nodeV());
    }

    protected final void validateEndpoints(com.google.common.graph.EndpointPair<?> endpointPair) {
        com.google.common.base.Preconditions.checkNotNull(endpointPair);
        com.google.common.base.Preconditions.checkArgument(isOrderingCompatible(endpointPair), "Mismatch: unordered endpoints cannot be used with directed graphs");
    }

    protected final boolean isOrderingCompatible(com.google.common.graph.EndpointPair<?> endpointPair) {
        return endpointPair.isOrdered() || !isDirected();
    }
}
