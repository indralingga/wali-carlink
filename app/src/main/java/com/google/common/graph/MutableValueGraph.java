package com.google.common.graph;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.graph.ElementTypesAreNonnullByDefault
public interface MutableValueGraph<N, V> extends com.google.common.graph.ValueGraph<N, V> {
    boolean addNode(N n);

    @javax.annotation.CheckForNull
    V putEdgeValue(com.google.common.graph.EndpointPair<N> endpointPair, V v);

    @javax.annotation.CheckForNull
    V putEdgeValue(N n, N n2, V v);

    @javax.annotation.CheckForNull
    V removeEdge(com.google.common.graph.EndpointPair<N> endpointPair);

    @javax.annotation.CheckForNull
    V removeEdge(N n, N n2);

    boolean removeNode(N n);
}
