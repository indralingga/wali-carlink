package com.google.a.a.a.a.a;

/* JADX INFO: loaded from: classes2.dex */
final class e extends com.google.a.a.a.a.a.b {
    private final com.google.a.a.a.a.a.c a = new com.google.a.a.a.a.a.c();

    e() {
    }

    @Override // com.google.a.a.a.a.a.b
    public final void a(java.lang.Throwable th, java.lang.Throwable th2) {
        if (th2 == th) {
            throw new java.lang.IllegalArgumentException("Self suppression is not allowed.", th2);
        }
        if (th2 == null) {
            throw new java.lang.NullPointerException("The suppressed exception cannot be null.");
        }
        this.a.a(th, true).add(th2);
    }
}
