package com.google.common.graph;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.graph.ElementTypesAreNonnullByDefault
class StandardNetwork<N, E> extends com.google.common.graph.AbstractNetwork<N, E> {
    private final boolean allowsParallelEdges;
    private final boolean allowsSelfLoops;
    private final com.google.common.graph.ElementOrder<E> edgeOrder;
    final com.google.common.graph.MapIteratorCache<E, N> edgeToReferenceNode;
    private final boolean isDirected;
    final com.google.common.graph.MapIteratorCache<N, com.google.common.graph.NetworkConnections<N, E>> nodeConnections;
    private final com.google.common.graph.ElementOrder<N> nodeOrder;

    @Override // com.google.common.graph.Network
    public boolean allowsParallelEdges() {
        return this.allowsParallelEdges;
    }

    @Override // com.google.common.graph.Network
    public boolean allowsSelfLoops() {
        return this.allowsSelfLoops;
    }

    @Override // com.google.common.graph.Network
    public com.google.common.graph.ElementOrder<E> edgeOrder() {
        return this.edgeOrder;
    }

    @Override // com.google.common.graph.Network
    public boolean isDirected() {
        return this.isDirected;
    }

    @Override // com.google.common.graph.Network
    public com.google.common.graph.ElementOrder<N> nodeOrder() {
        return this.nodeOrder;
    }

    StandardNetwork(com.google.common.graph.NetworkBuilder<? super N, ? super E> networkBuilder) {
        this(networkBuilder, networkBuilder.nodeOrder.createMap(networkBuilder.expectedNodeCount.or(10).intValue()), networkBuilder.edgeOrder.createMap(networkBuilder.expectedEdgeCount.or(20).intValue()));
    }

    StandardNetwork(com.google.common.graph.NetworkBuilder<? super N, ? super E> networkBuilder, java.util.Map<N, com.google.common.graph.NetworkConnections<N, E>> map, java.util.Map<E, N> map2) {
        com.google.common.graph.MapIteratorCache<N, com.google.common.graph.NetworkConnections<N, E>> mapIteratorCache;
        this.isDirected = networkBuilder.directed;
        this.allowsParallelEdges = networkBuilder.allowsParallelEdges;
        this.allowsSelfLoops = networkBuilder.allowsSelfLoops;
        this.nodeOrder = (com.google.common.graph.ElementOrder<N>) networkBuilder.nodeOrder.cast();
        this.edgeOrder = (com.google.common.graph.ElementOrder<E>) networkBuilder.edgeOrder.cast();
        if (map instanceof java.util.TreeMap) {
            mapIteratorCache = new com.google.common.graph.MapRetrievalCache<>(map);
        } else {
            mapIteratorCache = new com.google.common.graph.MapIteratorCache<>(map);
        }
        this.nodeConnections = mapIteratorCache;
        this.edgeToReferenceNode = new com.google.common.graph.MapIteratorCache<>(map2);
    }

    @Override // com.google.common.graph.Network
    public java.util.Set<N> nodes() {
        return this.nodeConnections.unmodifiableKeySet();
    }

    @Override // com.google.common.graph.Network
    public java.util.Set<E> edges() {
        return this.edgeToReferenceNode.unmodifiableKeySet();
    }

    @Override // com.google.common.graph.Network
    public java.util.Set<E> incidentEdges(N n) {
        return checkedConnections(n).incidentEdges();
    }

    @Override // com.google.common.graph.Network
    public com.google.common.graph.EndpointPair<N> incidentNodes(E e) {
        N nCheckedReferenceNode = checkedReferenceNode(e);
        return com.google.common.graph.EndpointPair.of(this, nCheckedReferenceNode, ((com.google.common.graph.NetworkConnections) java.util.Objects.requireNonNull(this.nodeConnections.get(nCheckedReferenceNode))).adjacentNode(e));
    }

    @Override // com.google.common.graph.Network
    public java.util.Set<N> adjacentNodes(N n) {
        return checkedConnections(n).adjacentNodes();
    }

    @Override // com.google.common.graph.AbstractNetwork, com.google.common.graph.Network
    public java.util.Set<E> edgesConnecting(N n, N n2) {
        com.google.common.graph.NetworkConnections<N, E> networkConnectionsCheckedConnections = checkedConnections(n);
        if (!this.allowsSelfLoops && n == n2) {
            return com.google.common.collect.ImmutableSet.of();
        }
        com.google.common.base.Preconditions.checkArgument(containsNode(n2), "Node %s is not an element of this graph.", n2);
        return networkConnectionsCheckedConnections.edgesConnecting(n2);
    }

    @Override // com.google.common.graph.Network
    public java.util.Set<E> inEdges(N n) {
        return checkedConnections(n).inEdges();
    }

    @Override // com.google.common.graph.Network
    public java.util.Set<E> outEdges(N n) {
        return checkedConnections(n).outEdges();
    }

    @Override // com.google.common.graph.Network, com.google.common.graph.PredecessorsFunction, com.google.common.graph.Graph
    public java.util.Set<N> predecessors(N n) {
        return checkedConnections(n).predecessors();
    }

    @Override // com.google.common.graph.Network, com.google.common.graph.SuccessorsFunction, com.google.common.graph.Graph
    public java.util.Set<N> successors(N n) {
        return checkedConnections(n).successors();
    }

    final com.google.common.graph.NetworkConnections<N, E> checkedConnections(N n) {
        com.google.common.graph.NetworkConnections<N, E> networkConnections = this.nodeConnections.get(n);
        if (networkConnections != null) {
            return networkConnections;
        }
        com.google.common.base.Preconditions.checkNotNull(n);
        throw new java.lang.IllegalArgumentException(java.lang.String.format("Node %s is not an element of this graph.", n));
    }

    final N checkedReferenceNode(E e) {
        N n = this.edgeToReferenceNode.get(e);
        if (n != null) {
            return n;
        }
        com.google.common.base.Preconditions.checkNotNull(e);
        throw new java.lang.IllegalArgumentException(java.lang.String.format("Edge %s is not an element of this graph.", e));
    }

    final boolean containsNode(N n) {
        return this.nodeConnections.containsKey(n);
    }

    final boolean containsEdge(E e) {
        return this.edgeToReferenceNode.containsKey(e);
    }
}
