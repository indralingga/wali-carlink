package com.google.common.base;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.base.ElementTypesAreNonnullByDefault
public abstract class FinalizablePhantomReference<T> extends java.lang.ref.PhantomReference<T> implements com.google.common.base.FinalizableReference {
    protected FinalizablePhantomReference(@javax.annotation.CheckForNull T t, com.google.common.base.FinalizableReferenceQueue finalizableReferenceQueue) {
        super(t, finalizableReferenceQueue.queue);
        finalizableReferenceQueue.cleanUp();
    }
}
