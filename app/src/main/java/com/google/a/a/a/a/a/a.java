package com.google.a.a.a.a.a;

/* JADX INFO: loaded from: classes2.dex */
public final class a {
    private static com.google.a.a.a.a.a.b a;

    /* JADX INFO: renamed from: com.google.a.a.a.a.a.a$a, reason: collision with other inner class name */
    static final class C0133a extends com.google.a.a.a.a.a.b {
        C0133a() {
        }

        @Override // com.google.a.a.a.a.a.b
        public final void a(java.lang.Throwable th, java.lang.Throwable th2) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0024 A[Catch: all -> 0x002a, TRY_LEAVE, TryCatch #0 {all -> 0x002a, blocks: (B:4:0x0006, B:6:0x000e, B:7:0x0014, B:9:0x001e, B:10:0x0024), top: B:22:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014 A[Catch: all -> 0x002a, TryCatch #0 {all -> 0x002a, blocks: (B:4:0x0006, B:6:0x000e, B:7:0x0014, B:9:0x001e, B:10:0x0024), top: B:22:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:9:0x001e A[Catch: all -> 0x002a, TryCatch #0 {all -> 0x002a, blocks: (B:4:0x0006, B:6:0x000e, B:7:0x0014, B:9:0x001e, B:10:0x0024), top: B:22:0x0006 }] */
    static {
        java.lang.Integer numA;
        com.google.a.a.a.a.a.b c0133a;
        try {
            numA = a();
            if (numA != null) {
                try {
                    if (numA.intValue() >= 19) {
                        c0133a = new com.google.a.a.a.a.a.f();
                    } else if (!java.lang.Boolean.getBoolean("com.google.devtools.build.android.desugar.runtime.twr_disable_mimic")) {
                        c0133a = new com.google.a.a.a.a.a.e();
                    } else {
                        c0133a = new com.google.a.a.a.a.a.a.C0133a();
                    }
                } catch (java.lang.Throwable th) {
                    th = th;
                    java.io.PrintStream printStream = java.lang.System.err;
                    java.lang.String name = com.google.a.a.a.a.a.a.C0133a.class.getName();
                    printStream.println(new java.lang.StringBuilder(java.lang.String.valueOf(name).length() + 132).append("An error has occured when initializing the try-with-resources desuguring strategy. The default strategy ").append(name).append("will be used. The error is: ").toString());
                    th.printStackTrace(java.lang.System.err);
                    c0133a = new com.google.a.a.a.a.a.a.C0133a();
                }
            } else if (!java.lang.Boolean.getBoolean("com.google.devtools.build.android.desugar.runtime.twr_disable_mimic")) {
                c0133a = new com.google.a.a.a.a.a.e();
            } else {
                c0133a = new com.google.a.a.a.a.a.a.C0133a();
            }
        } catch (java.lang.Throwable th2) {
            th = th2;
            numA = null;
        }
        a = c0133a;
        if (numA != null) {
            numA.intValue();
        }
    }

    private static java.lang.Integer a() {
        try {
            return (java.lang.Integer) java.lang.Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
        } catch (java.lang.Exception e) {
            java.lang.System.err.println("Failed to retrieve value from android.os.Build$VERSION.SDK_INT due to the following exception.");
            e.printStackTrace(java.lang.System.err);
            return null;
        }
    }

    public static void a(java.lang.Throwable th, java.lang.Throwable th2) {
        a.a(th, th2);
    }
}
