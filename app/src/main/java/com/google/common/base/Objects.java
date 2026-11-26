package com.google.common.base;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.base.ElementTypesAreNonnullByDefault
public final class Objects extends com.google.common.base.ExtraObjectsMethodsForWeb {
    private Objects() {
    }

    public static boolean equal(@javax.annotation.CheckForNull java.lang.Object obj, @javax.annotation.CheckForNull java.lang.Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static int hashCode(@javax.annotation.CheckForNull java.lang.Object... objArr) {
        return java.util.Arrays.hashCode(objArr);
    }
}
