package com.google.common.graph;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.graph.ElementTypesAreNonnullByDefault
public abstract class AbstractNetwork<N, E> implements com.google.common.graph.Network<N, E> {

    /* JADX INFO: renamed from: com.google.common.graph.AbstractNetwork$1, reason: invalid class name */
    class AnonymousClass1 extends com.google.common.graph.AbstractGraph<N> {
        AnonymousClass1() {
        }

        @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
        public java.util.Set<N> nodes() {
            return com.google.common.graph.AbstractNetwork.this.nodes();
        }

        @Override // com.google.common.graph.AbstractGraph, com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
        public java.util.Set<com.google.common.graph.EndpointPair<N>> edges() {
            if (com.google.common.graph.AbstractNetwork.this.allowsParallelEdges()) {
                return super.edges();
            }
            return new java.util.AbstractSet<com.google.common.graph.EndpointPair<N>>() { // from class: com.google.common.graph.AbstractNetwork.1.1
                @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
                public java.util.Iterator<com.google.common.graph.EndpointPair<N>> iterator() {
                    return com.google.common.collect.Iterators.transform(com.google.common.graph.AbstractNetwork.this.edges().iterator(), new com.google.common.base.Function<E, com.google.common.graph.EndpointPair<N>>() { // from class: com.google.common.graph.AbstractNetwork.1.1.1
                        @Override // com.google.common.base.Function
                        public com.google.common.graph.EndpointPair<N> apply(E e) {
                            return com.google.common.graph.AbstractNetwork.this.incidentNodes(e);
                        }
                    });
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
                public int size() {
                    return com.google.common.graph.AbstractNetwork.this.edges().size();
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
                public boolean contains(@javax.annotation.CheckForNull java.lang.Object obj) {
                    if (!(obj instanceof com.google.common.graph.EndpointPair)) {
                        return false;
                    }
                    com.google.common.graph.EndpointPair<?> endpointPair = (com.google.common.graph.EndpointPair) obj;
                    return com.google.common.graph.AbstractNetwork.AnonymousClass1.this.isOrderingCompatible(endpointPair) && com.google.common.graph.AbstractNetwork.AnonymousClass1.this.nodes().contains(endpointPair.nodeU()) && com.google.common.graph.AbstractNetwork.AnonymousClass1.this.successors(endpointPair.nodeU()).contains(endpointPair.nodeV());
                }
            };
        }

        @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
        public com.google.common.graph.ElementOrder<N> nodeOrder() {
            return com.google.common.graph.AbstractNetwork.this.nodeOrder();
        }

        @Override // com.google.common.graph.AbstractGraph, com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
        public com.google.common.graph.ElementOrder<N> incidentEdgeOrder() {
            return com.google.common.graph.ElementOrder.unordered();
        }

        @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
        public boolean isDirected() {
            return com.google.common.graph.AbstractNetwork.this.isDirected();
        }

        @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
        public boolean allowsSelfLoops() {
            return com.google.common.graph.AbstractNetwork.this.allowsSelfLoops();
        }

        @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
        public java.util.Set<N> adjacentNodes(N n) {
            return com.google.common.graph.AbstractNetwork.this.adjacentNodes(n);
        }

        @Override // com.google.common.graph.BaseGraph, com.google.common.graph.PredecessorsFunction, com.google.common.graph.Graph
        public java.util.Set<N> predecessors(N n) {
            return com.google.common.graph.AbstractNetwork.this.predecessors((java.lang.Object) n);
        }

        @Override // com.google.common.graph.BaseGraph, com.google.common.graph.SuccessorsFunction, com.google.common.graph.Graph
        public java.util.Set<N> successors(N n) {
            return com.google.common.graph.AbstractNetwork.this.successors((java.lang.Object) n);
        }
    }

    @Override // com.google.common.graph.Network
    public com.google.common.graph.Graph<N> asGraph() {
        return new com.google.common.graph.AbstractNetwork.AnonymousClass1();
    }

    @Override // com.google.common.graph.Network
    public int degree(N n) {
        if (isDirected()) {
            return com.google.common.math.IntMath.saturatedAdd(inEdges(n).size(), outEdges(n).size());
        }
        return com.google.common.math.IntMath.saturatedAdd(incidentEdges(n).size(), edgesConnecting(n, n).size());
    }

    @Override // com.google.common.graph.Network
    public int inDegree(N n) {
        return isDirected() ? inEdges(n).size() : degree(n);
    }

    @Override // com.google.common.graph.Network
    public int outDegree(N n) {
        return isDirected() ? outEdges(n).size() : degree(n);
    }

    @Override // com.google.common.graph.Network
    public java.util.Set<E> adjacentEdges(E e) {
        com.google.common.graph.EndpointPair<N> endpointPairIncidentNodes = incidentNodes(e);
        return com.google.common.collect.Sets.difference(com.google.common.collect.Sets.union(incidentEdges(endpointPairIncidentNodes.nodeU()), incidentEdges(endpointPairIncidentNodes.nodeV())), com.google.common.collect.ImmutableSet.of((java.lang.Object) e));
    }

    @Override // com.google.common.graph.Network
    public java.util.Set<E> edgesConnecting(N n, N n2) {
        java.util.Set<E> setOutEdges = outEdges(n);
        java.util.Set<E> setInEdges = inEdges(n2);
        if (setOutEdges.size() <= setInEdges.size()) {
            return java.util.Collections.unmodifiableSet(com.google.common.collect.Sets.filter(setOutEdges, connectedPredicate(n, n2)));
        }
        return java.util.Collections.unmodifiableSet(com.google.common.collect.Sets.filter(setInEdges, connectedPredicate(n2, n)));
    }

    @Override // com.google.common.graph.Network
    public java.util.Set<E> edgesConnecting(com.google.common.graph.EndpointPair<N> endpointPair) {
        validateEndpoints(endpointPair);
        return edgesConnecting(endpointPair.nodeU(), endpointPair.nodeV());
    }

    private com.google.common.base.Predicate<E> connectedPredicate(final N n, final N n2) {
        return new com.google.common.base.Predicate<E>() { // from class: com.google.common.graph.AbstractNetwork.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.base.Predicate
            public boolean apply(E e) {
                return com.google.common.graph.AbstractNetwork.this.incidentNodes(e).adjacentNode(n).equals(n2);
            }
        };
    }

    @Override // com.google.common.graph.Network
    @javax.annotation.CheckForNull
    public E edgeConnectingOrNull(N n, N n2) {
        java.util.Set<E> setEdgesConnecting = edgesConnecting(n, n2);
        int size = setEdgesConnecting.size();
        if (size == 0) {
            return null;
        }
        if (size == 1) {
            return setEdgesConnecting.iterator().next();
        }
        throw new java.lang.IllegalArgumentException(java.lang.String.format("Cannot call edgeConnecting() when parallel edges exist between %s and %s. Consider calling edgesConnecting() instead.", n, n2));
    }

    @Override // com.google.common.graph.Network
    @javax.annotation.CheckForNull
    public E edgeConnectingOrNull(com.google.common.graph.EndpointPair<N> endpointPair) {
        validateEndpoints(endpointPair);
        return edgeConnectingOrNull(endpointPair.nodeU(), endpointPair.nodeV());
    }

    @Override // com.google.common.graph.Network
    public boolean hasEdgeConnecting(N n, N n2) {
        com.google.common.base.Preconditions.checkNotNull(n);
        com.google.common.base.Preconditions.checkNotNull(n2);
        return nodes().contains(n) && successors((java.lang.Object) n).contains(n2);
    }

    @Override // com.google.common.graph.Network
    public boolean hasEdgeConnecting(com.google.common.graph.EndpointPair<N> endpointPair) {
        com.google.common.base.Preconditions.checkNotNull(endpointPair);
        if (isOrderingCompatible(endpointPair)) {
            return hasEdgeConnecting(endpointPair.nodeU(), endpointPair.nodeV());
        }
        return false;
    }

    protected final void validateEndpoints(com.google.common.graph.EndpointPair<?> endpointPair) {
        com.google.common.base.Preconditions.checkNotNull(endpointPair);
        com.google.common.base.Preconditions.checkArgument(isOrderingCompatible(endpointPair), "Mismatch: unordered endpoints cannot be used with directed graphs");
    }

    protected final boolean isOrderingCompatible(com.google.common.graph.EndpointPair<?> endpointPair) {
        return endpointPair.isOrdered() || !isDirected();
    }

    @Override // com.google.common.graph.Network
    public final boolean equals(@javax.annotation.CheckForNull java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof com.google.common.graph.Network)) {
            return false;
        }
        com.google.common.graph.Network network = (com.google.common.graph.Network) obj;
        return isDirected() == network.isDirected() && nodes().equals(network.nodes()) && edgeIncidentNodesMap(this).equals(edgeIncidentNodesMap(network));
    }

