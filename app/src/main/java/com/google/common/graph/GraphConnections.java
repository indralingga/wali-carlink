package com.google.common.graph;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.graph.ElementTypesAreNonnullByDefault
interface GraphConnections<N, V> {
    void addPredecessor(N n, V v);

    @javax.annotation.CheckForNull
    V addSuccessor(N n, V v);

    java.util.Set<N> adjacentNodes();

    java.util.Iterator<com.google.common.graph.EndpointPair<N>> incidentEdgeIterator(N n);

    java.util.Set<N> predecessors();

    void removePredecessor(N n);

    @javax.annotation.CheckForNull
    V removeSuccessor(N n);

    java.util.Set<N> successors();

    @javax.annotation.CheckForNull
    V value(N n);
}
