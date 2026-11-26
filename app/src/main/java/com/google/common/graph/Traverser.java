package com.google.common.graph;

/* JADX INFO: loaded from: classes2.dex */
@com.google.errorprone.annotations.DoNotMock("Call forGraph or forTree, passing a lambda or a Graph with the desired edges (built with GraphBuilder)")
@com.google.common.graph.ElementTypesAreNonnullByDefault
public abstract class Traverser<N> {
    private final com.google.common.graph.SuccessorsFunction<N> successorFunction;

    private enum InsertionOrder {
        FRONT { // from class: com.google.common.graph.Traverser.InsertionOrder.1
            @Override // com.google.common.graph.Traverser.InsertionOrder
            <T> void insertInto(java.util.Deque<T> deque, T t) {
                deque.addFirst(t);
            }
        },
        BACK { // from class: com.google.common.graph.Traverser.InsertionOrder.2
            @Override // com.google.common.graph.Traverser.InsertionOrder
            <T> void insertInto(java.util.Deque<T> deque, T t) {
                deque.addLast(t);
            }
        };

        abstract <T> void insertInto(java.util.Deque<T> deque, T t);
    }

    abstract com.google.common.graph.Traverser.Traversal<N> newTraversal();

    private Traverser(com.google.common.graph.SuccessorsFunction<N> successorsFunction) {
        this.successorFunction = (com.google.common.graph.SuccessorsFunction) com.google.common.base.Preconditions.checkNotNull(successorsFunction);
    }

    public static <N> com.google.common.graph.Traverser<N> forGraph(final com.google.common.graph.SuccessorsFunction<N> successorsFunction) {
        return new com.google.common.graph.Traverser<N>(successorsFunction) { // from class: com.google.common.graph.Traverser.1
            @Override // com.google.common.graph.Traverser
            com.google.common.graph.Traverser.Traversal<N> newTraversal() {
                return com.google.common.graph.Traverser.Traversal.inGraph(successorsFunction);
            }
        };
    }

    public static <N> com.google.common.graph.Traverser<N> forTree(final com.google.common.graph.SuccessorsFunction<N> successorsFunction) {
        if (successorsFunction instanceof com.google.common.graph.BaseGraph) {
            com.google.common.base.Preconditions.checkArgument(((com.google.common.graph.BaseGraph) successorsFunction).isDirected(), "Undirected graphs can never be trees.");
        }
        if (successorsFunction instanceof com.google.common.graph.Network) {
            com.google.common.base.Preconditions.checkArgument(((com.google.common.graph.Network) successorsFunction).isDirected(), "Undirected networks can never be trees.");
        }
        return new com.google.common.graph.Traverser<N>(successorsFunction) { // from class: com.google.common.graph.Traverser.2
            @Override // com.google.common.graph.Traverser
            com.google.common.graph.Traverser.Traversal<N> newTraversal() {
                return com.google.common.graph.Traverser.Traversal.inTree(successorsFunction);
            }
        };
    }

    public final java.lang.Iterable<N> breadthFirst(N n) {
        return breadthFirst((java.lang.Iterable) com.google.common.collect.ImmutableSet.of(n));
    }

    public final java.lang.Iterable<N> breadthFirst(java.lang.Iterable<? extends N> iterable) {
        final com.google.common.collect.ImmutableSet<N> immutableSetValidate = validate(iterable);
        return new java.lang.Iterable<N>() { // from class: com.google.common.graph.Traverser.3
            @Override // java.lang.Iterable
            public java.util.Iterator<N> iterator() {
                return com.google.common.graph.Traverser.this.newTraversal().breadthFirst(immutableSetValidate.iterator());
            }
        };
    }

    public final java.lang.Iterable<N> depthFirstPreOrder(N n) {
        return depthFirstPreOrder((java.lang.Iterable) com.google.common.collect.ImmutableSet.of(n));
    }

    public final java.lang.Iterable<N> depthFirstPreOrder(java.lang.Iterable<? extends N> iterable) {
        final com.google.common.collect.ImmutableSet<N> immutableSetValidate = validate(iterable);
        return new java.lang.Iterable<N>() { // from class: com.google.common.graph.Traverser.4
            @Override // java.lang.Iterable
            public java.util.Iterator<N> iterator() {
                return com.google.common.graph.Traverser.this.newTraversal().preOrder(immutableSetValidate.iterator());
            }
        };
    }

    public final java.lang.Iterable<N> depthFirstPostOrder(N n) {
        return depthFirstPostOrder((java.lang.Iterable) com.google.common.collect.ImmutableSet.of(n));
    }

    public final java.lang.Iterable<N> depthFirstPostOrder(java.lang.Iterable<? extends N> iterable) {
        final com.google.common.collect.ImmutableSet<N> immutableSetValidate = validate(iterable);
        return new java.lang.Iterable<N>() { // from class: com.google.common.graph.Traverser.5
            @Override // java.lang.Iterable
            public java.util.Iterator<N> iterator() {
                return com.google.common.graph.Traverser.this.newTraversal().postOrder(immutableSetValidate.iterator());
            }
        };
    }

