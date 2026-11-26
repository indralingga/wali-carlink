package com.google.common.graph;

/* JADX INFO: loaded from: classes2.dex */
@com.google.errorprone.annotations.Immutable(containerOf = {"N"})
@com.google.common.graph.ElementTypesAreNonnullByDefault
public abstract class EndpointPair<N> implements java.lang.Iterable<N> {
    private final N nodeU;
    private final N nodeV;

    public abstract boolean equals(@javax.annotation.CheckForNull java.lang.Object obj);

    public abstract int hashCode();

    public abstract boolean isOrdered();

    public final N nodeU() {
        return this.nodeU;
    }

    public final N nodeV() {
        return this.nodeV;
    }

    public abstract N source();

    public abstract N target();

    private EndpointPair(N n, N n2) {
        this.nodeU = (N) com.google.common.base.Preconditions.checkNotNull(n);
        this.nodeV = (N) com.google.common.base.Preconditions.checkNotNull(n2);
    }

    public static <N> com.google.common.graph.EndpointPair<N> ordered(N n, N n2) {
        return new com.google.common.graph.EndpointPair.Ordered(n, n2);
    }

    public static <N> com.google.common.graph.EndpointPair<N> unordered(N n, N n2) {
        return new com.google.common.graph.EndpointPair.Unordered(n2, n);
    }

    static <N> com.google.common.graph.EndpointPair<N> of(com.google.common.graph.Graph<?> graph, N n, N n2) {
        return graph.isDirected() ? ordered(n, n2) : unordered(n, n2);
    }

    static <N> com.google.common.graph.EndpointPair<N> of(com.google.common.graph.Network<?, ?> network, N n, N n2) {
        return network.isDirected() ? ordered(n, n2) : unordered(n, n2);
    }

    public final N adjacentNode(N n) {
        if (n.equals(this.nodeU)) {
            return this.nodeV;
        }
        if (n.equals(this.nodeV)) {
            return this.nodeU;
        }
        java.lang.String strValueOf = java.lang.String.valueOf(this);
        java.lang.String strValueOf2 = java.lang.String.valueOf(n);
        throw new java.lang.IllegalArgumentException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 36 + java.lang.String.valueOf(strValueOf2).length()).append("EndpointPair ").append(strValueOf).append(" does not contain node ").append(strValueOf2).toString());
    }

    @Override // java.lang.Iterable
    public final com.google.common.collect.UnmodifiableIterator<N> iterator() {
        return com.google.common.collect.Iterators.forArray(this.nodeU, this.nodeV);
    }

    private static final class Ordered<N> extends com.google.common.graph.EndpointPair<N> {
        @Override // com.google.common.graph.EndpointPair
        public boolean isOrdered() {
            return true;
        }

        @Override // com.google.common.graph.EndpointPair, java.lang.Iterable
        public /* bridge */ /* synthetic */ java.util.Iterator iterator() {
            return super.iterator();
        }

        private Ordered(N n, N n2) {
            super(n, n2);
        }

        @Override // com.google.common.graph.EndpointPair
        public N source() {
            return nodeU();
        }

        @Override // com.google.common.graph.EndpointPair
        public N target() {
            return nodeV();
        }

        @Override // com.google.common.graph.EndpointPair
        public boolean equals(@javax.annotation.CheckForNull java.lang.Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof com.google.common.graph.EndpointPair)) {
                return false;
            }
            com.google.common.graph.EndpointPair endpointPair = (com.google.common.graph.EndpointPair) obj;
            if (isOrdered() != endpointPair.isOrdered()) {
                return false;
            }
            return source().equals(endpointPair.source()) && target().equals(endpointPair.target());
        }

        @Override // com.google.common.graph.EndpointPair
        public int hashCode() {
            return com.google.common.base.Objects.hashCode(source(), target());
        }

        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(source());
            java.lang.String strValueOf2 = java.lang.String.valueOf(target());
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 6 + java.lang.String.valueOf(strValueOf2).length()).append("<").append(strValueOf).append(" -> ").append(strValueOf2).append(">").toString();
        }
    }

    private static final class Unordered<N> extends com.google.common.graph.EndpointPair<N> {
        @Override // com.google.common.graph.EndpointPair
        public boolean isOrdered() {
            return false;
        }

        @Override // com.google.common.graph.EndpointPair, java.lang.Iterable
        public /* bridge */ /* synthetic */ java.util.Iterator iterator() {
            return super.iterator();
        }

        private Unordered(N n, N n2) {
            super(n, n2);
        }

        @Override // com.google.common.graph.EndpointPair
        public N source() {
            throw new java.lang.UnsupportedOperationException("Cannot call source()/target() on a EndpointPair from an undirected graph. Consider calling adjacentNode(node) if you already have a node, or nodeU()/nodeV() if you don't.");
        }

        @Override // com.google.common.graph.EndpointPair
        public N target() {
            throw new java.lang.UnsupportedOperationException("Cannot call source()/target() on a EndpointPair from an undirected graph. Consider calling adjacentNode(node) if you already have a node, or nodeU()/nodeV() if you don't.");
        }

        @Override // com.google.common.graph.EndpointPair
        public boolean equals(@javax.annotation.CheckForNull java.lang.Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof com.google.common.graph.EndpointPair)) {
                return false;
            }
            com.google.common.graph.EndpointPair endpointPair = (com.google.common.graph.EndpointPair) obj;
            if (isOrdered() != endpointPair.isOrdered()) {
                return false;
            }
            if (nodeU().equals(endpointPair.nodeU())) {
                return nodeV().equals(endpointPair.nodeV());
            }
            return nodeU().equals(endpointPair.nodeV()) && nodeV().equals(endpointPair.nodeU());
        }

        @Override // com.google.common.graph.EndpointPair
        public int hashCode() {
            return nodeU().hashCode() + nodeV().hashCode();
        }

        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(nodeU());
            java.lang.String strValueOf2 = java.lang.String.valueOf(nodeV());
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 4 + java.lang.String.valueOf(strValueOf2).length()).append("[").append(strValueOf).append(", ").append(strValueOf2).append("]").toString();
        }
    }
}
