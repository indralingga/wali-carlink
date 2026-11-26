package com.google.common.util.concurrent;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.util.concurrent.ElementTypesAreNonnullByDefault
public final class Uninterruptibles {
    public static void awaitUninterruptibly(java.util.concurrent.CountDownLatch countDownLatch) {
        boolean z = false;
        while (true) {
            try {
                countDownLatch.await();
                break;
            } catch (java.lang.InterruptedException unused) {
                z = true;
            } catch (java.lang.Throwable th) {
                if (z) {
                    java.lang.Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            java.lang.Thread.currentThread().interrupt();
        }
    }

    public static boolean awaitUninterruptibly(java.util.concurrent.CountDownLatch countDownLatch, long j, java.util.concurrent.TimeUnit timeUnit) {
        boolean zAwait;
        boolean z = false;
        try {
            long nanos = timeUnit.toNanos(j);
            long jNanoTime = java.lang.System.nanoTime() + nanos;
            while (true) {
                try {
                    zAwait = countDownLatch.await(nanos, java.util.concurrent.TimeUnit.NANOSECONDS);
                    break;
                } catch (java.lang.InterruptedException unused) {
                    z = true;
                    nanos = jNanoTime - java.lang.System.nanoTime();
                }
            }
            if (z) {
                java.lang.Thread.currentThread().interrupt();
            }
            return zAwait;
        } catch (java.lang.Throwable th) {
            if (z) {
                java.lang.Thread.currentThread().interrupt();
            }
            throw th;
        }
    }

    public static boolean awaitUninterruptibly(java.util.concurrent.locks.Condition condition, long j, java.util.concurrent.TimeUnit timeUnit) {
        boolean zAwait;
        boolean z = false;
        try {
            long nanos = timeUnit.toNanos(j);
            long jNanoTime = java.lang.System.nanoTime() + nanos;
            while (true) {
                try {
                    zAwait = condition.await(nanos, java.util.concurrent.TimeUnit.NANOSECONDS);
                    break;
                } catch (java.lang.InterruptedException unused) {
                    z = true;
                    nanos = jNanoTime - java.lang.System.nanoTime();
                }
            }
            if (z) {
                java.lang.Thread.currentThread().interrupt();
            }
            return zAwait;
        } catch (java.lang.Throwable th) {
            if (z) {
                java.lang.Thread.currentThread().interrupt();
            }
            throw th;
        }
    }

    public static void joinUninterruptibly(java.lang.Thread thread) {
        boolean z = false;
        while (true) {
            try {
                thread.join();
                break;
            } catch (java.lang.InterruptedException unused) {
                z = true;
            } catch (java.lang.Throwable th) {
                if (z) {
                    java.lang.Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            java.lang.Thread.currentThread().interrupt();
        }
    }

    public static void joinUninterruptibly(java.lang.Thread thread, long j, java.util.concurrent.TimeUnit timeUnit) {
        com.google.common.base.Preconditions.checkNotNull(thread);
        boolean z = false;
        try {
            long nanos = timeUnit.toNanos(j);
            long jNanoTime = java.lang.System.nanoTime() + nanos;
            while (true) {
                try {
                    java.util.concurrent.TimeUnit.NANOSECONDS.timedJoin(thread, nanos);
                    break;
                } catch (java.lang.InterruptedException unused) {
                    z = true;
                    nanos = jNanoTime - java.lang.System.nanoTime();
                }
            }
            if (z) {
                java.lang.Thread.currentThread().interrupt();
            }
        } catch (java.lang.Throwable th) {
            if (z) {
                java.lang.Thread.currentThread().interrupt();
            }
            throw th;
        }
    }

    @com.google.common.util.concurrent.ParametricNullness
    public static <V> V getUninterruptibly(java.util.concurrent.Future<V> future) throws java.util.concurrent.ExecutionException {
        V v;
        boolean z = false;
        while (true) {
            try {
                v = future.get();
                break;
            } catch (java.lang.InterruptedException unused) {
                z = true;
            } catch (java.lang.Throwable th) {
                if (z) {
                    java.lang.Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            java.lang.Thread.currentThread().interrupt();
        }
        return v;
    }

    @com.google.common.util.concurrent.ParametricNullness
    public static <V> V getUninterruptibly(java.util.concurrent.Future<V> future, long j, java.util.concurrent.TimeUnit timeUnit) throws java.util.concurrent.ExecutionException, java.util.concurrent.TimeoutException {
        V v;
        boolean z = false;
        try {
            long nanos = timeUnit.toNanos(j);
            long jNanoTime = java.lang.System.nanoTime() + nanos;
            while (true) {
                try {
                    v = future.get(nanos, java.util.concurrent.TimeUnit.NANOSECONDS);
                    break;
                } catch (java.lang.InterruptedException unused) {
                    z = true;
                    nanos = jNanoTime - java.lang.System.nanoTime();
                }
            }
            if (z) {
                java.lang.Thread.currentThread().interrupt();
            }
            return v;
        } catch (java.lang.Throwable th) {
            if (z) {
                java.lang.Thread.currentThread().interrupt();
            }
            throw th;
        }
    }

    public static <E> E takeUninterruptibly(java.util.concurrent.BlockingQueue<E> blockingQueue) {
        E eTake;
        boolean z = false;
        while (true) {
            try {
                eTake = blockingQueue.take();
                break;
            } catch (java.lang.InterruptedException unused) {
                z = true;
            } catch (java.lang.Throwable th) {
                if (z) {
                    java.lang.Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            java.lang.Thread.currentThread().interrupt();
        }
        return eTake;
    }

    public static <E> void putUninterruptibly(java.util.concurrent.BlockingQueue<E> blockingQueue, E e) {
        boolean z = false;
        while (true) {
            try {
                blockingQueue.put(e);
                break;
            } catch (java.lang.InterruptedException unused) {
                z = true;
            } catch (java.lang.Throwable th) {
                if (z) {
                    java.lang.Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            java.lang.Thread.currentThread().interrupt();
        }
    }

    public static void sleepUninterruptibly(long j, java.util.concurrent.TimeUnit timeUnit) {
        boolean z = false;
        try {
            long nanos = timeUnit.toNanos(j);
            long jNanoTime = java.lang.System.nanoTime() + nanos;
            while (true) {
                try {
                    java.util.concurrent.TimeUnit.NANOSECONDS.sleep(nanos);
                    break;
                } catch (java.lang.InterruptedException unused) {
                    z = true;
                    nanos = jNanoTime - java.lang.System.nanoTime();
                }
            }
            if (z) {
                java.lang.Thread.currentThread().interrupt();
            }
        } catch (java.lang.Throwable th) {
            if (z) {
                java.lang.Thread.currentThread().interrupt();
            }
            throw th;
        }
    }

    public static boolean tryAcquireUninterruptibly(java.util.concurrent.Semaphore semaphore, long j, java.util.concurrent.TimeUnit timeUnit) {
        return tryAcquireUninterruptibly(semaphore, 1, j, timeUnit);
    }

    public static boolean tryAcquireUninterruptibly(java.util.concurrent.Semaphore semaphore, int i, long j, java.util.concurrent.TimeUnit timeUnit) {
        boolean zTryAcquire;
        boolean z = false;
        try {
            long nanos = timeUnit.toNanos(j);
            long jNanoTime = java.lang.System.nanoTime() + nanos;
            while (true) {
                try {
                    zTryAcquire = semaphore.tryAcquire(i, nanos, java.util.concurrent.TimeUnit.NANOSECONDS);
                    break;
                } catch (java.lang.InterruptedException unused) {
                    z = true;
                    nanos = jNanoTime - java.lang.System.nanoTime();
                }
            }
            if (z) {
                java.lang.Thread.currentThread().interrupt();
            }
            return zTryAcquire;
        } catch (java.lang.Throwable th) {
            if (z) {
                java.lang.Thread.currentThread().interrupt();
            }
            throw th;
        }
    }

    public static boolean tryLockUninterruptibly(java.util.concurrent.locks.Lock lock, long j, java.util.concurrent.TimeUnit timeUnit) {
        boolean zTryLock;
        boolean z = false;
        try {
            long nanos = timeUnit.toNanos(j);
            long jNanoTime = java.lang.System.nanoTime() + nanos;
            while (true) {
                try {
                    zTryLock = lock.tryLock(nanos, java.util.concurrent.TimeUnit.NANOSECONDS);
                    break;
                } catch (java.lang.InterruptedException unused) {
                    z = true;
                    nanos = jNanoTime - java.lang.System.nanoTime();
                }
            }
            if (z) {
                java.lang.Thread.currentThread().interrupt();
            }
            return zTryLock;
        } catch (java.lang.Throwable th) {
            if (z) {
                java.lang.Thread.currentThread().interrupt();
            }
            throw th;
        }
    }

    public static void awaitTerminationUninterruptibly(java.util.concurrent.ExecutorService executorService) {
        com.google.common.base.Verify.verify(awaitTerminationUninterruptibly(executorService, Long.MAX_VALUE, java.util.concurrent.TimeUnit.NANOSECONDS));
    }

    public static boolean awaitTerminationUninterruptibly(java.util.concurrent.ExecutorService executorService, long j, java.util.concurrent.TimeUnit timeUnit) {
        boolean zAwaitTermination;
        boolean z = false;
        try {
            long nanos = timeUnit.toNanos(j);
            long jNanoTime = java.lang.System.nanoTime() + nanos;
            while (true) {
                try {
                    zAwaitTermination = executorService.awaitTermination(nanos, java.util.concurrent.TimeUnit.NANOSECONDS);
                    break;
                } catch (java.lang.InterruptedException unused) {
                    z = true;
                    nanos = jNanoTime - java.lang.System.nanoTime();
                }
            }
            if (z) {
                java.lang.Thread.currentThread().interrupt();
            }
            return zAwaitTermination;
        } catch (java.lang.Throwable th) {
            if (z) {
                java.lang.Thread.currentThread().interrupt();
            }
            throw th;
        }
    }

    private Uninterruptibles() {
    }
}
