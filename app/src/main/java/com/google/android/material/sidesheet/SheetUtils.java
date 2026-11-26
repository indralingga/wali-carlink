package com.google.android.material.sidesheet;

/* JADX INFO: loaded from: classes2.dex */
final class SheetUtils {
    private SheetUtils() {
    }

    static boolean isSwipeMostlyHorizontal(float f, float f2) {
        return java.lang.Math.abs(f) > java.lang.Math.abs(f2);
    }
}