    private com.google.common.collect.ImmutableSet<N> validate(java.lang.Iterable<? extends N> iterable) {
        com.google.common.collect.ImmutableSet<N> immutableSetCopyOf = com.google.common.collect.ImmutableSet.copyOf(iterable);
        com.google.common.collect.UnmodifiableIterator<N> it = immutableSetCopyOf.iterator();
        while (it.hasNext()) {
            this.successorFunction.successors(it.next());
        }
        return immutableSetCopyOf;
    }

    private static abstract class Traversal<N> {
        final com.google.common.graph.SuccessorsFunction<N> successorFunction;

        @javax.annotation.CheckForNull
        abstract N visitNext(java.util.Deque<java.util.Iterator<? extends N>> deque);

        Traversal(com.google.common.graph.SuccessorsFunction<N> successorsFunction) {
            this.successorFunction = successorsFunction;
        }

        static <N> com.google.common.graph.Traverser.Traversal<N> inGraph(com.google.common.graph.SuccessorsFunction<N> successorsFunction) {
            final java.util.HashSet hashSet = new java.util.HashSet();
            return new com.google.common.graph.Traverser.Traversal<N>(successorsFunction) { // from class: com.google.common.graph.Traverser.Traversal.1
                @Override // com.google.common.graph.Traverser.Traversal
                @javax.annotation.CheckForNull
                N visitNext(java.util.Deque<java.util.Iterator<? extends N>> deque) {
                    java.util.Iterator<? extends N> first = deque.getFirst();
                    while (first.hasNext()) {
                        N next = first.next();
                        java.util.Objects.requireNonNull(next);
                        if (hashSet.add(next)) {
                            return next;
                        }
                    }
                    deque.removeFirst();
                    return null;
                }
            };
        }

        static <N> com.google.common.graph.Traverser.Traversal<N> inTree(com.google.common.graph.SuccessorsFunction<N> successorsFunction) {
            return new com.google.common.graph.Traverser.Traversal<N>(successorsFunction) { // from class: com.google.common.graph.Traverser.Traversal.2
                @Override // com.google.common.graph.Traverser.Traversal
                @javax.annotation.CheckForNull
                N visitNext(java.util.Deque<java.util.Iterator<? extends N>> deque) {
                    java.util.Iterator<? extends N> first = deque.getFirst();
                    if (first.hasNext()) {
                        return (N) com.google.common.base.Preconditions.checkNotNull(first.next());
                    }
                    deque.removeFirst();
                    return null;
                }
            };
        }

        final java.util.Iterator<N> breadthFirst(java.util.Iterator<? extends N> it) {
            return topDown(it, com.google.common.graph.Traverser.InsertionOrder.BACK);
        }

        final java.util.Iterator<N> preOrder(java.util.Iterator<? extends N> it) {
            return topDown(it, com.google.common.graph.Traverser.InsertionOrder.FRONT);
        }

        private java.util.Iterator<N> topDown(java.util.Iterator<? extends N> it, final com.google.common.graph.Traverser.InsertionOrder insertionOrder) {
            final java.util.ArrayDeque arrayDeque = new java.util.ArrayDeque();
            arrayDeque.add(it);
            return new com.google.common.collect.AbstractIterator<N>() { // from class: com.google.common.graph.Traverser.Traversal.3
                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // com.google.common.collect.AbstractIterator
                @javax.annotation.CheckForNull
                protected N computeNext() {
                    do {
                        N n = (N) com.google.common.graph.Traverser.Traversal.this.visitNext(arrayDeque);
                        if (n != null) {
                            java.util.Iterator<? extends N> it2 = com.google.common.graph.Traverser.Traversal.this.successorFunction.successors(n).iterator();
                            if (it2.hasNext()) {
                                insertionOrder.insertInto(arrayDeque, it2);
                            }
                            return n;
                        }
                    } while (!arrayDeque.isEmpty());
                    return endOfData();
                }
            };
        }

        final java.util.Iterator<N> postOrder(java.util.Iterator<? extends N> it) {
            final java.util.ArrayDeque arrayDeque = new java.util.ArrayDeque();
            final java.util.ArrayDeque arrayDeque2 = new java.util.ArrayDeque();
            arrayDeque2.add(it);
            return new com.google.common.collect.AbstractIterator<N>() { // from class: com.google.common.graph.Traverser.Traversal.4
                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // com.google.common.collect.AbstractIterator
                @javax.annotation.CheckForNull
                protected N computeNext() {
                    while (true) {
                        N n = (N) com.google.common.graph.Traverser.Traversal.this.visitNext(arrayDeque2);
                        if (n != null) {
                            java.util.Iterator<? extends N> it2 = com.google.common.graph.Traverser.Traversal.this.successorFunction.successors(n).iterator();
                            if (!it2.hasNext()) {
                                return n;
                            }
                            arrayDeque2.addFirst(it2);
                            arrayDeque.push(n);
                        } else {
                            if (!arrayDeque.isEmpty()) {
                                return (N) arrayDeque.pop();
                            }
                            return endOfData();
                        }
                    }
                }
            };
        }
    }
}
