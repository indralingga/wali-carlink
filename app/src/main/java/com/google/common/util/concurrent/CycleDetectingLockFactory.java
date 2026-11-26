package com.google.common.util.concurrent;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.util.concurrent.ElementTypesAreNonnullByDefault
public class CycleDetectingLockFactory {
    final com.google.common.util.concurrent.CycleDetectingLockFactory.Policy policy;
    private static final java.util.concurrent.ConcurrentMap<java.lang.Class<? extends java.lang.Enum<?>>, java.util.Map<? extends java.lang.Enum<?>, com.google.common.util.concurrent.CycleDetectingLockFactory.LockGraphNode>> lockGraphNodesPerType = new com.google.common.collect.MapMaker().weakKeys().makeMap();
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(com.google.common.util.concurrent.CycleDetectingLockFactory.class.getName());
    private static final java.lang.ThreadLocal<java.util.ArrayList<com.google.common.util.concurrent.CycleDetectingLockFactory.LockGraphNode>> acquiredLocks = new java.lang.ThreadLocal<java.util.ArrayList<com.google.common.util.concurrent.CycleDetectingLockFactory.LockGraphNode>>() { // from class: com.google.common.util.concurrent.CycleDetectingLockFactory.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        public java.util.ArrayList<com.google.common.util.concurrent.CycleDetectingLockFactory.LockGraphNode> initialValue() {
            return com.google.common.collect.Lists.newArrayListWithCapacity(3);
        }
    };

    private interface CycleDetectingLock {
        com.google.common.util.concurrent.CycleDetectingLockFactory.LockGraphNode getLockGraphNode();

        boolean isAcquiredByCurrentThread();
    }

    public enum Policies implements com.google.common.util.concurrent.CycleDetectingLockFactory.Policy {
        THROW { // from class: com.google.common.util.concurrent.CycleDetectingLockFactory.Policies.1
            @Override // com.google.common.util.concurrent.CycleDetectingLockFactory.Policy
            public void handlePotentialDeadlock(com.google.common.util.concurrent.CycleDetectingLockFactory.PotentialDeadlockException potentialDeadlockException) {
                throw potentialDeadlockException;
            }
        },
        WARN { // from class: com.google.common.util.concurrent.CycleDetectingLockFactory.Policies.2
            @Override // com.google.common.util.concurrent.CycleDetectingLockFactory.Policy
            public void handlePotentialDeadlock(com.google.common.util.concurrent.CycleDetectingLockFactory.PotentialDeadlockException potentialDeadlockException) {
                com.google.common.util.concurrent.CycleDetectingLockFactory.logger.log(java.util.logging.Level.SEVERE, "Detected potential deadlock", (java.lang.Throwable) potentialDeadlockException);
            }
        },
        DISABLED { // from class: com.google.common.util.concurrent.CycleDetectingLockFactory.Policies.3
            @Override // com.google.common.util.concurrent.CycleDetectingLockFactory.Policy
            public void handlePotentialDeadlock(com.google.common.util.concurrent.CycleDetectingLockFactory.PotentialDeadlockException potentialDeadlockException) {
            }
        }
    }

    public interface Policy {
        void handlePotentialDeadlock(com.google.common.util.concurrent.CycleDetectingLockFactory.PotentialDeadlockException potentialDeadlockException);
    }

    public static com.google.common.util.concurrent.CycleDetectingLockFactory newInstance(com.google.common.util.concurrent.CycleDetectingLockFactory.Policy policy) {
        return new com.google.common.util.concurrent.CycleDetectingLockFactory(policy);
    }

    public java.util.concurrent.locks.ReentrantLock newReentrantLock(java.lang.String str) {
        return newReentrantLock(str, false);
    }

    public java.util.concurrent.locks.ReentrantLock newReentrantLock(java.lang.String str, boolean z) {
        if (this.policy == com.google.common.util.concurrent.CycleDetectingLockFactory.Policies.DISABLED) {
            return new java.util.concurrent.locks.ReentrantLock(z);
        }
        return new com.google.common.util.concurrent.CycleDetectingLockFactory.CycleDetectingReentrantLock(new com.google.common.util.concurrent.CycleDetectingLockFactory.LockGraphNode(str), z);
    }

    public java.util.concurrent.locks.ReentrantReadWriteLock newReentrantReadWriteLock(java.lang.String str) {
        return newReentrantReadWriteLock(str, false);
    }

    public java.util.concurrent.locks.ReentrantReadWriteLock newReentrantReadWriteLock(java.lang.String str, boolean z) {
        if (this.policy == com.google.common.util.concurrent.CycleDetectingLockFactory.Policies.DISABLED) {
            return new java.util.concurrent.locks.ReentrantReadWriteLock(z);
        }
        return new com.google.common.util.concurrent.CycleDetectingLockFactory.CycleDetectingReentrantReadWriteLock(new com.google.common.util.concurrent.CycleDetectingLockFactory.LockGraphNode(str), z);
    }

    public static <E extends java.lang.Enum<E>> com.google.common.util.concurrent.CycleDetectingLockFactory.WithExplicitOrdering<E> newInstanceWithExplicitOrdering(java.lang.Class<E> cls, com.google.common.util.concurrent.CycleDetectingLockFactory.Policy policy) {
        com.google.common.base.Preconditions.checkNotNull(cls);
        com.google.common.base.Preconditions.checkNotNull(policy);
        return new com.google.common.util.concurrent.CycleDetectingLockFactory.WithExplicitOrdering<>(policy, getOrCreateNodes(cls));
    }

    private static <E extends java.lang.Enum<E>> java.util.Map<? extends E, com.google.common.util.concurrent.CycleDetectingLockFactory.LockGraphNode> getOrCreateNodes(java.lang.Class<E> cls) {
        java.util.concurrent.ConcurrentMap<java.lang.Class<? extends java.lang.Enum<?>>, java.util.Map<? extends java.lang.Enum<?>, com.google.common.util.concurrent.CycleDetectingLockFactory.LockGraphNode>> concurrentMap = lockGraphNodesPerType;
        java.util.Map<? extends E, com.google.common.util.concurrent.CycleDetectingLockFactory.LockGraphNode> map = (java.util.Map) concurrentMap.get(cls);
        if (map != null) {
            return map;
        }
        java.util.Map<? extends java.lang.Enum<?>, com.google.common.util.concurrent.CycleDetectingLockFactory.LockGraphNode> mapCreateNodes = createNodes(cls);
        return (java.util.Map) com.google.common.base.MoreObjects.firstNonNull(concurrentMap.putIfAbsent(cls, mapCreateNodes), mapCreateNodes);
    }

    static <E extends java.lang.Enum<E>> java.util.Map<E, com.google.common.util.concurrent.CycleDetectingLockFactory.LockGraphNode> createNodes(java.lang.Class<E> cls) {
        java.util.EnumMap enumMapNewEnumMap = com.google.common.collect.Maps.newEnumMap(cls);
        E[] enumConstants = cls.getEnumConstants();
        int length = enumConstants.length;
        java.util.ArrayList arrayListNewArrayListWithCapacity = com.google.common.collect.Lists.newArrayListWithCapacity(length);
        int i = 0;
        for (E e : enumConstants) {
            com.google.common.util.concurrent.CycleDetectingLockFactory.LockGraphNode lockGraphNode = new com.google.common.util.concurrent.CycleDetectingLockFactory.LockGraphNode(getLockName(e));
            arrayListNewArrayListWithCapacity.add(lockGraphNode);
            enumMapNewEnumMap.put(e, lockGraphNode);
        }
        for (int i2 = 1; i2 < length; i2++) {
            ((com.google.common.util.concurrent.CycleDetectingLockFactory.LockGraphNode) arrayListNewArrayListWithCapacity.get(i2)).checkAcquiredLocks(com.google.common.util.concurrent.CycleDetectingLockFactory.Policies.THROW, arrayListNewArrayListWithCapacity.subList(0, i2));
        }
        while (i < length - 1) {
            i++;
            ((com.google.common.util.concurrent.CycleDetectingLockFactory.LockGraphNode) arrayListNewArrayListWithCapacity.get(i)).checkAcquiredLocks(com.google.common.util.concurrent.CycleDetectingLockFactory.Policies.DISABLED, arrayListNewArrayListWithCapacity.subList(i, length));
        }
        return java.util.Collections.unmodifiableMap(enumMapNewEnumMap);
    }

    private static java.lang.String getLockName(java.lang.Enum<?> r3) {
        java.lang.String simpleName = r3.getDeclaringClass().getSimpleName();
        java.lang.String strName = r3.name();
        return new java.lang.StringBuilder(java.lang.String.valueOf(simpleName).length() + 1 + java.lang.String.valueOf(strName).length()).append(simpleName).append(".").append(strName).toString();
    }

    public static final class WithExplicitOrdering<E extends java.lang.Enum<E>> extends com.google.common.util.concurrent.CycleDetectingLockFactory {
        private final java.util.Map<E, com.google.common.util.concurrent.CycleDetectingLockFactory.LockGraphNode> lockGraphNodes;

        WithExplicitOrdering(com.google.common.util.concurrent.CycleDetectingLockFactory.Policy policy, java.util.Map<E, com.google.common.util.concurrent.CycleDetectingLockFactory.LockGraphNode> map) {
            super(policy);
            this.lockGraphNodes = map;
        }

        public java.util.concurrent.locks.ReentrantLock newReentrantLock(E e) {
            return newReentrantLock((java.lang.Enum) e, false);
        }

        public java.util.concurrent.locks.ReentrantLock newReentrantLock(E e, boolean z) {
            if (this.policy == com.google.common.util.concurrent.CycleDetectingLockFactory.Policies.DISABLED) {
                return new java.util.concurrent.locks.ReentrantLock(z);
            }
            return new com.google.common.util.concurrent.CycleDetectingLockFactory.CycleDetectingReentrantLock((com.google.common.util.concurrent.CycleDetectingLockFactory.LockGraphNode) java.util.Objects.requireNonNull(this.lockGraphNodes.get(e)), z);
        }

        public java.util.concurrent.locks.ReentrantReadWriteLock newReentrantReadWriteLock(E e) {
            return newReentrantReadWriteLock((java.lang.Enum) e, false);
        }

        public java.util.concurrent.locks.ReentrantReadWriteLock newReentrantReadWriteLock(E e, boolean z) {
            if (this.policy == com.google.common.util.concurrent.CycleDetectingLockFactory.Policies.DISABLED) {
                return new java.util.concurrent.locks.ReentrantReadWriteLock(z);
            }
            return new com.google.common.util.concurrent.CycleDetectingLockFactory.CycleDetectingReentrantReadWriteLock((com.google.common.util.concurrent.CycleDetectingLockFactory.LockGraphNode) java.util.Objects.requireNonNull(this.lockGraphNodes.get(e)), z);
        }
    }

    private CycleDetectingLockFactory(com.google.common.util.concurrent.CycleDetectingLockFactory.Policy policy) {
        this.policy = (com.google.common.util.concurrent.CycleDetectingLockFactory.Policy) com.google.common.base.Preconditions.checkNotNull(policy);
    }

    private static class ExampleStackTrace extends java.lang.IllegalStateException {
        static final java.lang.StackTraceElement[] EMPTY_STACK_TRACE = new java.lang.StackTraceElement[0];
        static final com.google.common.collect.ImmutableSet<java.lang.String> EXCLUDED_CLASS_NAMES = com.google.common.collect.ImmutableSet.of(com.google.common.util.concurrent.CycleDetectingLockFactory.class.getName(), com.google.common.util.concurrent.CycleDetectingLockFactory.ExampleStackTrace.class.getName(), com.google.common.util.concurrent.CycleDetectingLockFactory.LockGraphNode.class.getName());

        /* JADX WARN: Illegal instructions before constructor call */
        ExampleStackTrace(com.google.common.util.concurrent.CycleDetectingLockFactory.LockGraphNode lockGraphNode, com.google.common.util.concurrent.CycleDetectingLockFactory.LockGraphNode lockGraphNode2) {
            java.lang.String lockName = lockGraphNode.getLockName();
            java.lang.String lockName2 = lockGraphNode2.getLockName();
            super(new java.lang.StringBuilder(java.lang.String.valueOf(lockName).length() + 4 + java.lang.String.valueOf(lockName2).length()).append(lockName).append(" -> ").append(lockName2).toString());
            java.lang.StackTraceElement[] stackTrace = getStackTrace();
            int length = stackTrace.length;
            for (int i = 0; i < length; i++) {
                if (com.google.common.util.concurrent.CycleDetectingLockFactory.WithExplicitOrdering.class.getName().equals(stackTrace[i].getClassName())) {
                    setStackTrace(EMPTY_STACK_TRACE);
                    return;
                } else {
                    if (!EXCLUDED_CLASS_NAMES.contains(stackTrace[i].getClassName())) {
                        setStackTrace((java.lang.StackTraceElement[]) java.util.Arrays.copyOfRange(stackTrace, i, length));
                        return;
                    }
                }
            }
        }
    }

    public static final class PotentialDeadlockException extends com.google.common.util.concurrent.CycleDetectingLockFactory.ExampleStackTrace {
        private final com.google.common.util.concurrent.CycleDetectingLockFactory.ExampleStackTrace conflictingStackTrace;

        public com.google.common.util.concurrent.CycleDetectingLockFactory.ExampleStackTrace getConflictingStackTrace() {
            return this.conflictingStackTrace;
        }

        private PotentialDeadlockException(com.google.common.util.concurrent.CycleDetectingLockFactory.LockGraphNode lockGraphNode, com.google.common.util.concurrent.CycleDetectingLockFactory.LockGraphNode lockGraphNode2, com.google.common.util.concurrent.CycleDetectingLockFactory.ExampleStackTrace exampleStackTrace) {
            super(lockGraphNode, lockGraphNode2);
            this.conflictingStackTrace = exampleStackTrace;
            initCause(exampleStackTrace);
        }

        @Override // java.lang.Throwable
        public java.lang.String getMessage() {
            java.lang.StringBuilder sb = new java.lang.StringBuilder((java.lang.String) java.util.Objects.requireNonNull(super.getMessage()));
            for (java.lang.Throwable cause = this.conflictingStackTrace; cause != null; cause = cause.getCause()) {
                sb.append(", ").append(cause.getMessage());
            }
            return sb.toString();
        }
    }

    private static class LockGraphNode {
        final java.util.Map<com.google.common.util.concurrent.CycleDetectingLockFactory.LockGraphNode, com.google.common.util.concurrent.CycleDetectingLockFactory.ExampleStackTrace> allowedPriorLocks = new com.google.common.collect.MapMaker().weakKeys().makeMap();
        final java.util.Map<com.google.common.util.concurrent.CycleDetectingLockFactory.LockGraphNode, com.google.common.util.concurrent.CycleDetectingLockFactory.PotentialDeadlockException> disallowedPriorLocks = new com.google.common.collect.MapMaker().weakKeys().makeMap();
        final java.lang.String lockName;

        java.lang.String getLockName() {
            return this.lockName;
        }

        LockGraphNode(java.lang.String str) {
            this.lockName = (java.lang.String) com.google.common.base.Preconditions.checkNotNull(str);
        }

        void checkAcquiredLocks(com.google.common.util.concurrent.CycleDetectingLockFactory.Policy policy, java.util.List<com.google.common.util.concurrent.CycleDetectingLockFactory.LockGraphNode> list) {
            java.util.Iterator<com.google.common.util.concurrent.CycleDetectingLockFactory.LockGraphNode> it = list.iterator();
            while (it.hasNext()) {
                checkAcquiredLock(policy, it.next());
            }
        }

        void checkAcquiredLock(com.google.common.util.concurrent.CycleDetectingLockFactory.Policy policy, com.google.common.util.concurrent.CycleDetectingLockFactory.LockGraphNode lockGraphNode) {
            com.google.common.base.Preconditions.checkState(this != lockGraphNode, "Attempted to acquire multiple locks with the same rank %s", lockGraphNode.getLockName());
            if (this.allowedPriorLocks.containsKey(lockGraphNode)) {
                return;
            }
            com.google.common.util.concurrent.CycleDetectingLockFactory.PotentialDeadlockException potentialDeadlockException = this.disallowedPriorLocks.get(lockGraphNode);
            if (potentialDeadlockException != null) {
                policy.handlePotentialDeadlock(new com.google.common.util.concurrent.CycleDetectingLockFactory.PotentialDeadlockException(lockGraphNode, this, potentialDeadlockException.getConflictingStackTrace()));
                return;
            }
            com.google.common.util.concurrent.CycleDetectingLockFactory.ExampleStackTrace exampleStackTraceFindPathTo = lockGraphNode.findPathTo(this, com.google.common.collect.Sets.newIdentityHashSet());
            if (exampleStackTraceFindPathTo == null) {
                this.allowedPriorLocks.put(lockGraphNode, new com.google.common.util.concurrent.CycleDetectingLockFactory.ExampleStackTrace(lockGraphNode, this));
                return;
            }
            com.google.common.util.concurrent.CycleDetectingLockFactory.PotentialDeadlockException potentialDeadlockException2 = new com.google.common.util.concurrent.CycleDetectingLockFactory.PotentialDeadlockException(lockGraphNode, this, exampleStackTraceFindPathTo);
            this.disallowedPriorLocks.put(lockGraphNode, potentialDeadlockException2);
            policy.handlePotentialDeadlock(potentialDeadlockException2);
        }

        @javax.annotation.CheckForNull
        private com.google.common.util.concurrent.CycleDetectingLockFactory.ExampleStackTrace findPathTo(com.google.common.util.concurrent.CycleDetectingLockFactory.LockGraphNode lockGraphNode, java.util.Set<com.google.common.util.concurrent.CycleDetectingLockFactory.LockGraphNode> set) {
            if (!set.add(this)) {
                return null;
            }
            com.google.common.util.concurrent.CycleDetectingLockFactory.ExampleStackTrace exampleStackTrace = this.allowedPriorLocks.get(lockGraphNode);
            if (exampleStackTrace != null) {
                return exampleStackTrace;
            }
            for (java.util.Map.Entry<com.google.common.util.concurrent.CycleDetectingLockFactory.LockGraphNode, com.google.common.util.concurrent.CycleDetectingLockFactory.ExampleStackTrace> entry : this.allowedPriorLocks.entrySet()) {
                com.google.common.util.concurrent.CycleDetectingLockFactory.LockGraphNode key = entry.getKey();
                com.google.common.util.concurrent.CycleDetectingLockFactory.ExampleStackTrace exampleStackTraceFindPathTo = key.findPathTo(lockGraphNode, set);
                if (exampleStackTraceFindPathTo != null) {
                    com.google.common.util.concurrent.CycleDetectingLockFactory.ExampleStackTrace exampleStackTrace2 = new com.google.common.util.concurrent.CycleDetectingLockFactory.ExampleStackTrace(key, this);
                    exampleStackTrace2.setStackTrace(entry.getValue().getStackTrace());
                    exampleStackTrace2.initCause(exampleStackTraceFindPathTo);
                    return exampleStackTrace2;
                }
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aboutToAcquire(com.google.common.util.concurrent.CycleDetectingLockFactory.CycleDetectingLock cycleDetectingLock) {
        if (cycleDetectingLock.isAcquiredByCurrentThread()) {
            return;
        }
        java.util.ArrayList<com.google.common.util.concurrent.CycleDetectingLockFactory.LockGraphNode> arrayList = acquiredLocks.get();
        com.google.common.util.concurrent.CycleDetectingLockFactory.LockGraphNode lockGraphNode = cycleDetectingLock.getLockGraphNode();
        lockGraphNode.checkAcquiredLocks(this.policy, arrayList);
        arrayList.add(lockGraphNode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lockStateChanged(com.google.common.util.concurrent.CycleDetectingLockFactory.CycleDetectingLock cycleDetectingLock) {
        if (cycleDetectingLock.isAcquiredByCurrentThread()) {
            return;
        }
        java.util.ArrayList<com.google.common.util.concurrent.CycleDetectingLockFactory.LockGraphNode> arrayList = acquiredLocks.get();
        com.google.common.util.concurrent.CycleDetectingLockFactory.LockGraphNode lockGraphNode = cycleDetectingLock.getLockGraphNode();
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == lockGraphNode) {
                arrayList.remove(size);
                return;
            }
        }
    }

    final class CycleDetectingReentrantLock extends java.util.concurrent.locks.ReentrantLock implements com.google.common.util.concurrent.CycleDetectingLockFactory.CycleDetectingLock {
        private final com.google.common.util.concurrent.CycleDetectingLockFactory.LockGraphNode lockGraphNode;

        @Override // com.google.common.util.concurrent.CycleDetectingLockFactory.CycleDetectingLock
        public com.google.common.util.concurrent.CycleDetectingLockFactory.LockGraphNode getLockGraphNode() {
            return this.lockGraphNode;
        }

        private CycleDetectingReentrantLock(com.google.common.util.concurrent.CycleDetectingLockFactory.LockGraphNode lockGraphNode, boolean z) {
            super(z);
            this.lockGraphNode = (com.google.common.util.concurrent.CycleDetectingLockFactory.LockGraphNode) com.google.common.base.Preconditions.checkNotNull(lockGraphNode);
        }

        @Override // com.google.common.util.concurrent.CycleDetectingLockFactory.CycleDetectingLock
        public boolean isAcquiredByCurrentThread() {
            return isHeldByCurrentThread();
        }

        @Override // java.util.concurrent.locks.ReentrantLock, java.util.concurrent.locks.Lock
        public void lock() {
            com.google.common.util.concurrent.CycleDetectingLockFactory.this.aboutToAcquire(this);
            try {
                super.lock();
            } finally {
                com.google.common.util.concurrent.CycleDetectingLockFactory.lockStateChanged(this);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantLock, java.util.concurrent.locks.Lock
        public void lockInterruptibly() throws java.lang.InterruptedException {
            com.google.common.util.concurrent.CycleDetectingLockFactory.this.aboutToAcquire(this);
            try {
                super.lockInterruptibly();
            } finally {
                com.google.common.util.concurrent.CycleDetectingLockFactory.lockStateChanged(this);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantLock, java.util.concurrent.locks.Lock
        public boolean tryLock() {
            com.google.common.util.concurrent.CycleDetectingLockFactory.this.aboutToAcquire(this);
            try {
                return super.tryLock();
            } finally {
                com.google.common.util.concurrent.CycleDetectingLockFactory.lockStateChanged(this);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantLock, java.util.concurrent.locks.Lock
        public boolean tryLock(long j, java.util.concurrent.TimeUnit timeUnit) throws java.lang.InterruptedException {
            com.google.common.util.concurrent.CycleDetectingLockFactory.this.aboutToAcquire(this);
            try {
                return super.tryLock(j, timeUnit);
            } finally {
                com.google.common.util.concurrent.CycleDetectingLockFactory.lockStateChanged(this);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantLock, java.util.concurrent.locks.Lock
        public void unlock() {
            try {
                super.unlock();
            } finally {
                com.google.common.util.concurrent.CycleDetectingLockFactory.lockStateChanged(this);
            }
        }
    }

    final class CycleDetectingReentrantReadWriteLock extends java.util.concurrent.locks.ReentrantReadWriteLock implements com.google.common.util.concurrent.CycleDetectingLockFactory.CycleDetectingLock {
        private final com.google.common.util.concurrent.CycleDetectingLockFactory.LockGraphNode lockGraphNode;
        private final com.google.common.util.concurrent.CycleDetectingLockFactory.CycleDetectingReentrantReadLock readLock;
        private final com.google.common.util.concurrent.CycleDetectingLockFactory.CycleDetectingReentrantWriteLock writeLock;

        @Override // com.google.common.util.concurrent.CycleDetectingLockFactory.CycleDetectingLock
        public com.google.common.util.concurrent.CycleDetectingLockFactory.LockGraphNode getLockGraphNode() {
            return this.lockGraphNode;
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock, java.util.concurrent.locks.ReadWriteLock
        public java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock readLock() {
            return this.readLock;
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock, java.util.concurrent.locks.ReadWriteLock
        public java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock writeLock() {
            return this.writeLock;
        }

        private CycleDetectingReentrantReadWriteLock(com.google.common.util.concurrent.CycleDetectingLockFactory cycleDetectingLockFactory, com.google.common.util.concurrent.CycleDetectingLockFactory.LockGraphNode lockGraphNode, boolean z) {
            super(z);
            this.readLock = cycleDetectingLockFactory.new CycleDetectingReentrantReadLock(this);
            this.writeLock = cycleDetectingLockFactory.new CycleDetectingReentrantWriteLock(this);
            this.lockGraphNode = (com.google.common.util.concurrent.CycleDetectingLockFactory.LockGraphNode) com.google.common.base.Preconditions.checkNotNull(lockGraphNode);
        }

        @Override // com.google.common.util.concurrent.CycleDetectingLockFactory.CycleDetectingLock
        public boolean isAcquiredByCurrentThread() {
            return isWriteLockedByCurrentThread() || getReadHoldCount() > 0;
        }
    }

    private class CycleDetectingReentrantReadLock extends java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock {
        final com.google.common.util.concurrent.CycleDetectingLockFactory.CycleDetectingReentrantReadWriteLock readWriteLock;

        CycleDetectingReentrantReadLock(com.google.common.util.concurrent.CycleDetectingLockFactory.CycleDetectingReentrantReadWriteLock cycleDetectingReentrantReadWriteLock) {
            super(cycleDetectingReentrantReadWriteLock);
            this.readWriteLock = cycleDetectingReentrantReadWriteLock;
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock, java.util.concurrent.locks.Lock
        public void lock() {
            com.google.common.util.concurrent.CycleDetectingLockFactory.this.aboutToAcquire(this.readWriteLock);
            try {
                super.lock();
            } finally {
                com.google.common.util.concurrent.CycleDetectingLockFactory.lockStateChanged(this.readWriteLock);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock, java.util.concurrent.locks.Lock
        public void lockInterruptibly() throws java.lang.InterruptedException {
            com.google.common.util.concurrent.CycleDetectingLockFactory.this.aboutToAcquire(this.readWriteLock);
            try {
                super.lockInterruptibly();
            } finally {
                com.google.common.util.concurrent.CycleDetectingLockFactory.lockStateChanged(this.readWriteLock);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock, java.util.concurrent.locks.Lock
        public boolean tryLock() {
            com.google.common.util.concurrent.CycleDetectingLockFactory.this.aboutToAcquire(this.readWriteLock);
            try {
                return super.tryLock();
            } finally {
                com.google.common.util.concurrent.CycleDetectingLockFactory.lockStateChanged(this.readWriteLock);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock, java.util.concurrent.locks.Lock
        public boolean tryLock(long j, java.util.concurrent.TimeUnit timeUnit) throws java.lang.InterruptedException {
            com.google.common.util.concurrent.CycleDetectingLockFactory.this.aboutToAcquire(this.readWriteLock);
            try {
                return super.tryLock(j, timeUnit);
            } finally {
                com.google.common.util.concurrent.CycleDetectingLockFactory.lockStateChanged(this.readWriteLock);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock, java.util.concurrent.locks.Lock
        public void unlock() {
            try {
                super.unlock();
            } finally {
                com.google.common.util.concurrent.CycleDetectingLockFactory.lockStateChanged(this.readWriteLock);
            }
        }
    }

    private class CycleDetectingReentrantWriteLock extends java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock {
        final com.google.common.util.concurrent.CycleDetectingLockFactory.CycleDetectingReentrantReadWriteLock readWriteLock;

        CycleDetectingReentrantWriteLock(com.google.common.util.concurrent.CycleDetectingLockFactory.CycleDetectingReentrantReadWriteLock cycleDetectingReentrantReadWriteLock) {
            super(cycleDetectingReentrantReadWriteLock);
            this.readWriteLock = cycleDetectingReentrantReadWriteLock;
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock, java.util.concurrent.locks.Lock
        public void lock() {
            com.google.common.util.concurrent.CycleDetectingLockFactory.this.aboutToAcquire(this.readWriteLock);
            try {
                super.lock();
            } finally {
                com.google.common.util.concurrent.CycleDetectingLockFactory.lockStateChanged(this.readWriteLock);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock, java.util.concurrent.locks.Lock
        public void lockInterruptibly() throws java.lang.InterruptedException {
            com.google.common.util.concurrent.CycleDetectingLockFactory.this.aboutToAcquire(this.readWriteLock);
            try {
                super.lockInterruptibly();
            } finally {
                com.google.common.util.concurrent.CycleDetectingLockFactory.lockStateChanged(this.readWriteLock);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock, java.util.concurrent.locks.Lock
        public boolean tryLock() {
            com.google.common.util.concurrent.CycleDetectingLockFactory.this.aboutToAcquire(this.readWriteLock);
            try {
                return super.tryLock();
            } finally {
                com.google.common.util.concurrent.CycleDetectingLockFactory.lockStateChanged(this.readWriteLock);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock, java.util.concurrent.locks.Lock
        public boolean tryLock(long j, java.util.concurrent.TimeUnit timeUnit) throws java.lang.InterruptedException {
            com.google.common.util.concurrent.CycleDetectingLockFactory.this.aboutToAcquire(this.readWriteLock);
            try {
                return super.tryLock(j, timeUnit);
            } finally {
                com.google.common.util.concurrent.CycleDetectingLockFactory.lockStateChanged(this.readWriteLock);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock, java.util.concurrent.locks.Lock
        public void unlock() {
            try {
                super.unlock();
            } finally {
                com.google.common.util.concurrent.CycleDetectingLockFactory.lockStateChanged(this.readWriteLock);
            }
        }
    }
}