    @Override // com.google.common.graph.Network
    public final int hashCode() {
        return edgeIncidentNodesMap(this).hashCode();
    }

    public java.lang.String toString() {
        boolean zIsDirected = isDirected();
        boolean zAllowsParallelEdges = allowsParallelEdges();
        boolean zAllowsSelfLoops = allowsSelfLoops();
        java.lang.String strValueOf = java.lang.String.valueOf(nodes());
        java.lang.String strValueOf2 = java.lang.String.valueOf(edgeIncidentNodesMap(this));
        return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 87 + java.lang.String.valueOf(strValueOf2).length()).append("isDirected: ").append(zIsDirected).append(", allowsParallelEdges: ").append(zAllowsParallelEdges).append(", allowsSelfLoops: ").append(zAllowsSelfLoops).append(", nodes: ").append(strValueOf).append(", edges: ").append(strValueOf2).toString();
    }

    private static <N, E> java.util.Map<E, com.google.common.graph.EndpointPair<N>> edgeIncidentNodesMap(final com.google.common.graph.Network<N, E> network) {
        return com.google.common.collect.Maps.asMap(network.edges(), new com.google.common.base.Function<E, com.google.common.graph.EndpointPair<N>>() { // from class: com.google.common.graph.AbstractNetwork.3
            @Override // com.google.common.base.Function
            public com.google.common.graph.EndpointPair<N> apply(E e) {
                return network.incidentNodes(e);
            }
        });
    }
}
