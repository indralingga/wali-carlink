package com.google.android.apps.auto.sdk.nav;

/* JADX INFO: loaded from: classes2.dex */
final class a {
    private final java.util.Queue<java.lang.Runnable> a = new java.util.ArrayDeque();
    private final android.os.Handler b;

    a(android.os.Handler handler) {
        this.b = handler;
    }

    final void a() {
        synchronized (this) {
            while (this.a.size() > 0) {
                java.lang.Runnable runnableRemove = this.a.remove();
                runnableRemove.run();
                this.b.removeCallbacks(runnableRemove);
            }
        }
    }

    final void a(java.lang.Runnable runnable) {
        synchronized (this) {
            this.a.add(runnable);
            this.b.post(new java.lang.Runnable(this) { // from class: com.google.android.apps.auto.sdk.nav.b
                private final com.google.android.apps.auto.sdk.nav.a a;

                {
                    this.a = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b();
                }
            });
        }
    }

    final /* synthetic */ void b() {
        synchronized (this) {
            java.lang.Runnable runnablePoll = this.a.poll();
            if (runnablePoll != null) {
                runnablePoll.run();
            }
        }
    }
}
