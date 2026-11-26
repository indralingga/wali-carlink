package com.google.android.apps.auto.sdk.service.a.c;

/* JADX INFO: loaded from: classes2.dex */
public final class c<L, P extends com.google.android.apps.auto.sdk.service.a.c.a<L>> {
    final java.util.Set<P> a = java.util.Collections.synchronizedSet(new java.util.HashSet());

    public c(com.google.android.apps.auto.sdk.service.a.c.d<L, P> dVar) {
    }

    public final P a(L l) {
        P p;
        synchronized (this.a) {
            p = (P) b(l);
            if (p != null) {
                this.a.remove(p);
            }
        }
        return p;
    }

    protected final boolean a() {
        return this.a.isEmpty();
    }

    protected final P b(L l) {
        for (P p : this.a) {
            if (p.a() == l) {
                return p;
            }
        }
        return null;
    }
}
