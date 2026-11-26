package com.google.common.graph;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.graph.ElementTypesAreNonnullByDefault
final class StandardMutableValueGraph<N, V> extends com.google.common.graph.StandardValueGraph<N, V> implements com.google.common.graph.MutableValueGraph<N, V> {
    private final com.google.common.graph.ElementOrder<N> incidentEdgeOrder;

    @Override // com.google.common.graph.AbstractValueGraph, com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
    public com.google.common.graph.ElementOrder<N> incidentEdgeOrder() {
        return this.incidentEdgeOrder;
    }

    StandardMutableValueGraph(com.google.common.graph.AbstractGraphBuilder<? super N> abstractGraphBuilder) {
        super(abstractGraphBuilder);
        this.incidentEdgeOrder = (com.google.common.graph.ElementOrder<N>) abstractGraphBuilder.incidentEdgeOrder.cast();
    }

    @Override // com.google.common.graph.MutableValueGraph
    public boolean addNode(N n) {
        com.google.common.base.Preconditions.checkNotNull(n, "node");
        if (containsNode(n)) {
            return false;
        }
        addNodeInternal(n);
        return true;
    }

    private com.google.common.graph.GraphConnections<N, V> addNodeInternal(N n) {
        com.google.common.graph.GraphConnections<N, V> graphConnectionsNewConnections = newConnections();
        com.google.common.base.Preconditions.checkState(this.nodeConnections.put(n, graphConnectionsNewConnections) == null);
        return graphConnectionsNewConnections;
    }

    @Override // com.google.common.graph.MutableValueGraph
    @javax.annotation.CheckForNull
    public V putEdgeValue(N n, N n2, V v) {
        com.google.common.base.Preconditions.checkNotNull(n, "nodeU");
        com.google.common.base.Preconditions.checkNotNull(n2, "nodeV");
        com.google.common.base.Preconditions.checkNotNull(v, "value");
        if (!allowsSelfLoops()) {
            com.google.common.base.Preconditions.checkArgument(!n.equals(n2), "Cannot add self-loop edge on node %s, as self-loops are not allowed. To construct a graph that allows self-loops, call allowsSelfLoops(true) on the Builder.", n);
        }
        com.google.common.graph.GraphConnections<N, V> graphConnectionsAddNodeInternal = this.nodeConnections.get(n);
        if (graphConnectionsAddNodeInternal == null) {
            graphConnectionsAddNodeInternal = addNodeInternal(n);
        }
        V vAddSuccessor = graphConnectionsAddNodeInternal.addSuccessor(n2, v);
        com.google.common.graph.GraphConnections<N, V> graphConnectionsAddNodeInternal2 = this.nodeConnections.get(n2);
        if (graphConnectionsAddNodeInternal2 == null) {
            graphConnectionsAddNodeInternal2 = addNodeInternal(n2);
        }
        graphConnectionsAddNodeInternal2.addPredecessor(n, v);
        if (vAddSuccessor == null) {
            long j = this.edgeCount + 1;
            this.edgeCount = j;
            com.google.common.graph.Graphs.checkPositive(j);
        }
        return vAddSuccessor;
    }

    @Override // com.google.common.graph.MutableValueGraph
    @javax.annotation.CheckForNull
    public V putEdgeValue(com.google.common.graph.EndpointPair<N> endpointPair, V v) {
        validateEndpoints(endpointPair);
        return putEdgeValue(endpointPair.nodeU(), endpointPair.nodeV(), v);
    }

    @Override // com.google.common.graph.MutableValueGraph
    public boolean removeNode(N n) {
        com.google.common.base.Preconditions.checkNotNull(n, "node");
        com.google.common.graph.GraphConnections<N, V> graphConnections = this.nodeConnections.get(n);
        if (graphConnections == null) {
            return false;
        }
        if (allowsSelfLoops() && graphConnections.removeSuccessor(n) != null) {
            graphConnections.removePredecessor(n);
            this.edgeCount--;
        }
        java.util.Iterator<N> it = graphConnections.successors().iterator();
        while (it.hasNext()) {
            ((com.google.common.graph.GraphConnections) java.util.Objects.requireNonNull(this.nodeConnections.getWithoutCaching(it.next()))).removePredecessor(n);
            this.edgeCount--;
        }
        if (isDirected()) {
            java.util.Iterator<N> it2 = graphConnections.predecessors().iterator();
            while (it2.hasNext()) {
                com.google.common.base.Preconditions.checkState(((com.google.common.graph.GraphConnections) java.util.Objects.requireNonNull(this.nodeConnections.getWithoutCaching(it2.next()))).removeSuccessor(n) != null);
                this.edgeCount--;
            }
        }
        this.nodeConnections.remove(n);
        com.google.common.graph.Graphs.checkNonNegative(this.edgeCount);
        return true;
    }

    @Override // com.google.common.graph.MutableValueGraph
    @javax.annotation.CheckForNull
    public V removeEdge(N n, N n2) {
        com.google.common.base.Preconditions.checkNotNull(n, "nodeU");
        com.google.common.base.Preconditions.checkNotNull(n2, "nodeV");
        com.google.common.graph.GraphConnections<N, V> graphConnections = this.nodeConnections.get(n);
        com.google.common.graph.GraphConnections<N, V> graphConnections2 = this.nodeConnections.get(n2);
        if (graphConnections == null || graphConnections2 == null) {
            return null;
        }
        V vRemoveSuccessor = graphConnections.removeSuccessor(n2);
        if (vRemoveSuccessor != null) {
            graphConnections2.removePredecessor(n);
            long j = this.edgeCount - 1;
            this.edgeCount = j;
            com.google.common.graph.Graphs.checkNonNegative(j);
        }
        return vRemoveSuccessor;
    }

    @Override // com.google.common.graph.MutableValueGraph
    @javax.annotation.CheckForNull
    public V removeEdge(com.google.common.graph.EndpointPair<N> endpointPair) {
        validateEndpoints(endpointPair);
        return removeEdge(endpointPair.nodeU(), endpointPair.nodeV());
    }

    private com.google.common.graph.GraphConnections<N, V> newConnections() {
        if (isDirected()) {
            return com.google.common.graph.DirectedGraphConnections.of(this.incidentEdgeOrder);
        }
        return com.google.common.graph.UndirectedGraphConnections.of(this.incidentEdgeOrder);
    }
}
