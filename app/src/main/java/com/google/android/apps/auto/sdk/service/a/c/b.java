package com.google.android.apps.auto.sdk.service.a.c;

/* JADX INFO: loaded from: classes2.dex */
public final class b<L, P extends com.google.android.apps.auto.sdk.service.a.c.a<L>> {
    public final java.util.Map<L, P> a = new java.util.HashMap();
    public final java.util.Map<java.lang.Object, com.google.android.apps.auto.sdk.service.a.c.c<L, P>> b = java.util.Collections.synchronizedMap(new java.util.HashMap());
    private final com.google.android.apps.auto.sdk.service.a.c.d<L, P> c;

    public b(com.google.android.apps.auto.sdk.service.a.c.d<L, P> dVar) {
        this.c = dVar;
    }

    public final P a(L l) {
        P p;
        synchronized (this.b) {
            java.util.Iterator<com.google.android.apps.auto.sdk.service.a.c.c<L, P>> it = this.b.values().iterator();
            p = null;
            while (it.hasNext()) {
                com.google.android.apps.auto.sdk.service.a.c.c<L, P> next = it.next();
                com.google.android.apps.auto.sdk.service.a.c.a aVarA = next.a(l);
                if (next.a()) {
                    it.remove();
                }
                p = (P) aVarA;
            }
            this.a.remove(l);
        }
        return p;
    }

    public final P a(java.lang.Object obj, L l) {
        P p;
        synchronized (this.b) {
            com.google.android.apps.auto.sdk.service.a.c.c<L, P> cVar = this.b.get(obj);
            if (cVar == null) {
                cVar = new com.google.android.apps.auto.sdk.service.a.c.c<>(this.c);
                this.b.put(obj, cVar);
            }
            p = this.a.get(l);
            if (p == null) {
                p = (P) this.c.a(l);
                this.a.put(l, p);
            }
            cVar.a.add(p);
        }
        return p;
    }

    public final P b(java.lang.Object obj, L l) {
        P p;
        synchronized (this.b) {
            com.google.android.apps.auto.sdk.service.a.c.c<L, P> cVar = this.b.get(obj);
            com.google.android.apps.auto.sdk.service.a.c.a aVar = null;
            if (cVar != null) {
                p = (P) cVar.a(l);
                if (cVar.a()) {
                    this.b.remove(obj);
                }
            } else {
                p = null;
            }
            synchronized (this.b) {
                java.util.Iterator<com.google.android.apps.auto.sdk.service.a.c.c<L, P>> it = this.b.values().iterator();
                while (it.hasNext()) {
                    com.google.android.apps.auto.sdk.service.a.c.a aVarB = it.next().b(l);
                    if (aVarB != null) {
                        aVar = aVarB;
                        break;
                    }
                }
                if (aVar == null) {
                    this.a.remove(l);
                }
            }
        }
        return p;
    }
}
