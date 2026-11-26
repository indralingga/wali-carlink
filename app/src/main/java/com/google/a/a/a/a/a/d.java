package com.google.a.a.a.a.a;

/* JADX INFO: loaded from: classes2.dex */
final class d extends java.lang.ref.WeakReference<java.lang.Throwable> {
    private final int a;

    public d(java.lang.Throwable th, java.lang.ref.ReferenceQueue<java.lang.Throwable> referenceQueue) {
        super(th, referenceQueue);
        if (th == null) {
            throw new java.lang.NullPointerException("The referent cannot be null");
        }
        this.a = java.lang.System.identityHashCode(th);
    }

    public final boolean equals(java.lang.Object obj) {
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        if (this != obj) {
            com.google.a.a.a.a.a.d dVar = (com.google.a.a.a.a.a.d) obj;
            if (this.a != dVar.a || get() != dVar.get()) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return this.a;
    }
}
